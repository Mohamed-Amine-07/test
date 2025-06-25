package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.repository.PlatformRepository;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14PlatformDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.PlatformMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestPlatformMapper;
import java.util.List;
import java.util.Objects;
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
    private SirenService sirenService;
    private final PlatformRepository platformRepository;

    private final PlatformMapper platformMapper;

    private final AddressLineRepository addressLineRepository;

    private final RequestPlatformMapper requestPlatformMapper;

    public PlatformServiceImpl(
        PlatformRepository platformRepository,
        PlatformMapper platformMapper,
        SirenService sirenService,
        AddressLineRepository addressLineRepository,
        RequestPlatformMapper platformFlux14Mapper
    ) {
        this.platformRepository = platformRepository;
        this.platformMapper = platformMapper;
        this.sirenService = sirenService;
        this.addressLineRepository = addressLineRepository;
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

    public void validatePlatformPayload(String sirenValue) {
        if (sirenValue != null) {
            sirenService
                .findLatestActiveSiren(sirenValue)
                .orElseThrow(() -> new AnnuaireException("siren non trouvé", "Siren", "sirenNotFound", Status.BAD_REQUEST));
        }
    }

    private void checkExisitingPlatformWithInstanceID(RequestFlux14PlatformDTO requestFlux14PlatformDTO) {
        PlatformDTO existingPlatformDTO = this.findOne(requestFlux14PlatformDTO.getIdInstance()).orElse(null);
        if (
            Objects.nonNull(existingPlatformDTO) &&
            !existingPlatformDTO.getPlatformMatricule().equals(requestFlux14PlatformDTO.getMatriculePlateforme())
        ) {
            throw new AnnuaireException(
                "Instance id est déja lié a une autre Platform",
                "Platform",
                "PlatformAlreadyExists",
                Status.UNPROCESSABLE_ENTITY
            );
        }
    }

    @Override
    public RequestFlux14PlatformDTO updatePlatformFlux14(RequestFlux14PlatformDTO requestFlux14PlatformDTO) {
        log.debug("Request to update Platform with data from ppf: {}", requestFlux14PlatformDTO);
        validatePlatformPayload(requestFlux14PlatformDTO.getSirenPlateforme());
        checkExisitingPlatformWithInstanceID(requestFlux14PlatformDTO);
        PlatformDTO platformDTO = requestPlatformMapper.getPlatformDto(requestFlux14PlatformDTO);
        if (platformDTO.getPlatformType() == null || platformDTO.getPlatformType().trim().isEmpty()) {
            throw new AnnuaireException(
                "typePlateforme must not be null or empty",
                "Platform",
                "typePlateformeMustNotBeEmpty",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        Motif motif = requestFlux14PlatformDTO.getMotif();

        switch (motif) {
            case C:
            case P:
                requestFlux14PlatformDTO = handleCreateOrUpdatePlatform(platformDTO);
                requestFlux14PlatformDTO.setMotif(motif);
                return requestFlux14PlatformDTO;
            case S:
                handlePlatformDeletion(platformDTO);
                return null;
            default:
                throw new AnnuaireException("Invalid Motif", "PLATFORM", "invalid_motif", Status.UNPROCESSABLE_ENTITY);
        }
    }

    public void checkExistingPlatform(PlatformDTO platformDTO) {
        Optional<PlatformDTO> existingOpt = findByMatricule(platformDTO.getPlatformMatricule());

        save(platformDTO);

        existingOpt
            .filter(existing -> !Objects.equals(existing.getInstanceID(), platformDTO.getInstanceID()))
            .ifPresent(existing -> {
                updateRelatedAddressLinesWithPlatform(existing.getInstanceID(), platformDTO);
                Platform existingPlatformEntity = platformMapper.toEntity(existing);
                existingPlatformEntity.setPkAddressLines(null);
                platformRepository.save(existingPlatformEntity);
                delete(existing.getInstanceID());
            });
    }

    private RequestFlux14PlatformDTO handleCreateOrUpdatePlatform(PlatformDTO platformDTO) {
        checkExistingPlatform(platformDTO);
        Platform savedPlatform = platformMapper.toEntity(platformDTO);
        return requestPlatformMapper.toPlatformDTO(savedPlatform);
    }

    private void handlePlatformDeletion(PlatformDTO platformDTO) {
        this.findByMatricule(platformDTO.getPlatformMatricule()).ifPresentOrElse(
                existing -> {
                    delete(existing.getInstanceID());
                    log.info("Platform deleted successfully with ID: {}", existing.getInstanceID());
                },
                () -> {
                    throw new AnnuaireException("Platform not found", "PLATFORM", "not_found", Status.NOT_FOUND);
                }
            );
    }

    private void updateRelatedAddressLinesWithPlatform(Long instanceID, PlatformDTO platformDTO) {
        Platform platform = this.platformMapper.toEntity(platformDTO);
        List<AddressLine> addressLines = addressLineRepository.findByFkAddressLinePlatformInstanceID(instanceID);
        addressLines.forEach(addressLine -> addressLine.setFkAddressLinePlatform(platform));
        addressLineRepository.saveAll(addressLines);
    }
}
