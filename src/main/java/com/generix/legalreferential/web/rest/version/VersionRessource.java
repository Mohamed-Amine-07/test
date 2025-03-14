package com.generix.legalreferential.web.rest.version;

import static com.generix.legalreferential.service.dto.custom.flux13.Examples.*;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.config.Constants;
import com.generix.legalreferential.config.OpenApiConfiguration;
import com.generix.legalreferential.service.ExtentionFlux13Service;
import com.generix.legalreferential.service.VersionService;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
import com.generix.legalreferential.service.dto.custom.flux13.*;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.extensions.Extension;
import io.swagger.v3.oas.annotations.extensions.ExtensionProperty;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/versions")
@Tag(
    name = "Version",
    extensions = {
        @Extension(
            name = Constants.OPENAPI_ORDER_EXTENTION,
            properties = { @ExtensionProperty(name = Constants.OPENAPI_ORDER_PROPERTY, value = "7") }
        ),
    }
)
public class VersionRessource {

    private final Logger log = LoggerFactory.getLogger(VersionRessource.class);

    private final VersionService versionService;

    public VersionRessource(VersionService versionService) {
        this.versionService = versionService;
    }

    @GetMapping("")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Version information of the API service", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = VersionDTO.class), examples = @ExampleObject(Examples.VERSION_DTO_EXAMPLE))),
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
        summary = "Get API & Build versions",
        description = "Get API & Build versions",
        operationId = "1"
    )
    //@formatter:on
    //    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN')")
    public ResponseEntity<VersionDTO> getVersion() throws IOException {
        log.info("REST request to get API & Build versions");

        VersionDTO versionDTO = versionService.getVersion(OpenApiConfiguration.DEFAULT_GROUP_NAME);

        return ResponseEntity.status(HttpStatus.OK).body(versionDTO);
    }
}
