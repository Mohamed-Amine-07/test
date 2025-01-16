package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.repository.PlatformRepository;
import com.generix.legalreferential.service.PlatformFlux14Service;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.PlatformFlux14DTO;
import com.generix.legalreferential.service.mapper.PlatformFlux14Mapper;
import com.generix.legalreferential.service.mapper.PlatformMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Platform}.
 */
@Service
@Transactional
public class PlatformFlux14ServiceImpl implements PlatformFlux14Service {

    private final Logger log = LoggerFactory.getLogger(PlatformFlux14ServiceImpl.class);

    private final PlatformRepository platformRepository;

    private final PlatformFlux14Mapper platformFlux14Mapper;

    public PlatformFlux14ServiceImpl(PlatformRepository platformRepository, PlatformFlux14Mapper platformFlux14Mapper) {
        this.platformRepository = platformRepository;
        this.platformFlux14Mapper = platformFlux14Mapper;
    }

    @Override
    public PlatformFlux14DTO updatePlatformFlux14(PlatformFlux14DTO platformFlux14DTO) {
        log.debug("Request to update Platform with data from ppf: {}", platformFlux14DTO);
        Platform platform = platformFlux14Mapper.toEntityFromPpf(platformFlux14DTO);
        platform = platformRepository.save(platform);
        return platformFlux14Mapper.toDtoFromPpf(platform);
    }
}
