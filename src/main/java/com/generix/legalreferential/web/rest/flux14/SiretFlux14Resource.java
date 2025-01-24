package com.generix.legalreferential.web.rest.flux14;

import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SiretQueryService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SiretDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing {@link com.generix.legalreferential.domain.Siret}.
 */
@RestController
@Tag(name = "Actualisation annuaire", description = "Operations related to Siret Management in Flux14")
@RequestMapping("/v1")
public class SiretFlux14Resource {

    private final Logger log = LoggerFactory.getLogger(SiretFlux14Resource.class);

    private static final String ENTITY_NAME = "SIRET";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SiretService siretService;

    public SiretFlux14Resource(SiretService siretService) {
        this.siretService = siretService;
    }

    @PutMapping("/siret")
    @Operation(
        summary = "Etablissement",
        operationId = "2",
        parameters = {
            @Parameter(
                name = "RequestIdHeader",
                description = "Request ID Header",
                required = true,
                schema = @Schema(type = "string"),
                ref = "https://api.swaggerhub.com/domains/Generixgroup8/gnx-common/1.4.0-WORKING#/components/parameters/RequestIdHeader"
            ),
        }
    )
    @ApiResponses(
        {
            @ApiResponse(
                responseCode = "200",
                description = "OK - Operation succeeded",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = RequestFlux14SiretDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Error 400 : Bad request.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "403", description = "Error 403 : Forbidden.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema)),
        }
    )
    public ResponseEntity<RequestFlux14SiretDTO> patchSiret(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a SIRET record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = RequestFlux14SiretDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                    "  \"idInstance\": 120,\n" +
                    "  \"motif\": \"C\",\n" +
                    "  \"statut\": \"A\",\n" +
                    "  \"siret\": \"12345678999999\",\n" +
                    "  \"typeEtablissement\": \"P\",\n" +
                    "  \"denomination\": \"Boulangerie Pascale\",\n" +
                    "  \"adresse\": {\n" +
                    "    \"ligneAdresse1\": \"string\",\n" +
                    "    \"ligneAdresse2\": \"string\",\n" +
                    "    \"ligneAdresse3\": \"string\",\n" +
                    "    \"localite\": \"string\",\n" +
                    "    \"codePostal\": \"75000\",\n" +
                    "    \"subDivisionPays\": \"string\",\n" +
                    "    \"codePays\": \"FR\"\n" +
                    "  },\n" +
                    "  \"donneesB2gComplementaires\": {\n" +
                    "    \"gestionEngagementJuridique\": true,\n" +
                    "    \"gestionCodeService\": true,\n" +
                    "    \"gestionEngagementJuridiqueOuService\": true,\n" +
                    "    \"moa\": true,\n" +
                    "    \"moaUniquement\": true,\n" +
                    "    \"gestionStatutMiseEnPaiement\": true\n" +
                    "  }\n" +
                    "}"
                )
            )
        ) @Valid @RequestBody RequestFlux14SiretDTO requestFlux14SiretDTO,
        @RequestHeader(value = "RequestIdHeader", required = true) String requestIdHeader
    ) throws URISyntaxException {
        this.log.info("REST request to update Etablissement (siret) with RequestIdHeader {} : {}", requestIdHeader, requestFlux14SiretDTO);

        if (requestFlux14SiretDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }

        SiretDTO result = siretService.updateSiretFromFlux14(requestFlux14SiretDTO);

        if (result != null) {
            requestFlux14SiretDTO.setIdInstance(result.getInstanceID());
            return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
                .body(requestFlux14SiretDTO);
        } else {
            return ResponseEntity
                .ok()
                .headers(
                    HeaderUtil.createEntityDeletionAlert(applicationName, true, "SIRET", requestFlux14SiretDTO.getIdInstance().toString())
                )
                .build();
        }
    }
}
