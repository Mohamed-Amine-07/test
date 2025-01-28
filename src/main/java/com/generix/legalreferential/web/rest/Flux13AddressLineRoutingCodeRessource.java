package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.Flux13AddressLineRoutingCodeService;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeResponseDTO;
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
                description = "Réponse à une demande d'insertion par lot",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AddressLineRoutingCodeResponseDTO.class)
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "408",
                description = "Délai de la requête dépassé.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "422",
                description = "Erreur de validation des données.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "429",
                description = "Le client a émis trop d'appels dans un délai donné.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur.",
                content = @Content(schema = @Schema(hidden = true))
            ),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(
                responseCode = "default",
                description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.",
                content = @Content(
                    schema = @Schema(
                        example = "{\n\"type\": \"/chemin/url-de-reference\",\n  \"titre\": \"Le titre de l’erreur\",\n  \"statut\": xxx,\n  \"detail\": \"La description de l’erreur\",\n  \"instance\": \"/chemin/url-de-reference#instance-du-contexte\"\n}"
                    )
                )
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
        @RequestHeader(name = "Siren-Demandeur", value = "Siren-Demandeur") String sirenDemandeur,
        @RequestHeader(name = "Request-Id", value = "Request-Id", required = false) @Valid String requestId,
        @RequestBody @Valid AddressLineRoutingCodeRequestDTO addressLineRoutingCodeRequestDTO
    ) throws Exception {
        this.log.debug("REST request to generate an xml file with multiple routing codes and address lines");

        TrackingDTO trackingDTO = flux13AddressLineRoutingCodeService.createMultipleRoutingCodesAddressLine(
            addressLineRoutingCodeRequestDTO,
            sirenDemandeur
        );

        this.log.info("Generating xml file with address lines and routing codes has been done succesfully");

        AddressLineRoutingCodeResponseDTO addressLineRoutingCodeResponseDTO = new AddressLineRoutingCodeResponseDTO();
        addressLineRoutingCodeResponseDTO.setIdDemandeDepot(trackingDTO.getRequestId());

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(addressLineRoutingCodeResponseDTO);
    }
}
