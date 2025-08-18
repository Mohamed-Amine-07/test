package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.service.dto.*;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RoutingCode} and its DTO {@link RoutingCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RoutingCodeMapper extends EntityMapper<RoutingCodeDTO, RoutingCode> {
    @Override
    @Mapping(target = "fkRoutingCodeSiret", source = "fkRoutingCodeSiret", qualifiedByName = "siretId")
    RoutingCodeDTO toDto(RoutingCode s);

    @Override
    RoutingCode toEntity(RoutingCodeDTO dto);

    @Named("siretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    @Mapping(target = "siret", source = "siret")
    SiretDTO toDtoSiretId(Siret siret);
}
