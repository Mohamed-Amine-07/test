package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.service.dto.*;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AddressLine} and its DTO {@link AddressLineDTO}.
 */
@Mapper(componentModel = "spring")
public interface AddressLineMapper extends EntityMapper<AddressLineDTO, AddressLine> {
    @Override
    @Mapping(target = "fkAddressLineRoutingCode", source = "fkAddressLineRoutingCode", qualifiedByName = "routingCodeId")
    @Mapping(target = "fkAddressLineSiren", source = "fkAddressLineSiren", qualifiedByName = "sirenId")
    @Mapping(target = "fkAddressLineSiret", source = "fkAddressLineSiret", qualifiedByName = "siretId")
    @Mapping(target = "fkAddressLinePlatform", source = "fkAddressLinePlatform", qualifiedByName = "platformId")
    AddressLineDTO toDto(AddressLine s);

    @Named("routingCodeId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    RoutingCodeDTO toDtoRoutingCodeId(RoutingCode routingCode);

    @Named("sirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    SirenDTO toDtoSirenId(Siren siren);

    @Named("siretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    SiretDTO toDtoSiretId(Siret siret);

    @Named("platformId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "instanceID", source = "instanceID")
    PlatformDTO toDtoPlatformId(Platform platform);
}
