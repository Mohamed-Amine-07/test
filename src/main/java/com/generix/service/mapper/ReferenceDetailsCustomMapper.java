package com.generix.service.mapper;

import com.generix.domain.RecipientRoutingCode;
import com.generix.domain.RecipientSiren;
import com.generix.domain.RecipientSiret;
import com.generix.domain.ReferenceDetails;
import com.generix.service.dto.RecipientRoutingCodeDTO;
import com.generix.service.dto.RecipientSirenDTO;
import com.generix.service.dto.RecipientSiretDTO;
import com.generix.service.dto.ReferenceDetailsDTO;
import com.generix.service.dto.custom.*;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.objenesis.strategy.PlatformDescription;

/**
 * Mapper for the entity {@link ReferenceDetails} and its DTO {@link ReferenceDetailsDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReferenceDetailsCustomMapper extends EntityMapper<CustomReferenceDetailsDTO, ReferenceDetails> {
    public default CustomReferenceDetailsDTO toDto(ReferenceDetails referenceDetails) {
        CustomReferenceDetailsDTO customReferenceDetailsDTO = new CustomReferenceDetailsDTO();
        if (referenceDetails != null) {
            EntiteDestinataire entiteDestinataire = new EntiteDestinataire();
            if (
                referenceDetails != null &&
                referenceDetails.getRecipientSirenDetails() != null &&
                referenceDetails.getRecipientSirenDetails().getIdentifiantLigneAdressage() != null
            ) {
                entiteDestinataire.setCodeLigneAdressage(referenceDetails.getRecipientSirenDetails().getIdentifiantLigneAdressage());
                NumeroSiren numeroSiren = new NumeroSiren();
                numeroSiren.setIdentifiant(referenceDetails.getRecipientSirenDetails().getSirenDestinataire());
                entiteDestinataire.setNumeroSiren(numeroSiren);
                entiteDestinataire.setDenomination(referenceDetails.getRecipientSirenDetails().getRaisonSocialeDestinataire());
                entiteDestinataire.setTypeEntite(referenceDetails.getRecipientSirenDetails().getTypeEntiteDestinataire());
            }
            NumeroSiret numeroSiret = new NumeroSiret();
            numeroSiret.setIdentifiant(referenceDetails.getRecipientSiretDetails().getSiretDestinataire());
            /*TODO find a way to know S or P (principale or Secondaire*/
            //numeroSiret.setType(referenceDetails.getRecipientSiretDetails().getSiretDestinataire());
            numeroSiret.setType("P");
            entiteDestinataire.setNumeroSiret(numeroSiret);
            CodeRoutage codeRoutage = new CodeRoutage();
            codeRoutage.setIdentifiant(referenceDetails.getRecipientRoutingCode().getCodeRoutageDestinataire());
            codeRoutage.setType(referenceDetails.getRecipientRoutingCode().getTypeCodeRoutageDestinataire());
            codeRoutage.setLibelle(referenceDetails.getRecipientRoutingCode().getLibelleCodeRoutageDestinataire());
            entiteDestinataire.setCodeRoutage(codeRoutage);
            entiteDestinataire.setStatutLigneFacturation(referenceDetails.getStatutLigneFacturation());

            PlateformeReception plateformeReception = new PlateformeReception();
            plateformeReception.setFlagPlateformeReception(referenceDetails.getFlagDestinationPdp());
            plateformeReception.setMatriculePlateformeReception(referenceDetails.getIdentifiantDestinatairePdp());
            plateformeReception.setLibellePlateformeReception(referenceDetails.getDesignationLibellePdp());
            plateformeReception.setDonneeContactPlateformeReception(referenceDetails.getContactDestinatairePdp());
            Periode periode = new Periode();
            periode.setDateDebutValidite(referenceDetails.getDateDebutUtilisation());
            periode.setDateFinValidite(referenceDetails.getDateFinUtilisation());
            plateformeReception.setPeriode(periode);
            plateformeReception.setStatutPlateformeReception(referenceDetails.getStatutPdp());

            DonneesGestionOptionnellesB2G donneesGestionOptionnellesB2G = new DonneesGestionOptionnellesB2G();
            donneesGestionOptionnellesB2G.setGestionEngagementJuridique(referenceDetails.getStatutEngagement());
            donneesGestionOptionnellesB2G.setGestionService(referenceDetails.getStatutService());
            donneesGestionOptionnellesB2G.setGestionEngagementJuridiqueOuService(referenceDetails.getGestionEngagementService());
            donneesGestionOptionnellesB2G.setMoa(referenceDetails.getStatutMoa());
            donneesGestionOptionnellesB2G.setMoaUniquement(referenceDetails.getStatutMoaUnique());
            donneesGestionOptionnellesB2G.setGestionStatutMiseEnPaiement(referenceDetails.getGetsionStatutMisePaiement());

            customReferenceDetailsDTO.setEntiteDestinataire(entiteDestinataire);
            customReferenceDetailsDTO.setPlateformeReception(plateformeReception);
            customReferenceDetailsDTO.setDonneesGestionOptionnellesB2G(donneesGestionOptionnellesB2G);
        }
        return customReferenceDetailsDTO;
    }

    @Named("recipientRoutingCodeId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientRoutingCodeDTO toDtoRecipientRoutingCodeId(RecipientRoutingCode recipientRoutingCode) {
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = new RecipientRoutingCodeDTO();
        if (recipientRoutingCode != null) {
            recipientRoutingCodeDTO.setId(recipientRoutingCode.getId());
            recipientRoutingCodeDTO.setCodeRoutageDestinataire(recipientRoutingCode.getCodeRoutageDestinataire());
            recipientRoutingCodeDTO.setTypeCodeRoutageDestinataire(recipientRoutingCode.getTypeCodeRoutageDestinataire());
            recipientRoutingCodeDTO.setLibelleCodeRoutageDestinataire(recipientRoutingCode.getLibelleCodeRoutageDestinataire());
        }
        return recipientRoutingCodeDTO;
    }

    @Named("recipientSirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientSirenDTO toDtoRecipientSirenId(RecipientSiren recipientSiren) {
        RecipientSirenDTO recipientSirenDTO = new RecipientSirenDTO();
        if (recipientSiren != null) {
            recipientSirenDTO.setId(recipientSiren.getId());
            recipientSirenDTO.setRaisonSocialeDestinataire(recipientSiren.getRaisonSocialeDestinataire());
            recipientSirenDTO.setSirenDestinataire(recipientSiren.getSirenDestinataire());
            recipientSirenDTO.setIdentifiantLigneAdressage(recipientSiren.getIdentifiantLigneAdressage());
            recipientSirenDTO.setTypeEntiteDestinataire(recipientSiren.getTypeEntiteDestinataire());
        }
        return recipientSirenDTO;
    }

    @Named("recipientSiretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    public static RecipientSiretDTO toDtoRecipientSiretId(RecipientSiret recipientSiret) {
        RecipientSiretDTO recipientSiretDTO = new RecipientSiretDTO();
        if (recipientSiret != null) {
            recipientSiretDTO.setId(recipientSiret.getId());
            recipientSiretDTO.setSiretDestinataire(recipientSiret.getSiretDestinataire());
        }
        return recipientSiretDTO;
    }
}
