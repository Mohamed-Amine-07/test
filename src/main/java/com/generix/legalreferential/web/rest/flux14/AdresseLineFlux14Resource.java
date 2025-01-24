package com.generix.legalreferential.web.rest.flux14;

import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;

import javax.validation.Valid;
import java.net.URISyntaxException;

/**
 * REST controller for managing {@link com.generix.legalreferential.domain.Siren}.
 */
@RestController
@RequestMapping("/v1")
@Tag(name = "Actualisation annuaire", description = "flux 14")
public class AdresseLineFlux14Resource {

    private static final Logger log = LoggerFactory.getLogger(AdresseLineFlux14Resource.class);

    private static final String ENTITY_NAME = "legalReferentialAdresseLigne";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AddressLineService addressLineService;


    public AdresseLineFlux14Resource( AddressLineService addressLineService) {
        this.addressLineService = addressLineService;
    }

    @PutMapping("/adresse-Ligne")
    @Operation(
        summary = "Adresse Ligne"/*,
        description = "Updates an existing Siren entity by ID with the provided data."*/
    )
    @ApiResponses(
        {
            @ApiResponse(
                responseCode = "200",
                description = "OK - Operation succeeded",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = RequestFlux14AdresseLigneDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Error 400 : Bad request.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "404", description = "Error 403 : Forbidden.", content = @Content(schema = @Schema)),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema)),
        }
    )
    public ResponseEntity<RequestFlux14AdresseLigneDTO> updateAdressLigne(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a SIREN record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = RequestFlux14SirenDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                        "  \"idInstance\": 120,\n" +
                        "  \"motif\": \"C\",\n" +
                        "  \"nature\": \"D\",\n" +
                        "  \"periodeEffet\": {\n" +
                        "    \"dateDebutEffet\": \"2025-01-01\",\n" +
                        "    \"dateFinEffet\": \"2025-01-01\",\n" +
                        "    \"datefinEffective\": \"2025-01-01\"\n" +
                        "  },\n" +
                        "  \"informationsAdressage\": {\n" +
                        "    \"identifiantAdressage\": \"string\",\n" +
                        "    \"sirenDestinataire\": \"702042755\",\n" +
                        "    \"siretDestinataire\": \"702042755\",\n" +
                        "    \"identifiantRoutageDestinataire\": \"dcsc456sdcsdcs556\",\n" +
                        "    \"suffixe\": \"string\"\n" +
                        "  },\n" +
                        "  \"matriculePlateforme\": \"0145\"\n" +
                        "}"
                )
            )
        )
        @RequestHeader(name = "Request-Id",value = "Request-Id", required = false) @Parameter(
            in = ParameterIn.HEADER,
            name = "Request-Id",
            description = "Header parameter used to correlate logs from several components",
            schema = @Schema(
                type = "string",
                format = "uuid")
        ) String requestId,
        @Valid @RequestBody RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO
    ) throws URISyntaxException {
        this.log.info("REST request to update Legal entity (Adresse Ligne) : {}", requestFlux14AdresseLigneDTO);

        if (requestFlux14AdresseLigneDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }
        AddressLineDTO result = addressLineService.updateAdressLigneFromFlux14(requestFlux14AdresseLigneDTO);

        if (result != null) {
            return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
                .body(requestFlux14AdresseLigneDTO);
        } else {
            return ResponseEntity
                .ok()
                .headers(
                    HeaderUtil.createEntityDeletionAlert(
                        applicationName,
                        true,
                        "ENTITY_NAME",
                        requestFlux14AdresseLigneDTO.getIdInstance().toString()
                    )
                )
                .build();
        }
    }
}
