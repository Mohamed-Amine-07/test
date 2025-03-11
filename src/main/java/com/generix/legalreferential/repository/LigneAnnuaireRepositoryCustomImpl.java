package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.repository.LigneAnnuaireRepositoryCustom;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestRoutingCodeTrisDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestTrisDTO;
import com.generix.legalreferential.service.dto.custom.filter.SearchAnnuaireAddressLineRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.request.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireAddressLineResponse;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireAddressLineMapper;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class LigneAnnuaireRepositoryCustomImpl implements LigneAnnuaireRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;
    private final AnnuaireAddressLineMapper annuaireAddressLineMapper;

    public LigneAnnuaireRepositoryCustomImpl(@Lazy AnnuaireAddressLineMapper annuaireAddressLineMapper) {
        this.annuaireAddressLineMapper = annuaireAddressLineMapper;
    }

    @Override
    public SearchAnnuaireAddressLineResponse searchLigneAnnuaire(SearchLigneAnnuaireRequest request) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<AddressLine> countRoot = countQuery.from(AddressLine.class);
        countQuery.select(cb.count(countRoot));
        countQuery.where(buildPredicates(cb, countRoot, request.getFiltres()).toArray(new Predicate[0]));
        Long totalResults = entityManager.createQuery(countQuery).getSingleResult();

        if (totalResults == 0) {
            return new SearchAnnuaireAddressLineResponse(request, totalResults, Collections.emptyList());
        }

        CriteriaQuery<Long> idQuery = cb.createQuery(Long.class);
        Root<AddressLine> idRoot = idQuery.from(AddressLine.class);
        idQuery.select(idRoot.get("instanceID"));
        idQuery.where(buildPredicates(cb, idRoot, request.getFiltres()).toArray(new Predicate[0]));



        TypedQuery<Long> idTypedQuery = entityManager.createQuery(idQuery);
        if (request.getIgnorer() != null) {
            idTypedQuery.setFirstResult(request.getIgnorer().intValue());
        }
        if (request.getLimite() != null) {
            idTypedQuery.setMaxResults(request.getLimite().intValue());
        }
        List<Long> ids = idTypedQuery.getResultList();

        if (ids.isEmpty()) {
            return new SearchAnnuaireAddressLineResponse(request, totalResults, Collections.emptyList());
        }

        CriteriaQuery<AddressLine> query = cb.createQuery(AddressLine.class);
        Root<AddressLine> root = query.from(AddressLine.class);
        query.select(root).where(root.get("instanceID").in(ids));


        List<AddressLine> addressLines = entityManager.createQuery(query).getResultList();
        addressLines = sortAddressLines(addressLines,request.getTris());
        List<AnnuaireAddressLineDTO> resultats = addressLines.stream()
            .map(addressLine -> (request.getChamps() != null && !request.getChamps().isEmpty())
                ? annuaireAddressLineMapper.addressLineToAnnuaireAddressLineDTOWithFields(
                addressLine,
                request.getChamps().stream()
                    .map(Enum::name)
                    .collect(Collectors.toList()))
                : annuaireAddressLineMapper.elaborateAnnuaireAddressLineDTO(addressLine))
            .collect(Collectors.toList());
        return new SearchAnnuaireAddressLineResponse(request, totalResults, resultats);
    }

    private List<Predicate> buildPredicates(CriteriaBuilder cb, Root<AddressLine> root, SearchAnnuaireAddressLineRequestFiltresDTO filters) {
        List<Predicate> predicates = new ArrayList<>();

        if (filters == null) {
            return predicates;
        }

        if (filters != null) {
            addPredicate(predicates, cb, root, filters.getIdentifiantAdressage(), "addressLineID");

            if (filters.getSiren() != null) {
                addPredicate(predicates, cb, root, filters.getSiren(),
                    filters.getSiren().getOp() == FilterRequestOperator.strict ? "fkAddressLineSiren.siren" : "addressLineID");
            }

            if (filters.getSiret() != null) {
                addPredicate(predicates, cb, root, filters.getSiret(),
                    filters.getSiret().getOp() == FilterRequestOperator.strict ? "fkAddressLineSiret.siret" : "addressLineID");
            }

            addPredicate(predicates, cb, root, filters.getSuffixeAdressage(), "addressSuffix");

            if (filters.getCodeRoutage() != null) {
                addPredicate(predicates, cb, root, filters.getCodeRoutage(),
                    filters.getCodeRoutage().getOp() == FilterRequestOperator.strict ? "fkAddressLineRoutingCode.routingCodeID" : "addressLineID");
            }

            addPredicate(predicates, cb, root, filters.getMatriculePlateforme(), "fkAddressLinePlatform.platformMatricule");
        }


        return predicates;
    }

    private void addPredicate(List<Predicate> predicates, CriteriaBuilder cb, Root<AddressLine> root, FilterRequestDTO filter, String fieldPath) {
        if (filter == null || filter.getValeur() == null) {
            return;
        }

        Path<String> field = getFieldPath(root, fieldPath);
        Predicate predicate = buildFilterPredicate(cb, field, filter);

        if (predicate != null) {
            predicates.add(predicate);
        }
    }

    private Predicate buildFilterPredicate(CriteriaBuilder cb, Expression<String> field, FilterRequestDTO filter) {
        if (filter.getOp() == FilterRequestOperator.strict) {
            return cb.equal(field, filter.getValeur());
        } else if (filter.getOp() == FilterRequestOperator.contient) {
            return cb.like(field, "%" + filter.getValeur() + "%");
        }
        return null;
    }

    private Path<String> getFieldPath(Root<AddressLine> root, String fieldPath) {
        String[] pathParts = fieldPath.split("\\.");
        Path<String> field = root.get(pathParts[0]);
        for (int i = 1; i < pathParts.length; i++) {
            field = field.get(pathParts[i]);
        }
        return field;
    }

    public List<AddressLine> sortAddressLines(List<AddressLine> addressLines, List<RequestTrisDTO> tris) {
        if (tris == null || tris.isEmpty()) {
            return addressLines; // Return unsorted list if no sorting criteria provided
        }

        // Create a comparator based on the sorting criteria
        Comparator<AddressLine> comparator = null;

        for (RequestTrisDTO tri : tris) {
            RequestTrisChamp champ = tri.getChamp();
            RequestTrisOrdre ordre = tri.getOrdre();

            // Map enum to actual field name
            String fieldName = mapFieldName(champ.name());

            // Build comparator for each sorting criterion
            Comparator<AddressLine> fieldComparator = buildFieldComparator(fieldName);

            // Apply ascending or descending order
            if (ordre == RequestTrisOrdre.descendant) {
                fieldComparator = fieldComparator.reversed();
            }

            // Chain comparators if multiple sorting criteria exist
            if (comparator == null) {
                comparator = fieldComparator;
            } else {
                comparator = comparator.thenComparing(fieldComparator);
            }
        }

        // Sort the list
        addressLines.sort(comparator);
        return addressLines;
    }

    private Comparator<AddressLine> buildFieldComparator(String fieldName) {
        try {
            switch (fieldName) {
                case "addressLineID":
                    return Comparator.comparing(
                        AddressLine::getAddressLineID,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLineSiren.siren":
                    return Comparator.comparing(
                        al -> al.getFkAddressLineSiren() != null ? al.getFkAddressLineSiren().getSiren() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLineSiret.siret":
                    return Comparator.comparing(
                        al -> al.getFkAddressLineSiret() != null ? al.getFkAddressLineSiret().getSiret() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLineRoutingCode.routingCodeID":
                    return Comparator.comparing(
                        al -> al.getFkAddressLineRoutingCode() != null ? al.getFkAddressLineRoutingCode().getRoutingCodeID() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "addressSuffix":
                    return Comparator.comparing(
                        AddressLine::getAddressSuffix,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLinePlatform.platformMatricule":
                    return Comparator.comparing(
                        al -> al.getFkAddressLinePlatform() != null ? al.getFkAddressLinePlatform().getPlatformMatricule() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "effectEndDate":
                    return Comparator.comparing(
                        AddressLine::getEffectEndDate,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "effectiveEndDate":
                    return Comparator.comparing(
                        AddressLine::getEffectiveEndDate,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "effectBeginDate":
                    return Comparator.comparing(
                        AddressLine::getEffectBeginDate,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "instanceID":
                    return Comparator.comparing(
                        AddressLine::getInstanceID,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                default:
                    System.err.println("Unknown field name for sorting: " + fieldName);
                    return Comparator.comparing(al -> 0);
            }
        } catch (Exception e) {
            System.err.println("Error creating comparator for field " + fieldName + ": " + e.getMessage());
            return Comparator.comparing(al -> 0);
        }
    }

    private String mapFieldName(String champ) {
        switch (champ) {
            case "identifiantAdressage":
                return "addressLineID";
            case "siren":
                return "fkAddressLineSiren.siren";
            case "siret":
                return "fkAddressLineSiret.siret";
            case "identifiantRoutage":
                return "fkAddressLineRoutingCode.routingCodeID";
            case "suffixeAdressage":
                return "addressSuffix";
            case "matriculePlateforme":
                return "fkAddressLinePlatform.platformMatricule";
            case "dateFinEffet":
                return "effectEndDate";
            case "dateFinEffective":
                return "effectiveEndDate";
            case "dateDebutEffet":
                return "effectBeginDate";
            case "idInstance":
                return "instanceID";
            default:
                return champ;
        }
    }
}
