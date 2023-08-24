package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Service;

/**
 * Mapper for the entity {@link AddressLine} and its DTO called {@link CustomAddressLineDTO}.
 *
 * Normal mappers are generated using MapStruct, this one is hand-coded as MapStruct
 * support is still in beta, and requires a manual step with an IDE.
 */
@Service
public class CustomAddressLineMapper {

    public CustomAddressLineDTO addressLineToCustomAddressLineDTO(AddressLine addressLine) {
        if (null != addressLine) {
            return elaborateCustomAdresseLine(addressLine);
        } else {
            return null;
        }
    }

    private CustomAddressLineDTO elaborateCustomAdresseLine(AddressLine addressLine) {
        CustomAddressLineDTO customAddressLineDTO = initAddressLine(addressLine);
        if (null != addressLine.getFkAddressLineSiren()) {
            Siren siren = addressLine.getFkAddressLineSiren();
            customAddressLineDTO.setSirenDestinataire(siren.getSirenNum());
            customAddressLineDTO.setRaisonSocialeDestinataire(siren.getCompanyName());
            customAddressLineDTO.setTypeEntiteDestinataire(siren.getEntityType().name());
        } else if (null != addressLine.getFkAddressLineSiret()) {
            Siret siret = addressLine.getFkAddressLineSiret();
            customAddressLineDTO.setSiretDestinataire(siret.getSiretNum());
            customAddressLineDTO.setLibelleAdresse1Destinataire(siret.getAddressLigne1());
            customAddressLineDTO.setLibelleAdresse2Destinataire(siret.getAddressLigne2());
            customAddressLineDTO.setLibelleAdresse3Destinataire(siret.getAddressLigne3());
            customAddressLineDTO.setCodePostalDestinataire(String.valueOf(siret.getPostalCode()));
            customAddressLineDTO.setLibelleCommuneDestinataire(siret.getTown());
            customAddressLineDTO.setLibellePaysDestinataire(siret.getCountry());

            if (null != addressLine.getFkAddressLineSiret().getFkSiretSiren()) {
                Siren siren = addressLine.getFkAddressLineSiret().getFkSiretSiren();
                customAddressLineDTO.setSirenDestinataire(siren.getSirenNum());
                customAddressLineDTO.setRaisonSocialeDestinataire(siren.getCompanyName());
                customAddressLineDTO.setTypeEntiteDestinataire(siren.getEntityType().name());
            }
        } else if (null != addressLine.getPkRoutingCode()) {
            RoutingCode routingCode = addressLine.getPkRoutingCode();
            customAddressLineDTO.setCodeRoutageDestinataire(routingCode.getRoutingCode());
            customAddressLineDTO.setLibelleCodeRoutageDestinataire(routingCode.getLabel());
            customAddressLineDTO.setTypeCodeRoutageDestinataire(routingCode.getType().name());

            if (null != addressLine.getPkRoutingCode().getFkRoutingCodeSiret()) {
                Siret siret = addressLine.getPkRoutingCode().getFkRoutingCodeSiret();
                customAddressLineDTO.setSiretDestinataire(siret.getSiretNum());
                customAddressLineDTO.setLibelleAdresse1Destinataire(siret.getAddressLigne1());
                customAddressLineDTO.setLibelleAdresse2Destinataire(siret.getAddressLigne2());
                customAddressLineDTO.setLibelleAdresse3Destinataire(siret.getAddressLigne3());
                customAddressLineDTO.setCodePostalDestinataire(String.valueOf(siret.getPostalCode()));
                customAddressLineDTO.setLibelleCommuneDestinataire(siret.getTown());
                customAddressLineDTO.setLibellePaysDestinataire(siret.getCountry());
                if (null != addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getFkSiretSiren()) {
                    Siren siren = addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getFkSiretSiren();
                    customAddressLineDTO.setSirenDestinataire(siren.getSirenNum());
                    customAddressLineDTO.setRaisonSocialeDestinataire(siren.getCompanyName());
                    customAddressLineDTO.setTypeEntiteDestinataire(siren.getEntityType().name());
                }
            }
        }
        return customAddressLineDTO;
    }

    private static CustomAddressLineDTO initAddressLine(AddressLine addressLine) {
        CustomAddressLineDTO customAddressLineDTO = new CustomAddressLineDTO();
        customAddressLineDTO.setCodeLigneAdressage(addressLine.getAddressLineCode());
        customAddressLineDTO.setTypeDestinatairePlateforme(addressLine.getPlatformType().name());
        customAddressLineDTO.setIdentifiantDestinatairePlateforme(String.valueOf(addressLine.getPlatformReceptionRegNumber()));
        customAddressLineDTO.setRaisonSocialePlateforme(addressLine.getPdpSocialRaison());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneId.systemDefault());
        String formattedPeriodStart = formatter.format(addressLine.getPlatformPeriodStart());
        String formattedPeriodEnd = formatter.format(addressLine.getPlatformPeriodEnd());
        customAddressLineDTO.setDateDebutUtilisationPlateforme(formattedPeriodStart);
        customAddressLineDTO.setDateFinUtilisationPlateforme(formattedPeriodEnd);
        customAddressLineDTO.setStatutEngagement(addressLine.getManagementLegalEngagement());
        customAddressLineDTO.setStatutService(addressLine.getManagementService());
        customAddressLineDTO.setGestionEngagementService(addressLine.getManagementServiceOrLegal());
        customAddressLineDTO.setStatutMoa(addressLine.getMoa());
        customAddressLineDTO.setStatutMoaUnique(addressLine.getMoaOnly());
        customAddressLineDTO.setGestionStatutMisePaiement(addressLine.getManagementStatePayment());
        return customAddressLineDTO;
    }
}
