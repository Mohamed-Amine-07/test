package com.generix.service.mapper;

import com.generix.domain.RecipientRoutingCode;
import com.generix.domain.RecipientSiren;
import com.generix.domain.RecipientSiret;
import com.generix.domain.ReferenceDetails;
import com.generix.service.dto.RecipientRoutingCodeDTO;
import com.generix.service.dto.RecipientSirenDTO;
import com.generix.service.dto.RecipientSiretDTO;
import com.generix.service.dto.ReferenceDetailsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReferenceDetails} and its DTO {@link ReferenceDetailsDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReferenceDetailsMapper extends EntityMapper<ReferenceDetailsDTO, ReferenceDetails> {
    @Mapping(target = "recipientRoutingCode", source = "recipientRoutingCode", qualifiedByName = "recipientRoutingCodeId")
    @Mapping(target = "recipientSirenDetails", source = "recipientSirenDetails", qualifiedByName = "recipientSirenId")
    @Mapping(target = "recipientSiretDetails", source = "recipientSiretDetails", qualifiedByName = "recipientSiretId")
    ReferenceDetailsDTO toDto(ReferenceDetails s);

    @Named("recipientRoutingCodeId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientRoutingCodeDTO toDtoRecipientRoutingCodeId(RecipientRoutingCode recipientRoutingCode);

    @Named("recipientSirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSirenDTO toDtoRecipientSirenId(RecipientSiren recipientSiren);

    @Named("recipientSiretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSiretDTO toDtoRecipientSiretId(RecipientSiret recipientSiret);
}
