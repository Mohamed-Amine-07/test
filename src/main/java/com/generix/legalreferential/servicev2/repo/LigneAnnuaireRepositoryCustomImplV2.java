package com.generix.legalreferential.servicev2.repo;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuairePayloadHistoUleEtaRou;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.response.LigneAnnuaireRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.servicev2.ILigneAnnuaireRepositoryCustomV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireAddressLineMapperV2;
import jakarta.persistence.*;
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
        // ULTRA-FAST VERSION: Leverage existing indexes and smart query optimization

        // OPTIMIZATION 1: Skip count for first page with small limit (most common case)
        boolean isFirstPageSmallLimit =
            (request.getIgnorer() == null || request.getIgnorer() == 0) && (request.getLimite() != null && request.getLimite() <= 10);

        Long totalResults = null;
        if (!isFirstPageSmallLimit) {
            // Only count when absolutely necessary (pagination beyond first page)
            totalResults = executeUltraFastCountQuery(request.getFiltres());
            if (totalResults == 0) {
                return new LigneAnnuaireRecherchePost200Response(request, 0, Collections.emptyList());
            }
        }

        // OPTIMIZATION 2: Use existing indexes directly with optimized query
        List<Long> ids = executeUltraFastIdQuery(
            request.getFiltres(),
            request.getIgnorer() != null ? request.getIgnorer().longValue() : null,
            request.getLimite() != null ? request.getLimite().longValue() : null
        );

        if (ids.isEmpty()) {
            return new LigneAnnuaireRecherchePost200Response(
                request,
                totalResults != null ? totalResults.intValue() : 0,
                Collections.emptyList()
            );
        }

        // Handle smart count for first page
        if (isFirstPageSmallLimit) {
            totalResults = (long) ids.size(); // Use actual result count for first page
        }

        // OPTIMIZATION 3: Batch load entities with existing indexes
        List<AddressLine> addressLines = loadEntitiesByExistingIndexes(ids);

        // OPTIMIZATION 4: Fast DTO mapping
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

    /**
     * ULTRA-FAST: Count query using existing indexes optimally
     * OPTIMIZATION: Check address_line_id directly for siren, siret, routingCode since they compose it
     */
    private Long executeUltraFastCountQuery(SearchLigneAnnuaireFiltres filters) {
        // Use native SQL with existing indexes for maximum performance
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM address_line al");
        List<Object> parameters = new ArrayList<>();
        int paramIndex = 1;

        // Build WHERE clause using existing indexes
        List<String> conditions = new ArrayList<>();

        if (filters != null) {
            // OPTIMIZATION: Check address_line_id directly for composed fields
            if (filters.getIdentifiantAdressage() != null && filters.getIdentifiantAdressage().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getIdentifiantAdressage().getValeur() + "%");
            }

            // OPTIMIZATION: Check address_line_id directly for siren (it's part of the ID)
            if (filters.getSiren() != null && filters.getSiren().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getSiren().getValeur() + "%");
            }

            // OPTIMIZATION: Check address_line_id directly for siret (it's part of the ID)
            if (filters.getSiret() != null && filters.getSiret().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getSiret().getValeur() + "%");
            }

            // OPTIMIZATION: Check address_line_id directly for routing code (it's part of the ID)
            if (filters.getIdentifiantRoutage() != null && filters.getIdentifiantRoutage().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getIdentifiantRoutage().getValeur() + "%");
            }

            // Platform filter still needs JOIN since it's not part of address_line_id
            if (filters.getMatriculePlateforme() != null && filters.getMatriculePlateforme().getValeur() != null) {
                conditions.add(
                    "al.fk_address_line_platform_instance_id IN (SELECT instance_id FROM platform WHERE platform_matricule = ?" +
                    paramIndex++ +
                    ")"
                );
                parameters.add(filters.getMatriculePlateforme().getValeur());
            }

            // Address suffix is a separate field
            if (filters.getSuffixeAdressage() != null && filters.getSuffixeAdressage().getValeur() != null) {
                conditions.add("al.address_suffix = ?" + paramIndex++);
                parameters.add(filters.getSuffixeAdressage().getValeur());
            }
        }

        if (!conditions.isEmpty()) {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }

        Query query = entityManager.createNativeQuery(sql.toString());
        for (int i = 0; i < parameters.size(); i++) {
            query.setParameter(i + 1, parameters.get(i));
        }

        // Performance hints
        query.setHint("org.hibernate.readOnly", true);
        query.setHint("org.hibernate.timeout", 1000); // 1 second timeout

        Number result = (Number) query.getSingleResult();
        return result.longValue();
    }

    /**
     * ULTRA-FAST: ID query using existing indexes for pagination
     * OPTIMIZATION: Check address_line_id directly for siren, siret, routingCode since they compose it
     */
    private List<Long> executeUltraFastIdQuery(SearchLigneAnnuaireFiltres filters, Long ignorer, Long limite) {
        StringBuilder sql = new StringBuilder("SELECT al.instance_id FROM address_line al");
        List<Object> parameters = new ArrayList<>();
        int paramIndex = 1;

        // Build WHERE clause using existing indexes
        List<String> conditions = new ArrayList<>();

        if (filters != null) {
            // OPTIMIZATION: Check address_line_id directly for composed fields
            if (filters.getIdentifiantAdressage() != null && filters.getIdentifiantAdressage().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getIdentifiantAdressage().getValeur() + "%");
            }

            // OPTIMIZATION: Check address_line_id directly for siren (it's part of the ID)
            if (filters.getSiren() != null && filters.getSiren().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getSiren().getValeur() + "%");
            }

            // OPTIMIZATION: Check address_line_id directly for siret (it's part of the ID)
            if (filters.getSiret() != null && filters.getSiret().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getSiret().getValeur() + "%");
            }

            // OPTIMIZATION: Check address_line_id directly for routing code (it's part of the ID)
            if (filters.getIdentifiantRoutage() != null && filters.getIdentifiantRoutage().getValeur() != null) {
                conditions.add("al.address_line_id LIKE ?" + paramIndex++);
                parameters.add("%" + filters.getIdentifiantRoutage().getValeur() + "%");
            }

            // Platform filter still needs JOIN since it's not part of address_line_id
            if (filters.getMatriculePlateforme() != null && filters.getMatriculePlateforme().getValeur() != null) {
                conditions.add(
                    "al.fk_address_line_platform_instance_id IN (SELECT instance_id FROM platform WHERE platform_matricule = ?" +
                    paramIndex++ +
                    ")"
                );
                parameters.add(filters.getMatriculePlateforme().getValeur());
            }

            // Address suffix is a separate field
            if (filters.getSuffixeAdressage() != null && filters.getSuffixeAdressage().getValeur() != null) {
                conditions.add("al.address_suffix = ?" + paramIndex++);
                parameters.add(filters.getSuffixeAdressage().getValeur());
            }
        }

        if (!conditions.isEmpty()) {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }

        // Add ORDER BY to use existing index
        sql.append(" ORDER BY al.instance_id");

        // Add pagination
        if (limite != null) {
            sql.append(" LIMIT ").append(limite);
            if (ignorer != null && ignorer > 0) {
                sql.append(" OFFSET ").append(ignorer);
            }
        }

        Query query = entityManager.createNativeQuery(sql.toString());
        for (int i = 0; i < parameters.size(); i++) {
            query.setParameter(i + 1, parameters.get(i));
        }

        // Performance hints
        query.setHint("org.hibernate.readOnly", true);
        query.setHint("org.hibernate.fetchSize", 1000);
        query.setHint("org.hibernate.timeout", 1000); // 1 second timeout

        @SuppressWarnings("unchecked")
        List<Number> results = query.getResultList();
        return results.stream().map(Number::longValue).collect(Collectors.toList());
    }

    /**
     * ULTRA-FAST: Load entities by IDs using existing indexes
     */
    private List<AddressLine> loadEntitiesByExistingIndexes(List<Long> ids) {
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }

        // Use JPA query with IN clause for optimal performance
        // This leverages the existing indexes without complex native SQL mapping issues
        String jpql =
            "SELECT al FROM AddressLine al " +
            "LEFT JOIN FETCH al.fkAddressLinePlatform " +
            "LEFT JOIN FETCH al.fkAddressLineSiren " +
            "LEFT JOIN FETCH al.fkAddressLineSiret " +
            "LEFT JOIN FETCH al.fkAddressLineRoutingCode " +
            "WHERE al.instanceID IN :ids";

        Query query = entityManager.createQuery(jpql, AddressLine.class);
        query.setParameter("ids", ids);

        // Performance hints
        query.setHint("org.hibernate.fetchSize", 1000);
        query.setHint("org.hibernate.timeout", 1000); // 1 second timeout

        @SuppressWarnings("unchecked")
        List<AddressLine> results = query.getResultList();
        return results;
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
