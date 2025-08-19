package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.service.dto.custom.flux14.v1.TypeEntiteDestinataireFlux14DTO;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.version.SirenService;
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

    public SirenFlux14v2ServiceImpl(@Qualifier("sirenServiceImpl") SirenService sirenService) {
        this.sirenService = sirenService;
    }

    @Override
    public void putSiren(SirenPutRequest sirenPutRequest) {
        log.debug("Request to process Siren from Flux14v2 : {}", sirenPutRequest);

        log.info("Processing Siren update for instance {} with SIREN {}",
                sirenPutRequest.getIdInstance(), sirenPutRequest.getSiren());

        // Convert Flux14v2 DTO to the format expected by v1 business logic
        RequestFlux14SirenDTO requestFlux14SirenDTO = mapToRequestFlux14SirenDTO(sirenPutRequest);

        // Call the existing v1 business logic to update the database (same as v1 controller)
        sirenService.updateSirenFromFlux14(requestFlux14SirenDTO);

        log.info("Siren processing completed for instance {}", sirenPutRequest.getIdInstance());
    }

    /**
     * Maps SirenPutRequest (v2) to RequestFlux14SirenDTO for v1 business logic
     */
    private RequestFlux14SirenDTO mapToRequestFlux14SirenDTO(SirenPutRequest request) {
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
     * Maps String diffusible to StatutDiffusion
     */
    private StatutDiffusion mapDiffusible(String diffusible) {
        if (diffusible == null) return null;
        switch (diffusible.toUpperCase()) {
            case "O":
                return StatutDiffusion.O;
            case "P":
                return StatutDiffusion.P;
            case "M":
                return StatutDiffusion.M;
            default:
                throw new IllegalArgumentException("Unknown diffusible: " + diffusible);
        }
    }
}
