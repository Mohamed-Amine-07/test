package com.byzaneo.generix.service.mapper;

import com.byzaneo.generix.domain.RecipientRoutingCode;
import com.byzaneo.generix.domain.RecipientSiren;
import com.byzaneo.generix.domain.RecipientSiret;
import com.byzaneo.generix.domain.ReferenceDetails;
import com.byzaneo.generix.service.dto.RecipientRoutingCodeDTO;
import com.byzaneo.generix.service.dto.RecipientSirenDTO;
import com.byzaneo.generix.service.dto.RecipientSiretDTO;
import com.byzaneo.generix.service.dto.ReferenceDetailsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReferenceDetails} and its DTO {@link ReferenceDetailsDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReferenceDetailsMapper extends EntityMapper<ReferenceDetailsDTO, ReferenceDetails> {
    @Mapping(target = "recipientSiren", source = "recipientSiren", qualifiedByName = "recipientSirenId")
    @Mapping(target = "recipientSiret", source = "recipientSiret", qualifiedByName = "recipientSiretId")
    @Mapping(target = "recipientRoutingCode", source = "recipientRoutingCode", qualifiedByName = "recipientRoutingCodeId")
    ReferenceDetailsDTO toDto(ReferenceDetails s);

    @Named("recipientSirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSirenDTO toDtoRecipientSirenId(RecipientSiren recipientSiren);

    @Named("recipientSiretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSiretDTO toDtoRecipientSiretId(RecipientSiret recipientSiret);

    @Named("recipientRoutingCodeId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientRoutingCodeDTO toDtoRecipientRoutingCodeId(RecipientRoutingCode recipientRoutingCode);
}
