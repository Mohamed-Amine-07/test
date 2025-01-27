package com.generix.legalreferential.web.rest.flux14;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing routing codes.
 */
@RestController
@RequestMapping("/v1")
@Tag(name = "Actualisation annuaire", description = "Operations related to Routing code Management in Flux14")
public class RoutingCodeFlux14Resource {

    private static final Logger log = LoggerFactory.getLogger(RoutingCodeFlux14Resource.class);

    private static final String ENTITY_NAME = "legalReferentialRoutingCode";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RoutingCodeService routingCodeService;

    public RoutingCodeFlux14Resource(RoutingCodeService routingCodeService) {
        this.routingCodeService = routingCodeService;
    }

    @PutMapping("/code-routage")
    @Operation(
        summary = "Code routage",
        operationId = "3",
        parameters = {
            @Parameter(name = "RequestIdHeader", description = "Request ID Header", required = true, schema = @Schema(type = "string")),
        }
    )
    @ApiResponses(
        {
            @ApiResponse(
                responseCode = "200",
                description = "OK - Operation succeeded",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = RequestFlux14RoutingCodeDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Error 400 : Bad request.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "403", description = "Error 403 : Forbidden.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema)),
        }
    )
    public ResponseEntity<RequestFlux14RoutingCodeDTO> updateRoutingCode(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a Routing Code record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = RequestFlux14RoutingCodeDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                    "  \"idInstance\": 120,\n" +
                    "  \"motif\": \"C\",\n" +
                    "  \"statut\": \"A\",\n" +
                    "  \"siret\": \"70204275500240\",\n" +
                    "  \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
                    "  \"libelleCodeRoutage\": \"Libellé Code routage\",\n" +
                    "  \"adresse\": {\n" +
                    "    \"ligneAdresse1\": \"string\",\n" +
                    "    \"ligneAdresse2\": \"string\",\n" +
                    "    \"ligneAdresse3\": \"string\",\n" +
                    "    \"localite\": \"string\",\n" +
                    "    \"codePostal\": \"string\",\n" +
                    "    \"subDivisionPays\": \"string\",\n" +
                    "    \"codePays\": \"FR\"\n" +
                    "  },\n" +
                    "  \"gestionEngagementJuridique\": true\n" +
                    "}"
                )
            )
        ) @Valid @RequestBody RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO,
        @RequestHeader(name = "Request-Id", value = "Request-Id", required = false) @Parameter(
            in = ParameterIn.HEADER,
            name = "Request-Id",
            description = "Header parameter used to correlate logs from several components",
            schema = @Schema(
                type = "string",
                format = "uuid",
                example = "a5323949-aef8-4da1-85a5-6f78a0fbf6ce" // Example UUID
            )
        ) String requestId
    ) {
        requestId = RequestIdAspect.getRequestId();
        this.log.info("REST request to update Routing Code with requestId {}: {}", requestId, requestFlux14RoutingCodeDTO);

        if (requestFlux14RoutingCodeDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }
        RoutingCodeDTO result = routingCodeService.updateRoutingCodeFromFlux14(requestFlux14RoutingCodeDTO);
        if (result != null) {
            requestFlux14RoutingCodeDTO.setIdInstance(result.getInstanceID());
            return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
                .body(requestFlux14RoutingCodeDTO);
        } else {
            return ResponseEntity
                .ok()
                .headers(
                    HeaderUtil.createEntityDeletionAlert(
                        applicationName,
                        true,
                        "RoutingCodeDTO",
                        requestFlux14RoutingCodeDTO.getIdInstance().toString()
                    )
                )
                .build();
        }
    }
}
