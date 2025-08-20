package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.dtov2.flux14v2.SirenFlux14v2DTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.mapper.SirenFlux14v2Mapper;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.repository.SirenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing Siren in Flux14v2.
 */
@Service
@Transactional
public class SirenFlux14v2ServiceImpl implements SirenFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(SirenFlux14v2ServiceImpl.class);

    private final SirenRepository sirenRepository;
    private final SirenFlux14v2Mapper mapper;

    public SirenFlux14v2ServiceImpl(SirenRepository sirenRepository, SirenFlux14v2Mapper mapper) {
        this.sirenRepository = sirenRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public void putSiren(SirenPutRequest sirenPutRequest) {
        log.debug("Request to process Siren from Flux14v2 : {}", sirenPutRequest);

        // Convert request to DTO
        SirenFlux14v2DTO dto = mapper.toDTO(sirenPutRequest);

        // Handle different motifs
        if (dto.getMotif() == null) {
            throw new AnnuaireException(
                "Le motif ne peut pas être nul",
                "Siren",
                "MOTIF_CANNOT_BE_NULL",
                Status.BAD_REQUEST
            );
        }

        switch (dto.getMotif()) {
            case C:
            case P:
                // Create or Update
                saveSiren(dto);
                break;
            case S:
                // Delete
                deleteSiren(dto.getIdInstance());
                break;
            default:
                throw new AnnuaireException(
                    "Le motif ne peut pas être nul",
                    "Siren",
                    "MOTIF_CANNOT_BE_NULL",
                    Status.BAD_REQUEST
                );
        }

        log.info("Siren processing completed for instance {}", dto.getIdInstance());
    }

    /**
     * Save or update a Siren entity
     */
    private void saveSiren(SirenFlux14v2DTO dto) {
        // Create or find existing entity
        Siren siren = sirenRepository.findById(dto.getIdInstance())
                .orElse(new Siren());

        // Convert DTO to entity and save
        siren = mapper.toEntity(dto);
        siren.setInstanceID(dto.getIdInstance()); // Ensure ID is set for update

        sirenRepository.save(siren);
        log.debug("Saved Siren entity: {}", siren);
    }

    /**
     * Delete a Siren entity
     */
    private void deleteSiren(Long idInstance) {
        if (sirenRepository.existsById(idInstance)) {
            sirenRepository.deleteById(idInstance);
            log.debug("Deleted Siren with ID: {}", idInstance);
        } else {
            log.warn("Attempted to delete non-existent Siren with ID: {}", idInstance);
        }
    }


}
