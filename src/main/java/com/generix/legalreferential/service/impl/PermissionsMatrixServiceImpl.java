package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.PermissionsMatrix;
import com.generix.legalreferential.repository.PermissionsMatrixRepository;
import com.generix.legalreferential.service.PermissionsMatrixService;
import com.generix.legalreferential.service.dto.PermissionsMatrixDTO;
import com.generix.legalreferential.service.mapper.PermissionsMatrixMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PermissionsMatrixServiceImpl implements PermissionsMatrixService {

    private final Logger log = LoggerFactory.getLogger(PermissionsMatrixServiceImpl.class);

    private final PermissionsMatrixRepository permissionsMatrixRepository;

    private final PermissionsMatrixMapper permissionsMatrixMapper;

    public PermissionsMatrixServiceImpl(
        PermissionsMatrixRepository permissionsMatrixRepository,
        PermissionsMatrixMapper permissionsMatrixMapper
    ) {
        this.permissionsMatrixRepository = permissionsMatrixRepository;
        this.permissionsMatrixMapper = permissionsMatrixMapper;
    }

    @Override
    public PermissionsMatrixDTO save(PermissionsMatrixDTO permissionsMatrixDTO) {
        log.debug("Request to save PermissionsMatrix: {}", permissionsMatrixDTO);
        PermissionsMatrix permissionsMatrix = permissionsMatrixMapper.toEntity(permissionsMatrixDTO);
        permissionsMatrix = permissionsMatrixRepository.save(permissionsMatrix);
        return permissionsMatrixMapper.toDto(permissionsMatrix);
    }

    @Override
    public PermissionsMatrixDTO update(PermissionsMatrixDTO permissionsMatrixDTO) {
        log.debug("Request to update PermissionsMatrix : {}", permissionsMatrixDTO);
        PermissionsMatrix permissionsMatrix = permissionsMatrixMapper.toEntity(permissionsMatrixDTO);
        permissionsMatrix = permissionsMatrixRepository.save(permissionsMatrix);
        return permissionsMatrixMapper.toDto(permissionsMatrix);
    }

    @Override
    public Optional<PermissionsMatrixDTO> partialUpdate(PermissionsMatrixDTO permissionsMatrixDTO) {
        log.debug("Request to partially update PermissionsMatrix : {}", permissionsMatrixDTO);

        return permissionsMatrixRepository
            .findById(permissionsMatrixDTO.getId())
            .map(existingPermissionMatrix -> {
                permissionsMatrixMapper.partialUpdate(existingPermissionMatrix, permissionsMatrixDTO);

                return existingPermissionMatrix;
            })
            .map(permissionsMatrixRepository::save)
            .map(permissionsMatrixMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PermissionsMatrixDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PermissionsMatrix : ");
        return permissionsMatrixRepository.findAll(pageable).map(permissionsMatrixMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PermissionsMatrixDTO> findOne(Long id) {
        log.debug("Request to get PermissionsMatrix : {}", id);
        return permissionsMatrixRepository.findById(id).map(permissionsMatrixMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete PermissionsMatrix : {}", id);
        permissionsMatrixRepository.deleteById(id);
    }
}
