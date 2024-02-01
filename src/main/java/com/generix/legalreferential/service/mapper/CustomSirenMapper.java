package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.service.dto.custom.CustomSirenDTO;
import org.springframework.stereotype.Service;

/**
 * Mapper for the entity {@link Siren} and its DTO called {@link CustomSirenDTO}.
 * <p>
 * Normal mappers are generated using MapStruct, this one is hand-coded as MapStruct support is
 * still in beta, and requires a manual step with an IDE.
 */
@Service
public class CustomSirenMapper {

    public CustomSirenDTO sirenToCustomSirenDTO(Siren siren) {
        if (null != siren) {
            return elaborateCustomSirenDTO(siren);
        } else {
            return null;
        }
    }

    private CustomSirenDTO elaborateCustomSirenDTO(Siren siren) {
        CustomSirenDTO customSirenDTO = new CustomSirenDTO();
        customSirenDTO.setSiren(siren.getSirenNum());
        customSirenDTO.setRaisonSociale(siren.getCompanyName());
        customSirenDTO.setTypeEntite(siren.getEntityType().name());
        return customSirenDTO;
    }
}
