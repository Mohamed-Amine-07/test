package com.generix.legalreferential.servicev2.repo;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuairePayloadHistoUleEtaRou;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.response.LigneAnnuaireRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.ILigneAnnuaireRepositoryCustomV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireAddressLineMapperV2;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import org.zalando.problem.Status;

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
        if (request == null || request.getFiltres() == null) {
            throw new AnnuaireException("Search request cannot be null", ENTITY_NAME, "REQUEST_NOT_NULL", Status.BAD_REQUEST);
        }

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        // OPTIMIZATION 1: Get total count only if needed for pagination
        Long totalResults = null;
        boolean needsCount = (request.getIgnorer() != null && request.getIgnorer() > 0) || (request.getLimite() != null);

        if (needsCount) {
            CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
            Root<AddressLine> countRoot = countQuery.from(AddressLine.class);
            countQuery.select(cb.count(countRoot));
            countQuery.where(buildPredicates(cb, countRoot, request).toArray(new Predicate[0]));
            totalResults = entityManager.createQuery(countQuery).getSingleResult();

            if (totalResults == 0) {
                return new LigneAnnuaireRecherchePost200Response(request, totalResults.intValue(), Collections.emptyList());
            }
        }

        // OPTIMIZATION 2: Use single query with proper join fetching if no field filtering
        CriteriaQuery<AddressLine> query = cb.createQuery(AddressLine.class);
        Root<AddressLine> root = query.from(AddressLine.class);

        // Fetch joins to avoid N+1 queries
        root.fetch("fkAddressLinePlatform", JoinType.LEFT);
        root.fetch("fkAddressLineSiren", JoinType.LEFT);
        root.fetch("fkAddressLineSiret", JoinType.LEFT);
        root.fetch("fkAddressLineRoutingCode", JoinType.LEFT);

        query.select(root).where(buildPredicates(cb, root, request).toArray(new Predicate[0]));

        TypedQuery<AddressLine> typedQuery = entityManager.createQuery(query);
        if (request.getIgnorer() != null) {
            typedQuery.setFirstResult(request.getIgnorer().intValue());
        }
        if (request.getLimite() != null) {
            typedQuery.setMaxResults(request.getLimite().intValue());
        }

        List<AddressLine> addressLines = typedQuery.getResultList();

        if (addressLines.isEmpty()) {
            return new LigneAnnuaireRecherchePost200Response(
                request,
                totalResults != null ? totalResults.intValue() : 0,
                Collections.emptyList()
            );
        }

        // Set totalResults if not calculated earlier
        if (totalResults == null) {
            totalResults = (long) addressLines.size();
        }

        // OPTIMIZATION 3: Use parallel stream for DTO mapping when list is large
        Stream<AddressLine> stream = addressLines.size() > 100 ? addressLines.parallelStream() : addressLines.stream();

        List<LigneAnnuairePayloadHistoUleEtaRou> resultats = stream
            .map(addressLine ->
                (request.getChamps() != null && !request.getChamps().isEmpty())
                    ? annuaireAddressLineMapper.addressLineToLigneAnnuairePayloadHistoUleEtaRouWithFields(addressLine, request.getChamps())
                    : annuaireAddressLineMapper.addressLineToLigneAnnuairePayloadHistoUleEtaRou(addressLine)
            )
            .collect(Collectors.toList());

        resultats = sortAddressLines(resultats, request.getTris());
        return new LigneAnnuaireRecherchePost200Response(request, totalResults.intValue(), resultats);
    }

    private List<Predicate> buildPredicates(CriteriaBuilder cb, Root<AddressLine> root, SearchLigneAnnuaire filters) {
        List<Predicate> predicates = new ArrayList<>();

        if (filters == null || filters.getFiltres() == null) {
            return predicates;
        }

        var f = filters.getFiltres();

        // Each filter is checked and added manually using typed method calls
        addPredicateForFilter(predicates, cb, root, f.getIdentifiantAdressage(), "addressLineID");
        addPredicateForFilter(predicates, cb, root, f.getSuffixeAdressage(), "addressSuffix");
        addPredicateForFilter(predicates, cb, root, f.getMatriculePlateforme(), "fkAddressLinePlatform.platformMatricule");

        // SIREN
        if (f.getSiren() != null && f.getSiren().getValeur() != null) {
            String path = OperateurStrict.STRICT.equals(f.getSiren().getOp()) ? "fkAddressLineSiren.siren" : "addressLineID";
            addPredicateForFilter(predicates, cb, root, f.getSiren(), path);
        }

        // SIRET
        if (f.getSiret() != null && f.getSiret().getValeur() != null) {
            String path = OperateurStrict.STRICT.equals(f.getSiret().getOp()) ? "fkAddressLineSiret.siret" : "addressLineID";
            addPredicateForFilter(predicates, cb, root, f.getSiret(), path);
        }

        // Identifiant Routage
        if (f.getIdentifiantRoutage() != null && f.getIdentifiantRoutage().getValeur() != null) {
            String path = OperateurStrict.STRICT.equals(f.getIdentifiantRoutage().getOp())
                ? "fkAddressLineRoutingCode.routingCodeID"
                : "addressLineID";
            addPredicateForFilter(predicates, cb, root, f.getIdentifiantRoutage(), path);
        }

        return predicates;
    }

    @SuppressWarnings("unchecked")
    private <T> void addPredicateForFilter(
        List<Predicate> predicates,
        CriteriaBuilder cb,
        Root<AddressLine> root,
        T filter,
        String fieldPath
    ) {
        if (filter == null) return;

        try {
            // Check if it's a GenericFilter
            if (filter instanceof com.generix.legalreferential.dtov2.annuaire.GenericFilter) {
                com.generix.legalreferential.dtov2.annuaire.GenericFilter<String> genericFilter =
                    (com.generix.legalreferential.dtov2.annuaire.GenericFilter<String>) filter;

                if (genericFilter.getValeur() == null) return;

                Path<String> field = getFieldPath(root, fieldPath);
                Predicate predicate = buildFilterPredicateFromGeneric(cb, field, genericFilter);

                if (predicate != null) {
                    predicates.add(predicate);
                }
            }
        } catch (Exception e) {
            // Log error but don't fail the entire query
            System.err.println("Error processing filter: " + e.getMessage());
        }
    }

    private Predicate buildFilterPredicateFromGeneric(
        CriteriaBuilder cb,
        Path<String> field,
        com.generix.legalreferential.dtov2.annuaire.GenericFilter<String> filter
    ) {
        Object op = filter.getOp();
        if (op == null) return null;

        String opName = op.toString();
        if ("STRICT".equalsIgnoreCase(opName)) {
            return cb.equal(field, filter.getValeur());
        } else if ("CONTIENT".equalsIgnoreCase(opName)) {
            return cb.like(cb.lower(field), "%" + filter.getValeur().toLowerCase() + "%");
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
