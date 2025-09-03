package com.generix.legalreferential.servicev2.specification;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.shared.Constants;
import jakarta.persistence.criteria.*;
import java.time.LocalDate;
import java.util.*;
import org.springframework.data.jpa.domain.Specification;
import org.zalando.problem.Status;

public class SiretSpecificationV2 {

    private static final EnumSet<ChampSiret> IGNORED_IN_SORT = EnumSet.of(ChampSiret.DATEDEFINITION, ChampSiret.MASQUE, ChampSiret.CREEPAR);

    public static Specification<Siret> buildSpecification(SearchSiret searchSiret) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (searchSiret != null && searchSiret.getFiltres() != null) {
                var filter = searchSiret.getFiltres();

                GenericSpecification.addPredicate(predicates, root, cb, "siret", filter.getSiret(), String.class);
                GenericSpecification.addPredicate(predicates, root, cb, "denomination", filter.getDenomination(), String.class);

                GenericFilter<String> adr = filter.getLignesAdresse();
                if (adr != null && adr.getValeur() != null && !adr.getValeur().isBlank()) {
                    String like = "%" + adr.getValeur().toLowerCase() + "%";
                    Predicate p1 = cb.like(cb.lower(root.get("addressLine1")), like);
                    Predicate p2 = cb.like(cb.lower(root.get("addressLine2")), like);
                    Predicate p3 = cb.like(cb.lower(root.get("addressLine3")), like);
                    predicates.add(cb.or(p1, p2, p3));
                }

                GenericSpecification.addPredicate(predicates, root, cb, "addressPostalCode", filter.getCodePostal(), String.class);
                GenericSpecification.addPredicate(
                    predicates,
                    root,
                    cb,
                    "addressCountrySubdivision",
                    filter.getSubDivisionPays(),
                    String.class
                );
                GenericSpecification.addPredicate(predicates, root, cb, "addressCity", filter.getLocalite(), String.class);

                GenericSpecification.addPredicate(
                    predicates,
                    root,
                    cb,
                    "establishmentType",
                    filter.getTypeEtablissement(),
                    TypeEtablissement.class
                );
                GenericSpecification.addPredicate(
                    predicates,
                    root,
                    cb,
                    "status",
                    filter.getEtatAdministratif(),
                    EtatAdministratifEtablissement.class
                );

                if (filter.getSiren() != null) {
                    Join<Siret, Siren> sirenJoin = root.join("fkSiretSiren", JoinType.LEFT);
                    GenericSpecification.addPredicateForJoin(predicates, sirenJoin, cb, "siren", filter.getSiren());
                }
            }

            if (searchSiret != null && searchSiret.getTris() != null && !searchSiret.getTris().isEmpty()) {
                List<Order> orderList = new ArrayList<>();

                for (SearchSiretTrisInner tri : searchSiret.getTris()) {
                    if (tri == null || tri.getChamp() == null || tri.getOrdre() == null) continue;

                    if (IGNORED_IN_SORT.contains(tri.getChamp())) continue;

                    boolean asc = tri.getOrdre() == Ordre.ASCENDANT;
                    String champ = tri.getChamp().getValue();

                    switch (champ) {
                        case "dateDebutEffet": {
                            Join<Siret, AddressLine> al = root.join("pkAddressLines", JoinType.LEFT);
                            Path<LocalDate> path = al.get("effectBeginDate");
                            orderList.add(asc ? cb.asc(path) : cb.desc(path));
                            break;
                        }
                        case "siren": {
                            Join<Siret, Siren> sj = root.join("fkSiretSiren", JoinType.LEFT);
                            Path<String> path = sj.get("siren");
                            orderList.add(asc ? cb.asc(path) : cb.desc(path));
                            break;
                        }
                        case "adresse": {
                            Expression<String> line1 = cb.coalesce(cb.lower(root.get("addressLine1")), "");
                            orderList.add(asc ? cb.asc(line1) : cb.desc(line1));
                            break;
                        }
                        default: {
                            String entityPath = mapRequestFieldToEntityPath(champ);
                            Path<?> path = root.get(entityPath);
                            orderList.add(asc ? cb.asc(path) : cb.desc(path));
                        }
                    }
                }

                if (!orderList.isEmpty()) {
                    query.orderBy(orderList);
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static String mapRequestFieldToEntityPath(String requestField) {
        if (requestField == null) {
            throw new AnnuaireException(
                "Invalid champ tri '" + null + "' not supported",
                "AnnuaireSiret",
                "INVALID_FILTERS",
                Status.BAD_REQUEST
            );
        }
        switch (requestField) {
            case Constants.SIRET:
                return Constants.SIRET;
            case Constants.DENOMINATION:
                return Constants.DENOMINATION;
            case Constants.ETAT_ADMINISTRATIF:
                return Constants.STATUS;
            case Constants.ESTABLISHMENT_TYPE:
                return Constants.ESTABLISHMENT_TYPE;
            case Constants.DIFFUSIBLE:
                return Constants.DIFFUSIBLE;
            case "idInstance":
                return Constants.ID_INSTANCE;
            case Constants.B2G_MOA:
                return Constants.B2G_MOA;
            case Constants.B2G_MOA_ONLY:
                return Constants.B2G_MOA_ONLY;
            case Constants.B2G_PAYMENT_STATUS:
                return Constants.B2G_PAYMENT_STATUS;
            case Constants.B2G_LEGAL_ENGAGEMENT:
                return Constants.B2G_LEGAL_ENGAGEMENT;
            case Constants.B2G_LEGAL_OR_SERVICE_ENGAGEMENT:
                return Constants.B2G_LEGAL_OR_SERVICE_ENGAGEMENT;
            case Constants.B2G_SERVICE_CODE:
                return Constants.B2G_SERVICE_CODE;
    case Constants.GESTIONENGAGEMENTJURIDIQUE:        return Constants.B2G_LEGAL_ENGAGEMENT;
            case Constants.ADRESSE:
                throw new AnnuaireException(
                    "Invalid champ tri '" + Constants.ADRESSE + "' not supported (handled separately)",
                    "AnnuaireSiret",
                    "INVALID_FILTERS",
                    Status.BAD_REQUEST
                );
            case Constants.DATEDEBUTEFFET:
                throw new AnnuaireException(
                    "Invalid use of '" + Constants.DATEDEBUTEFFET + "' (handled via JOIN)",
                    "AnnuaireSiret",
                    "INVALID_FILTERS",
                    Status.BAD_REQUEST
                );
            default:
                throw new AnnuaireException(
                    "Invalid champ tri '" + requestField + "' not supported",
                    "AnnuaireSiret",
                    "INVALID_FILTERS",
                    Status.BAD_REQUEST
                );
        }
    }
}
