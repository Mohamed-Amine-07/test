package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.Flux13AddressLineRoutingCodeService;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeResponseDTO;
import com.generix.legalreferential.service.dto.custom.response.ErrorResponseDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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

    @PostMapping("")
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
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Error 403 : Forbidden.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Error 404 : Resource Not Found.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Error 500 : Server Internal Error.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
        }
    )
    @Operation(
        summary = "Dépot multiple de codes routages et de lignes d'annuaire",
        description = "Dépot multiple de codes routages et de lignes d'annuaire",
        parameters = {
            @Parameter(
                in = ParameterIn.HEADER,
                name = "Siren-Demandeur",
                description = "Indique le numéro de la SIREN",
                schema = @Schema(type = "string", example = "702042755", maxLength = 9, pattern = "^([0-9]{9})$")
            ),
            @Parameter(
                in = ParameterIn.HEADER,
                name = "Request-Id",
                description = "Header parameter used to correlate logs from several components",
                schema = @Schema(type = "string", format = "uuid")
            ),
        },
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = AddressLineRoutingCodeRequestDTO.class),
                examples = @ExampleObject(
                    value = "{\"codesRoutage\":[{\"natureEtablissement\":\"Privée\",\"identifiantRoutage\":\"dcsc456sdcsdcs556\",\"siret\":\"70204275500240\",\"typeIdentifiantRoutage\":\"0224\",\"libelleCodeRoutage\":\"Libellé Code routage\",\"gestionEngagementJuridique\":true,\"etatAdministratif\":\"A\",\"adresse\":{\"ligneAdresse1\":\"16 BIS RUE HENRI BARBUSSE\",\"ligneAdresse2\":\"CEDEX 1\",\"ligneAdresse3\":\"Bâtiment le Callipso\",\"codePostal\":\"38100\",\"subDivisionPays\":\"Bretagne\",\"localite\":\"Grenoble\",\"codePays\":\"FR\"}}],\"lignesAdressage\":[{\"periodeEffet\":{\"dateDebutEffet\":\"2023-01-01\",\"dateFinEffet\":\"2023-01-31\"},\"informationAdressage\":{\"siren\":\"702042755\",\"siret\":\"70204275500240\",\"identifiantRoutage\":\"dcsc456sdcsdcs556\",\"suffixeAdressage\":\"dcsc456sdcsdcs556\",\"matriculePlateforme\":\"0145\"},\"operation\":\"Creation\"}]}\n"
                )
            )
        )
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_CREATE_GRANTED')")
    public ResponseEntity<?> createMultipleRoutingCodesAddressLineRest(
        @RequestHeader(name = "Siren-Demandeur", value = "Siren-Demandeur", required = true) @Valid String sirenDemandeur,
        @RequestHeader(name = "Request-Id", value = "Request-Id", required = false) @Valid String requestId,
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
        } //        catch (MethodArgumentNotValidException e){
        //            List<String> errors = e.getBindingResult().getFieldErrors().stream()
        //                .map(error -> error.getField() + ": " + (!error.getDefaultMessage().isEmpty() ? error.getDefaultMessage() : "Invalid field"))
        //                .collect(Collectors.toList());
        //
        //            String errorMessage = String.join(", ", errors);
        //            ErrorResponseDTO errorResponse = new ErrorResponseDTO(HttpStatus.BAD_REQUEST, errorMessage);
        //            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        //        }
        catch (Exception e) {
            throw new AnnuaireException(
                "Erreur lors du dépot de multiple de codes routages et de lignes d'annuaire",
                "Flux13AddressLineRoutingCodeRessource",
                "serviceError",
                Status.INTERNAL_SERVER_ERROR
            );
        }
    }
}
