package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.config.Constants;
import com.generix.legalreferential.service.ManagementService;
import com.generix.legalreferential.service.dto.custom.AppHealthDTO;
import com.generix.legalreferential.service.dto.custom.flux13.Examples;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.extensions.Extension;
import io.swagger.v3.oas.annotations.extensions.ExtensionProperty;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/v1")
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

    private final ManagementService managementService;

    public ManagementRessource(ManagementService managementService) {
        this.managementService = managementService;
    }

    @GetMapping("/healthcheck")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "La connexion vers l’API est fonctionnelle.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AppHealthDTO.class), examples = @ExampleObject(value = Examples.APP_HEALTH_EXAMPLE))),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "default", description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.", content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, examples = @ExampleObject(value = Examples.REST_ERROR_EXAMPLE))),
        }
    )
    @Operation(
        summary = "Vérifier si la connexion API est opérationnelle.",
        description = "Vérifier si la connexion API est opérationnelle.",
        operationId = "1"
    )
    //@formatter:on
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN')")
    public ResponseEntity<AppHealthDTO> healthCheck() throws Exception {
        log.debug("REST request to check app health");

        AppHealthDTO appHealthDTO = managementService.healthCheck();

        return ResponseEntity.status(HttpStatus.OK).body(appHealthDTO);
    }
}
