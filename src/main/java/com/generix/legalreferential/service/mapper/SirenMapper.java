package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.service.dto.SirenDTO;
import org.mapstruct.Mapper;

/**
 * Mapper for the entity {@link Siren} and its DTO {@link SirenDTO}.
 */
@Mapper(componentModel = "spring")
public interface SirenMapper extends EntityMapper<SirenDTO, Siren> {}
