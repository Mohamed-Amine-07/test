package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AddressLine} and its DTO {@link AddressLineDTO}.
 */
@Mapper(componentModel = "spring")
public interface AddressLineMapper extends EntityMapper<AddressLineDTO, AddressLine> {
    @Mapping(target = "pkRoutingCode", source = "pkRoutingCode", qualifiedByName = "routingCodeId")
    @Mapping(target = "fkAddressLineSiren", source = "fkAddressLineSiren", qualifiedByName = "sirenId")
    @Mapping(target = "fkAddressLineSiret", source = "fkAddressLineSiret", qualifiedByName = "siretId")
    AddressLineDTO toDto(AddressLine s);

    @Named("routingCodeId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RoutingCodeDTO toDtoRoutingCodeId(RoutingCode routingCode);

    @Named("sirenId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    SirenDTO toDtoSirenId(Siren siren);

    @Named("siretId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    SiretDTO toDtoSiretId(Siret siret);
}
