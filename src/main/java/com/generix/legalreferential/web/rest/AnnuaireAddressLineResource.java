package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.config.Constants;
import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.AddressLineInclureFields;
import com.generix.legalreferential.service.dto.custom.enumeration.AdresseLineFielsToDisplay;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireAddressLineFields;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireErrorDTO;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireAddressLineResponse;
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
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.ResponseUtil;

import static com.generix.legalreferential.config.Constants.LEGALREF_CUSTOMER;

@RestController
@RequestMapping("/v1/ligne-annuaire")
@Tag(
    name = "Ligne annuaire",
    description = "Ligne annuaire",
    extensions = {
        @Extension(
            name = Constants.OPENAPI_ORDER_EXTENTION,
            properties = { @ExtensionProperty(name = Constants.OPENAPI_ORDER_PROPERTY, value = "4") }
        ),
    }
)
public class AnnuaireAddressLineResource {

    private final Logger log = LoggerFactory.getLogger(AnnuaireAddressLineResource.class);
    private final AddressLineService addressLineService;

    public AnnuaireAddressLineResource(AddressLineService addressLineService) {
        this.addressLineService = addressLineService;
    }

    @PostMapping("/recherche")
    @Operation(
        summary = "Rechercher une ligne-annuaire",
        description = "Rechercher des lignes d’annuaire satisfaisant à l'ensemble des critères passés en paramètre et retourne les résultats au format souhaité."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "retourne La ou les ligne(s) d’annuaire correspondante(s) aux critère de recherche.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireAddressLineResponse.class))
            ),
            @ApiResponse(
                responseCode = "206",
                description = "Requête traitée sans erreur, mais dont le volume d’information renvoyée a été réduit.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireAddressLineResponse.class))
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
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        content = @Content(
            examples = @ExampleObject(
                value = "{\n" +
                "  \"filtres\": {\n" +
                "    \"suffixeAdressage\": {\n" +
                "      \"op\": \"strict\",\n" +
                "      \"valeur\": \"dcsc456sdcsdcs556\"\n" +
                "    },\n" +
                "    \"uniteLegale\": {\n" +
                "      \"siren\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"702042755\"\n" +
                "      },\n" +
                "      \"typeEntiteSiren\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": \"Publique\"\n" +
                "      }\n" +
                "    },\n" +
                "    \"etablissement\": {\n" +
                "      \"siret\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"70204275500240\"\n" +
                "      },\n" +
                "      \"denominationSiret\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"Boulangerie Pascale\"\n" +
                "      },\n" +
                "      \"adresseSiret\": {\n" +
                "        \"lignesAdresseSiret\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso\"\n" +
                "        },\n" +
                "        \"codePostalSiret\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"38100\"\n" +
                "        },\n" +
                "        \"localiteSiret\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"Grenoble\"\n" +
                "        },\n" +
                "        \"codePaysSiret\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"FR\"\n" +
                "        }\n" +
                "      }\n" +
                "    },\n" +
                "    \"codeRoutage\": {\n" +
                "      \"libelleCodeRoutage\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"Libellé Code routage\"\n" +
                "      },\n" +
                "      \"identifiantRoutage\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"dcsc456sdcsdcs556\"\n" +
                "      },\n" +
                "      \"adresseCodeRoutage\": {\n" +
                "        \"lignesAdresseCodeRoutage\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso\"\n" +
                "        },\n" +
                "        \"codePostalCodeRoutage\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"38100\"\n" +
                "        },\n" +
                "        \"localiteCodeRoutage\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"Grenoble\"\n" +
                "        },\n" +
                "        \"codePaysCodeRoutage\": {\n" +
                "          \"op\": \"contient\",\n" +
                "          \"valeur\": \"FR\"\n" +
                "        }\n" +
                "      }\n" +
                "    },\n" +
                "    \"plateforme\": {\n" +
                "      \"typePlateforme\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": \"PDP\"\n" +
                "      },\n" +
                "      \"matriculePlateforme\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": \"0145\"\n" +
                "      },\n" +
                "      \"raisonSocialePlateforme\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"Raison sociale plateforme\"\n" +
                "      },\n" +
                "      \"nomCommercialPlateforme\": {\n" +
                "        \"op\": \"contient\",\n" +
                "        \"valeur\": \"Nom plateforme\"\n" +
                "      }\n" +
                "    },\n" +
                "    \"historisation\": {\n" +
                "      \"dateObservation\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": \"2024-01-01\"\n" +
                "      },\n" +
                "      \"dateDebutRecherche\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": \"2024-01-01\"\n" +
                "      },\n" +
                "      \"dateFinRecherche\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": \"2024-02-01\"\n" +
                "      },\n" +
                "      \"modeAudit\": {\n" +
                "        \"op\": \"strict\",\n" +
                "        \"valeur\": true\n" +
                "      }\n" +
                "    }\n" +
                "  },\n" +
                "  \"tris\": [\n" +
                "    {\n" +
                "      \"champ\": \"identifiantAdressage\",\n" +
                "      \"ordre\": \"ascendant\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"champs\": [\n" +
                "    \"identifiantAdressage\",\n" +
                "    \"siren\",\n" +
                "    \"siret\",\n" +
                "    \"identifiantRoutage\",\n" +
                "    \"suffixeAdressage\",\n" +
                "    \"matriculePlateforme\",\n" +
                "    \"dateFinEffet\",\n" +
                "    \"dateFinEffective\",\n" +
                "    \"dateDebutEffet\",\n" +
                "    \"idInstance\"\n" +
                "  ],\n" +
                "  \"limite\": 50,\n" +
                "  \"ignorer\": 20\n" +
                "}"
            )
        )
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity searchAddressDetails(
        @RequestBody(required = true) AnnuaireAddressLineRequest addressLineRequest,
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
        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to search Address Line with requestId {}" , requestId);
      //  validationRequest(addressLineRequest);

        AnnuaireAddressLineResponse addressLineResponse = this.addressLineService.searchByCriteria(addressLineRequest);

        addressLineResponse.setRecherche(addressLineRequest);
        if (addressLineResponse.getNombre_total_resultats() <= addressLineRequest.getLimite()) {

            List<String> roles = addressLineService.getUserRoles();

            if (roles.contains(LEGALREF_CUSTOMER)) {
                if (addressLineResponse.getResultats()!=null) {
                    addressLineResponse.getResultats().forEach(annuaireAddressLineDTO ->
                        annuaireAddressLineDTO.setPlateforme(null));
                }
            }
            return ResponseEntity.ok().body(addressLineResponse);
        } else {
            return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).body(addressLineResponse);
        }
    }

    private static void validationRequest(SearchLigneAnnuaireRequest addressLineRequest) {
        if (addressLineRequest == null) {
            throw new BadRequestAlertException("Body cannot be empty", "body", "body");
        }
        if (addressLineRequest.getLimite() == null) {
            addressLineRequest.setLimite(50L);
        }
        if (addressLineRequest.getIgnorer() == null) {
            addressLineRequest.setIgnorer(0L);
        }
        if (addressLineRequest.getLimite() < 1 || addressLineRequest.getLimite() > 100) {
            throw new BadRequestAlertException("Limite must be >= 1 and <=100", "body", "limite");
        }
        if (addressLineRequest.getIgnorer() < 0) {
            throw new BadRequestAlertException("Ignorer must be >= 0", "body", "ignorer");
        }
    }

    @PostMapping
    @Operation(
        summary = "Créer une ligne-annuaire",
        description = "Créer une nouvelle ligne d’annuaire pour un SIREN, un SIRET ou un CODE ROUTAGE."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "Une nouvelle ressource a été créée.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AnnuaireAddressLineRequestResponse.class)
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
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
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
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
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = AnnuaireAddressLineDTO.class),
            examples = @ExampleObject(
                value = "{\n" +
                "  \"periodeEffet\": {\n" +
                "    \"dateDebutEffet\": \"2023-01-01\",\n" +
                "    \"dateFinEffet\": \"2023-01-31\"\n" +
                "  },\n" +
                "  \"informationAdressage\": {\n" +
                "    \"siren\": \"702042755\",\n" +
                "    \"siret\": \"70204275500240\",\n" +
                "    \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
                "    \"suffixeAdressage\": \"dcsc456sdcsdcs556\",\n" +
                "    \"matriculePlateforme\": \"0145\"\n" +
                "  }\n" +
                "}"
            )
        )
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_CREATE_GRANTED')")
    public ResponseEntity<AnnuaireAddressLineRequestResponse> createLigneAnnuaire(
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
        @RequestBody AnnuaireAdressLineRequestBody createAdresseLineRequest,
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
        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to create new Address Line with requestId {}" , requestId);
        addressLineService.validateRequestForAdresseLine(
            createAdresseLineRequest.getInformationAdressage().getSiren(),
            createAdresseLineRequest.getInformationAdressage().getSiret(),
            createAdresseLineRequest.getInformationAdressage().getIdentifiantRoutage(),
            createAdresseLineRequest.getInformationAdressage().getMatriculePlateforme(),
            createAdresseLineRequest.getInformationAdressage().getSuffixeAdressage(),
            createAdresseLineRequest.getPeriodeEffet().getDateDebutEffet(),
            createAdresseLineRequest.getPeriodeEffet().getDateFinEffet(),
            Boolean.TRUE
        );
        AnnuaireAddressLineRequestResponse createdAnnuaireAdressLine = addressLineService.createAnnuaireAddresseLine(
            createAdresseLineRequest,
            rattachements,
            language
        );
        this.log.info("Adresse Line added ", createdAnnuaireAdressLine);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAnnuaireAdressLine);
    }

    @GetMapping("/code:{identifiant-adressage}")
    @Operation(
        summary = "Consulter une ligne annuaire, Variable Champs et inclure sont ignorer",
        description = "Récupérer les données de la ligne d’annuaire correspondante à l’identifiant passé en paramètres."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne une ligne d’annuaire.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireAddressLineDTO.class))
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
    public ResponseEntity getAddressLineByIdent(
        @Parameter(
            name = "identifiant-adressage",
            description = "Correspond à l'identifiant adressage de la ligne d'annuaire. <br>Example : dcsc456sdcsdcs556"
        ) @PathVariable(name = "identifiant-adressage") String identifiantAdressage,
        @Parameter(
            description = "Lorsque la date d'observation est indiquée, ce sont les informations en vigueur à cette date qui sont retournées. Lorsque qu'elle ne l'est pas, ce sont les informations en vigueur à la date courante. "
        ) @RequestParam(value = "dateObservation", defaultValue = "#{T(java.time.LocalDate).now()}", required = false) @DateTimeFormat(
            pattern = "yyyy-MM-dd"
        ) LocalDate dateObservation,
        @RequestParam(value = "inclure", required = false) @Parameter(
            description = "Relations à inclure dans la réponse.<br>" + "Available values : siren, siret, codeRoutage, plateforme<br>",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AddressLineInclureFields.class))
        ) List<String> inclure,
        @RequestParam(value = "champs", required = false) @Parameter(
            description = "Champs de la ressource ligne-annuaire.\n" +
            "\n" +
            "Available values : identifiantAdressage, siren, siret, identifiantRoutage, suffixeAdressage, matriculePlateforme, dateFinEffet, dateFinEffective, dateDefinition, dateDebutEffet, masque, idInstance, creePar\n",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AnnuaireAddressLineFields.class))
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
        requestId =  RequestIdAspect.getRequestId();
        this.log.debug(
                "REST request getAddressLineByIdent by identifiant-adressage with requestId : {} ,{}, {}, {}, {}",
                requestId,
                identifiantAdressage,
                dateObservation,
                inclure,
                champs
            );

        Optional<AnnuaireAddressLineDTO> addressLineDTO =
            this.addressLineService.findByIdentifiantAdressage(identifiantAdressage, dateObservation, champs, inclure);
        List<String> roles = addressLineService.getUserRoles();

        if (roles.contains(LEGALREF_CUSTOMER)) {
            if (addressLineDTO.isPresent()) {
                addressLineDTO.get().setPlateforme(null);
            }
        }
        return ResponseUtil.wrapOrNotFound(addressLineDTO);
    }

    @DeleteMapping("/id-instance/{id-instance}")
    @Operation(
        summary = "Supprimer une ligne-annuaire",
        description = "Supprimer une ligne d’annuaire pour un SIREN, SIRET ou CODE ROUTAGE."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "204",
                description = "La ressource a été supprimée.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais refuse l'accès.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_DELETE_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity<Void> deleteAnnuaireAddresseLine(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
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
        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to delete Address Line with requestId {}: and instanceId :{}" , requestId, idInstance);
        addressLineService.deleteAnnuaireAddresseLine(language, idInstance);
        log.info("Annuaire address line deleted successfully.");
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/id-instance/{id-instance}")
    @Operation(
        summary = "Consulter une ligne annuaire",
        description = "Récupérer les données de la ligne d’annuaire correspondante à l’identifiant passé en paramètres."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne une ligne d’annuaire.",
                content = @Content(schema = @Schema(implementation = AnnuaireAddressLineDTO.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais refuse l'accès.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur.",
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED' , 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity getLigneAnnuaireByInstance(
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
            description = "Champs de la ressource ligne-annuaire.\n" +
            "\n" +
            "Available values : identifiantAdressage, siren, siret, suffixeAdressage, dateDerniereModification, dateCreation, dateFinEffet, modifieePar, dateDebutEffet, creePar, idInstance, plateforme\n",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AdresseLineFielsToDisplay.class))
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

        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to search Address line with requestId {}" , requestId);
        if (champs != null && !champs.isEmpty()) {
            List<String> listAllFields = Arrays.stream(AdresseLineFielsToDisplay.values()).map(Enum::toString).collect(Collectors.toList());
            if (!champs.stream().filter(el -> !el.isEmpty() && !listAllFields.contains(el)).collect(Collectors.toList()).isEmpty()) {
                throw new BadRequestAlertException("One or More Champs is not defined", "AddressLine", "champs");
            }
        }

        AnnuaireAddressLineDTO annuaireAddressLine = addressLineService.getLigneAnnuaireAdresseLineByInstance(idInstance, champs);
        return ResponseEntity.ok(annuaireAddressLine);
    }

    @PatchMapping("/id-instance/{id-instance}")
    @Operation(summary = "Modifier partiellement une ligne annuaire", description = "Mettre à jour partiellement une ligne d’annuaire.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Succès de la demande.",
                content = @Content(schema = @Schema(implementation = AnnuaireAddressLineRequestResponse.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais refuse l'accès.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_UPDATE_GRANTED' ,'LEGALREF_UPDATE_RESTRICTED')")
    public ResponseEntity updatePatchLigneAnnuaire(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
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
        @Valid @RequestBody AnnuaireAdressLinePutRequestBody updateBody,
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

        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to patch Address line with requestId {}" , requestId);
        AnnuaireAddressLineRequestResponse updatedLine = addressLineService.patchAnnuaireAdresseLine(
            idInstance,
            updateBody,
            rattachements,
            language
        );
        return ResponseEntity.ok(updatedLine);
    }

    @PutMapping("/id-instance/{id-instance}")
    @Operation(summary = "Modifier une ligne annuaire", description = "Mettre à jour une ligne d’annuaire.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Succès de la demande.",
                content = @Content(schema = @Schema(implementation = AnnuaireAddressLineRequestResponse.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais refuse l'accès.",
                content = @Content(schema = @Schema(implementation = Void.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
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
    @PreAuthorize("hasAnyAuthority('LEGALREF_UPDATE_GRANTED'  ,'LEGALREF_UPDATE_RESTRICTED')")
    public ResponseEntity updatePutLigneAnnuaire(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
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
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody,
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
        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to update Address line with requestId {}" , requestId);
        AnnuaireAddressLineRequestResponse updatedLine = addressLineService.patchAnnuaireAdresseLine(
            idInstance,
            updateBody,
            rattachements,
            language
        );
        return ResponseEntity.ok(updatedLine);
    }



    @PostMapping("/rechercheee")
    @Operation(
        summary = "Rechercher une ligne-annuaire",
        description = "Rechercher des lignes d’annuaire satisfaisant à l'ensemble des critères passés en paramètre et retourne les résultats au format souhaité."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "retourne La ou les ligne(s) d’annuaire correspondante(s) aux critère de recherche.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchAnnuaireAddressLineResponse.class))
            ),
            @ApiResponse(
                responseCode = "206",
                description = "Requête traitée sans erreur, mais dont le volume d’information renvoyée a été réduit.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchAnnuaireAddressLineResponse.class))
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
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        content = @Content(
            examples = @ExampleObject(
                value = "{\n" +
                    "  \"filtres\": {\n" +
                    "    \"identifiantAdressage\": {\n" +
                    "      \"op\": \"contient\",\n" +
                    "      \"valeur\": \"dcsc456sdcsdcs556\"\n" +
                    "    },\n" +
                    "    \"matriculePlateforme\": {\n" +
                    "      \"op\": \"strict\",\n" +
                    "      \"valeur\": \"0145\"\n" +
                    "    },\n" +
                    "    \"siren\": {\n" +
                    "      \"op\": \"contient\",\n" +
                    "      \"valeur\": \"702042755\"\n" +
                    "    },\n" +
                    "    \"siret\": {\n" +
                    "      \"op\": \"contient\",\n" +
                    "      \"valeur\": \"70204275500000\"\n" +
                    "    },\n" +
                    "    \"codeRoutage\": {\n" +
                    "      \"op\": \"contient\",\n" +
                    "      \"valeur\": \"dcsc456sdcsdcs556\"\n" +
                    "    },\n" +
                    "    \"suffixeAdressage\": {\n" +
                    "      \"op\": \"strict\",\n" +
                    "      \"valeur\": \"dcsc456sdcsdcs556\"\n" +
                    "    }\n" +
                    "  },\n" +
                    "  \"tris\": [\n" +
                    "    {\n" +
                    "      \"champ\": \"identifiantAdressage\",\n" +
                    "      \"ordre\": \"ascendant\"\n" +
                    "    }\n" +
                    "  ],\n" +
                    "  \"champs\": [\n" +
                    "    \"identifiantAdressage\",\n" +
                    "    \"siren\",\n" +
                    "    \"siret\",\n" +
                    "    \"suffixeAdressage\",\n" +
                    "    \"matriculePlateforme\",\n" +
                    "    \"dateFinEffet\",\n" +
                    "    \"dateFinEffective\",\n" +
                    "    \"dateDebutEffet\",\n" +
                    "    \"idInstance\"\n" +
                    "  ],\n" +
                    "  \"limite\": 50,\n" +
                    "  \"ignorer\": 20\n" +
                    "}"
            )
        )
    )
    public ResponseEntity<SearchAnnuaireAddressLineResponse> rechercherLigneAnnuaire(
        @RequestBody @Valid SearchLigneAnnuaireRequest addressLineRequest ,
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
        requestId =  RequestIdAspect.getRequestId();
        log.debug("REST request to search Address Line with requestId {}" , requestId);
        validationRequest(addressLineRequest);
        SearchAnnuaireAddressLineResponse results = addressLineService.searchLigneAnnuaire(addressLineRequest);
        return ResponseEntity.ok(results);
    }

}
