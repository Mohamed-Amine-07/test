package com.generix.legalreferential.web.rest.version;

import com.generix.legalreferential.config.Constants;
import com.generix.legalreferential.config.OpenApiConfiguration;
import com.generix.legalreferential.service.VersionService;
import com.generix.legalreferential.service.dto.custom.VersionDTO;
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
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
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

    @GetMapping("/ppf/annuaire-public/v1/versions")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Version information of the API service", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = VersionDTO.class), examples = @ExampleObject(Examples.VERSION_DTO_EXAMPLE))),
            @ApiResponse(responseCode = "400", description = "Error 400 : Bad request.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER')")
    public ResponseEntity<VersionDTO> getVersionAnnuairePublique() throws IOException {
        log.info("REST request to get API & Build versions");

        VersionDTO versionDTO = versionService.getVersion(OpenApiConfiguration.DEFAULT_GROUP);

        return ResponseEntity.status(HttpStatus.OK).body(versionDTO);
    }

    @GetMapping("/ppf/service-synchro/v1/versions")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Version information of the API service", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = VersionDTO.class), examples = @ExampleObject(Examples.VERSION_DTO_EXAMPLE))),
            @ApiResponse(responseCode = "400", description = "Error 400 : Bad request.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_SYNCHRONIZER')")
    public ResponseEntity<VersionDTO> getVersionServiceSynchro() throws IOException {
        log.info("REST request to get API & Build versions");

        VersionDTO versionDTO = versionService.getVersion(OpenApiConfiguration.FLUX14_GROUP);

        return ResponseEntity.status(HttpStatus.OK).body(versionDTO);
    }
}
