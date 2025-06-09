package com.generix.legalreferential.service.mapper.flux14;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14PlatformDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper for the entity {@link Platform} and its DTO {@link PlatformDTO}.
 */
@Mapper(componentModel = "spring")
public interface RequestPlatformMapper {
    @Mapping(source = "instanceID", target = "idInstance")
    @Mapping(source = "platformStatus", target = "statut")
    @Mapping(source = "platformType", target = "typePlateforme")
    @Mapping(source = "platformMatricule", target = "matriculePlateforme")
    @Mapping(source = "platformSiren", target = "sirenPlateforme")
    @Mapping(source = "platformCompanyName", target = "raisonSociale")
    @Mapping(source = "platformCommercialName", target = "appellationCommerciale")
    @Mapping(source = "platformContactOrUrl", target = "contactPlateforme")
    @Mapping(source = "registrationBeginDate", target = "dateDebutImmatriculation", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "registrationEndDate", target = "dateFinImmatriculation", dateFormat = "yyyy-MM-dd")
    RequestFlux14PlatformDTO toPlatformDTO(Platform entity);

    @Mapping(source = "idInstance", target = "instanceID")
    @Mapping(source = "statut", target = "platformStatus")
    @Mapping(source = "typePlateforme", target = "platformType")
    @Mapping(source = "matriculePlateforme", target = "platformMatricule")
    @Mapping(source = "sirenPlateforme", target = "platformSiren")
    @Mapping(source = "raisonSociale", target = "platformCompanyName")
    @Mapping(source = "appellationCommerciale", target = "platformCommercialName")
    @Mapping(source = "contactPlateforme", target = "platformContactOrUrl")
    @Mapping(source = "dateDebutImmatriculation", target = "registrationBeginDate", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "dateFinImmatriculation", target = "registrationEndDate", dateFormat = "yyyy-MM-dd")
    Platform toPlatform(RequestFlux14PlatformDTO dto);

    @Mapping(source = "idInstance", target = "instanceID")
    @Mapping(source = "statut", target = "platformStatus")
    @Mapping(source = "typePlateforme", target = "platformType")
    @Mapping(source = "matriculePlateforme", target = "platformMatricule")
    @Mapping(source = "sirenPlateforme", target = "platformSiren")
    @Mapping(source = "raisonSociale", target = "platformCompanyName")
    @Mapping(source = "appellationCommerciale", target = "platformCommercialName")
    @Mapping(source = "contactPlateforme", target = "platformContactOrUrl")
    @Mapping(source = "dateDebutImmatriculation", target = "registrationBeginDate", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "dateFinImmatriculation", target = "registrationEndDate", dateFormat = "yyyy-MM-dd")
    PlatformDTO getPlatformDto(RequestFlux14PlatformDTO dto);
}
