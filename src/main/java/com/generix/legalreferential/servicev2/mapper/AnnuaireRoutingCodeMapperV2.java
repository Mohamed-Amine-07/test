package com.generix.legalreferential.servicev2.mapper;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage.InclureEnum;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.servicev2.ISiretServiceV2;
import com.generix.legalreferential.shared.Constants;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireRoutingCodeMapperV2 {

    private final ISiretServiceV2 siretService;

    private final AnnuaireSirenMapperV2 annuaireSirenMapperV2;
    private final AnnuaireSiretMapperV2 annuaireSiretMapperV2;

    public AnnuaireRoutingCodeMapperV2(
        ISiretServiceV2 siretService,
        AnnuaireSirenMapperV2 annuaireSirenMapperV2,
        AnnuaireSiretMapperV2 annuaireSiretMapperV2
    ) {
        this.siretService = siretService;
        this.annuaireSirenMapperV2 = annuaireSirenMapperV2;
        this.annuaireSiretMapperV2 = annuaireSiretMapperV2;
    }

    public LigneAnnuairePayloadHistoUleEtaRouCodeRoutage mapRoutingCodeToLigneAnnuairePayloadHistoUleEtaRouCodeRoutage(
        RoutingCode routingCode
    ) {
        if (routingCode == null) return null;

        LigneAnnuairePayloadHistoUleEtaRouCodeRoutage dto = new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage();

        dto.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        dto.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());
        dto.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
        dto.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());

        try {
            dto.setEtatAdministratif(mapStatusToEtatAdministratif(routingCode.getStatus().name()));
        } catch (IllegalArgumentException e) {
            dto.setEtatAdministratif(null);
        }

        dto.setAdresse(
            AdresseMapper.mapAdresse(
                routingCode.getAddressLine1(),
                routingCode.getAddressLine2(),
                routingCode.getAddressLine3(),
                routingCode.getAddressPostalCode(),
                routingCode.getAddressCity(),
                routingCode.getAddressCountrySubdivision(),
                routingCode.getAddressCountryCode(),
                routingCode.getAddressCountryLabel()
            )
        );

        return dto;
    }

    public CodeRoutagePayloadHisto routingCodeToCodeRoutagePayloadHisto(RoutingCode rc) {
        if (rc == null) {
            return null;
        }

        CodeRoutagePayloadHisto dto = new CodeRoutagePayloadHisto();

        dto.setIdentifiantRoutage(rc.getRoutingCodeID());
        dto.setSiret(rc.getFkRoutingCodeSiret() != null ? rc.getFkRoutingCodeSiret().getSiret() : null);
        dto.setTypeIdentifiantRoutage(rc.getRoutingCodeType());
        dto.setLibelleCodeRoutage(rc.getRoutingCodeLabel());
        dto.setGestionEngagementJuridique(rc.getLegalEngagementManagement());

        if (rc.getStatus() != null) {
            dto.setEtatAdministratif(mapStatusToEtatAdministratif(rc.getStatus().name()));
        }

        dto.setAdresse(
            new AdresseRead()
                .ligneAdresse1(rc.getAddressLine1())
                .ligneAdresse2(rc.getAddressLine2())
                .ligneAdresse3(rc.getAddressLine3())
                .codePostal(rc.getAddressPostalCode())
                .localite(rc.getAddressCity())
                .subDivisionPays(rc.getAddressCountrySubdivision())
                .codePays(rc.getAddressCountryCode())
                .libellePays(rc.getAddressCountryLabel())
        );

        dto.setHistorisation(new HistorisationRead().idInstance(rc.getInstanceID() != null ? rc.getInstanceID().intValue() : null));

        return dto;
    }

    public static CodeRoutagePayloadHisto routingCodeToCodeRoutagePayloadHisto(RoutingCode rc, List<ChampCodeRoutage> champs) {
        if (rc == null) {
            return null;
        }

        boolean all = (champs == null || champs.isEmpty());

        CodeRoutagePayloadHisto dto = new CodeRoutagePayloadHisto();

        if (all || champs.contains(ChampCodeRoutage.IDENTIFIANTROUTAGE)) {
            dto.setIdentifiantRoutage(rc.getRoutingCodeID());
        }

        if (all || champs.contains(ChampCodeRoutage.SIRET)) {
            dto.setSiret(rc.getFkRoutingCodeSiret() != null ? rc.getFkRoutingCodeSiret().getSiret() : null);
        }

        if (all || champs.contains(ChampCodeRoutage.TYPEIDENTIFIANTROUTAGE)) {
            dto.setTypeIdentifiantRoutage(rc.getRoutingCodeType());
        }

        if (all || champs.contains(ChampCodeRoutage.LIBELLECODEROUTAGE)) {
            dto.setLibelleCodeRoutage(rc.getRoutingCodeLabel());
        }

        if (all || champs.contains(ChampCodeRoutage.GESTIONENGAGEMENTJURIDIQUE)) {
            dto.setGestionEngagementJuridique(rc.getLegalEngagementManagement());
        }

        if (all || (champs.contains(ChampCodeRoutage.ETATADMINISTRATIF) && rc.getStatus() != null)) {
            dto.setEtatAdministratif(mapStatusToEtatAdministratif(rc.getStatus().name()));
        }

        if (all || champs.contains(ChampCodeRoutage.ADRESSE)) {
            dto.setAdresse(
                new AdresseRead()
                    .ligneAdresse1(rc.getAddressLine1())
                    .ligneAdresse2(rc.getAddressLine2())
                    .ligneAdresse3(rc.getAddressLine3())
                    .codePostal(rc.getAddressPostalCode())
                    .localite(rc.getAddressCity())
                    .subDivisionPays(rc.getAddressCountrySubdivision())
                    .codePays(rc.getAddressCountryCode())
                    .libellePays(rc.getAddressCountryLabel())
            );
        }

        if (
            all ||
            champs.contains(ChampCodeRoutage.DATEDEFINITION) ||
            champs.contains(ChampCodeRoutage.DATEDEBUTEFFET) ||
            champs.contains(ChampCodeRoutage.MASQUE) ||
            champs.contains(ChampCodeRoutage.IDINSTANCE) ||
            champs.contains(ChampCodeRoutage.CREEPAR)
        ) {
            HistorisationRead historisation = new HistorisationRead()
                .idInstance(rc.getInstanceID() != null ? rc.getInstanceID().intValue() : null);

            dto.setHistorisation(historisation);
        }

        return dto;
    }

    public RoutingCodeDTO annuaireCodeRoutageRequestToEntity(
        UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody,
        RoutingCode existingRoutingCode
    ) {
        RoutingCodeDTO routingCode = new RoutingCodeDTO();
        if (updatePatchCodeRoutageBody == null) {
            return routingCode;
        }

        routingCode.setRoutingCodeID(existingRoutingCode.getRoutingCodeID());

        routingCode.setStatus(
            updatePatchCodeRoutageBody.getEtatAdministratif() != null
                ? Statut.fromValue(updatePatchCodeRoutageBody.getEtatAdministratif().name())
                : existingRoutingCode.getStatus()
        );

        routingCode.setRoutingCodeLabel(
            updatePatchCodeRoutageBody.getLibelleCodeRoutage() != null
                ? updatePatchCodeRoutageBody.getLibelleCodeRoutage()
                : existingRoutingCode.getRoutingCodeLabel()
        );

        AdresseWrite adresse = updatePatchCodeRoutageBody.getAdresse();
        routingCode.setAddressLine1(
            adresse != null
                ? resolveJsonNullable(adresse.getLigneAdresse1(), existingRoutingCode.getAddressLine1())
                : existingRoutingCode.getAddressLine1()
        );

        routingCode.setAddressLine2(
            adresse != null
                ? resolveJsonNullable(adresse.getLigneAdresse2(), existingRoutingCode.getAddressLine2())
                : existingRoutingCode.getAddressLine2()
        );

        routingCode.setAddressLine3(
            adresse != null
                ? resolveJsonNullable(adresse.getLigneAdresse3(), existingRoutingCode.getAddressLine3())
                : existingRoutingCode.getAddressLine3()
        );

        routingCode.setAddressPostalCode(
            adresse != null
                ? resolveJsonNullable(adresse.getCodePostal(), existingRoutingCode.getAddressPostalCode())
                : existingRoutingCode.getAddressPostalCode()
        );

        routingCode.setAddressCountrySubdivision(
            adresse != null
                ? resolveJsonNullable(adresse.getSubDivisionPays(), existingRoutingCode.getAddressCountrySubdivision())
                : existingRoutingCode.getAddressCountrySubdivision()
        );

        routingCode.setAddressCity(
            adresse != null
                ? resolveJsonNullable(adresse.getLocalite(), existingRoutingCode.getAddressCity())
                : existingRoutingCode.getAddressCity()
        );

        routingCode.setAddressCountryCode(
            adresse != null
                ? resolveJsonNullable(adresse.getCodePays(), existingRoutingCode.getAddressCountryCode())
                : existingRoutingCode.getAddressCountryCode()
        );

        routingCode.setRoutingCodeType(
            updatePatchCodeRoutageBody.getTypeIdentifiantRoutage() != null
                ? updatePatchCodeRoutageBody.getTypeIdentifiantRoutage()
                : existingRoutingCode.getRoutingCodeType()
        );

        routingCode.setLegalEngagementManagement(existingRoutingCode.getLegalEngagementManagement());
        routingCode.setAdministrativeStatus(
            updatePatchCodeRoutageBody.getEtatAdministratif() != null
                ? updatePatchCodeRoutageBody.getEtatAdministratif().getValue()
                : existingRoutingCode.getAdministrativeStatus()
        );

        routingCode.setFkRoutingCodeSiret(siretService.findBysiret(existingRoutingCode.getFkRoutingCodeSiret().getSiret()));
        routingCode.setInstanceID(existingRoutingCode.getInstanceID());

        return routingCode;
    }

    private Statut mapEtatAdministratifCodeRoutageToStatut(EtatAdministratifCodeRoutage etatAdministratif) {
        if (etatAdministratif == null) {
            return null;
        }
        switch (etatAdministratif) {
            case A:
                return Statut.A;
            case F:
                return Statut.F;
            default:
                throw new IllegalArgumentException("Valeur EtatAdministratifCodeRoutage inattendue : " + etatAdministratif);
        }
    }

    private String resolveJsonNullable(JsonNullable<String> jsonNullable, String defaultValue) {
        return (jsonNullable != null && jsonNullable.isPresent()) ? jsonNullable.get() : defaultValue;
    }

    public RoutingCodeDTO annuaireCodeRoutagePutRequestToDto(
        RoutingCode existingRoutingCode,
        UpdatePutCodeRoutageBody updatePutCodeRoutageBody
    ) {
        if (updatePutCodeRoutageBody == null) {
            return null;
        }

        RoutingCodeDTO routingCode = new RoutingCodeDTO();
        routingCode.setRoutingCodeID(existingRoutingCode.getRoutingCodeID());
        routingCode.setFkRoutingCodeSiret(siretService.findBysiret(existingRoutingCode.getFkRoutingCodeSiret().getSiret()));
        routingCode.setStatus(mapEtatAdministratifCodeRoutageToStatut(updatePutCodeRoutageBody.getEtatAdministratif()));
        routingCode.setAdministrativeStatus(updatePutCodeRoutageBody.getEtatAdministratif().getValue());
        routingCode.setRoutingCodeLabel(updatePutCodeRoutageBody.getLibelleCodeRoutage());
        routingCode.setRoutingCodeType(updatePutCodeRoutageBody.getTypeIdentifiantRoutage());

        AdresseWrite adresse = updatePutCodeRoutageBody.getAdresse();
        if (adresse != null) {
            routingCode.setAddressLine1(resolveJsonNullable(adresse.getLigneAdresse1(), existingRoutingCode.getAddressLine1()));
            routingCode.setAddressLine2(resolveJsonNullable(adresse.getLigneAdresse2(), existingRoutingCode.getAddressLine2()));
            routingCode.setAddressLine3(resolveJsonNullable(adresse.getLigneAdresse3(), existingRoutingCode.getAddressLine3()));
            routingCode.setAddressCountryCode(resolveJsonNullable(adresse.getCodePays(), existingRoutingCode.getAddressCountryCode()));
            routingCode.setAddressPostalCode(resolveJsonNullable(adresse.getCodePostal(), existingRoutingCode.getAddressPostalCode()));
            routingCode.setAddressCountrySubdivision(
                resolveJsonNullable(adresse.getSubDivisionPays(), existingRoutingCode.getAddressCountrySubdivision())
            );
            routingCode.setAddressCity(resolveJsonNullable(adresse.getLocalite(), existingRoutingCode.getAddressCity()));
        } else {
            routingCode.setAddressLine1(existingRoutingCode.getAddressLine1());
            routingCode.setAddressLine2(existingRoutingCode.getAddressLine2());
            routingCode.setAddressLine3(existingRoutingCode.getAddressLine3());
            routingCode.setAddressCountryCode(existingRoutingCode.getAddressCountryCode());
            routingCode.setAddressPostalCode(existingRoutingCode.getAddressPostalCode());
            routingCode.setAddressCountrySubdivision(existingRoutingCode.getAddressCountrySubdivision());
            routingCode.setAddressCity(existingRoutingCode.getAddressCity());
        }

        routingCode.setLegalEngagementManagement(existingRoutingCode.getLegalEngagementManagement());
        routingCode.setInstanceID(existingRoutingCode.getInstanceID());

        return routingCode;
    }

    public RoutingCodeDTO createCodeRoutageBodyToDto(CreateCodeRoutageBody createBody) {
        if (createBody == null) {
            return null;
        }

        RoutingCodeDTO routingCode = new RoutingCodeDTO();

        routingCode.setRoutingCodeID(createBody.getIdentifiantRoutage());
        routingCode.setStatus(mapEtatAdministratifCodeRoutageToStatut(createBody.getEtatAdministratif()));
        routingCode.setAdministrativeStatus(createBody.getEtatAdministratif().getValue());
        routingCode.setRoutingCodeLabel(createBody.getLibelleCodeRoutage());
        routingCode.setRoutingCodeType(
            createBody.getTypeIdentifiantRoutage() != null
                ? createBody.getTypeIdentifiantRoutage()
                : Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE
        );
        routingCode.setLegalEngagementManagement(
            createBody.getGestionEngagementJuridique() != null ? createBody.getGestionEngagementJuridique() : Boolean.FALSE
        );
        routingCode.setFkRoutingCodeSiret(siretService.findBysiret(createBody.getSiret()));
        if (createBody.getAdresse() != null) {
            AdresseWrite adresse = createBody.getAdresse();
            routingCode.setAddressLine1(resolveJsonNullable(adresse.getLigneAdresse1(), null));
            routingCode.setAddressLine2(resolveJsonNullable(adresse.getLigneAdresse2(), null));
            routingCode.setAddressLine3(resolveJsonNullable(adresse.getLigneAdresse3(), null));
            routingCode.setAddressPostalCode(resolveJsonNullable(adresse.getCodePostal(), null));
            routingCode.setAddressCity(resolveJsonNullable(adresse.getLocalite(), null));
            routingCode.setAddressCountrySubdivision(resolveJsonNullable(adresse.getSubDivisionPays(), null));
            routingCode.setAddressCountryCode(resolveJsonNullable(adresse.getCodePays(), null));

            routingCode.setAddressCountryLabel(routingCode.getAddressCountryCode());
        } else {
            routingCode.setAddressLine1(null);
            routingCode.setAddressLine2(null);
            routingCode.setAddressLine3(null);
            routingCode.setAddressPostalCode(null);
            routingCode.setAddressCity(null);
            routingCode.setAddressCountrySubdivision(null);
            routingCode.setAddressCountryCode(null);
            routingCode.setAddressCountryLabel(null);
        }
        routingCode.setInstanceID(null);

        return routingCode;
    }

    public CodeRoutagePayloadHistoUleEta entityToCodeRoutagePayloadHistoUleEta(
        RoutingCode routingCode,
        List<ChampCodeRoutage> fieldsToReturn,
        List<InclureEnum> inclure
    ) {
        if (routingCode == null) {
            return null;
        }
        boolean returnAllFields = (fieldsToReturn == null || fieldsToReturn.isEmpty());

        CodeRoutagePayloadHistoUleEta dto = new CodeRoutagePayloadHistoUleEta();

        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.IDENTIFIANTROUTAGE)) {
            dto.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        }
        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.SIRET)) {
            if (routingCode.getFkRoutingCodeSiret() != null) {
                dto.setSiret(routingCode.getFkRoutingCodeSiret().getSiret());
            }
        }
        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.TYPEIDENTIFIANTROUTAGE)) {
            dto.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());
        }
        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.LIBELLECODEROUTAGE)) {
            dto.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
        }
        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.GESTIONENGAGEMENTJURIDIQUE)) {
            dto.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());
        }
        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.ETATADMINISTRATIF)) {
            dto.setEtatAdministratif(mapStatusToEtatAdministratif(routingCode.getStatus().name()));
        }

        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.ADRESSE)) {
            AdresseRead adresse = new AdresseRead();
            if (routingCode.getAddressLine1() != null) {
                adresse.setLigneAdresse1(JsonNullable.of(routingCode.getAddressLine1()));
            }
            if (routingCode.getAddressLine2() != null) {
                adresse.setLigneAdresse2(JsonNullable.of(routingCode.getAddressLine2()));
            }
            if (routingCode.getAddressLine3() != null) {
                adresse.setLigneAdresse3(JsonNullable.of(routingCode.getAddressLine3()));
            }
            if (routingCode.getAddressPostalCode() != null) {
                adresse.setCodePostal(JsonNullable.of(routingCode.getAddressPostalCode()));
            }
            if (routingCode.getAddressCountrySubdivision() != null) {
                adresse.setSubDivisionPays(JsonNullable.of(routingCode.getAddressCountrySubdivision()));
            }
            if (routingCode.getAddressCity() != null) {
                adresse.setLocalite(JsonNullable.of(routingCode.getAddressCity()));
            }
            if (routingCode.getAddressCountryCode() != null) {
                adresse.setCodePays(JsonNullable.of(routingCode.getAddressCountryCode()));
            }
            if (routingCode.getAddressCountryLabel() != null) {
                adresse.setLibellePays(routingCode.getAddressCountryLabel());
            }
            dto.setAdresse(adresse);
        }
        if (returnAllFields || fieldsToReturn.contains(ChampCodeRoutage.IDINSTANCE)) {
            HistorisationRead historisation = new HistorisationRead();
            historisation.setIdInstance(routingCode.getInstanceID() != null ? routingCode.getInstanceID().intValue() : null);
            dto.setHistorisation(historisation);
        }

        if (inclure != null && inclure.contains(SearchCodeRoutage.InclureEnum.SIREN)) {
            if (routingCode.getFkRoutingCodeSiret() != null && routingCode.getFkRoutingCodeSiret().getFkSiretSiren() != null) {
                dto.setUniteLegale(
                    annuaireSirenMapperV2.mapSirenToUniteLegalePayloadIncluded(routingCode.getFkRoutingCodeSiret().getFkSiretSiren())
                );
            }
        }
        if (inclure != null && inclure.contains(SearchCodeRoutage.InclureEnum.SIRET)) {
            if (routingCode.getFkRoutingCodeSiret() != null) {
                dto.setEtablissement(annuaireSiretMapperV2.toEtablissementPayloadIncluded(routingCode.getFkRoutingCodeSiret()));
            }
        }

        return dto;
    }

    public CodeRoutagePayloadHistoUleEta mapRoutingCodeToCodeRoutagePayloadHistoUleEta(
        RoutingCode routingCode,
        List<ChampCodeRoutage> champs,
        List<String> inclure
    ) {
        if (routingCode == null) {
            return null;
        }

        CodeRoutagePayloadHistoUleEta dto = new CodeRoutagePayloadHistoUleEta();

        dto.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        dto.setSiret(routingCode.getFkRoutingCodeSiret() != null ? routingCode.getFkRoutingCodeSiret().getSiret() : null);
        dto.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());
        dto.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
        dto.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());
        dto.setEtatAdministratif(mapStatusToEtatAdministratif(routingCode.getStatus() != null ? routingCode.getStatus().name() : null));
        dto.setAdresse(toAdresseRead(routingCode));
        dto.setHistorisation(toHistorisationRead(routingCode));

        Siret siret = routingCode.getFkRoutingCodeSiret();
        if (siret != null) {
            if (inclure != null && inclure.contains("siren")) {
                dto.setUniteLegale(toUniteLegalePayloadIncluded(siret));
            }
            if (inclure != null && inclure.contains("siret")) {
                dto.setEtablissement(toEtablissementPayloadIncluded(siret));
            }
        }

        if (champs != null && !champs.isEmpty()) {
            filterFields(dto, champs);
        }

        return dto;
    }

    private AdresseRead toAdresseRead(RoutingCode routingCode) {
        if (routingCode == null) {
            return null;
        }
        return new AdresseRead()
            .ligneAdresse1(routingCode.getAddressLine1())
            .ligneAdresse2(routingCode.getAddressLine2())
            .ligneAdresse3(routingCode.getAddressLine3())
            .codePostal(routingCode.getAddressPostalCode())
            .subDivisionPays(routingCode.getAddressCountrySubdivision())
            .localite(routingCode.getAddressCity())
            .codePays(routingCode.getAddressCountryCode())
            .libellePays(routingCode.getAddressCountryLabel());
    }

    private HistorisationRead toHistorisationRead(RoutingCode routingCode) {
        if (routingCode == null) {
            return null;
        }
        HistorisationRead historisation = new HistorisationRead();
        historisation.setIdInstance(routingCode.getInstanceID().intValue());
        return historisation;
    }

    private UniteLegalePayloadIncluded toUniteLegalePayloadIncluded(Siret siret) {
        if (siret == null || siret.getFkSiretSiren() == null) {
            return null;
        }

        return new UniteLegalePayloadIncluded()
            .siren(siret.getFkSiretSiren().getSiren())
            .raisonSociale(siret.getFkSiretSiren().getCompanyName())
            .typeEntite(mapTypeEntite(siret.getFkSiretSiren().getEntityType()))
            .etatAdministratif(mapEtatAdministratifUniteLegale(siret.getFkSiretSiren().getStatus()))
            .diffusible(siret.getDiffusible());
    }

    private EtablissementPayloadIncluded toEtablissementPayloadIncluded(Siret siret) {
        if (siret == null) {
            return null;
        }
        return new EtablissementPayloadIncluded()
            .siret(siret.getSiret())
            .siren(siret.getFkSiretSiren() != null ? siret.getFkSiretSiren().getSiren() : null)
            .denomination(siret.getDenomination())
            .typeEtablissement(
                siret.getEstablishmentType() != null ? TypeEtablissement.fromValue(siret.getEstablishmentType().name()) : null
            )
            .diffusible(siret.getDiffusible())
            .etatAdministratif(mapStatusToEtatAdministratifEtablissement(siret.getStatus() != null ? siret.getStatus().name() : null))
            .adresse(
                new AdresseRead()
                    .ligneAdresse1(siret.getAddressLine1())
                    .ligneAdresse2(siret.getAddressLine2())
                    .ligneAdresse3(siret.getAddressLine3())
                    .codePostal(siret.getAddressPostalCode())
                    .subDivisionPays(siret.getAddressCountrySubdivision())
                    .localite(siret.getAddressCity())
                    .codePays(siret.getAddressCountryCode())
                    .libellePays(siret.getAddressCountryLabel())
            )
            .donneesB2gComplementaires(
                new EtablissementPayloadHistoUleDonneesB2gComplementaires()
                    .moa(siret.getB2gMoa())
                    .moaUniquement(siret.getB2gMoaOnly())
                    .gestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement())
                    .gestionEngagementJuridique(siret.getB2gLegalEngagementManagement())
                    .gestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement())
                    .gestionCodeService(siret.getB2gServiceCodeManagement())
            );
    }

    private void filterFields(CodeRoutagePayloadHistoUleEta dto, List<ChampCodeRoutage> champs) {
        if (!champs.contains(ChampCodeRoutage.IDENTIFIANTROUTAGE)) {
            dto.setIdentifiantRoutage(null);
        }
        if (!champs.contains(ChampCodeRoutage.SIRET)) {
            dto.setSiret(null);
        }
        if (!champs.contains(ChampCodeRoutage.TYPEIDENTIFIANTROUTAGE)) {
            dto.setTypeIdentifiantRoutage(null);
        }
        if (!champs.contains(ChampCodeRoutage.LIBELLECODEROUTAGE)) {
            dto.setLibelleCodeRoutage(null);
        }
        if (!champs.contains(ChampCodeRoutage.GESTIONENGAGEMENTJURIDIQUE)) {
            dto.setGestionEngagementJuridique(null);
        }
        if (!champs.contains(ChampCodeRoutage.ETATADMINISTRATIF)) {
            dto.setEtatAdministratif(null);
        }
        if (!champs.contains(ChampCodeRoutage.ADRESSE)) {
            dto.setAdresse(null);
        }
        if (!champs.contains(ChampCodeRoutage.DATEDEFINITION)) {
            dto.getHistorisation().setDateDefinition(null);
        }
        if (!champs.contains(ChampCodeRoutage.DATEDEBUTEFFET)) {
            dto.getHistorisation().setDateDebutEffet(null);
        }
        if (!champs.contains(ChampCodeRoutage.MASQUE)) {
            dto.getHistorisation().setMasque(null);
        }
        if (!champs.contains(ChampCodeRoutage.IDINSTANCE)) {
            dto.getHistorisation().setIdInstance(null);
        }
        if (!champs.contains(ChampCodeRoutage.CREEPAR)) {
            dto.getHistorisation().setCreePar(null);
        }
    }

    private TypeEntite mapTypeEntite(TypeEntiteDestinataire source) {
        if (source == null) {
            return null;
        }
        switch (source) {
            case PUBLIQUE:
                return TypeEntite.PUBLIQUE;
            case ASSUJETTI:
                return TypeEntite.PRIV_E_ASSUJETTIE;
            default:
                throw new IllegalArgumentException("TypeEntiteDestinataire non supporté : " + source);
        }
    }

    private EtatAdministratifUniteLegale mapEtatAdministratifUniteLegale(Statut statut) {
        if (statut == null) {
            return null;
        }
        switch (statut) {
            case A:
                return EtatAdministratifUniteLegale.A;
            case C:
                return EtatAdministratifUniteLegale.C;
            default:
                return null;
        }
    }

    /**
     * Maps a status string to EtatAdministratifCodeRoutage enum.
     * Maps "I" (Inactif) to "F" (Fermé) for consistency.
     *
     * @param statusValue the status value to map
     * @return the corresponding EtatAdministratifCodeRoutage enum value, or null if statusValue is null
     */
    private static EtatAdministratifCodeRoutage mapStatusToEtatAdministratif(String statusValue) {
        if (statusValue == null) {
            return null;
        }
        // Map I (Inactif) to F (Fermé) for EtatAdministratifCodeRoutage
        if (Statut.I.getValue().equals(statusValue)) {
            statusValue = EtatAdministratifCodeRoutage.F.getValue();
        }
        return EtatAdministratifCodeRoutage.fromValue(statusValue);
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
        if (Statut.I.getValue().equals(statusValue)) {
            statusValue = EtatAdministratifEtablissement.F.getValue();
        }
        return EtatAdministratifEtablissement.fromValue(statusValue);
    }
}
