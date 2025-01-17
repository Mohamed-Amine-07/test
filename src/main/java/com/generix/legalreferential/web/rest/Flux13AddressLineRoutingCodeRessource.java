package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.Flux13AddressLineRoutingCodeService;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

@RestController
@RequestMapping("/flux13/v1/lignes-annuaire-et-codes-routage")
@Tag(name = "", description = "")
public class Flux13AddressLineRoutingCodeRessource {

    private final Logger log = LoggerFactory.getLogger(Flux13AddressLineRoutingCodeRessource.class);

    private Flux13AddressLineRoutingCodeService flux13AddressLineRoutingCodeService;

    public Flux13AddressLineRoutingCodeRessource(Flux13AddressLineRoutingCodeService flux13AddressLineRoutingCodeService) {
        this.flux13AddressLineRoutingCodeService = flux13AddressLineRoutingCodeService;
    }

    @PostMapping
    @Operation(summary = "", description = "Dépot multiple de codes routages et de lignes d'annuaire")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "202",
                description = "Reponse a une demande d'insertion en masse",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AddressLineRoutingCodeResponseDTO.class)
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema)
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
                content = @Content(schema = @Schema)
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
                content = @Content(schema = @Schema)
            ),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema)),
        }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = AddressLineRoutingCodeRequestDTO.class),
            examples = @ExampleObject(
                value = "{\n" +
                "  \"sirenDemandeur\": \"1234456\",\n" +
                "  \"codesRoutage\": [\n" +
                "    {\n" +
                "      \"natureEtablissement\": \"Privée\",\n" +
                "      \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
                "      \"siret\": \"70204275500240\",\n" +
                "      \"typeIdentifiantRoutage\": \"0224\",\n" +
                "      \"libelleCodeRoutage\": \"Libellé Code routage\",\n" +
                "      \"gestionEngagementJuridique\": true,\n" +
                "      \"etatAdministratif\": \"A\",\n" +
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
                "      \"periodeEffet\": {\n" +
                "        \"dateDebutEffet\": \"2023-01-01\",\n" +
                "        \"dateFinEffet\": \"2023-01-31\"\n" +
                "      },\n" +
                "      \"informationAnnuaire\": {\n" +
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
    public ResponseEntity<AddressLineRoutingCodeResponseDTO> creaeMultipleRoutingCodesAddressLine(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
            schema = @Schema(type = "string", allowableValues = { "fr", "en" }, defaultValue = "fr")
        ) String language,
        @RequestParam(value = "PPF-Rattachements", required = false) @Parameter(
            description = "Indique les rattachements actifs de l'utilisateur au format SIREN/SIRET/Service. Seul le SIREN est obligatoire",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(type = "string"))
        ) List<String> rattachements,
        @RequestBody AddressLineRoutingCodeRequestDTO addressLineRoutingCodeRequestDTO
    ) {
        this.log.debug("REST request to generate an xml file with multiple routing codes and address lines");

        try {
            AddressLineRoutingCodeResponseDTO response = flux13AddressLineRoutingCodeService.creaeMultipleRoutingCodesAddressLine(
                addressLineRoutingCodeRequestDTO,
                rattachements
            );

            this.log.info("Generating xml file with address lines and routing codes has been done succesfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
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
