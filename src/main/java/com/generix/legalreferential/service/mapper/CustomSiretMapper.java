package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.custom.CustomSiretDTO;
import org.springframework.stereotype.Service;

/**
 * Mapper for the entity {@link Siret} and its DTO called {@link CustomSiretDTO}.
 * <p>
 * Normal mappers are generated using MapStruct, this one is hand-coded as MapStruct support is
 * still in beta, and requires a manual step with an IDE.
 */
@Service
public class CustomSiretMapper {

    public CustomSiretDTO siretToCustomSiretDTO(Siret siret) {
        if (null != siret) {
            return elaborateCustomSiretDTO(siret);
        } else {
            return null;
        }
    }

    private CustomSiretDTO elaborateCustomSiretDTO(Siret siret) {
        CustomSiretDTO customSiretDTO = new CustomSiretDTO();
        customSiretDTO.setSiret(siret.getSiretNum());
        customSiretDTO.setLibelleAdresse1(siret.getAddressLigne1());
        customSiretDTO.setLibelleAdresse2(siret.getAddressLigne2());
        customSiretDTO.setLibelleAdresse3(siret.getAddressLigne3());
        customSiretDTO.setCodePostal(String.valueOf(siret.getPostalCode()));
        customSiretDTO.setLibelleCommune(siret.getTown());
        customSiretDTO.setLibellePays(siret.getCountry());
        return customSiretDTO;
    }
}
