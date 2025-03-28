package com.generix.legalreferential.web.rest.annuairepublic;

import com.generix.legalreferential.config.Constants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.extensions.Extension;
import io.swagger.v3.oas.annotations.extensions.ExtensionProperty;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.actuate.health.HealthComponent;
import org.springframework.boot.actuate.health.HealthEndpoint;
import org.springframework.boot.actuate.health.Status;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/ppf/annuaire-public/v1/healthcheck")
@Tag(
    name = "Superviseur",
    description = "Réservé au superviseur",
    extensions = {
        @Extension(
            name = Constants.OPENAPI_ORDER_EXTENTION,
            properties = { @ExtensionProperty(name = Constants.OPENAPI_ORDER_PROPERTY, value = "5") }
        ),
    }
)
public class ManagementRessource {

    private final Logger log = LoggerFactory.getLogger(ManagementRessource.class);

    private final HealthEndpoint healthEndpoint;

    public ManagementRessource(HealthEndpoint healthEndpoint) {
        this.healthEndpoint = healthEndpoint;
    }

    @GetMapping("")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "La connexion vers l’API est fonctionnelle.", content = @Content(mediaType = "application/json", schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
        }
    )
    @Operation(
        summary = "Vérifier si la connexion API est opérationnelle.",
        description = "Vérifier si la connexion API est opérationnelle.",
        operationId = "1"
    )
    //@formatter:on
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN')")
    public ResponseEntity<?> healthCheck() {
        log.debug("REST request to check app health");

        HealthComponent healthComponent = this.healthEndpoint.health();
        Status status = healthComponent.getStatus();

        if (status.equals(Status.UP)) {
            return ResponseEntity.status(HttpStatus.OK).build();
        }

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }
}
