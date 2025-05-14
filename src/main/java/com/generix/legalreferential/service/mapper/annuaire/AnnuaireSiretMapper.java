package com.generix.legalreferential.service.mapper.annuaire;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireDonneesB2gDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireSirenWithOutSirenDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireSiretWithSirenDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireSiretWithoutSiren;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireMoaFields;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireSiretFields;
import com.generix.legalreferential.service.dto.custom.enumeration.SirenInclureInSiret;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSiretResponse;
import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireSiretMapper {

    private static final String TECHNICAL_ERROR = "Technical error; contact your system administrator";

    public AnnuaireSiretResponse siretToAnnuaireSiretDTO(Siret siret) {
        if (null != siret) {
            return elaborateAnnuaireSiretDTO(siret);
        } else {
            return null;
        }
    }

    public AnnuaireSiretWithSirenDTO siretToAnnuaireSiretWithSirenDTO(Siret siret) {
        if (null != siret) {
            return elaborateAnnuaireSiretWithSirenDTOWithHistorisation(siret);
        } else {
            return null;
        }
    }

    public AnnuaireSiretResponse siretToAnnuaireSiretDTO(Siret siret, List<String> fieldToReturn) {
        AnnuaireSiretResponse siretDTO = this.siretToAnnuaireSiretDTO(siret);
        List<String> lstfieldsToBeNull = Arrays
            .stream(AnnuaireSiretFields.values())
            .map(Object::toString)
            .filter(el -> !fieldToReturn.contains(el))
            .collect(Collectors.toList());
        setNullFieldsSiret(siretDTO, lstfieldsToBeNull);
        lstfieldsToBeNull =
            Arrays
                .stream(AnnuaireMoaFields.values())
                .map(Object::toString)
                .filter(el -> !fieldToReturn.contains(el))
                .collect(Collectors.toList());

        if (lstfieldsToBeNull.size() == AnnuaireMoaFields.values().length) {
            siretDTO.setDonneesB2gComplementaires(null);
        } else {
            setNullFieldsMoa(siretDTO, lstfieldsToBeNull);
        }

        return siretDTO;
    }

    public AnnuaireSiretWithSirenDTO siretToAnnuaireSiretDTO(Siret siret, List<String> fieldToReturn, List<String> inclure) {
        if (siret == null) {
            return null;
        } else {
            AnnuaireSiretWithSirenDTO siretWithSirenDTO = this.elaborateAnnuaireSiretWithSirenDTOWithHistorisation(siret);
            List<String> lstfieldsToBeNull = Arrays
                .stream(AnnuaireSiretFields.values())
                .map(Object::toString)
                .filter(el -> !fieldToReturn.contains(el))
                .collect(Collectors.toList());
            setNullFieldsSiret(siretWithSirenDTO, lstfieldsToBeNull);
            lstfieldsToBeNull =
                Arrays
                    .stream(AnnuaireMoaFields.values())
                    .map(Object::toString)
                    .filter(el -> !fieldToReturn.contains(el))
                    .collect(Collectors.toList());

            if (lstfieldsToBeNull.size() == AnnuaireMoaFields.values().length) {
                siretWithSirenDTO.setDonneesB2gComplementaires(null);
            } else {
                setNullFieldsMoa(siretWithSirenDTO, lstfieldsToBeNull);
            }

            if (inclure == null) {
                inclure = new ArrayList<>();
            }
            List<String> finalInclure = inclure;
            lstfieldsToBeNull =
                Arrays
                    .stream(SirenInclureInSiret.values())
                    .map(Object::toString)
                    .filter(el -> !finalInclure.contains(el))
                    .collect(Collectors.toList());
            if (lstfieldsToBeNull.size() == SirenInclureInSiret.values().length) {
                siretWithSirenDTO.setUniteLegale(null);
            }
            return siretWithSirenDTO;
        }
    }

    private static void setNullFieldsSiret(Object siretDTO, List<String> lstfieldsToBeNull) {
        lstfieldsToBeNull.forEach(el -> {
            Field prop = null;
            try {
                prop = siretDTO.getClass().getDeclaredField(el);
                prop.setAccessible(true);
                prop.set(siretDTO, null);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException(TECHNICAL_ERROR);
            }
        });
    }

    private static void setNullFieldsMoa(AnnuaireSiretResponse siretDTO, List<String> lstfieldsToBeNull) {
        Field propMoa = null;
        try {
            propMoa = siretDTO.getClass().getDeclaredField("donneesB2gComplementaires");
            propMoa.setAccessible(true);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(TECHNICAL_ERROR);
        }
        Field finalPropMoa = propMoa;
        lstfieldsToBeNull.forEach(el -> {
            Field prop = null;
            try {
                prop = finalPropMoa.getType().getDeclaredField(el);
                prop.setAccessible(true);
                prop.set(siretDTO.getDonneesB2gComplementaires(), null);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException(TECHNICAL_ERROR);
            }
        });
    }

    private AnnuaireSiretResponse elaborateAnnuaireSiretDTO(Siret siret) {
        AnnuaireSiretResponse annuaireSiretDTO = new AnnuaireSiretResponse();
        annuaireSiretDTO.setSiret(siret.getSiret());
        annuaireSiretDTO.setSiren(siret.getFkSiretSiren().getSiren());
        annuaireSiretDTO.setDenomination(siret.getDenomination());
        annuaireSiretDTO.setTypeEtablissement(siret.getEstablishmentType());
        annuaireSiretDTO.setDiffusible(Boolean.TRUE.equals(siret.getDiffusible()) ? "1" : "0");
        annuaireSiretDTO.setEtatAdministratif(siret.getStatus());

        AnnuaireAdresseDTO annuaireAdresseDTO = new AnnuaireAdresseDTO();
        annuaireAdresseDTO.setLigneAdresse1(siret.getAddressLine1());
        annuaireAdresseDTO.setLigneAdresse2(siret.getAddressLine2());
        annuaireAdresseDTO.setLigneAdresse3(siret.getAddressLine3());
        annuaireAdresseDTO.setCodePostal(siret.getAddressPostalCode());
        annuaireAdresseDTO.setSubDivisionPays(siret.getAddressCountrySubdivision());
        annuaireAdresseDTO.setLocalite(siret.getAddressCity());
        annuaireAdresseDTO.setCodePays(siret.getAddressCountryCode());
        annuaireAdresseDTO.setLibellePays(siret.getAddressCountryLabel());

        annuaireSiretDTO.setAdresse(annuaireAdresseDTO);

        AnnuaireDonneesB2gDTO annuaireDonneesB2gDTO = new AnnuaireDonneesB2gDTO();
        annuaireDonneesB2gDTO.setMoa(siret.getB2gMoa());
        annuaireDonneesB2gDTO.setMoaUniquement(siret.getB2gMoaOnly());
        annuaireDonneesB2gDTO.setGestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement());
        annuaireDonneesB2gDTO.setGestionEngagementJuridique(siret.getB2gLegalEngagementManagement());
        annuaireDonneesB2gDTO.setGestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement());
        annuaireDonneesB2gDTO.setGestionCodeService(siret.getB2gServiceCodeManagement());

        annuaireSiretDTO.setDonneesB2gComplementaires(annuaireDonneesB2gDTO);
        HistorisationResponse historisation = new HistorisationResponse();
        historisation.setIdInstance(siret.getInstanceID());
        annuaireSiretDTO.setHistorisation(historisation);

        return annuaireSiretDTO;
    }

    public AnnuaireSiretResponse elaborateAnnuaireSiretDTOWithoutHistorisation(Siret siret) {
        if (null != siret) {
            AnnuaireSiretResponse annuaireSiretDTO =
                elaborateAnnuaireSiretDTO(siret);
            annuaireSiretDTO.setHistorisation(null);
            return annuaireSiretDTO;
        }

        else {
            return null;
        }
    }
    public AnnuaireSiretWithSirenDTO elaborateAnnuaireSiretWithSirenDTOWithHistorisation(Siret siret) {
        AnnuaireSiretWithSirenDTO  annuaireSiretDTO =
            elaborateAnnuaireSiretWithSirenDTO(siret);
        HistorisationResponse historisation = new HistorisationResponse();
        historisation.setIdInstance(siret.getInstanceID());
        annuaireSiretDTO.setHistorisation(historisation);
    return annuaireSiretDTO;
    }

    public AnnuaireSiretWithSirenDTO elaborateAnnuaireSiretWithSirenDTO(Siret siret) {
        AnnuaireSiretWithSirenDTO annuaireSiretDTO = new AnnuaireSiretWithSirenDTO();

        annuaireSiretDTO.setSiret(siret.getSiret());
        annuaireSiretDTO.setSiren(siret.getFkSiretSiren().getSiren());
        annuaireSiretDTO.setDenomination(siret.getDenomination());
        annuaireSiretDTO.setTypeEtablissement(siret.getEstablishmentType());
        annuaireSiretDTO.setDiffusible(Boolean.TRUE.equals(siret.getDiffusible()) ? "1" : "0");
        annuaireSiretDTO.setEtatAdministratif(siret.getStatus());

        AnnuaireAdresseDTO annuaireAdresseDTO = new AnnuaireAdresseDTO();
        annuaireAdresseDTO.setLigneAdresse1(siret.getAddressLine1());
        annuaireAdresseDTO.setLigneAdresse2(siret.getAddressLine2());
        annuaireAdresseDTO.setLigneAdresse3(siret.getAddressLine3());
        annuaireAdresseDTO.setCodePostal(siret.getAddressPostalCode());
        annuaireAdresseDTO.setSubDivisionPays(siret.getAddressCountrySubdivision());
        annuaireAdresseDTO.setLocalite(siret.getAddressCity());
        annuaireAdresseDTO.setCodePays(siret.getAddressCountryCode());
        annuaireAdresseDTO.setLibellePays(siret.getAddressCountryLabel());

        annuaireSiretDTO.setAdresse(annuaireAdresseDTO);

        AnnuaireDonneesB2gDTO annuaireDonneesB2gDTO = new AnnuaireDonneesB2gDTO();
        annuaireDonneesB2gDTO.setMoa(siret.getB2gMoa());
        annuaireDonneesB2gDTO.setMoaUniquement(siret.getB2gMoaOnly());
        annuaireDonneesB2gDTO.setGestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement());
        annuaireDonneesB2gDTO.setGestionEngagementJuridique(siret.getB2gLegalEngagementManagement());
        annuaireDonneesB2gDTO.setGestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement());
        annuaireDonneesB2gDTO.setGestionCodeService(siret.getB2gServiceCodeManagement());

        annuaireSiretDTO.setDonneesB2gComplementaires(annuaireDonneesB2gDTO);

        AnnuaireSirenWithOutSirenDTO sirenDTO = new AnnuaireSirenWithOutSirenDTO();
        sirenDTO.setRaisonSociale(siret.getFkSiretSiren().getCompanyName());
        sirenDTO.setTypeEntite(siret.getFkSiretSiren().getEntityType());
        sirenDTO.setEtatAdministratif(siret.getFkSiretSiren().getStatus());
        annuaireSiretDTO.setUniteLegale(sirenDTO);
        return annuaireSiretDTO;
    }


    AnnuaireSiretWithoutSiren elaborateAnnuaireSiretWithoutSirenDTO(Siret siret) {
        AnnuaireSiretWithoutSiren annuaireSiretWithoutSiren = new AnnuaireSiretWithoutSiren();

        annuaireSiretWithoutSiren.setSiret(siret.getSiret());
        annuaireSiretWithoutSiren.setSiren(siret.getFkSiretSiren().getSiren());
        annuaireSiretWithoutSiren.setDenomination(siret.getDenomination());
        annuaireSiretWithoutSiren.setEstablishmentType(siret.getEstablishmentType());
        annuaireSiretWithoutSiren.setDiffusible(Boolean.TRUE.equals(siret.getDiffusible()) ? "1" : "0");
        annuaireSiretWithoutSiren.setEtatAdministratif(siret.getStatus());

        AnnuaireAdresseDTO annuaireAdresseDTO = new AnnuaireAdresseDTO();
        annuaireAdresseDTO.setLigneAdresse1(siret.getAddressLine1());
        annuaireAdresseDTO.setLigneAdresse2(siret.getAddressLine2());
        annuaireAdresseDTO.setLigneAdresse3(siret.getAddressLine3());
        annuaireAdresseDTO.setCodePostal(siret.getAddressPostalCode());
        annuaireAdresseDTO.setSubDivisionPays(siret.getAddressCountrySubdivision());
        annuaireAdresseDTO.setLocalite(siret.getAddressCity());
        annuaireAdresseDTO.setCodePays(siret.getAddressCountryCode());
        annuaireAdresseDTO.setLibellePays(siret.getAddressCountryLabel());

        annuaireSiretWithoutSiren.setAdresse(annuaireAdresseDTO);

        AnnuaireDonneesB2gDTO annuaireDonneesB2gDTO = new AnnuaireDonneesB2gDTO();
        annuaireDonneesB2gDTO.setMoa(siret.getB2gMoa());
        annuaireDonneesB2gDTO.setMoaUniquement(siret.getB2gMoaOnly());
        annuaireDonneesB2gDTO.setGestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement());
        annuaireDonneesB2gDTO.setGestionEngagementJuridique(siret.getB2gLegalEngagementManagement());
        annuaireDonneesB2gDTO.setGestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement());
        annuaireDonneesB2gDTO.setGestionCodeService(siret.getB2gServiceCodeManagement());

        annuaireSiretWithoutSiren.setDonneesB2gComplementaires(annuaireDonneesB2gDTO);

        return annuaireSiretWithoutSiren;
    }
}
