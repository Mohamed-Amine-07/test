package com.generix.legalreferential.servicev2.specification;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage;
import jakarta.persistence.criteria.*;
import java.util.*;
import org.springframework.data.jpa.domain.Specification;

public class RoutingCodeSpecificationV2 {
    public static Specification<RoutingCode> buildSpecification(SearchCodeRoutage searchCodeRoutaget) {
        return (root, query, criteriaBuilder) -> {
            if (searchCodeRoutaget == null || searchCodeRoutaget.getFiltres() == null) {
                return criteriaBuilder.conjunction();
            }
            List<Predicate> predicates = new ArrayList<>();
            var filtres = searchCodeRoutaget.getFiltres();

            // Adding predicates using helper method
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "routingCodeID", filtres.getIdentifiantRoutage(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "routingCodeLabel", filtres.getLibelleCodeRoutage(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "administrativeStatus", filtres.getEtatAdministratif(),
                EtatAdministratifCodeRoutage.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "addressLine1", filtres.getLignesAdresse(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "addressPostalCode", filtres.getCodePostal(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "addressCity", filtres.getLocalite(), String.class);

            if (filtres.getSiret() != null) {
                var siretJoin = root.join("fkRoutingCodeSiret", JoinType.LEFT); // Ensure this is the correct field name
                GenericSpecification.addPredicateForJoin(predicates, siretJoin, criteriaBuilder, "siret", filtres.getSiret());
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}


