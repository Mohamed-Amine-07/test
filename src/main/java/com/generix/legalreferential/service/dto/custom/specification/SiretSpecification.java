package com.generix.legalreferential.service.dto.custom.specification;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

public class SiretSpecification {
public static Specification<Siret> buildSpecification(AnnuaireSiretRequestFiltresDTO searchRequest) {
    return (root, query, criteriaBuilder) -> {
        List<Predicate> predicates = new ArrayList<>();

        if (searchRequest != null && searchRequest.getFiltres() != null) {
            addPredicate(predicates, root, criteriaBuilder, "siret", searchRequest.getFiltres().getSiret(), String.class);
            addPredicate(predicates, root, criteriaBuilder, "denomination", searchRequest.getFiltres().getDenominationSiret(), String.class);

                addPredicate(predicates, root, criteriaBuilder, "lignesAdresse", searchRequest.getFiltres().getLignesAdresseSiret(), String.class);
                addPredicate(predicates, root, criteriaBuilder, "codePostal", searchRequest.getFiltres().getCodePostalSiret(), String.class);
                addPredicate(predicates, root, criteriaBuilder, "localite", searchRequest.getFiltres().getLocaliteSiret(), String.class);


            // Example for an enum field
            addPredicate(predicates, root, criteriaBuilder, "establishmentType", searchRequest.getFiltres().getTypeEtablissement(), EstablishmentType.class);
            addPredicate(predicates, root, criteriaBuilder, "status", searchRequest.getFiltres().getEtatAdministratif(), Statut.class);
        }

        return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
    };
}



    private static void addPredicate(List<Predicate> predicates,
                                     Root<Siret> root,
                                     CriteriaBuilder criteriaBuilder,
                                     String fieldName, FilterRequestDTO filterValue,
                                     Class<?> fieldType) {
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


}
