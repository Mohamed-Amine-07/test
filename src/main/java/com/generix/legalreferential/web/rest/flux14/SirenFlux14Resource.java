package com.generix.legalreferential.web.rest.flux14;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.net.URISyntaxException;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing {@link com.generix.legalreferential.domain.Siren}.
 */
@RestController
@RequestMapping("/v1")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@OpenAPIDefinition(
    info = @Info(
        title = "B2B GIS Legal Referential PPF Synchronization",
        version = "1.0.0-WORKING",
        description = "Description of Generix's internal API for the integration of the daily differential and weekly full files transmitted by EDI from the PPF (PDP flow 14)"
    )
)
public class SirenFlux14Resource {

    private static final Logger log = LoggerFactory.getLogger(SirenFlux14Resource.class);

    private static final String ENTITY_NAME = "legalReferentialSiren";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SirenService sirenService;

    public SirenFlux14Resource(SirenService sirenService) {
        this.sirenService = sirenService;
    }

    @PutMapping("/siren")
    @Operation(
        summary = "Unité légale",
        operationId = "1",
        parameters = {
            @Parameter(name = "Request-Id", description = "Request ID Header", schema = @Schema(type = "string", format = "uuid")),
        }
    )
    @ApiResponses(
        {
            @ApiResponse(
                responseCode = "200",
                description = "OK - Operation succeeded",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = RequestFlux14SirenDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Error 400 : Bad request.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "403", description = "Error 403 : Forbidden.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "404", description = "Error 404 : Resource Not Found.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema)),
        }
    )
    public ResponseEntity<RequestFlux14SirenDTO> patchSiren(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a SIREN record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = RequestFlux14SirenDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                    "  \"idInstance\": 120,\n" +
                    "  \"motif\": \"C\",\n" +
                    "  \"statut\": \"A\",\n" +
                    "  \"siren\": \"702042755\",\n" +
                    "  \"raisonSociale\": \"Boulangerie Pascale\",\n" +
                    "  \"typeEntite\": \"P\"\n" +
                    "}"
                )
            )
        ) @Valid @RequestBody RequestFlux14SirenDTO requestFlux14SirenDTO,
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
    ) throws URISyntaxException {
        requestId = RequestIdAspect.getRequestId();
        this.log.info("REST request to update Legal entity (siren) with requestId {} : {}", requestId, requestId);

        if (requestFlux14SirenDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }
        // Validate the "motif" field
        if (
            !Motif.P.equals(requestFlux14SirenDTO.getMotif()) &&
            !Motif.C.equals(requestFlux14SirenDTO.getMotif()) &&
            !Motif.S.equals(requestFlux14SirenDTO.getMotif())
        ) {
            throw new BadRequestAlertException("Invalid motif value. Allowed values are P, C, or S", ENTITY_NAME, "invalidmotif");
        }
        SirenDTO result = sirenService.updateSirenFromFlux14(requestFlux14SirenDTO);
        if (result != null) {
            return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
                .body(requestFlux14SirenDTO);
        } else {
            return ResponseEntity
                .ok()
                .headers(
                    HeaderUtil.createEntityDeletionAlert(applicationName, true, "SIREN", requestFlux14SirenDTO.getIdInstance().toString())
                )
                .build();
        }
    }
}
