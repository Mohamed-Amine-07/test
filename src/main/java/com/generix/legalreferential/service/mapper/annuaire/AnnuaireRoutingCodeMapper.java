package com.generix.legalreferential.service.mapper.annuaire;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireRoutingCodeMapper {
    private final SiretService siretService;

    public AnnuaireRoutingCodeMapper(SiretService siretService) {
        this.siretService = siretService;
    }

    public RoutingCodeDTO AnnuaireCodeRoutageRequestToentity(AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest) {
        if (null != annuaireCodeRoutageRequest) {
            RoutingCodeDTO routingCode = new RoutingCodeDTO();
            routingCode.setRoutingCodeID(annuaireCodeRoutageRequest.getIdentifiantRoutage());
            routingCode.setStatus(annuaireCodeRoutageRequest.getEtatAdministratif());
            routingCode.setRoutingCodeLabel(annuaireCodeRoutageRequest.getLibelleCodeRoutage());
            routingCode.setAddressLine1(annuaireCodeRoutageRequest.getAdresse().getLigneAdresse1());
            routingCode.setAddressLine2(annuaireCodeRoutageRequest.getAdresse().getLigneAdresse2());
            routingCode.setAddressLine3(annuaireCodeRoutageRequest.getAdresse().getLigneAdresse3());
            routingCode.setAddressCountryCode(annuaireCodeRoutageRequest.getAdresse().getCodePays());
            routingCode.setAddressCountryLabel(annuaireCodeRoutageRequest.getAdresse().getCodePays());
            routingCode.setAddressPostalCode(annuaireCodeRoutageRequest.getAdresse().getCodePostal());
            routingCode.setRoutingCodeType(annuaireCodeRoutageRequest.getTypeIdentifiantRoutage());
            routingCode.setAddressCountrySubdivision(annuaireCodeRoutageRequest.getAdresse().getSubDivisionPays());
            routingCode.setAddressCity(annuaireCodeRoutageRequest.getAdresse().getLocalite());
            routingCode.setLegalEngagementManagement(annuaireCodeRoutageRequest.getGestionEngagementJuridique());
            routingCode.setAdministrativeStatus(annuaireCodeRoutageRequest.getNatureEtablissement());
            routingCode.setFkRoutingCodeSiret(siretService.findBysiret(annuaireCodeRoutageRequest.getSiret()));

            return routingCode;
        } else {
            return null;
        }
    }


    public  AnnuaireCodeRoutageRequest  entitytoAnnuaireCodeRoutageRequest(RoutingCode routingCode){
        AnnuaireCodeRoutageRequest codeRoutageRequest = new AnnuaireCodeRoutageRequest();
        codeRoutageRequest.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        codeRoutageRequest.setEtatAdministratif(routingCode.getStatus());
        codeRoutageRequest.setLibelleCodeRoutage(routingCode.getRoutingCodeLabel());
      codeRoutageRequest.setAdresse(setAdresseDtoFromRoutingCode(routingCode));
        codeRoutageRequest.setGestionEngagementJuridique(routingCode.getLegalEngagementManagement());
        codeRoutageRequest.setNatureEtablissement(routingCode.getAdministrativeStatus());
        codeRoutageRequest.setSiret(routingCode.getFkRoutingCodeSiret().getSiret());
        codeRoutageRequest.setTypeIdentifiantRoutage(routingCode.getRoutingCodeType());


        return codeRoutageRequest;

    }
    AnnuaireAdresseDTO setAdresseDtoFromRoutingCode(RoutingCode routingCode){
        AnnuaireAdresseDTO annuaireAdresseDTO = new AnnuaireAdresseDTO();
        annuaireAdresseDTO.setLigneAdresse1(routingCode.getAddressLine1());
        annuaireAdresseDTO.setLigneAdresse2(routingCode.getAddressLine2());
        annuaireAdresseDTO.setLigneAdresse3(routingCode.getAddressLine3());
        annuaireAdresseDTO.setCodePays(routingCode.getAddressCountryCode());
        annuaireAdresseDTO.setLibellePays(routingCode.getAddressCountryCode());
        annuaireAdresseDTO.setCodePostal(routingCode.getAddressPostalCode());
        annuaireAdresseDTO.setLocalite(routingCode.getAddressCity());
        annuaireAdresseDTO.setSubDivisionPays(routingCode.getAddressCountrySubdivision());
        return annuaireAdresseDTO;
    }
}
