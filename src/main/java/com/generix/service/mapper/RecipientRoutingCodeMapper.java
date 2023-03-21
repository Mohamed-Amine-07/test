package com.generix.service.mapper;

import com.generix.domain.RecipientRoutingCode;
import com.generix.domain.RecipientSiret;
import com.generix.service.dto.RecipientRoutingCodeDTO;
import com.generix.service.dto.RecipientSiretDTO;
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
