package com.generix.legalreferential.web.rest.flux14;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14PlatformDTO;
import com.generix.legalreferential.web.rest.PlatformResource;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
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

@Hidden
@RestController
@RequestMapping("/v1")
@Tag(name = "Actualisation annuaire", description = "Operations related to Platform Management in Flux14")
public class PlatformeFlux14Ressource {

    private final Logger log = LoggerFactory.getLogger(PlatformResource.class);

    private static final String ENTITY_NAME = "legalReferentialFlux14Platform";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PlatformService platformService;

    public PlatformeFlux14Ressource(PlatformService platformService) {
        this.platformService = platformService;
    }

    @Operation(
        summary = "Platform",
        operationId = "5",
        parameters = {
            @Parameter(name = "RequestIdHeader", description = "Request ID Header", required = true, schema = @Schema(type = "string")),
        }
    )
    @PutMapping("/plateforme")
    public ResponseEntity<RequestFlux14PlatformDTO> updatePlatformFromPpf(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a PLATFORM record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = RequestFlux14PlatformDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                    "  \"idInstance\": 120,\n" +
                    "  \"motif\": \"C\",\n" +
                    "  \"statut\": \"A\",\n" +
                    "  \"typePlateforme\": \"PPF\",\n" +
                    "  \"matriculePlateforme\": \"0145\",\n" +
                    "  \"sirenPlateforme\": \"702042755\",\n" +
                    "  \"raisonSociale\": \"Raison sociale plateforme\",\n" +
                    "  \"appellationCommerciale\": \"string\",\n" +
                    "  \"contactPlateforme\": \"string\",\n" +
                    "  \"dateDebutImmatriculation\": \"20250101\",\n" +
                    "  \"dateFinImmatriculation\": \"20250101\"\n" +
                    "}"
                )
            )
        ) @Valid @RequestBody RequestFlux14PlatformDTO requestFlux14PlatformDTO,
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
        this.log.info("REST request to update Platform from Flux 14 with requestId {}: {}", requestId, requestFlux14PlatformDTO);
        if (requestFlux14PlatformDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        RequestFlux14PlatformDTO result = this.platformService.updatePlatformFlux14(requestFlux14PlatformDTO);
        return ResponseEntity
            .ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    this.applicationName,
                    true,
                    ENTITY_NAME,
                    requestFlux14PlatformDTO.getIdInstance().toString()
                )
            )
            .body(result);
    }
}
