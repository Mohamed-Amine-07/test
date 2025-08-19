package com.generix.legalreferential.servicev2.flux14v2;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.service.dto.custom.flux14.v1.TypeEntiteDestinataireFlux14DTO;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.version.SirenService;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.repository.SirenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing Siren in Flux14v2.
 */
@Service
@Transactional
public class SirenFlux14v2ServiceImpl implements SirenFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(SirenFlux14v2ServiceImpl.class);

    private final SirenService sirenService;
    private final SirenRepository sirenRepository;

    public SirenFlux14v2ServiceImpl(@Qualifier("sirenServiceImpl") SirenService sirenService,
                                    SirenRepository sirenRepository) {
        this.sirenService = sirenService;
        this.sirenRepository = sirenRepository;
    }

    @Override
    public void putSiren(SirenPutRequest sirenPutRequest) throws InvalidFormatException {
        log.debug("Request to process Siren from Flux14v2 : {}", sirenPutRequest);

        log.info("Processing Siren update for instance {} with SIREN {}",
                sirenPutRequest.getIdInstance(), sirenPutRequest.getSiren());

        // Convert Flux14v2 DTO to the format expected by v1 business logic
        RequestFlux14SirenDTO requestFlux14SirenDTO = mapToRequestFlux14SirenDTO(sirenPutRequest);

        // For v2, handle diffusible field directly with entity persistence
        handleSirenV2WithDiffusible(requestFlux14SirenDTO);

        log.info("Siren processing completed for instance {}", sirenPutRequest.getIdInstance());
    }

    /**
     * Maps SirenPutRequest (v2) to RequestFlux14SirenDTO for v1 business logic
     */
    private RequestFlux14SirenDTO mapToRequestFlux14SirenDTO(SirenPutRequest request) throws InvalidFormatException {
        RequestFlux14SirenDTO dto = new RequestFlux14SirenDTO();

        // Map instanceId (Integer to Long)
        if (request.getIdInstance() != null) {
            dto.setIdInstance(request.getIdInstance().longValue());
        }

        dto.setSiren(request.getSiren());
        dto.setRaisonSociale(request.getRaisonSociale());

        // Map status enum (flux14v2.Statut to domain.enumeration.Statut)
        // Provide default value if null since entity requires non-null status
        if (request.getStatut() != null) {
            dto.setStatut(Statut.fromValue(request.getStatut()));
        } else {
            dto.setStatut(Statut.A); // Default to Active status
        }

        // Map entity type enum (String to TypeEntiteDestinataireFlux14DTO)
        // Provide default value if null since entity requires non-null entityType
        if (request.getTypeEntite() != null) {
            dto.setTypeEntite(mapTypeEntite(request.getTypeEntite()));
        } else {
            dto.setTypeEntite(TypeEntiteDestinataireFlux14DTO.P); // Default to Public entity type
        }

        // Map motif from request (v2 API does have motif field)
        if (request.getMotif() != null) {
            dto.setMotif(Motif.fromValue(request.getMotif()));
        } else {
            dto.setMotif(Motif.C); // Default to Create/Update if null
        }

        // Map diffusible field (v2 feature) - IMPORTANT: This was missing!
        if (request.getDiffusible() != null) {
            dto.setDiffusible(mapDiffusible(request.getDiffusible()));
        }

        return dto;
    }

    /**
     * Maps String typeEntite to TypeEntiteDestinataireFlux14DTO
     */
    private TypeEntiteDestinataireFlux14DTO mapTypeEntite(String typeEntite) {
        if (typeEntite == null) return TypeEntiteDestinataireFlux14DTO.P; // Default to Public
        switch (typeEntite.toUpperCase()) {
            case "P":
                return TypeEntiteDestinataireFlux14DTO.P;
            case "A":
                return TypeEntiteDestinataireFlux14DTO.A;
            default:
                throw new IllegalArgumentException("Unknown typeEntite: " + typeEntite);
        }
    }

    /**
     * Handle SIREN v2 operations with diffusible support
     */
    private void handleSirenV2WithDiffusible(RequestFlux14SirenDTO requestFlux14SirenDTO) throws InvalidFormatException {
        switch (requestFlux14SirenDTO.getMotif()) {
            case C:
            case P:
                // Create or Update - persist with diffusible
                saveSirenWithDiffusible(requestFlux14SirenDTO);
                break;
            case S:
                // Delete - use existing v1 logic
                sirenService.updateSirenFromFlux14(requestFlux14SirenDTO);
                break;
            default:
                throw new InvalidFormatException(null,"Invalid Motif: " , requestFlux14SirenDTO.getMotif(),Motif.class);
        }
    }

    /**
     * Save SIREN entity with diffusible support
     */
    private void saveSirenWithDiffusible(RequestFlux14SirenDTO requestFlux14SirenDTO) {
        // Create or find existing entity
        Siren siren = sirenRepository.findById(requestFlux14SirenDTO.getIdInstance())
                .orElse(new Siren());

        // Map all fields
        siren.setInstanceID(requestFlux14SirenDTO.getIdInstance());
        siren.setSiren(requestFlux14SirenDTO.getSiren());
        siren.setCompanyName(requestFlux14SirenDTO.getRaisonSociale());
        siren.setEntityType(mapTypeEntiteToEntity(requestFlux14SirenDTO.getTypeEntite()));
        siren.setStatus(requestFlux14SirenDTO.getStatut());

        // Map diffusible field (v2 feature)
        if (requestFlux14SirenDTO.getDiffusible() != null) {
            siren.setDiffusible(requestFlux14SirenDTO.getDiffusible());
        } else {
            siren.setDiffusible(StatutDiffusion.O); // Default value
        }

        // Save entity
        sirenRepository.save(siren);
    }

    /**
     * Maps TypeEntiteDestinataireFlux14DTO to TypeEntiteDestinataire entity enum
     */
    private TypeEntiteDestinataire mapTypeEntiteToEntity(TypeEntiteDestinataireFlux14DTO typeEntite) {
        if (typeEntite == null) return TypeEntiteDestinataire.PUBLIQUE; // Default
        switch (typeEntite) {
            case P:
                return TypeEntiteDestinataire.PUBLIQUE;
            case A:
                return TypeEntiteDestinataire.ASSUJETTI;
            default:
                throw new IllegalArgumentException("Unknown typeEntite: " + typeEntite);
        }
    }

    /**
     * Maps String diffusible to StatutDiffusion
     */
    private StatutDiffusion mapDiffusible(String diffusible) throws InvalidFormatException {
        if (diffusible == null) return null;
        switch (diffusible.toUpperCase()) {
            case "O":
                return StatutDiffusion.O;
            case "P":
                return StatutDiffusion.P;
            case "M":
                return StatutDiffusion.M;
            default:
                throw new InvalidFormatException(null,"Unknown diffusible: " , diffusible,StatutDiffusion.class);
        }
    }
}
