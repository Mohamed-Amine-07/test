package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.PpfPlatformDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper for the entity {@link Platform} and its DTO {@link PlatformDTO}.
 */
@Mapper(componentModel = "spring")
public interface PlatformMapper extends EntityMapper<PlatformDTO, Platform> {
    @Mapping(source = "instanceID", target = "instanceID")
    @Mapping(source = "platformID", target = "platformID")
    @Mapping(source = "platformType", target = "platformType")
    @Mapping(source = "platformStatus", target = "platformStatus")
    @Mapping(source = "platformMatricule", target = "platformMatricule")
    @Mapping(source = "platformSiren", target = "platformSiren")
    @Mapping(source = "platformCompanyName", target = "platformCompanyName")
    @Mapping(source = "platformCommercialName", target = "platformCommercialName")
    @Mapping(source = "platformContactOrUrl", target = "platformContactOrUrl")
    @Mapping(source = "registrationBeginDate", target = "registrationBeginDate")
    @Mapping(source = "registrationEndDate", target = "registrationEndDate")
    PpfPlatformDTO toDtoFromPpf(Platform entity);

    @Mapping(source = "instanceID", target = "instanceID")
    @Mapping(source = "platformID", target = "platformID")
    @Mapping(source = "platformType", target = "platformType")
    @Mapping(source = "platformStatus", target = "platformStatus")
    @Mapping(source = "platformMatricule", target = "platformMatricule")
    @Mapping(source = "platformSiren", target = "platformSiren")
    @Mapping(source = "platformCompanyName", target = "platformCompanyName")
    @Mapping(source = "platformCommercialName", target = "platformCommercialName")
    @Mapping(source = "platformContactOrUrl", target = "platformContactOrUrl")
    @Mapping(source = "registrationBeginDate", target = "registrationBeginDate")
    @Mapping(source = "registrationEndDate", target = "registrationEndDate")
    Platform toEntityFromPpf(PpfPlatformDTO dto);
}
