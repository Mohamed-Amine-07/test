package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.RoutingCodeInformation;
import com.generix.legalreferential.service.dto.custom.SirenInformation;
import com.generix.legalreferential.service.dto.custom.SiretInformation;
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
        if (null == addressLine) {
            return null;
        } else {
            return elaborateCustomAdresseLine(addressLine);
        }
    }

    private CustomAddressLineDTO elaborateCustomAdresseLine(AddressLine addressLine) {
        CustomAddressLineDTO customAddressLineDTO = initAddressLine(addressLine);
        if (null != addressLine.getFkAddressLineSiren()) {
            SirenInformation siren = initSiren(addressLine.getFkAddressLineSiren());
            customAddressLineDTO.setSiren(siren);
        } else if (null != addressLine.getFkAddressLineSiret()) {
            SiretInformation siret = initSiret(addressLine.getFkAddressLineSiret());
            customAddressLineDTO.setSiret(siret);
            if (null != addressLine.getFkAddressLineSiret().getFkSiretSiren()) {
                SirenInformation siren = initSiren(addressLine.getFkAddressLineSiret().getFkSiretSiren());
                customAddressLineDTO.setSiren(siren);
            }
        } else if (null != addressLine.getPkRoutingCode()) {
            RoutingCodeInformation routingCode = initRoutingCode(addressLine.getPkRoutingCode());
            customAddressLineDTO.setRoutingCode(routingCode);
            if (null != addressLine.getPkRoutingCode().getFkRoutingCodeSiret()) {
                SiretInformation siret = initSiret(addressLine.getPkRoutingCode().getFkRoutingCodeSiret());
                customAddressLineDTO.setSiret(siret);
                if (null != addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getFkSiretSiren()) {
                    SirenInformation siren = initSiren(addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getFkSiretSiren());
                    customAddressLineDTO.setSiren(siren);
                }
            }
        }
        return customAddressLineDTO;
    }

    private RoutingCodeInformation initRoutingCode(RoutingCode routingCodeEntity) {
        RoutingCodeInformation routingCode = new RoutingCodeInformation();
        routingCode.setId(routingCodeEntity.getId());
        routingCode.setLabel(routingCodeEntity.getLabel());
        routingCode.setType(routingCodeEntity.getType());
        return routingCode;
    }

    private SiretInformation initSiret(Siret siretEntity) {
        SiretInformation siret = new SiretInformation();
        siret.setId(siretEntity.getId());
        siret.setSiretNum(siretEntity.getSiretNum());
        siret.setPrincipalEstablishment(siretEntity.getPrincipalEstablishment());
        siret.setLabel(siretEntity.getLabel());
        return siret;
    }

    private SirenInformation initSiren(Siren sirenEntity) {
        SirenInformation siren = new SirenInformation();
        siren.setId(sirenEntity.getId());
        siren.setSirenNum(sirenEntity.getSirenNum());
        siren.setCompanyName(sirenEntity.getCompanyName());
        siren.setEntityType(sirenEntity.getEntityType());
        return siren;
    }

    private static CustomAddressLineDTO initAddressLine(AddressLine addressLine) {
        CustomAddressLineDTO customAddressLineDTO = new CustomAddressLineDTO();
        customAddressLineDTO.setId(addressLine.getId());
        customAddressLineDTO.setAddressLineCode(addressLine.getAddressLineCode());
        customAddressLineDTO.setEntityType(addressLine.getEntityType());
        customAddressLineDTO.setInvoicingLineStatus(addressLine.getInvoicingLineStatus());
        customAddressLineDTO.setManagementLegalEngagement(addressLine.getManagementLegalEngagement());
        customAddressLineDTO.setManagementService(addressLine.getManagementService());
        customAddressLineDTO.setManagementServiceOrLegal(addressLine.getManagementServiceOrLegal());
        customAddressLineDTO.setMoa(addressLine.getMoa());
        customAddressLineDTO.setMoaOnly(addressLine.getMoaOnly());
        customAddressLineDTO.setManagementStatePayment(addressLine.getManagementStatePayment());
        return customAddressLineDTO;
    }
}
