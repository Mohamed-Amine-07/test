package com.generix.legalreferential.servicev2.mapper;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.search.SearchSiret;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireSiretMapperV2 {

    public EtablissementPayloadIncluded mapToEtablissementPayloadIncluded(Siret siretEntity) {
        if (siretEntity == null) return null;

        EtablissementPayloadIncluded dto = new EtablissementPayloadIncluded();

        dto.setSiret(siretEntity.getSiret());
        dto.setDenomination(siretEntity.getDenomination());

        if (siretEntity.getEstablishmentType() != null) {
            dto.setTypeEtablissement(TypeEtablissement.fromValue(siretEntity.getEstablishmentType().name()));
        }

        if (siretEntity.getStatus() != null) {
            dto.setEtatAdministratif(mapStatusToEtatAdministratifEtablissement(siretEntity.getStatus().name()));
        }

        if (siretEntity.getDiffusible() != null) {
            dto.setDiffusible(siretEntity.getDiffusible());
        }

        dto.setAdresse(
            AdresseMapper.mapAdresse(
                siretEntity.getAddressLine1(),
                siretEntity.getAddressLine2(),
                siretEntity.getAddressLine3(),
                siretEntity.getAddressPostalCode(),
                siretEntity.getAddressCity(),
                siretEntity.getAddressCountrySubdivision(),
                siretEntity.getAddressCountryCode(),
                siretEntity.getAddressCountryLabel()
            )
        );

        dto.setDonneesB2gComplementaires(AdresseMapper.B2GMapper.mapB2gComplementaryData(siretEntity));

        if (siretEntity.getFkSiretSiren() != null) {
            dto.setSiren(siretEntity.getFkSiretSiren().getSiren());
        }

        return dto;
    }

    public EtablissementPayloadHisto siretToEtablissementPayloadHisto(Siret siret) {
        if (siret == null) {
            return null;
        }

        EtablissementPayloadHisto dto = new EtablissementPayloadHisto();

        dto.setSiret(siret.getSiret());
        if (siret.getFkSiretSiren() != null) {
            dto.setSiren(siret.getFkSiretSiren().getSiren());
        }
        dto.setDenomination(siret.getDenomination());
        dto.setDiffusible(siret.getDiffusible());

        if (siret.getEstablishmentType() != null) {
            dto.setTypeEtablissement(TypeEtablissement.fromValue(siret.getEstablishmentType().name()));
        }

        if (siret.getStatus() != null) {
            dto.setEtatAdministratif(mapStatusToEtatAdministratifEtablissement(siret.getStatus().name()));
        }

        AdresseRead adresse = new AdresseRead()
            .ligneAdresse1(siret.getAddressLine1())
            .ligneAdresse2(siret.getAddressLine2())
            .ligneAdresse3(siret.getAddressLine3())
            .localite(siret.getAddressCity())
            .codePostal(siret.getAddressPostalCode())
            .subDivisionPays(siret.getAddressCountrySubdivision())
            .codePays(siret.getAddressCountryCode())
            .libellePays(siret.getAddressCountryLabel());
        dto.setAdresse(adresse);

        if (siret.getInstanceID() != null) {
            HistorisationRead historisation = new HistorisationRead();
            historisation.setIdInstance(siret.getInstanceID().intValue());
            dto.setHistorisation(historisation);
        }

        EtablissementPayloadHistoUleDonneesB2gComplementaires b2g = new EtablissementPayloadHistoUleDonneesB2gComplementaires()
            .moa(siret.getB2gMoa())
            .moaUniquement(siret.getB2gMoaOnly())
            .gestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement())
            .gestionEngagementJuridique(siret.getB2gLegalEngagementManagement())
            .gestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement())
            .gestionCodeService(siret.getB2gServiceCodeManagement());
        dto.setDonneesB2gComplementaires(b2g);

        return dto;
    }

    public EtablissementPayloadHisto siretToEtablissementPayloadHisto(Siret siret, List<ChampSiret> champs) {
        EtablissementPayloadHisto dto = siretToEtablissementPayloadHisto(siret);

        if (dto == null || champs == null || champs.isEmpty()) {
            return dto;
        }

        if (!champs.contains(ChampSiret.SIRET)) {
            dto.setSiret(null);
        }
        if (!champs.contains(ChampSiret.SIREN)) {
            dto.setSiren(null);
        }
        if (!champs.contains(ChampSiret.DENOMINATION)) {
            dto.setDenomination(null);
        }
        if (!champs.contains(ChampSiret.TYPEETABLISSEMENT)) {
            dto.setTypeEtablissement(null);
        }
        if (!champs.contains(ChampSiret.DIFFUSIBLE)) {
            dto.setDiffusible(null);
        }
        if (!champs.contains(ChampSiret.ETATADMINISTRATIF)) {
            dto.setEtatAdministratif(null);
        }

        if (!champs.contains(ChampSiret.ADRESSE)) {
            dto.setAdresse(null);
        }

        if (
            !champs.contains(ChampSiret.IDINSTANCE) &&
            !champs.contains(ChampSiret.DATEDEFINITION) &&
            !champs.contains(ChampSiret.DATEDEBUTEFFET) &&
            !champs.contains(ChampSiret.MASQUE) &&
            !champs.contains(ChampSiret.CREEPAR)
        ) {
            dto.setHistorisation(null);
        } else if (dto.getHistorisation() != null) {
            HistorisationRead histo = dto.getHistorisation();
            if (!champs.contains(ChampSiret.IDINSTANCE)) {
                histo.setIdInstance(null);
            }
            if (!champs.contains(ChampSiret.DATEDEFINITION)) {
                histo.setDateDefinition(null);
            }
            if (!champs.contains(ChampSiret.DATEDEBUTEFFET)) {
                histo.setDateDebutEffet(null);
            }
            if (!champs.contains(ChampSiret.MASQUE)) {
                histo.setMasque(null);
            }
            if (!champs.contains(ChampSiret.CREEPAR)) {
                histo.setCreePar(null);
            }
        }

        if (
            !champs.contains(ChampSiret.MOA) &&
            !champs.contains(ChampSiret.MOAUNIQUEMENT) &&
            !champs.contains(ChampSiret.GESTIONSTATUTMISEENPAIEMENT) &&
            !champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUE) &&
            !champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUEOUSERVICE) &&
            !champs.contains(ChampSiret.GESTIONCODESERVICE)
        ) {
            dto.setDonneesB2gComplementaires(null);
        } else if (dto.getDonneesB2gComplementaires() != null) {
            EtablissementPayloadHistoUleDonneesB2gComplementaires b2g = dto.getDonneesB2gComplementaires();
            if (!champs.contains(ChampSiret.MOA)) {
                b2g.setMoa(null);
            }
            if (!champs.contains(ChampSiret.MOAUNIQUEMENT)) {
                b2g.setMoaUniquement(null);
            }
            if (!champs.contains(ChampSiret.GESTIONSTATUTMISEENPAIEMENT)) {
                b2g.setGestionStatutMiseEnPaiement(null);
            }
            if (!champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUE)) {
                b2g.setGestionEngagementJuridique(null);
            }
            if (!champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUEOUSERVICE)) {
                b2g.setGestionEngagementJuridiqueOuService(null);
            }
            if (!champs.contains(ChampSiret.GESTIONCODESERVICE)) {
                b2g.setGestionCodeService(null);
            }
        }

        return dto;
    }

    public EtablissementPayloadHistoUle siretToEtablissementPayloadHistoUle(Siret siret) {
        if (siret == null) {
            return null;
        }

        EtablissementPayloadHistoUle dto = new EtablissementPayloadHistoUle();

        dto.setSiret(siret.getSiret());
        if (siret.getFkSiretSiren() != null) {
            dto.setSiren(siret.getFkSiretSiren().getSiren());
        }
        dto.setDenomination(siret.getDenomination());
        dto.setDiffusible(siret.getDiffusible());

        if (siret.getEstablishmentType() != null) {
            dto.setTypeEtablissement(TypeEtablissement.fromValue(siret.getEstablishmentType().name()));
        }

        if (siret.getStatus() != null) {
            dto.setEtatAdministratif(mapStatusToEtatAdministratifEtablissement(siret.getStatus().name()));
        }

        AdresseRead adresse = new AdresseRead()
            .ligneAdresse1(siret.getAddressLine1())
            .ligneAdresse2(siret.getAddressLine2())
            .ligneAdresse3(siret.getAddressLine3())
            .localite(siret.getAddressCity())
            .codePostal(siret.getAddressPostalCode())
            .subDivisionPays(siret.getAddressCountrySubdivision())
            .codePays(siret.getAddressCountryCode())
            .libellePays(siret.getAddressCountryLabel());
        dto.setAdresse(adresse);

        if (siret.getInstanceID() != null) {
            HistorisationRead historisation = new HistorisationRead();
            historisation.setIdInstance(siret.getInstanceID().intValue());
            dto.setHistorisation(historisation);
        }

        EtablissementPayloadHistoUleDonneesB2gComplementaires b2g = new EtablissementPayloadHistoUleDonneesB2gComplementaires()
            .moa(siret.getB2gMoa())
            .moaUniquement(siret.getB2gMoaOnly())
            .gestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement())
            .gestionEngagementJuridique(siret.getB2gLegalEngagementManagement())
            .gestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement())
            .gestionCodeService(siret.getB2gServiceCodeManagement());
        dto.setDonneesB2gComplementaires(b2g);

        dto.setUniteLegale(null);

        return dto;
    }

    public EtablissementPayloadHistoUle siretToEtablissementPayloadHistoUleForSearch(
        Siret siret,
        List<ChampSiret> champs,
        List<SearchSiret.InclureEnum> inclure
    ) {
        List<String> inclureStr = (inclure == null)
            ? Collections.emptyList()
            : inclure.stream().filter(Objects::nonNull).map(SearchSiret.InclureEnum::getValue).collect(Collectors.toList());

        return siretToEtablissementPayloadHistoUle(siret, champs, inclureStr);
    }

    public EtablissementPayloadHistoUle siretToEtablissementPayloadHistoUle(Siret siret, List<ChampSiret> champs, List<String> inclure) {
        EtablissementPayloadHistoUle dto = siretToEtablissementPayloadHistoUle(siret);
        if (dto == null) {
            return null;
        }

        if ((champs == null || champs.isEmpty()) && (inclure == null || inclure.isEmpty())) {
            return dto;
        }

        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.SIRET)) {
            dto.setSiret(null);
        }
        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.SIREN)) {
            dto.setSiren(null);
        }
        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.DENOMINATION)) {
            dto.setDenomination(null);
        }
        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.TYPEETABLISSEMENT)) {
            dto.setTypeEtablissement(null);
        }
        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.DIFFUSIBLE)) {
            dto.setDiffusible(null);
        }
        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.ETATADMINISTRATIF)) {
            dto.setEtatAdministratif(null);
        }

        if (champs != null && !champs.isEmpty() && !champs.contains(ChampSiret.ADRESSE)) {
            dto.setAdresse(null);
        }

        if (dto.getHistorisation() != null) {
            HistorisationRead histo = dto.getHistorisation();
            if (
                champs == null ||
                (!champs.contains(ChampSiret.IDINSTANCE) &&
                    !champs.contains(ChampSiret.DATEDEFINITION) &&
                    !champs.contains(ChampSiret.DATEDEBUTEFFET) &&
                    !champs.contains(ChampSiret.MASQUE) &&
                    !champs.contains(ChampSiret.CREEPAR))
            ) {
                dto.setHistorisation(null);
            } else {
                if (!champs.contains(ChampSiret.IDINSTANCE)) {
                    histo.setIdInstance(null);
                }
                if (!champs.contains(ChampSiret.DATEDEFINITION)) {
                    histo.setDateDefinition(null);
                }
                if (!champs.contains(ChampSiret.DATEDEBUTEFFET)) {
                    histo.setDateDebutEffet(null);
                }
                if (!champs.contains(ChampSiret.MASQUE)) {
                    histo.setMasque(null);
                }
                if (!champs.contains(ChampSiret.CREEPAR)) {
                    histo.setCreePar(null);
                }
            }
        }

        if (dto.getDonneesB2gComplementaires() != null) {
            EtablissementPayloadHistoUleDonneesB2gComplementaires b2g = dto.getDonneesB2gComplementaires();
            if (
                champs == null ||
                (!champs.contains(ChampSiret.MOA) &&
                    !champs.contains(ChampSiret.MOAUNIQUEMENT) &&
                    !champs.contains(ChampSiret.GESTIONSTATUTMISEENPAIEMENT) &&
                    !champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUE) &&
                    !champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUEOUSERVICE) &&
                    !champs.contains(ChampSiret.GESTIONCODESERVICE))
            ) {
                dto.setDonneesB2gComplementaires(null);
            } else {
                if (!champs.contains(ChampSiret.MOA)) {
                    b2g.setMoa(null);
                }
                if (!champs.contains(ChampSiret.MOAUNIQUEMENT)) {
                    b2g.setMoaUniquement(null);
                }
                if (!champs.contains(ChampSiret.GESTIONSTATUTMISEENPAIEMENT)) {
                    b2g.setGestionStatutMiseEnPaiement(null);
                }
                if (!champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUE)) {
                    b2g.setGestionEngagementJuridique(null);
                }
                if (!champs.contains(ChampSiret.GESTIONENGAGEMENTJURIDIQUEOUSERVICE)) {
                    b2g.setGestionEngagementJuridiqueOuService(null);
                }
                if (!champs.contains(ChampSiret.GESTIONCODESERVICE)) {
                    b2g.setGestionCodeService(null);
                }
            }
        }

        if (inclure != null && !inclure.isEmpty() && inclure.contains("siren")) {
            if (siret.getFkSiretSiren() != null) {
                Siren siren = siret.getFkSiretSiren();
                UniteLegalePayloadIncluded uniteLegale = new UniteLegalePayloadIncluded()
                    .siren(siren.getSiren())
                    .raisonSociale(siren.getCompanyName())
                    .typeEntite(TypeEntite.fromValue(siren.getEntityType().getText()))
                    .etatAdministratif(EtatAdministratifUniteLegale.fromValue(siren.getStatus().name()))
                    .diffusible(siren.getDiffusible());
                dto.setUniteLegale(uniteLegale);
            }
        }

        return dto;
    }

    public EtablissementPayloadIncluded toEtablissementPayloadIncluded(Siret fkRoutingCodeSiret) {
        if (fkRoutingCodeSiret == null) {
            return null;
        }

        EtablissementPayloadIncluded etablissement = new EtablissementPayloadIncluded();

        etablissement.setSiret(fkRoutingCodeSiret.getSiret());
        if (fkRoutingCodeSiret.getFkSiretSiren() != null) {
            etablissement.setSiren(fkRoutingCodeSiret.getFkSiretSiren().getSiren());
        }
        etablissement.setDenomination(fkRoutingCodeSiret.getDenomination());

        if (fkRoutingCodeSiret.getEstablishmentType() != null) {
            etablissement.setTypeEtablissement(TypeEtablissement.fromValue(fkRoutingCodeSiret.getEstablishmentType().name()));
        }

        etablissement.setDiffusible(fkRoutingCodeSiret.getDiffusible());

        if (fkRoutingCodeSiret.getStatus() != null) {
            etablissement.setEtatAdministratif(mapStatusToEtatAdministratifEtablissement(fkRoutingCodeSiret.getStatus().name()));
        }

        AdresseRead adresse = new AdresseRead();
        if (fkRoutingCodeSiret.getAddressLine1() != null) {
            adresse.setLigneAdresse1(org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressLine1()));
        }
        if (fkRoutingCodeSiret.getAddressLine2() != null) {
            adresse.setLigneAdresse2(org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressLine2()));
        }
        if (fkRoutingCodeSiret.getAddressLine3() != null) {
            adresse.setLigneAdresse3(org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressLine3()));
        }
        if (fkRoutingCodeSiret.getAddressPostalCode() != null) {
            adresse.setCodePostal(org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressPostalCode()));
        }
        if (fkRoutingCodeSiret.getAddressCity() != null) {
            adresse.setLocalite(org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressCity()));
        }
        if (fkRoutingCodeSiret.getAddressCountrySubdivision() != null) {
            adresse.setSubDivisionPays(
                org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressCountrySubdivision())
            );
        }
        if (fkRoutingCodeSiret.getAddressCountryCode() != null) {
            adresse.setCodePays(org.openapitools.jackson.nullable.JsonNullable.of(fkRoutingCodeSiret.getAddressCountryCode()));
        }
        if (fkRoutingCodeSiret.getAddressCountryLabel() != null) {
            adresse.setLibellePays(fkRoutingCodeSiret.getAddressCountryLabel());
        }
        etablissement.setAdresse(adresse);

        EtablissementPayloadHistoUleDonneesB2gComplementaires b2g = new EtablissementPayloadHistoUleDonneesB2gComplementaires();
        b2g.setMoa(fkRoutingCodeSiret.getB2gMoa());
        b2g.setMoaUniquement(fkRoutingCodeSiret.getB2gMoaOnly());
        b2g.setGestionStatutMiseEnPaiement(fkRoutingCodeSiret.getB2gPaymentStatusManagement());
        b2g.setGestionEngagementJuridique(fkRoutingCodeSiret.getB2gLegalEngagementManagement());
        b2g.setGestionEngagementJuridiqueOuService(fkRoutingCodeSiret.getB2gLegalOrServiceEngagementManagement());
        b2g.setGestionCodeService(fkRoutingCodeSiret.getB2gServiceCodeManagement());
        etablissement.setDonneesB2gComplementaires(b2g);

        return etablissement;
    }

    /**
     * Maps a status string to EtatAdministratifEtablissement enum.
     * Maps "I" (Inactif) to "F" (Fermé) for consistency.
     *
     * @param statusValue the status value to map
     * @return the corresponding EtatAdministratifEtablissement enum value, or null if statusValue is null
     */
    private static EtatAdministratifEtablissement mapStatusToEtatAdministratifEtablissement(String statusValue) {
        if (statusValue == null) {
            return null;
        }
        // Map I (Inactif) to F (Fermé) for EtatAdministratifEtablissement
        if ("I".equals(statusValue)) {
            statusValue = "F";
        }
        return EtatAdministratifEtablissement.fromValue(statusValue);
    }
}
