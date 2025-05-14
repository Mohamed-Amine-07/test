package com.generix.legalreferential.web.rest.annuairepublic;

import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeDto;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireCodeRoutageFields;
import com.generix.legalreferential.service.dto.custom.enumeration.RoutingCodeInclureInSiretAndSiren;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageUpdateRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireErrorDTO;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireRoutingCodeResponse;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.shared.Constants;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.extensions.Extension;
import io.swagger.v3.oas.annotations.extensions.ExtensionProperty;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.zalando.problem.Status;
import tech.jhipster.web.util.ResponseUtil;

@RestController
@RequestMapping("/ppf/annuaire-public/v1/code-routage")
@Tag(
    name = "Annuaire code routage",
    description = "Annuaire code routage",
    extensions = {
        @Extension(
            name = Constants.OPENAPI_ORDER_EXTENTION,
            properties = { @ExtensionProperty(name = Constants.OPENAPI_ORDER_PROPERTY, value = "3") }
        ),
    }
)
public class AnnuaireRoutingCodeResource {

    private final Logger log = LoggerFactory.getLogger(AnnuaireAddressLineResource.class);
    private final RoutingCodeService routingCodeService;

    public AnnuaireRoutingCodeResource(RoutingCodeService routingCodeService) {
        this.routingCodeService = routingCodeService;
    }

    @PostMapping
    @Operation(summary = "Créer un code routage", description = "Créer un code routage.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "\t\n" + "Une nouvelle ressource a été créée.",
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
    public ResponseEntity<AnnuaireCodeRoutageResponse> createCodeRoutage(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr") String language,
        @RequestHeader(value = "PPF-Rattachements", required = false) List<String> rattachements,
        @Valid @RequestBody AnnuaireCodeRoutageRequest request,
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
        log.debug("REST request to create Routing Code With requestId {}: {}", requestId, request);
        routingCodeService.validateRequestRoutingcode(
            request.getSiret(),
            request.getTypeIdentifiantRoutage(),
            request.getIdentifiantRoutage(),
            false,
            null
        );
        AnnuaireCodeRoutageResponse response = routingCodeService.createAnnuaireCodeRoutage(language, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/id-instance:{id-instance}")
    @Operation(
        summary = "Consulter un code routage par id-instance",
        description = "Récupérer les données du Code Routage correspondante à l’id Instance."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "\t\n" + "\t\n" + "Retourne un code routage.",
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED')")
    public ResponseEntity<AnnuaireRoutingCodeDto> getCodeRoutageByIdInstance(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
            schema = @Schema(type = "string", allowableValues = { "fr", "en" }, defaultValue = "fr")
        ) String language,
        @PathVariable(name = "id-instance", required = true) @Parameter(
            description = "Correspond à l'id instance d’une unité légale.",
            required = true,
            in = ParameterIn.PATH,
            schema = @Schema(type = "integer", format = "int64")
        ) Long idInstance,
        @RequestParam(value = "champs", required = false) @Parameter(
            description = "Champs de la ressource code routage.\n" +
            "\n" +
            "Available values : adresse, etatAdministratif, gestionEngagementJuridique, identifiantRoutage, libelleCodeRoutage, typeIdentifiantRoutage, natureEtablissement, siret",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AnnuaireCodeRoutageFields.class))
        ) List<String> champs,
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
        log.debug("REST request to search Routing code with requestId {}: and InstanceID : {}", requestId, idInstance);
        if (champs != null && !champs.isEmpty()) {
            List<String> listAllFields = Arrays.stream(AnnuaireCodeRoutageFields.values()).map(Enum::toString).collect(Collectors.toList());
            if (!champs.stream().filter(el -> !el.isEmpty() && !listAllFields.contains(el)).collect(Collectors.toList()).isEmpty()) {
                throw new BadRequestAlertException("One or More Champs is not defined", "RoutingCode", "champs");
            }
        }
        AnnuaireRoutingCodeDto codeRoutageRequest = routingCodeService.getCodeRoutageByIdInstance(idInstance, champs);

        if (codeRoutageRequest != null) {
            return ResponseEntity.ok(codeRoutageRequest);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/code-routage/{id-instance}")
    @Operation(summary = "Modifier un code-routage pour une Entité", description = "Mettre à jour un code-routage privé.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "\t\n" + "\t\n" + "Succès de la demande.\n",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireCodeRoutageResponse.class))
            ),
            @ApiResponse(
                responseCode = "206",
                description = "Requête traitée sans erreur, mais avec un volume d'information réduit.",
                content = @Content(schema = @Schema(implementation = Void.class))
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_UPDATE_GRANTED', 'LEGALREF_UPDATE_RESTRICTED')")
    public ResponseEntity<AnnuaireCodeRoutageResponse> updatePutCodeRoutage(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.",
            in = ParameterIn.HEADER,
            schema = @Schema(type = "string", allowableValues = { "fr", "en" }, defaultValue = "fr")
        ) String language,
        @RequestParam(value = "PPF-Rattachements", required = false) @Parameter(
            description = "Indique les rattachements actifs de l'utilisateur au format SIREN/SIRET/Service. Seul le SIREN est obligatoire.\n",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(type = "string"))
        ) List<String> rattachements,
        @PathVariable(name = "id-instance", required = true) @Parameter(
            description = "Correspond à l'id instance d’une unité légale.",
            required = true,
            in = ParameterIn.PATH,
            schema = @Schema(type = "integer", format = "int64")
        ) Long idInstance,
        @Valid @RequestBody AnnuaireCodeRoutageUpdateRequest updateBody,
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
        log.debug(
            "REST request to update routing code: with requestId {},  instanceId : {} and updated Routing Code : {}",
            requestId,
            idInstance,
            updateBody
        );
        if (!updateBody.getTypeIdentifiantRoutage().equals(TYPE_IDENTIFIANT_ROUTAGE_CODE)) {
            throw new AnnuaireException(
                "Type Identifiant Routage doit être " + TYPE_IDENTIFIANT_ROUTAGE_CODE,
                "Routing Code",
                "TypeIdentifiantRoutage",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        AnnuaireCodeRoutageResponse updatedCodeRoutage = routingCodeService.updateCodeRoutage(
            language,
            idInstance,
            updateBody,
            rattachements
        );

        return ResponseEntity.ok(updatedCodeRoutage);
    }

    @PatchMapping("/code-routage/{id-instance}")
    @Operation(summary = "Modifier un code-routage pour une Entité", description = "Mettre à jour un code-routage privé.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "\t\n" + "\t\n" + "Succès de la demande.\n",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireCodeRoutageResponse.class))
            ),
            @ApiResponse(
                responseCode = "206",
                description = "Requête traitée sans erreur, mais avec un volume d'information réduit.",
                content = @Content(schema = @Schema(implementation = Void.class))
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_UPDATE_GRANTED', 'LEGALREF_UPDATE_RESTRICTED')")
    public ResponseEntity<AnnuaireCodeRoutageResponse> updatePatchCodeRoutage(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.",
            in = ParameterIn.HEADER,
            schema = @Schema(type = "string", allowableValues = { "fr", "en" }, defaultValue = "fr")
        ) String language,
        @RequestParam(value = "PPF-Rattachements", required = false) @Parameter(
            description = "Indique les rattachements actifs de l'utilisateur au format SIREN/SIRET/Service. Seul le SIREN est obligatoire.\n",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(type = "string"))
        ) List<String> rattachements,
        @PathVariable(name = "id-instance", required = true) @Parameter(
            description = "Correspond à l'id instance d’une unité légale.",
            required = true,
            in = ParameterIn.PATH,
            schema = @Schema(type = "integer", format = "int64")
        ) Long idInstance,
        @RequestBody AnnuaireCodeRoutageUpdateRequest updateBody,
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
        log.debug(
            "REST request to patch routing code: with requestId {},  instanceId : {} and updated Routing Code : {}",
            requestId,
            idInstance,
            updateBody
        );
        AnnuaireCodeRoutageResponse pacthCodeRoutage = routingCodeService.patchCodeRoutage(language, idInstance, updateBody, rattachements);

        return ResponseEntity.ok(pacthCodeRoutage);
    }

    @GetMapping("/siret:{siret}/code:{identifiant-routage}")
    @Operation(
        summary = "Consulter un code-routage par SIRET et identifiant-routage",
        description = "Récupérer les données du Code Routage correspondante à l’identifiant passé en paramètres."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne un code routage.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AnnuaireRoutingCodeWithSirenAndSiret.class)
                )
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity getRoutingCodeByIdentAndSiret(
        @Parameter(
            name = "siret",
            description = "Correspond au numéro SIRET d’un établissement. <br>Example : 70204275500240"
        ) @PathVariable(name = "siret") String siret,
        @Parameter(
            name = "identifiant-routage",
            description = "Correspond à l'identifiant routage d'un code routage. <br>Example : 702042755"
        ) @PathVariable(name = "identifiant-routage") String identifiantRoutage,
        @Parameter(
            description = "Lorsque la date d'observation est indiquée, ce sont les informations en vigueur à cette date qui sont retournées. Lorsque qu'elle ne l'est pas, ce sont les informations en vigueur à la date courante. "
        ) @RequestParam(value = "dateObservation", defaultValue = "#{T(java.time.LocalDate).now()}", required = false) @DateTimeFormat(
            pattern = "yyyy-MM-dd"
        ) LocalDate dateObservation,
        @RequestParam(value = "inclure", required = false) @Parameter(
            description = "Relations à inclure dans la réponse.<br>" + "Available values : siren, siret<br>",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = RoutingCodeInclureInSiretAndSiren.class))
        ) List<String> inclure,
        @RequestParam(value = "champs", required = false) @Parameter(
            description = "Champs de la ressource code-routage.\n" +
            "\n" +
            "Available values : siret, typeIdentifiantRoutage, libelleCodeRoutage, identifiantRoutage, gestionEngagementJuridique, etatAdministratif, adresse, dateDefinition, dateDebutEffet, masque, idInstance, creePar\n",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AnnuaireCodeRoutageFields.class))
        ) List<String> champs,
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
        this.log.debug(
                "REST request getRoutingCodeByIdentAndSiret by identifiant-routage and siret With requestId :{}, {},{}, {}, {}, {}",
                requestId,
                siret,
                identifiantRoutage,
                dateObservation,
                inclure,
                champs
            );

        Optional<AnnuaireRoutingCodeWithSirenAndSiret> routingCodeDto =
            this.routingCodeService.findByIdentifiantRoutageAndSiret(siret, identifiantRoutage, dateObservation, champs, inclure);
        return ResponseUtil.wrapOrNotFound(routingCodeDto);
    }

    @PostMapping("/recherche")
    @Operation(
        summary = "Rechercher un code-routage",
        description = "Rechercher les codes routage satisfaisant à l'ensembl des critères passés en paramètre et retourne les codes routage au format souhaité."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne la ou les code(s) routage correspondant(s) aux critère de recherche.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = SearchAnnuaireRoutingCodeResponse.class)
                )
            ),
            @ApiResponse(
                responseCode = "206",
                description = "Requête traitée sans erreur, mais dont le volume d’information renvoyée a été réduit.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = SearchAnnuaireRoutingCodeResponse.class)
                )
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
    @PreAuthorize("hasAuthority('LEGALREF_READ_GRANTED')")
    public ResponseEntity<SearchAnnuaireRoutingCodeResponse> searchRoutingCode(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
            schema = @Schema(type = "string", allowableValues = { "fr", "en" }, defaultValue = "fr")
        ) String acceptLanguage,
        @RequestBody @Valid @Parameter(description = "Critères de recherche") AnnuaireRoutingCodeFiltresDTO searchRequest,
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
        log.debug("REST request to search code routage: {} with requestId {}", searchRequest, requestId);
        SearchAnnuaireRoutingCodeResponse response = routingCodeService.searchByCriteria(searchRequest);

        if (response.getNombre_total_resultats() <= searchRequest.getLimite()) {
            return ResponseEntity.ok().body(response);
        } else {
            return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).body(response);
        }
    }
}
