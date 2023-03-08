package com.byzaneo.generix.service.mapper;

import com.byzaneo.generix.domain.RecipientRoutingCode;
import com.byzaneo.generix.domain.RecipientSiret;
import com.byzaneo.generix.service.dto.RecipientRoutingCodeDTO;
import com.byzaneo.generix.service.dto.RecipientSiretDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RecipientRoutingCode} and its DTO {@link RecipientRoutingCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecipientRoutingCodeMapper extends EntityMapper<RecipientRoutingCodeDTO, RecipientRoutingCode> {
    @Mapping(target = "recipientSiret", source = "recipientSiret", qualifiedByName = "recipientSiretId")
    RecipientRoutingCodeDTO toDto(RecipientRoutingCode s);

    @Named("recipientSiretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSiretDTO toDtoRecipientSiretId(RecipientSiret recipientSiret);
}
