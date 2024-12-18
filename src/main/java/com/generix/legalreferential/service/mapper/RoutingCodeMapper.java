package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * Mapper for the entity {@link RoutingCode} and its DTO {@link RoutingCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RoutingCodeMapper extends EntityMapper<RoutingCodeDTO, RoutingCode> {
    @Override
    @Mapping(target = "fkRoutingCodeSiret", source = "fkRoutingCodeSiret", qualifiedByName = "siretId")
    RoutingCodeDTO toDto(RoutingCode s);



    @Named("siretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    @Mapping(target = "siret", source = "siret")
    SiretDTO toDtoSiretId(Siret siret);
}
