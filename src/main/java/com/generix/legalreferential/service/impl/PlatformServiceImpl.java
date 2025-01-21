package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.repository.PlatformRepository;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.custom.flux14.PlatformFlux14DTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.PlatformMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestPlatformMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing {@link Platform}.
 */
@Service
@Transactional
public class PlatformServiceImpl implements PlatformService {

    private final Logger log = LoggerFactory.getLogger(PlatformServiceImpl.class);

    private final PlatformRepository platformRepository;

    private final PlatformMapper platformMapper;

    private final RequestPlatformMapper requestPlatformMapper;

    public PlatformServiceImpl(
        PlatformRepository platformRepository,
        PlatformMapper platformMapper,
        RequestPlatformMapper platformFlux14Mapper
    ) {
        this.platformRepository = platformRepository;
        this.platformMapper = platformMapper;
        this.requestPlatformMapper = platformFlux14Mapper;
    }

    @Override
    public PlatformDTO save(PlatformDTO platformDTO) {
        log.debug("Request to save Platform : {}", platformDTO);
        Platform platform = platformMapper.toEntity(platformDTO);
        platform = platformRepository.save(platform);
        return platformMapper.toDto(platform);
    }

    @Override
    public PlatformDTO update(PlatformDTO platformDTO) {
        log.debug("Request to update Platform : {}", platformDTO);
        Platform platform = platformMapper.toEntity(platformDTO);
        platform = platformRepository.save(platform);
        return platformMapper.toDto(platform);
    }

    @Override
    public Optional<PlatformDTO> partialUpdate(PlatformDTO platformDTO) {
        log.debug("Request to partially update Platform : {}", platformDTO);

        return platformRepository
            .findById(platformDTO.getInstanceID())
            .map(existingPlatform -> {
                platformMapper.partialUpdate(existingPlatform, platformDTO);

                return existingPlatform;
            })
            .map(platformRepository::save)
            .map(platformMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PlatformDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Platforms");
        return platformRepository.findAll(pageable).map(platformMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PlatformDTO> findOne(Long id) {
        log.debug("Request to get Platform : {}", id);
        return platformRepository.findById(id).map(platformMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Platform : {}", id);
        platformRepository.deleteById(id);
    }

    @Override
    public Optional<PlatformDTO> findByMatricule(String matricule) {
        log.debug("Request to get Platform : {}", matricule);
        return platformRepository.findByPlatformMatricule(matricule).map(platformMapper::toDto);
    }

    @Override
    public PlatformFlux14DTO updatePlatformFlux14(PlatformFlux14DTO platformFlux14DTO) {
        log.debug("Request to update Platform with data from ppf: {}", platformFlux14DTO);
        Platform platform = requestPlatformMapper.toPlatform(platformFlux14DTO);

        Motif motif = platformFlux14DTO.getMotif();
        switch (motif) {
            case C:
            case P:
                platformRepository.save(platform);
                return platformFlux14DTO;
            case S:
                delete(platformFlux14DTO.getIdInstance());
                return null; // Return nothing for deletion
            default:
                throw new AnnuaireException("Invalid Motif", "PLATFORM", "invalidmotif", Status.UNPROCESSABLE_ENTITY);
        }
    }
}
