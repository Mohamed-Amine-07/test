package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireErrorDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v2/code-routage")
@Tag(name = "Annuaire code routage", description = "Annuaire code routage")
public class AnnuaireRoutingCodeResource {

    private final Logger log = LoggerFactory.getLogger(AnnuaireAddressLineResource.class);
    private final RoutingCodeService routingCodeService;

    public AnnuaireRoutingCodeResource(RoutingCodeService routingCodeService) {
        this.routingCodeService = routingCodeService;
    }

    @Operation(
        summary = "Créer un code routage",
        description = "Créer un code routage."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "\t\n" +
                    "Une nouvelle ressource a été créée.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireCodeRoutageResponse.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête était invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "408",
                description = "Délai de la requête dépassé.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "422",
                description = "Erreur de validation des données.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "429",
                description = "Le client a émis trop d'appels dans un délai donné.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "501",
                description = "Non implémenté.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "503",
                description = "Service indisponible.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "default",
                description = "Une erreur est survenue - voir le code status et le json problem pour plus d’information.",
                content = {
                    @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = AnnuaireErrorDTO.class),
                        examples = @ExampleObject(
                            value = "{\n" +
                                "  \"type\": \"/chemin/url-de-reference\",\n" +
                                "  \"titre\": \"Le titre de l’erreur\",\n" +
                                "  \"statut\": 599,\n" +
                                "  \"detail\": \"La description de l’erreur\",\n" +
                                "  \"instance\": \"/chemin/url-de-reference#instance-du-contexte\"\n" +
                                "}"
                        )
                    ),
                }
            ),
        }
    )
    @PostMapping
    public ResponseEntity<AnnuaireCodeRoutageResponse> createCodeRoutage(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr") String language,
        @RequestHeader(value = "PPF-Rattachements", required = false) List<String> rattachements,
        @RequestBody AnnuaireCodeRoutageRequest request) {

        // Call the service layer
        AnnuaireCodeRoutageResponse response = routingCodeService.createAnnuaireCodeRoutage(request);

        // Return the response with a 201 status
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @Operation(
        summary = "Consulter un code routage par id-instance",
        description = "Récupérer les données du Code Routage correspondante à l’id Instance."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "\t\n" +
                    "\t\n" +
                    "Retourne un code routage.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireCodeRoutageRequest.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête était invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "408",
                description = "Délai de la requête dépassé.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "422",
                description = "Erreur de validation des données.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "429",
                description = "Le client a émis trop d'appels dans un délai donné.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "501",
                description = "Non implémenté.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "503",
                description = "Service indisponible.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "default",
                description = "Une erreur est survenue - voir le code status et le json problem pour plus d’information.",
                content = {
                    @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = AnnuaireErrorDTO.class),
                        examples = @ExampleObject(
                            value = "{\n" +
                                "  \"type\": \"/chemin/url-de-reference\",\n" +
                                "  \"titre\": \"Le titre de l’erreur\",\n" +
                                "  \"statut\": 599,\n" +
                                "  \"detail\": \"La description de l’erreur\",\n" +
                                "  \"instance\": \"/chemin/url-de-reference#instance-du-contexte\"\n" +
                                "}"
                        )
                    ),
                }
            ),
        }
    )
    @GetMapping("/id-instance:{id-instance}")
    public ResponseEntity<AnnuaireCodeRoutageRequest> getCodeRoutageByIdInstance(
    @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false)
    @Parameter(
        description = "Indique la langue dans laquelle la ressource est demandée.\n" +
            "\n" +
            "Available values : fr, en\n",
        in = ParameterIn.QUERY,
        schema = @Schema(type = "string", allowableValues = {"fr", "en"}, defaultValue = "fr")
    ) String language,
    @PathVariable(name = "id-instance", required = true)
    @Parameter(
        description = "Correspond à l'id instance d’une unité légale.",
        required = true,
        in = ParameterIn.PATH,
        schema = @Schema(type = "integer", format = "int64")
    ) Long idInstance,
    @RequestParam(value = "champs", required = false) @Parameter(
        description = "Champs de la ressource ligne-annuaire.\n" +
            "\n" +
            "Available values : identifiantAdressage, siren, siret, suffixeAdressage, dateDerniereModification, dateCreation, dateFinEffet, modifieePar, dateDebutEffet, creePar, idInstance, plateforme\n",
        in = ParameterIn.QUERY,
        array = @ArraySchema(schema = @Schema(implementation = RoutingCode.class))
        ) List<String> champs)

/*    {
        if (champs != null && !champs.isEmpty()) {
            List<String> listAllFields = Arrays.stream(AdresseLineFielsToDisplay.values()).map(Enum::toString).collect(Collectors.toList());
            if (!champs.stream().filter(el -> !el.isEmpty() && !listAllFields.contains(el)).collect(Collectors.toList()).isEmpty()) {
                throw new BadRequestAlertException("One or More Champs is not defined", "AddressLine", "champs");
            }
        }

        AnnuaireAddressLineDTO annuaireAddressLine = addressLineService.getLigneAnnuaireAdresseLineByInstance(idInstance, champs);
        return ResponseEntity.ok(annuaireAddressLine);

    }*/
    {

        // Call the service to get the data based on the id-instance and optional champs
        AnnuaireCodeRoutageRequest codeRoutageRequest = routingCodeService.getCodeRoutageByIdInstance(idInstance ,champs);

        if (codeRoutageRequest != null) {
            return ResponseEntity.ok(codeRoutageRequest);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}

