package com.generix.legalreferential.service.dto.custom.specification;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public class SiretSpecification {

    public static Specification<Siret> buildSpecification(AnnuaireSiretRequestFiltresDTO searchRequest) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (searchRequest != null && searchRequest.getFiltres() != null) {
                addPredicate(predicates, root, criteriaBuilder, "siret", searchRequest.getFiltres().getSiret(), String.class);
                addPredicate(predicates, root, criteriaBuilder, "denomination", searchRequest.getFiltres().getDenomination(), String.class);

                addPredicate(
                    predicates,
                    root,
                    criteriaBuilder,
                    "addressLine1",
                    searchRequest.getFiltres().getLignesAdresse(),
                    String.class
                );
                addPredicate(predicates, root, criteriaBuilder, "addressPostalCode", searchRequest.getFiltres().getCodePostal(), String.class);
                addPredicate(
                    predicates,
                    root,
                    criteriaBuilder,
                    "addressCountrySubdivision",
                    searchRequest.getFiltres().getSubDivisionPays(),
                    String.class
                );
                addPredicate(predicates, root, criteriaBuilder, "addressCity", searchRequest.getFiltres().getLocalite(), String.class);
                addPredicate(
                    predicates,
                    root,
                    criteriaBuilder,
                    "establishmentType",
                    searchRequest.getFiltres().getTypeEtablissement(),
                    EstablishmentType.class
                );
                addPredicate(predicates, root, criteriaBuilder, "status", searchRequest.getFiltres().getEtatAdministratif(), Statut.class);

                if (searchRequest.getFiltres().getSiren() != null) {
                    var sirenJoin = root.join("fkSiretSiren", JoinType.LEFT); // Ensure this is the correct field name
                    addPredicateForJoin(predicates, sirenJoin, criteriaBuilder, "siren", searchRequest.getFiltres().getSiren());
                }
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static void addPredicate(
        List<Predicate> predicates,
        Root<Siret> root,
        CriteriaBuilder criteriaBuilder,
        String fieldName,
        FilterRequestDTO filterValue,
        Class<?> fieldType
    ) {
        if (filterValue != null && filterValue.getOp() != null) {
            String value = filterValue.getValeur();
            if (value != null && !value.isEmpty()) {
                if (FilterRequestOperator.contient.equals(filterValue.getOp())) {
                    predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get(fieldName)), "%" + value.toLowerCase() + "%"));
                } else if (FilterRequestOperator.strict.equals(filterValue.getOp())) {
                    if (fieldType.isEnum()) {
                        Object enumValue = Enum.valueOf((Class<Enum>) fieldType, value);
                        predicates.add(criteriaBuilder.equal(root.get(fieldName), enumValue));
                    } else {
                        predicates.add(criteriaBuilder.equal(root.get(fieldName), value));
                    }
                }
            }
        }
    }

    private static void addPredicateForJoin(
        List<Predicate> predicates,
        Join<?, ?> join,
        CriteriaBuilder criteriaBuilder,
        String field,
        FilterRequestDTO filter
    ) {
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
