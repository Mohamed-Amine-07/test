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
            List<Predicate> predicates = new ArrayList<>();

            // Adding predicates using helper method
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "routingCodeID", searchCodeRoutaget.getFiltres().getIdentifiantRoutage(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "routingCodeLabel", searchCodeRoutaget.getFiltres().getLibelleCodeRoutage(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "administrativeStatus", searchCodeRoutaget.getFiltres().getEtatAdministratif(),
                EtatAdministratifCodeRoutage.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "addressLine1", searchCodeRoutaget.getFiltres().getLignesAdresse(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "addressPostalCode", searchCodeRoutaget.getFiltres().getCodePostal(), String.class);
            GenericSpecification.addPredicate(predicates, root, criteriaBuilder, "addressCity", searchCodeRoutaget.getFiltres().getLocalite(), String.class);

            if (searchCodeRoutaget.getFiltres().getSiret() != null) {
                var siretJoin = root.join("fkRoutingCodeSiret", JoinType.LEFT); // Ensure this is the correct field name
                GenericSpecification.addPredicateForJoin(predicates, siretJoin, criteriaBuilder, "siret", searchCodeRoutaget.getFiltres().getSiret());
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}


