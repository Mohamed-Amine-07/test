package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.User;
import com.generix.legalreferential.service.dto.AdminUserDTO;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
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
            CustomAddressLineDTO customAddressLineDTO = new CustomAddressLineDTO();
            customAddressLineDTO.setAddressLineId(addressLine.getAddressLineId());
            if (null != addressLine.getFkAddressLineSiren()) {
                customAddressLineDTO.setCompanyName(addressLine.getFkAddressLineSiren().getCompanyName());
                customAddressLineDTO.setSirenNum(addressLine.getFkAddressLineSiren().getSirenNum());
            } else if (null != addressLine.getFkAddressLineSiret()) {
                customAddressLineDTO.setSiretNum(addressLine.getFkAddressLineSiret().getSiretNum());
                customAddressLineDTO.setCompanyName(addressLine.getFkAddressLineSiret().getFkSiretSiren().getCompanyName());
                customAddressLineDTO.setSirenNum(addressLine.getFkAddressLineSiret().getFkSiretSiren().getSirenNum());
            } else if (null != addressLine.getPkRoutingCode() && null != addressLine.getPkRoutingCode().getFkRoutingCodeSiret()) {
                customAddressLineDTO.setSiretNum(addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getSiretNum());
                customAddressLineDTO.setCompanyName(
                    addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getFkSiretSiren().getCompanyName()
                );
                customAddressLineDTO.setSirenNum(addressLine.getPkRoutingCode().getFkRoutingCodeSiret().getFkSiretSiren().getSirenNum());
            }
            return customAddressLineDTO;
        }
    }
}
