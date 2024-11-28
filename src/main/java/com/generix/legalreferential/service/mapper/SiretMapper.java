package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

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
