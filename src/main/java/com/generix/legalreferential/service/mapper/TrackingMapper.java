package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.domain.Tracking;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.TrackingDTO;
import org.mapstruct.Mapper;

/**
 * Mapper for the entity {@link Tracking} and its DTO {@link TrackingDTO}.
 */
@Mapper(componentModel = "spring")
public interface TrackingMapper extends EntityMapper<TrackingDTO, Tracking> {}
