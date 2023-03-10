package com.generix.service.mapper;

import com.generix.domain.RecipientSiren;
import com.generix.domain.RecipientSiret;
import com.generix.service.dto.RecipientSirenDTO;
import com.generix.service.dto.RecipientSiretDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RecipientSiret} and its DTO {@link RecipientSiretDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecipientSiretMapper extends EntityMapper<RecipientSiretDTO, RecipientSiret> {
    @Mapping(target = "recipientSiren", source = "recipientSiren", qualifiedByName = "recipientSirenId")
    RecipientSiretDTO toDto(RecipientSiret s);

    @Named("recipientSirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecipientSirenDTO toDtoRecipientSirenId(RecipientSiren recipientSiren);
}
