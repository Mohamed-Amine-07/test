package com.generix.legalreferential.service.dto.custom.specification;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

public class RoutingCodeSpecification {
    public static Specification<RoutingCode> buildSpecification(AnnuaireRoutingCodeFiltresDTO searchRequest) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Adding predicates using helper method
            addPredicate(predicates, root, criteriaBuilder, "routingCodeID", searchRequest.getFiltres().getIdentifiantRoutage());
            addPredicate(predicates, root, criteriaBuilder, "routingCodeLabel", searchRequest.getFiltres().getLibelleCodeRoutage());
            addPredicate(predicates, root, criteriaBuilder, "administrativeStatus", searchRequest.getFiltres().getEtatAdministratif());
            addPredicate(predicates, root, criteriaBuilder, "addressLine1", searchRequest.getFiltres().getLignesAdresse());
            addPredicate(predicates, root, criteriaBuilder, "addressPostalCode", searchRequest.getFiltres().getCodePostal());
            addPredicate(predicates, root, criteriaBuilder, "addressCity", searchRequest.getFiltres().getLocalite());

            if (searchRequest.getFiltres().getSiret() != null) {
                var siretJoin = root.join("fkRoutingCodeSiret", JoinType.LEFT); // Ensure this is the correct field name
                addPredicateForJoin(predicates, siretJoin, criteriaBuilder, "siret", searchRequest.getFiltres().getSiret());
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static void addPredicate(List<Predicate> predicates, Root<?> root, CriteriaBuilder criteriaBuilder, String field, FilterRequestDTO filter) {
        if (filter != null && filter.getValeur() != null) {
            switch (filter.getOp()) {
                case contient:
                    predicates.add(criteriaBuilder.like(root.get(field), "%" + filter.getValeur() + "%"));
                    break;
                case strict:
                    predicates.add(criteriaBuilder.equal(root.get(field), filter.getValeur()));
                    break;
            }
        }
    }

    private static void addPredicateForJoin(List<Predicate> predicates, Join<?, ?> join, CriteriaBuilder criteriaBuilder, String field, FilterRequestDTO filter) {
        if (filter != null && filter.getValeur() != null) {
            switch (filter.getOp()) {
                case contient:
                    predicates.add(criteriaBuilder.like(join.get(field), "%" + filter.getValeur() + "%"));
                    break;
                case strict:
                    predicates.add(criteriaBuilder.equal(join.get(field), filter.getValeur()));
                    break;
            }
        }
    }
}


