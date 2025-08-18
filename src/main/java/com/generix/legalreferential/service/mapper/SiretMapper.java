package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.service.dto.*;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Siret} and its DTO {@link SiretDTO}.
 */
@Mapper(componentModel = "spring")
public interface SiretMapper extends EntityMapper<SiretDTO, Siret> {
    @Override
    @Mapping(target = "fkSiretSiren", source = "fkSiretSiren", qualifiedByName = "sirenId")
    SiretDTO toDto(Siret s);

    @Named("sirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    @Mapping(target = "siren", source = "siren")
    SirenDTO toDtoSirenId(Siren siren);
}
