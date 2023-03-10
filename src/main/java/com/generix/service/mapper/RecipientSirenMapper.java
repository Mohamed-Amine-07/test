package com.generix.service.mapper;

import com.generix.domain.RecipientSiren;
import com.generix.service.dto.RecipientSirenDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RecipientSiren} and its DTO {@link RecipientSirenDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecipientSirenMapper extends EntityMapper<RecipientSirenDTO, RecipientSiren> {}
