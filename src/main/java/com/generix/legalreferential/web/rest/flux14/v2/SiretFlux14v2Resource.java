package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.flux14v2.SiretPutRequest;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.flux14v2.SiretFlux14v2Service;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing Siret in Flux14v2.
 */
@RestController
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN')")
public class SiretFlux14v2Resource {

    private static final Logger log = LoggerFactory.getLogger(SiretFlux14v2Resource.class);
    private static final String ENTITY_NAME = "legalReferentialSiret";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SiretFlux14v2Service siretFlux14v2Service;

    public SiretFlux14v2Resource(SiretFlux14v2Service siretFlux14v2Service) {
        this.siretFlux14v2Service = siretFlux14v2Service;
    }

    @PutMapping("/siret")
    @Operation(
        summary = "Etablissement",
        parameters = {
            @Parameter(
                name = "Request-Id",
                in = ParameterIn.HEADER,
                description = "Header parameter used to correlate logs from several components",
                required = false,
                schema = @Schema(type = "string", format = "uuid")
            ),
        },
        responses = {
            @ApiResponse(responseCode = "200", description = "OK - Operation succeeded"),
            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir."),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur."),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé."
            ),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée."),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé."),
            @ApiResponse(responseCode = "422", description = "Erreur de validation des données."),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné."),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur."),
            @ApiResponse(responseCode = "501", description = "Non implémenté."),
            @ApiResponse(responseCode = "503", description = "Service indisponible."),
            @ApiResponse(
                responseCode = "default",
                description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d'information.",
                content = @Content(mediaType = "application/problem+json", schema = @Schema(ref = "#/components/schemas/Erreur"))
            ),
        }
    )
    public ResponseEntity<Void> putSiret(
        @RequestHeader(value = "Request-Id", required = false) String requestId,
        @Valid @RequestBody SiretPutRequest siretPutRequest
    ) {
        requestId = RequestIdAspect.getRequestId();
        log.info("REST request to update Legal establishment (siret) v2 with requestId {} : {}", requestId, siretPutRequest);

        if (siretPutRequest.getIdInstance() == null || siretPutRequest.getIdInstance().getValue() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idinstanceidnull");
        }

        try {
            SiretPutRequest result = siretFlux14v2Service.putSiret(siretPutRequest);
            String instanceId = siretPutRequest.getIdInstance().getValue().toString();

            if (result != null) {
                // Successful create/update operation
                return ResponseEntity.ok()
                    .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, instanceId))
                    .build();
            } else {
                // Successful deletion operation
                return ResponseEntity.ok()
                    .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, instanceId))
                    .build();
            }
        } catch (AnnuaireException e) {
            // Re-throw AnnuaireException to preserve specific business error details
            log.error(
                "Business logic error processing siret update for instance {}: {}",
                siretPutRequest.getIdInstance() != null ? siretPutRequest.getIdInstance().getValue() : null,
                e.getMessage(),
                e
            );
            throw e;
        } catch (Exception e) {
            log.error(
                "Unexpected error processing siret update for instance {}: {}",
                siretPutRequest.getIdInstance() != null ? siretPutRequest.getIdInstance().getValue() : null,
                e.getMessage(),
                e
            );
            throw new BadRequestAlertException("Error processing siret update", ENTITY_NAME, "processingerror");
        }
    }
}
