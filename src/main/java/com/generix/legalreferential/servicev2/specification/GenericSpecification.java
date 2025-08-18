package com.generix.legalreferential.servicev2.specification;

import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.*;
import jakarta.persistence.criteria.*;
import java.util.List;

public class GenericSpecification {
  public static void addPredicate(List<Predicate> predicates,
      Root<?> root,
      CriteriaBuilder criteriaBuilder,
      String fieldName,
      GenericFilter genericFilter,
      Class<?> fieldType) {
    if (genericFilter != null && genericFilter.getOp() != null) {
      String value = extractFilterValueAsString(genericFilter, fieldType);
      if (value != null && !value.isEmpty()) {
        if (OperateurContient.CONTIENT.getValue().equals(genericFilter.getOp().toString())) {
          predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get(fieldName)),
              "%" + value.toLowerCase() + "%"));
        } else if (OperateurStrict.STRICT.getValue().equals(genericFilter.getOp().toString())) {
          if (fieldType.isEnum()) {
            try {
              Object rawValue = genericFilter.getValeur();
              // cas 1 : valeur déjà enum
              if (rawValue instanceof Enum<?>) {
                String enumName = ((Enum<?>) rawValue).name();
                predicates.add(criteriaBuilder.equal(root.get(fieldName), enumName));

                // cas 2 : string venant de Swagger → convert via fromValue() → getValue()
              }
              else if (fieldType.getMethod("fromValue", String.class) != null) {
                Object enumInstance = fieldType.getMethod("fromValue", String.class)
                    .invoke(null, value);
                String stringValue = (String) fieldType.getMethod("getValue")
                    .invoke(enumInstance);
                predicates.add(criteriaBuilder.equal(root.get(fieldName), stringValue));
              }
              else {
                throw new IllegalArgumentException("Impossible de convertir enum sans fromValue()");
              }

            }
            catch (Exception e) {
              throw new IllegalArgumentException("Erreur conversion enum vers String pour champ : " + fieldName, e);
            }

          }
          else {
            predicates.add(criteriaBuilder.equal(root.get(fieldName), value));
          }
        }
      }
    }
  }

  public static void addPredicateForJoin(
      List<Predicate> predicates,
      Join<?, ?> join,
      CriteriaBuilder criteriaBuilder,
      String field,
      GenericFilter filter
  ) {
    if (filter != null && filter.getValeur() != null) {
      Enum<?> operation = filter.getOp();
      if (operation instanceof OperateurContient) {
        predicates.add(criteriaBuilder.like(join.get(field), "%" + filter.getValeur() + "%"));
      } else {
        //OperateurStrict
        predicates.add(criteriaBuilder.equal(join.get(field), filter.getValeur()));
      }
    }
  }

  private static String extractFilterValueAsString(GenericFilter filterValue, Class<?> fieldType) {
    if (filterValue.getValeur() == null) {
      return null;
    }

    Object rawValue = filterValue.getValeur();

    if (fieldType.isEnum()) {
      try {
        // valeur déjà enum → on prend .name() ou .getValue()
        if (rawValue instanceof Enum<?>) {
          return ((Enum<?>) rawValue).name();
        }
        if (fieldType.getMethod("fromValue", String.class) != null) {
          Object enumInstance = fieldType.getMethod("fromValue", String.class)
              .invoke(null, rawValue.toString());
          return (String) fieldType.getMethod("getValue")
              .invoke(enumInstance);
        }
        return rawValue.toString();

      }
      catch (Exception e) {
        throw new IllegalArgumentException(
            "Impossible d'extraire la valeur de l'enum " + fieldType.getSimpleName(), e);
      }
    }
    else {
      return rawValue.toString();
    }
  }
}
