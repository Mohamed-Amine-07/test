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
import org.springframework.util.StringUtils;
import org.zalando.problem.Status;

import java.util.Optional;

import java.util.regex.Pattern;

/**
 * Service Implementation for managing Siren in Flux14v2.
 */
@Service
@Transactional
public class SirenFlux14v2ServiceImpl implements SirenFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(SirenFlux14v2ServiceImpl.class);

    private static final Pattern SIREN_PATTERN = Pattern.compile("^[0-9]{9}$");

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

        // Validate all mandatory fields regardless of motif (as per schema requirements)
        validateSirenRequest(dto);

        switch (dto.getMotif()) {
            case C:
            case P:
                // Create or Update - additional uniqueness validation
                validateSirenUniqueness(dto);
                saveSiren(dto);
                break;
            case S:
                // Delete - try both idInstance and SIREN number
                deleteSiren(dto.getIdInstance(), dto.getSiren());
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
     * Validate all mandatory SIREN request fields as per schema requirements
     * Performance optimized: fail fast on cheaper validations first
     */
    private void validateSirenRequest(SirenFlux14v2DTO dto) {
        // Fast null checks first - all fields are mandatory per schema
        if (dto.getSiren() == null) {
            throw new AnnuaireException(
                "Le SIREN ne peut pas être nul",
                "Siren",
                "SIREN_NULL",
                Status.BAD_REQUEST
            );
        }

        if (dto.getRaisonSociale() == null) {
            throw new AnnuaireException(
                "La raison sociale ne peut pas être nulle",
                "Siren",
                "COMPANY_NAME_NULL",
                Status.BAD_REQUEST
            );
        }

        if (dto.getStatut() == null) {
            throw new AnnuaireException(
                "Le statut ne peut pas être nul",
                "Siren",
                "STATUT_NULL",
                Status.BAD_REQUEST
            );
        }

        if (dto.getTypeEntite() == null) {
            throw new AnnuaireException(
                "Le type d'entité ne peut pas être nul",
                "Siren",
                "TYPE_ENTITE_NULL",
                Status.BAD_REQUEST
            );
        }

        if (dto.getDiffusible() == null) {
            throw new AnnuaireException(
                "Le statut de diffusion ne peut pas être nul",
                "Siren",
                "DIFFUSIBLE_NULL",
                Status.BAD_REQUEST
            );
        }

        // Length check before regex (cheaper operation)
        String siren = dto.getSiren();
        if (siren.length() != 9) {
            throw new AnnuaireException(
                "Le SIREN doit contenir exactement 9 chiffres",
                "Siren",
                "INVALID_SIREN_LENGTH",
                Status.BAD_REQUEST
            );
        }

        // Use pre-compiled pattern for better performance
        if (!SIREN_PATTERN.matcher(siren).matches()) {
            throw new AnnuaireException(
                "Le SIREN doit contenir uniquement des chiffres",
                "Siren",
                "INVALID_SIREN_FORMAT",
                Status.BAD_REQUEST
            );
        }

        // Validate company name is not empty (using StringUtils for better performance)
        if (!StringUtils.hasText(dto.getRaisonSociale())) {
            throw new AnnuaireException(
                "La raison sociale ne peut pas être vide",
                "Siren",
                "EMPTY_COMPANY_NAME",
                Status.BAD_REQUEST
            );
        }
    }

    /**
     * Validate SIREN uniqueness constraints
     */
    private void validateSirenUniqueness(SirenFlux14v2DTO dto) {
        // Check if the same SIREN exists with a different instance ID
        if (sirenRepository.existsBySirenAndInstanceIdNot(dto.getSiren(), dto.getIdInstance())) {
            throw new AnnuaireException(
                String.format("Le SIREN '%s' existe déjà avec un autre identifiant d'instance", dto.getSiren()),
                "Siren",
                "SIREN_ALREADY_EXISTS_WITH_DIFFERENT_INSTANCE",
                Status.CONFLICT
            );
        }
    }

    /**
     * Save or update a Siren entity
     * Performance optimized: minimizes database calls and object creation
     */
    private void saveSiren(SirenFlux14v2DTO dto) {
        Siren siren = mapper.toEntity(dto);
        siren.setInstanceID(dto.getIdInstance()); // Ensure ID is set for update/create

        // Save directly - JPA will handle insert vs update based on ID presence
        sirenRepository.save(siren);

        if (log.isDebugEnabled()) {
            log.debug("Saved Siren entity with ID: {}", siren.getInstanceID());
        }
    }

    /**
     * Delete a Siren entity by idInstance AND SIREN number (both deletions are always attempted)
     */
    private void deleteSiren(Long idInstance, String sirenNumber) {
        boolean deletedById = false;
        boolean deletedBySiren = false;

        // Always try deletion by idInstance
        if (sirenRepository.existsById(idInstance)) {
            sirenRepository.deleteById(idInstance);
            log.debug("Deleted Siren with ID: {}", idInstance);
            deletedById = true;
        } else {
            log.debug("Siren with ID {} not found", idInstance);
        }

        // Always try deletion by SIREN number (independent of idInstance result)
        if (sirenNumber != null) {
            Optional<Siren> sirenBySiren = sirenRepository.findBySiren(sirenNumber);
            if (sirenBySiren.isPresent()) {
                sirenRepository.deleteById(sirenBySiren.orElseThrow().getInstanceID());
                log.debug("Deleted Siren with SIREN number: {}", sirenNumber);
                deletedBySiren = true;
            } else {
                log.debug("Siren with SIREN number {} not found", sirenNumber);
            }
        }

        if (!deletedById && !deletedBySiren) {
            log.warn("No Siren found to delete with ID: {} and SIREN: {}", idInstance, sirenNumber);
        } else {
            log.info("Siren deletion completed - By ID: {}, By SIREN: {}", deletedById, deletedBySiren);
        }
    }


}
