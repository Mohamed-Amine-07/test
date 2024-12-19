package com.generix.legalreferential.service.dto.custom.specification;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

public class SirenSpecification {
public static Specification<Siren> buildSpecification(AnnuaireSirenRequestFiltresDTO searchRequest) {
    return (root, query, criteriaBuilder) -> {
        List<Predicate> predicates = new ArrayList<>();

        if (searchRequest != null && searchRequest.getFiltres() != null) {
            addPredicate(predicates, root, criteriaBuilder, "siren", searchRequest.getFiltres().getSiren(), String.class);
            addPredicate(predicates, root, criteriaBuilder, "companyName", searchRequest.getFiltres().getRaisonSociale(), String.class);
                addPredicate(predicates, root, criteriaBuilder, "entityType", searchRequest.getFiltres().getTypeEntite(), TypeEntiteDestinataire.class);
            // Example for an enum field
            addPredicate(predicates, root, criteriaBuilder, "status", searchRequest.getFiltres().getEtatAdministratif(), Statut.class);
        }
        return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
    };
}



    private static void addPredicate(List<Predicate> predicates,
                                     Root<Siren> root,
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
