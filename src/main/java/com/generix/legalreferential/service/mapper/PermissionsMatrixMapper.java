package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.domain.PermissionsMatrix;
import com.generix.legalreferential.service.dto.PermissionsMatrixDTO;
import org.mapstruct.Mapper;

/**
 * Mapper for the entity {@link PermissionsMatrix} and its DTO {@link PermissionsMatrixDTO}.
 */
@Mapper(componentModel = "spring")
public interface PermissionsMatrixMapper extends EntityMapper<PermissionsMatrixDTO, PermissionsMatrix> {}
