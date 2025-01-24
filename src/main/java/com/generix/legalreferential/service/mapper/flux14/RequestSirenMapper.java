package com.generix.legalreferential.service.mapper.flux14;

import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper for mapping {@link RequestFlux14SirenDTO} to {@link SirenDTO}.
 */
@Mapper(componentModel = "spring")
public interface RequestSirenMapper {
    @Mapping(source = "idInstance", target = "instanceID")
    @Mapping(source = "statut", target = "status")
    @Mapping(source = "siren", target = "siren")
    @Mapping(source = "raisonSociale", target = "companyName")
    @Mapping(source = "typeEntite", target = "entityType")
    SirenDTO toSirenDTO(RequestFlux14SirenDTO requestFlux14SirenDTO);
}
