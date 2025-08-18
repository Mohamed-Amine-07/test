package com.generix.legalreferential.servicev2.specification;

import static com.generix.legalreferential.shared.Constants.COMPANY_NAME;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import static com.generix.legalreferential.shared.Constants.DATEDEBUTEFFET;
import static com.generix.legalreferential.shared.Constants.DIFFUSIBLE;
import static com.generix.legalreferential.shared.Constants.ENTITY_TYPE;
import static com.generix.legalreferential.shared.Constants.ETAT_ADMINISTRATIF;
import static com.generix.legalreferential.shared.Constants.ID_INSTANCE;
import static com.generix.legalreferential.shared.Constants.MASQUE;
import static com.generix.legalreferential.shared.Constants.RAISON_SOCIALE;
import static com.generix.legalreferential.shared.Constants.SIREN;
import static com.generix.legalreferential.shared.Constants.STATUS;
import static com.generix.legalreferential.shared.Constants.TYPE_ENTITY;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import jakarta.persistence.criteria.*;
import java.time.LocalDate;
import java.util.*;
import org.springframework.data.jpa.domain.Specification;
import org.zalando.problem.Status;

public class SirenSpecificationV2 {

  public static Specification<Siren> buildSpecification(SearchSiren searchSiren) {
    return (root, query, criteriaBuilder) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (searchSiren != null && searchSiren.getFiltres() != null) {
        GenericSpecification.addPredicate(predicates, root, criteriaBuilder, SIREN,
            searchSiren.getFiltres()
                .getSiren(), String.class);
        GenericSpecification.addPredicate(predicates, root, criteriaBuilder, COMPANY_NAME,
            searchSiren.getFiltres()
                .getRaisonSociale(), String.class);
        GenericFilter<TypeEntiteDestinataire> convertedFilter =
            convert(searchSiren.getFiltres()
                .getTypeEntite());
        GenericSpecification.addPredicate(predicates, root, criteriaBuilder,
            ENTITY_TYPE, convertedFilter, TypeEntiteDestinataire.class);
        GenericSpecification.addPredicate(predicates, root, criteriaBuilder, STATUS,
            searchSiren.getFiltres()
                .getEtatAdministratif(), Statut.class);
      }

      if (searchSiren.getTris() != null && !searchSiren.getTris()
          .isEmpty()) {
        List<Order> orderList = new ArrayList<>();

        for (SearchSirenTrisInner tri : searchSiren.getTris()) {
          if (tri.getChamp() == null || tri.getOrdre() == null) {
            continue;
          }

          boolean asc = tri.getOrdre() == Ordre.ASCENDANT;
          String champ = tri.getChamp()
              .getValue();

          if (ChampSiren.DATEDEBUTEFFET.getValue().equals(champ)) {
            Join<Siren, AddressLine> addressLineJoin = root.join("pkAddressLines", JoinType.LEFT);
            Path<LocalDate> path = addressLineJoin.get("effectBeginDate");
            orderList.add(asc ? criteriaBuilder.asc(path) : criteriaBuilder.desc(path));
          }
          else {
            Path<?> path = root.get(mapRequestFieldToEntityPath(champ));
            orderList.add(asc ? criteriaBuilder.asc(path) : criteriaBuilder.desc(path));
          }
        }

        query.orderBy(orderList);
      }

      return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
    };
  }

  public static GenericFilter<TypeEntiteDestinataire> convert(GenericFilter<TypeEntite> sourceFilter) {
    return new GenericFilter<>() {
      @Override
      public TypeEntiteDestinataire getValeur() {
        if (sourceFilter == null || sourceFilter.getValeur() == null) {
          return null;
        }
        return TypeEntiteDestinataire.get(sourceFilter.getValeur()
            .getValue());
      }

      @Override
      public Enum<?> getOp() {
        return sourceFilter != null ? sourceFilter.getOp() : null;
      }
    };
  }

  private static String mapRequestFieldToEntityPath(String requestField) {
    switch (requestField) {
    case ETAT_ADMINISTRATIF:
      return STATUS;
    case RAISON_SOCIALE:
      return COMPANY_NAME;
    case TYPE_ENTITY:
      return ENTITY_TYPE;
    case "diffusible":
      return DIFFUSIBLE;
    case "dateDebutEffet":
      return DATEDEBUTEFFET;
    case "masque":
      return MASQUE;
    case "idInstance":
      return ID_INSTANCE;
    case SIREN:
      return SIREN;
    case "creePar":
      throw new AnnuaireException("Invalid champ tri 'creePar' not supported", "AnnuaireSiren", "invalidfiltres", Status.BAD_REQUEST);
    case "dateDefinition":
      throw new AnnuaireException("Invalid champ tri 'dateDefinition' not supported", "AnnuaireSiren", "invalidfiltres",
          Status.BAD_REQUEST);
    default:
      throw new AnnuaireException("Invalid champ tri '" + requestField + "' not supported", "AnnuaireSiren", "invalidfiltres",
          Status.BAD_REQUEST);
    }
  }

}
