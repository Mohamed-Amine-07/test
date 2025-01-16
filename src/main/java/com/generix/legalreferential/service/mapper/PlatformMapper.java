package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.service.dto.PlatformDTO;
import org.mapstruct.Mapper;

/**
 * Mapper for the entity {@link Platform} and its DTO {@link PlatformDTO}.
 */
@Mapper(componentModel = "spring")
public interface PlatformMapper extends EntityMapper<PlatformDTO, Platform> {}
