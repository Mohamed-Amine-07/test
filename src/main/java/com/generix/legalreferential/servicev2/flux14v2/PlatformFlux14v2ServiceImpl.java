package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.PlatformPutRequest;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.mapper.flux14v2.RequestPlatformV2Mapper;
import com.generix.legalreferential.service.version.PlatformService;
import com.generix.legalreferential.service.version.SirenService;
import com.generix.legalreferential.service.impl.PlatformServiceImpl;
import com.generix.legalreferential.service.error.AnnuaireException;
import org.zalando.problem.Status;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing Platform in Flux14v2.
 */
@Service
@Transactional
public class PlatformFlux14v2ServiceImpl implements PlatformFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(PlatformFlux14v2ServiceImpl.class);

    private final PlatformService platformService;
    private final SirenService sirenService;
    private final RequestPlatformV2Mapper requestPlatformV2Mapper;

    public PlatformFlux14v2ServiceImpl(
        PlatformService platformService,
        SirenService sirenService,
        RequestPlatformV2Mapper requestPlatformV2Mapper
    ) {
        this.platformService = platformService;
        this.sirenService = sirenService;
        this.requestPlatformV2Mapper = requestPlatformV2Mapper;
    }

    @Override
    public void updatePlatform(PlatformPutRequest platformPutRequest) {
        log.debug("Request to update Platform v2: {}", platformPutRequest);

        // Map v2 DTO to internal DTO
        PlatformDTO platformDTO = requestPlatformV2Mapper.toPlatformDTO(platformPutRequest);

        // Validate platform payload (SIREN validation)
        validatePlatformPayload(platformDTO.getPlatformSiren());

        // Check existing platform with instance ID
        checkExistingPlatformWithInstanceID(platformPutRequest, platformDTO);

        // Validate platform type
        if (platformDTO.getPlatformType() == null || platformDTO.getPlatformType().trim().isEmpty()) {
            throw new AnnuaireException(
                "typePlateforme must not be null or empty",
                "Platform",
                "typePlateformeMustNotBeEmpty",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // Handle different motifs
        Motif motif = requestPlatformV2Mapper.motifToEnum(platformPutRequest.getMotif());
        switch (motif) {
            case C:
            case P:
                handleCreateOrUpdatePlatform(platformDTO);
                break;
            case S:
                handlePlatformDeletion(platformDTO);
                break;
            default:
                throw new AnnuaireException("Invalid Motif", "PLATFORM", "invalid_motif", Status.UNPROCESSABLE_ENTITY);
        }

        log.info("Platform v2 update processed for idInstance: {}", platformPutRequest.getIdInstance().getValue());
    }

    private void validatePlatformPayload(String sirenValue) {
        if (sirenValue != null) {
            // Validate SIREN exists - same pattern as routing code API
            sirenService.findLatestActiveSiren(sirenValue)
                .orElseThrow(() -> new AnnuaireException("SIREN non trouvé", "Platform", "sirenNotFound", Status.NOT_FOUND));
        }
    }

    private void checkExistingPlatformWithInstanceID(PlatformPutRequest request, PlatformDTO platformDTO) {
        platformService.findOne(platformDTO.getInstanceID()).ifPresent(existingPlatform -> {
            if (!existingPlatform.getPlatformMatricule().equals(request.getMatriculePlateforme().getValue())) {
                throw new AnnuaireException(
                    "Instance id est déja lié a une autre Platform",
                    "Platform",
                    "PlatformAlreadyExists",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        });
    }

    private void handleCreateOrUpdatePlatform(PlatformDTO platformDTO) {
        ((PlatformServiceImpl) platformService).checkExistingPlatform(platformDTO);
        log.info("Platform created/updated successfully with ID: {}", platformDTO.getInstanceID());
    }

    private void handlePlatformDeletion(PlatformDTO platformDTO) {
        platformService.findByMatricule(platformDTO.getPlatformMatricule()).ifPresentOrElse(
            existing -> {
                platformService.delete(existing.getInstanceID());
                log.info("Platform deleted successfully with ID: {}", existing.getInstanceID());
            },
            () -> {
                throw new AnnuaireException("Platform not found", "PLATFORM", "not_found", Status.NOT_FOUND);
            }
        );
    }
}
