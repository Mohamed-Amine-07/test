package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.SirenQueryService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing {@link com.generix.legalreferential.domain.Siren}.
 */
@RestController
@RequestMapping("/flux14/v1")
@PreAuthorize("hasAuthority('LEGALREF_SYNCHRONIZER')")
@Tag(name = "Actualisation annuaire", description = "flux 14")
public class SirenFlux14Resource {

    private final Logger log = LoggerFactory.getLogger(SirenFlux14Resource.class);

    private static final String ENTITY_NAME = "legalReferentialSiren";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SirenService sirenService;

    private final SirenRepository sirenRepository;

    private final SirenQueryService sirenQueryService;

    public SirenFlux14Resource(SirenService sirenService, SirenRepository sirenRepository, SirenQueryService sirenQueryService) {
        this.sirenService = sirenService;
        this.sirenRepository = sirenRepository;
        this.sirenQueryService = sirenQueryService;
    }

    @PutMapping("/siren")
    @Operation(
        summary = "Unité légale"/*,
        description = "Updates an existing Siren entity by ID with the provided data."*/
    )
    @ApiResponses(
        {
            @ApiResponse(
                responseCode = "200",
                description = "OK - Operation succeeded",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = SirenDTO.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Error 400 : Bad request.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Error 403 : Forbidden.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
        }
    )
    public ResponseEntity<SirenDTO> patchSiren(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a SIREN record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = SirenDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                    "  \"motif\": \"C\",\n" +
                    "  \"status\": \"A\",\n" +
                    "  \"instance-id\": 12345,\n" +
                    "  \"siren\": \"string\",\n" +
                    "  \"raisonSociale\": \"string\",\n" +
                    "  \"typeEntite\": \"PUBLIQUE\"\n" +
                    "}"
                )
            )
        ) @Valid @RequestBody SirenDTO sirenDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to update Lelgal entity (siren) : {}", sirenDTO);

        if (sirenDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }
        /*    if (!this.sirenRepository.existsById(sirenDTO.getInstanceID())) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnstancenotfound");
        }*/

        SirenDTO result = this.sirenService.update(sirenDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, sirenDTO.getInstanceID().toString()))
            .body(result);
    }
}
