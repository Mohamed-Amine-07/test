package com.generix.service.mapper;

import com.generix.domain.References;
import com.generix.service.dto.ReferencesDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link References} and its DTO {@link ReferencesDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReferencesMapper extends EntityMapper<ReferencesDTO, References> {}
