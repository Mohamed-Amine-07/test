package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Request;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Response;
import com.generix.legalreferential.servicev2.flux14v2.TrackingFlux14Service;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing TrackingFlux14.
 */
@RestController
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "TrackingFlux14", description = "API pour le suivi des intégrations Flux 14")
@PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN')")
public class TrackingFlux14Resource {

    private static final Logger log = LoggerFactory.getLogger(TrackingFlux14Resource.class);

    private final TrackingFlux14Service trackingFlux14Service;

    public TrackingFlux14Resource(TrackingFlux14Service trackingFlux14Service) {
        this.trackingFlux14Service = trackingFlux14Service;
    }

    /**
     * {@code POST /api/flux14/v2/integration} : Create a new flux14Integration.
     *
     * @param request the flux14Integration to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new flux14Integration, or with status {@code 400 (Bad Request)} if the flux14Integration has already an ID.
     */
    @PostMapping
    @Operation(
        summary = "Enregistrer une intégration Flux 14",
        description = "Permet d'enregistrer les détails et résultats d'une opération d'intégration Flux 14"
    )
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "201", description = "Intégration enregistrée avec succès"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur"),
        }
    )
    public ResponseEntity<TrackingFlux14Response> createTrackingFlux14(
        @Parameter(description = "Données de l'intégration Flux 14", required = true) @Valid @RequestBody TrackingFlux14Request request
    ) {
        log.debug("REST request to save TrackingFlux14 : {}", request);

        try {
            TrackingFlux14Response response = trackingFlux14Service.save(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            log.error("Invalid request: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Error saving TrackingFlux14", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
