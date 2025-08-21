package com.generix.legalreferential.servicev2.repo;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuairePayloadHistoUleEtaRou;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.response.LigneAnnuaireRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.servicev2.ILigneAnnuaireRepositoryCustomV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireAddressLineMapperV2;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;

@Repository
public class LigneAnnuaireRepositoryCustomImplV2 implements ILigneAnnuaireRepositoryCustomV2 {

    @PersistenceContext
    private EntityManager entityManager;

    private final AnnuaireAddressLineMapperV2 annuaireAddressLineMapper;
    protected static final String ENTITY_NAME = "AddressLine";

    public LigneAnnuaireRepositoryCustomImplV2(@Lazy AnnuaireAddressLineMapperV2 annuaireAddressLineMapper) {
        this.annuaireAddressLineMapper = annuaireAddressLineMapper;
    }

    @Override
    public LigneAnnuaireRecherchePost200Response searchLigneAnnuaire(SearchLigneAnnuaire request) {
        // Use exact same logic as V1 - three-query approach that is proven to work well

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        // Step 1: Count total results (same as V1)
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<AddressLine> countRoot = countQuery.from(AddressLine.class);
        countQuery.select(cb.count(countRoot));
        countQuery.where(buildPredicates(cb, countRoot, request.getFiltres()).toArray(new Predicate[0]));
        Long totalResults = entityManager.createQuery(countQuery).getSingleResult();

        if (totalResults == 0) {
            return new LigneAnnuaireRecherchePost200Response(request, totalResults.intValue(), Collections.emptyList());
        }

        // Step 2: Get IDs with pagination (same as V1)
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
            return new LigneAnnuaireRecherchePost200Response(request, totalResults.intValue(), Collections.emptyList());
        }

        // Step 3: Get entities by IDs (same as V1)
        CriteriaQuery<AddressLine> query = cb.createQuery(AddressLine.class);
        Root<AddressLine> root = query.from(AddressLine.class);
        query.select(root).where(root.get("instanceID").in(ids));

        List<AddressLine> addressLines = entityManager.createQuery(query).getResultList();

        // Map to V2 DTOs and sort (adapted for V2 types)
        List<LigneAnnuairePayloadHistoUleEtaRou> resultats = addressLines
            .stream()
            .map(addressLine ->
                (request.getChamps() != null && !request.getChamps().isEmpty())
                    ? annuaireAddressLineMapper.addressLineToLigneAnnuairePayloadHistoUleEtaRouWithFields(addressLine, request.getChamps())
                    : annuaireAddressLineMapper.addressLineToLigneAnnuairePayloadHistoUleEtaRou(addressLine)
            )
            .collect(Collectors.toList());

        resultats = sortAddressLines(resultats, request.getTris());
        return new LigneAnnuaireRecherchePost200Response(request, totalResults.intValue(), resultats);
    }

    private List<Predicate> buildPredicates(CriteriaBuilder cb, Root<AddressLine> root, SearchLigneAnnuaireFiltres filters) {
        List<Predicate> predicates = new ArrayList<>();

        if (filters == null) {
            return predicates;
        }

        // Use exact same pattern as V1, adapted for V2 types
        addPredicate(predicates, cb, root, filters.getIdentifiantAdressage(), "addressLineID");

        if (filters.getSiren() != null) {
            // V2 doesn't use strict operators, so search in SIREN field directly
            addPredicate(predicates, cb, root, filters.getSiren(), "fkAddressLineSiren.siren");
        }

        if (filters.getSiret() != null) {
            // V2 doesn't use strict operators, so search in SIRET field directly
            addPredicate(predicates, cb, root, filters.getSiret(), "fkAddressLineSiret.siret");
        }

        addPredicate(predicates, cb, root, filters.getSuffixeAdressage(), "addressSuffix");

        if (filters.getIdentifiantRoutage() != null) {
            // V2 doesn't use strict operators, so search in routing code field directly
            addPredicate(predicates, cb, root, filters.getIdentifiantRoutage(), "fkAddressLineRoutingCode.routingCodeID");
        }

        addPredicate(predicates, cb, root, filters.getMatriculePlateforme(), "fkAddressLinePlatform.platformMatricule");

        return predicates;
    }

    private void addPredicate(
        List<Predicate> predicates,
        CriteriaBuilder cb,
        Root<AddressLine> root,
        com.generix.legalreferential.dtov2.annuaire.GenericFilter<String> filter,
        String fieldPath
    ) {
        if (filter == null || filter.getValeur() == null) {
            return;
        }

        Path<String> field = getFieldPath(root, fieldPath);
        Predicate predicate = buildFilterPredicate(cb, field, filter);

        if (predicate != null) {
            predicates.add(predicate);
        }
    }

    private Predicate buildFilterPredicate(
        CriteriaBuilder cb,
        Expression<String> field,
        com.generix.legalreferential.dtov2.annuaire.GenericFilter<String> filter
    ) {
        Object op = filter.getOp();
        if (op == null) return null;

        // V2 uses both STRICT and CONTIENT operators depending on the filter type
        if (op == com.generix.legalreferential.dtov2.enumeration.OperateurStrict.STRICT) {
            return cb.equal(field, filter.getValeur());
        } else if (op == com.generix.legalreferential.dtov2.enumeration.OperateurContient.CONTIENT) {
            return cb.like(field, "%" + filter.getValeur() + "%");
        }
        return null;
    }

    private Path<String> getFieldPath(Root<AddressLine> root, String fieldPath) {
        String[] pathParts = fieldPath.split("\\.");
        Path<String> path = root.get(pathParts[0]);
        for (int i = 1; i < pathParts.length; i++) {
            path = path.get(pathParts[i]);
        }
        return path;
    }

    public List<LigneAnnuairePayloadHistoUleEtaRou> sortAddressLines(
        List<LigneAnnuairePayloadHistoUleEtaRou> addressLines,
        List<SearchLigneAnnuaireTrisInner> tris
    ) {
        if (tris == null || tris.isEmpty()) {
            return addressLines; // Return unsorted list if no sorting criteria provided
        }

        // Create a comparator based on the sorting criteria
        Comparator<LigneAnnuairePayloadHistoUleEtaRou> comparator = null;

        for (SearchLigneAnnuaireTrisInner tri : tris) {
            ChampLigneAnnuaire champ = tri.getChamp();
            Ordre ordre = tri.getOrdre();

            // Map enum to actual field name
            String fieldName = mapFieldName(champ.name());

            // Build comparator for each sorting criterion
            Comparator<LigneAnnuairePayloadHistoUleEtaRou> fieldComparator = buildFieldComparator(fieldName);

            // Apply ascending or descending order
            if (ordre == Ordre.DESCENDANT) {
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

    private Comparator<LigneAnnuairePayloadHistoUleEtaRou> buildFieldComparator(String fieldName) {
        try {
            switch (fieldName) {
                case "addressLineID":
                    return Comparator.comparing(
                        LigneAnnuairePayloadHistoUleEtaRou::getIdentifiantAdressage,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLineSiren.siren":
                    return Comparator.comparing(
                        al -> al.getSiren() != null ? al.getSiren() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLineSiret.siret":
                    return Comparator.comparing(
                        al -> al.getSiret() != null ? al.getSiret() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLineRoutingCode.routingCodeID":
                    return Comparator.comparing(
                        al -> al.getCodeRoutage() != null ? al.getCodeRoutage().getIdentifiantRoutage() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "addressSuffix":
                    return Comparator.comparing(
                        LigneAnnuairePayloadHistoUleEtaRou::getSuffixeAdressage,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "fkAddressLinePlatform.platformMatricule":
                    return Comparator.comparing(
                        al -> al.getPlateforme() != null ? al.getPlateforme().getMatriculePlateforme() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "effectEndDate":
                    return Comparator.comparing(
                        al -> al.getDateFinEffet().isPresent() ? al.getDateFinEffet().get() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "effectiveEndDate":
                    return Comparator.comparing(
                        LigneAnnuairePayloadHistoUleEtaRou::getDateFinEffective,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "effectBeginDate":
                    return Comparator.comparing(
                        al -> al.getHistorisation() != null ? al.getHistorisation().getDateDebutEffet() : null,
                        Comparator.nullsLast(Comparator.naturalOrder())
                    );
                case "instanceID":
                    return Comparator.comparing(
                        al -> al.getHistorisation() != null ? al.getHistorisation().getIdInstance() : null,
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
