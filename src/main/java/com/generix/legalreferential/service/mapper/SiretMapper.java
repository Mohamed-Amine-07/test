package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Siret} and its DTO {@link SiretDTO}.
 */
@Mapper(componentModel = "spring")
public interface SiretMapper extends EntityMapper<SiretDTO, Siret> {
    @Mapping(target = "fkSiretSiren", source = "fkSiretSiren", qualifiedByName = "sirenId")
    SiretDTO toDto(Siret s);

    @Named("sirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    SirenDTO toDtoSirenId(Siren siren);
}
