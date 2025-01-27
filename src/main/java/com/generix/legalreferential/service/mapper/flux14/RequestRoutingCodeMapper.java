package com.generix.legalreferential.service.mapper.flux14;

import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14RoutingCodeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper for mapping {@link RequestFlux14RoutingCodeDTO} to {@link RoutingCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RequestRoutingCodeMapper {
    @Mapping(source = "idInstance", target = "instanceID")
    @Mapping(source = "statut", target = "status")
    //TODO change status to administrativeStatus
    @Mapping(source = "statut", target = "administrativeStatus")
    @Mapping(source = "identifiantRoutage", target = "routingCodeID")
    @Mapping(source = "libelleCodeRoutage", target = "routingCodeLabel")
    @Mapping(source = "typeEtablissement", target = "routingCodeType")
    @Mapping(source = "adresse.ligneAdresse1", target = "addressLine1")
    @Mapping(source = "adresse.ligneAdresse2", target = "addressLine2")
    @Mapping(source = "adresse.ligneAdresse3", target = "addressLine3")
    @Mapping(source = "adresse.localite", target = "addressCity")
    @Mapping(source = "adresse.codePostal", target = "addressPostalCode")
    @Mapping(source = "adresse.subDivisionPays", target = "addressCountrySubdivision")
    @Mapping(source = "adresse.codePays", target = "addressCountryCode")
    @Mapping(source = "gestionEngagementJuridique", target = "legalEngagementManagement")
    RoutingCodeDTO toRoutingCodeDTO(RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO);
}
