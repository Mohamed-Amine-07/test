package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RoutingCode} and its DTO {@link RoutingCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RoutingCodeMapper extends EntityMapper<RoutingCodeDTO, RoutingCode> {
    @Mapping(target = "fkRoutingCodeSiret", source = "fkRoutingCodeSiret", qualifiedByName = "siretId")
    RoutingCodeDTO toDto(RoutingCode s);

    @Named("siretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    SiretDTO toDtoSiretId(Siret siret);
}
