package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.Flux13AddressLineRoutingCodeService;
import com.generix.legalreferential.service.dto.ErrorDTO;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeResponseDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.UUID;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

@RestController
@RequestMapping("/api/v1/lignes-annuaire-et-codes-routage")
@Tag(name = "Extensions Flux 13", description = "Extensions Flux 13")
public class Flux13AddressLineRoutingCodeRessource {

    private final Logger log = LoggerFactory.getLogger(Flux13AddressLineRoutingCodeRessource.class);

    private final Flux13AddressLineRoutingCodeService flux13AddressLineRoutingCodeService;

    public Flux13AddressLineRoutingCodeRessource(Flux13AddressLineRoutingCodeService flux13AddressLineRoutingCodeService) {
        this.flux13AddressLineRoutingCodeService = flux13AddressLineRoutingCodeService;
    }

    @PostMapping
    @Operation(
        summary = "Dépot multiple de codes routages et de lignes d'annuaire",
        description = "Dépot multiple de codes routages et de lignes d'annuaire"
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "202",
                description = "Reponse a une demande d'insertion par lot",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AddressLineRoutingCodeResponseDTO.class)
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Error 400 : Bad request.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Error 403 : Forbidden.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Error 404 : Resource Not Found.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Error 500 : Server Internal Error.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))
            ),
        }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = AddressLineRoutingCodeRequestDTO.class),
            examples = @ExampleObject(
                value = "{\n" +
                "  \"codesRoutage\": [\n" +
                "    {\n" +
                "      \"statut\": \"A\",\n" +
                "      \"siret\": \"70204275500240\",\n" +
                "      \"libelleCodeRoutage\": \"Libellé Code routage\",\n" +
                "      \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
                "      \"adresse\": {\n" +
                "        \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
                "        \"ligneAdresse2\": \"CEDEX 1\",\n" +
                "        \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
                "        \"codePostal\": \"38100\",\n" +
                "        \"subDivisionPays\": \"Bretagne\",\n" +
                "        \"localite\": \"Grenoble\",\n" +
                "        \"codePays\": \"FR\"\n" +
                "      }\n" +
                "    }\n" +
                "  ],\n" +
                "  \"lignesAdressage\": [\n" +
                "    {\n" +
                "      \"nature\": \"D\",\n" +
                "      \"periodeEffet\": {\n" +
                "        \"dateDebutEffet\": \"2023-01-01\",\n" +
                "        \"dateFinEffet\": \"2023-01-31\"\n" +
                "      },\n" +
                "      \"informationAdressage\": {\n" +
                "        \"siren\": \"702042755\",\n" +
                "        \"siret\": \"70204275500240\",\n" +
                "        \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
                "        \"suffixeAdressage\": \"dcsc456sdcsdcs556\",\n" +
                "        \"matriculePlateforme\": \"0145\"\n" +
                "      }\n" +
                "    }\n" +
                "  ]\n" +
                "}"
            )
        )
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_CREATE_GRANTED')")
    public ResponseEntity<AddressLineRoutingCodeResponseDTO> createMultipleRoutingCodesAddressLineRest(
        @RequestParam(value = "SIRENDemandeur", required = true) @Parameter(
            description = "Indique siren demandeur",
            in = ParameterIn.QUERY,
            schema = @Schema(type = "string")
        ) String sirenDemandeur,
        @RequestBody @Valid AddressLineRoutingCodeRequestDTO addressLineRoutingCodeRequestDTO
    ) {
        this.log.debug("REST request to generate an xml file with multiple routing codes and address lines");

        try {
            TrackingDTO trackingDTO = flux13AddressLineRoutingCodeService.createMultipleRoutingCodesAddressLine(
                addressLineRoutingCodeRequestDTO,
                sirenDemandeur
            );

            this.log.info("Generating xml file with address lines and routing codes has been done succesfully");

            AddressLineRoutingCodeResponseDTO addressLineRoutingCodeResponseDTO = new AddressLineRoutingCodeResponseDTO();
            addressLineRoutingCodeResponseDTO.setIdDemandeDepot(trackingDTO.getRequestId());

            return ResponseEntity.status(HttpStatus.ACCEPTED).body(addressLineRoutingCodeResponseDTO);
        } catch (Exception e) {
            throw new AnnuaireException(
                "Erreur lors du dépot de multiple de codes routages et de lignes d'annuaire",
                "Flux13AddressLineRoutingCodeRessource",
                "serviceError",
                Status.INTERNAL_SERVER_ERROR
            );
        }
    }
}
