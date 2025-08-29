package com.generix.legalreferential.web.rest.annuairepublic.v2;

import com.generix.legalreferential.dtov2.annuaire.BatchImport;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.request.LignesAnnuaireEtCodesRoutageIdRequeteGetRequest;
import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.dtov2.response.LignesAnnuaireEtCodesRoutageGet202Response;
import com.generix.legalreferential.service.dto.validation.v1.DateFormatConstraint;
import com.generix.legalreferential.shared.Constants;
import com.generix.legalreferential.web.api.ApiUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.extensions.Extension;
import io.swagger.v3.oas.annotations.extensions.ExtensionProperty;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

@Validated
@Tag(
    name = "Extensions Flux 13",
    description = "Extensions Flux 13",
    extensions = {
        @Extension(
            name = Constants.OPENAPI_ORDER_EXTENTION,
            properties = { @ExtensionProperty(name = Constants.OPENAPI_ORDER_PROPERTY, value = "6") }
        ),
    }
)
@RequestMapping("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
public interface ExtentionFlux13Api {
    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /lignes-annuaire-et-codes-routage : Recherche requetes basées sur le siren demandeur
     *
     * @param siren     (required)
     * @param requestId Header parameter used to correlate logs from several components (optional)
     * @param dateDebut (optional)
     * @param dateFin   (optional)
     * @return Résultat de recherche de demandes d&#39;insertion par lot (status code 200) or Mauvaise requête. La requête est invalide ou
     *     ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status
     *     code 401) or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code
     *     403) or Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status
     *     code 408) or Erreur de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné.
     *     (status code 429) or Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     *     (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information. (status code
     *     200)
     */
    @Operation(
        operationId = "lignesAnnuaireEtCodesRoutageGet",
        summary = "Recherche requetes basées sur le siren demandeur",
        tags = { "code-routage", "Ligne annuaire", "Extensions Flux 13" },
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Résultat de recherche de demandes d'insertion par lot",
                content = { @Content(mediaType = "application/json", schema = @Schema(implementation = BatchImport.class)) }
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
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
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
                description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information.",
                headers = @Header(name = "Content-Language", description = "Langue de la ressource"),
                content = @Content(
                    mediaType = "application/problem+json",
                    schema = @Schema(implementation = Erreur.class),
                    examples = @ExampleObject(
                        value = """
                        {
                          "type": "/chemin/url-de-reference",
                          "titre": "Le titre de l’erreur",
                          "statut": 599,
                          "detail": "La description de l’erreur",
                          "instance": "/chemin/url-de-reference#instance-du-contexte"
                        }
                        """
                    )
                )
            ),
        },
        security = { @SecurityRequirement(name = "bearer_auth") }
    )
    @RequestMapping(method = RequestMethod.GET, value = "", produces = { "application/json", "application/problem+json" })
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER', 'LEGALREF_BUSINESS')")
    default ResponseEntity<List<BatchImport>> lignesAnnuaireEtCodesRoutageGet(
        @NotNull @Pattern(regexp = "^\\d{9}$") @Size(max = 9) @Parameter(
            name = "siren",
            description = "",
            required = true
        ) @Valid @RequestParam(value = "siren", required = true) String siren,
        @Parameter(name = "date-debut", description = "", schema = @Schema(type = "string", format = "date")) @Valid @RequestParam(
            value = "date-debut",
            required = false
        ) @DateFormatConstraint String dateDebut,
        @Parameter(name = "date-fin", description = "", schema = @Schema(type = "string", format = "date")) @Valid @RequestParam(
            value = "date-fin",
            required = false
        ) @DateFormatConstraint String dateFin,
        @Parameter(name = "Request-Id", description = "Header parameter used to correlate logs from several components") @RequestHeader(
            value = "Request-Id",
            required = false
        ) UUID requestId
    ) {
        getRequest()
            .ifPresent(request -> {
                for (MediaType mediaType : MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                    if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                        String exampleString =
                            "{ \"dateDepot\" : \"2000-01-23\", \"idRequete\" : \"046b6c7f-0b8a-43b9-b35d-6489e6daee91\", \"contenu\" : { \"lignesAdressage\" : [ null, null ], \"codesRoutage\" : [ { \"identifiantRoutage\" : \"dcsc456sdcsdcs556\", \"libelleCodeRoutage\" : \"Libelle Code routage\", \"gestionEngagementJuridique\" : true, \"adresse\" : { \"localite\" : \"Grenoble\", \"codePays\" : \"FR\", \"ligneAdresse3\" : \"Bâtiment le Callipso\", \"subDivisionPays\" : \"Bretagne\", \"ligneAdresse2\" : \"CEDEX 1\", \"codePostal\" : \"38100\", \"ligneAdresse1\" : \"16 BIS RUE HENRI BARBUSSE\" }, \"typeIdentifiantRoutage\" : \"0224\", \"etatAdministratif\" : \"A\", \"siret\" : \"70204275500240\", \"natureEtablissement\" : \"Privé\" }, { \"identifiantRoutage\" : \"dcsc456sdcsdcs556\", \"libelleCodeRoutage\" : \"Libelle Code routage\", \"gestionEngagementJuridique\" : true, \"adresse\" : { \"localite\" : \"Grenoble\", \"codePays\" : \"FR\", \"ligneAdresse3\" : \"Bâtiment le Callipso\", \"subDivisionPays\" : \"Bretagne\", \"ligneAdresse2\" : \"CEDEX 1\", \"codePostal\" : \"38100\", \"ligneAdresse1\" : \"16 BIS RUE HENRI BARBUSSE\" }, \"typeIdentifiantRoutage\" : \"0224\", \"etatAdministratif\" : \"A\", \"siret\" : \"70204275500240\", \"natureEtablissement\" : \"Privé\" } ] }, \"commentaire\" : \"commentaire\" }";
                        ApiUtil.setExampleResponse(request, "application/json", exampleString);
                        break;
                    }
                    if (mediaType.isCompatibleWith(MediaType.valueOf("application/problem+json"))) {
                        String exampleString = "Custom MIME type example not yet supported: application/problem+json";
                        ApiUtil.setExampleResponse(request, "application/problem+json", exampleString);
                        break;
                    }
                }
            });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    /**
     * GET /lignes-annuaire-et-codes-routage/{id-requete} : Detail d&#39;une demande d&#39;insertion par lot
     *
     * @param idRequete (required)
     * @param requestId Header parameter used to correlate logs from several components (optional)
     * @return Detail d&#39;une demande d&#39;insertion par lot (status code 200) or Mauvaise requête. La requête est invalide ou ne peut
     *     aboutir. (status code 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401)
     *     or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or Non
     *     trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or
     *     Erreur de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429)
     *     or Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible. (status code 503)
     *     or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information. (status code 200)
     */
    @Operation(
        operationId = "lignesAnnuaireEtCodesRoutageIdRequeteGet",
        summary = "Detail d'une demande d'insertion par lot",
        description = "Detail d'une demande d'insertion par lot",
        tags = { "code-routage", "Ligne annuaire", "Extensions Flux 13" },
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Detail d'une demande d'insertion par lot",
                content = { @Content(mediaType = "application/json", schema = @Schema(implementation = BatchImport.class)) }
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
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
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
                description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information.",
                headers = @Header(name = "Content-Language", description = "Langue de la ressource"),
                content = @Content(
                    mediaType = "application/problem+json",
                    schema = @Schema(implementation = Erreur.class),
                    examples = @ExampleObject(
                        value = """
                        {
                          "type": "/chemin/url-de-reference",
                          "titre": "Le titre de l’erreur",
                          "statut": 599,
                          "detail": "La description de l’erreur",
                          "instance": "/chemin/url-de-reference#instance-du-contexte"
                        }
                        """
                    )
                )
            ),
        },
        security = { @SecurityRequirement(name = "bearer_auth") }
    )
    @RequestMapping(method = RequestMethod.GET, value = "/{id-requete}", produces = { "application/json", "application/problem+json" })
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER', 'LEGALREF_BUSINESS')")
    default ResponseEntity<BatchImport> lignesAnnuaireEtCodesRoutageIdRequeteGet(
        @Parameter(
            name = "id-requete",
            description = "Indique le numéro de la demande d'insertion par lot.",
            required = true
        ) @PathVariable("id-requete") UUID idRequete,
        @Parameter(name = "Request-Id", description = "Header parameter used to correlate logs from several components") @RequestHeader(
            value = "Request-Id",
            required = false
        ) UUID requestId
    ) {
        getRequest()
            .ifPresent(request -> {
                for (MediaType mediaType : MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                    if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                        String exampleString =
                            "{ \"dateDepot\" : \"2000-01-23\", \"idRequete\" : \"046b6c7f-0b8a-43b9-b35d-6489e6daee91\", \"contenu\" : { \"lignesAdressage\" : [ null, null ], \"codesRoutage\" : [ { \"identifiantRoutage\" : \"dcsc456sdcsdcs556\", \"libelleCodeRoutage\" : \"Libelle Code routage\", \"gestionEngagementJuridique\" : true, \"adresse\" : { \"localite\" : \"Grenoble\", \"codePays\" : \"FR\", \"ligneAdresse3\" : \"Bâtiment le Callipso\", \"subDivisionPays\" : \"Bretagne\", \"ligneAdresse2\" : \"CEDEX 1\", \"codePostal\" : \"38100\", \"ligneAdresse1\" : \"16 BIS RUE HENRI BARBUSSE\" }, \"typeIdentifiantRoutage\" : \"0224\", \"etatAdministratif\" : \"A\", \"siret\" : \"70204275500240\", \"natureEtablissement\" : \"Privé\" }, { \"identifiantRoutage\" : \"dcsc456sdcsdcs556\", \"libelleCodeRoutage\" : \"Libelle Code routage\", \"gestionEngagementJuridique\" : true, \"adresse\" : { \"localite\" : \"Grenoble\", \"codePays\" : \"FR\", \"ligneAdresse3\" : \"Bâtiment le Callipso\", \"subDivisionPays\" : \"Bretagne\", \"ligneAdresse2\" : \"CEDEX 1\", \"codePostal\" : \"38100\", \"ligneAdresse1\" : \"16 BIS RUE HENRI BARBUSSE\" }, \"typeIdentifiantRoutage\" : \"0224\", \"etatAdministratif\" : \"A\", \"siret\" : \"70204275500240\", \"natureEtablissement\" : \"Privé\" } ] }, \"commentaire\" : \"commentaire\" }";
                        ApiUtil.setExampleResponse(request, "application/json", exampleString);
                        break;
                    }
                    if (mediaType.isCompatibleWith(MediaType.valueOf("application/problem+json"))) {
                        String exampleString = "Custom MIME type example not yet supported: application/problem+json";
                        ApiUtil.setExampleResponse(request, "application/problem+json", exampleString);
                        break;
                    }
                }
            });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    /**
     * PATCH /lignes-annuaire-et-codes-routage/{id-requete} : Actualisation du dépôt client par le PPF uniquement.   - Des droits différents
     * sont necessaires pour cette operation.
     *
     * @param idRequete              (required)
     * @param requestId              Header parameter used to correlate logs from several components (optional)
     * @param updateStatusRequestDTO Objet de requête contenant les informations nécessaires pour effectuer la mise à jour.
     * @return OK - Operation succeeded (status code 200) or Mauvaise requête. La requête est invalide ou ne peut aboutir. (status code 400)
     *     or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401) or Non autorisé. Le serveur
     *     a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or Non trouvée. Il n&#39;y a pas de
     *     ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or Erreur de validation des
     *     données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429) or Erreur interne du
     *     serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible. (status code 503) or Une erreur est
     *     survenue - Voir le code de statut et la réponse json pour plus d’information. (status code 200)
     */
    @Operation(
        operationId = "lignesAnnuaireEtCodesRoutageIdRequetePatch",
        summary = "Actualisation du dépôt client par le PPF uniquement. - Des droits différents sont necessaires pour cette operation. ",
        description = "Actualisation du dépôt client par le PPF uniquement. - Des droits différents sont necessaires pour cette operation. ",
        tags = { "Extensions Flux 13" },
        responses = {
            @ApiResponse(responseCode = "200", description = "OK - Operation succeeded"),
            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir."),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur."),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé."
            ),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée."),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé."),
            @ApiResponse(responseCode = "422", description = "Erreur de validation des données."),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné."),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur."),
            @ApiResponse(responseCode = "501", description = "Non implémenté."),
            @ApiResponse(responseCode = "503", description = "Service indisponible."),
            @ApiResponse(
                responseCode = "default",
                description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information.",
                headers = @Header(name = "Content-Language", description = "Langue de la ressource"),
                content = @Content(
                    mediaType = "application/problem+json",
                    schema = @Schema(implementation = Erreur.class),
                    examples = @ExampleObject(
                        value = """
                        {
                          "type": "/chemin/url-de-reference",
                          "titre": "Le titre de l’erreur",
                          "statut": 599,
                          "detail": "La description de l’erreur",
                          "instance": "/chemin/url-de-reference#instance-du-contexte"
                        }
                        """
                    )
                )
            ),
        },
        security = { @SecurityRequirement(name = "bearer_auth") }
    )
    @RequestMapping(
        method = RequestMethod.PATCH,
        value = "/{id-requete}",
        produces = { "application/problem+json" },
        consumes = { "application/json" }
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_SYNCHRONIZER')")
    default ResponseEntity<Void> lignesAnnuaireEtCodesRoutageIdRequetePatch(
        @Parameter(name = "id-requete", description = "Indique l'id de la requête de dépot.", required = true) @PathVariable(
            "id-requete"
        ) UUID idRequete,
        @Parameter(name = "Request-Id", description = "Header parameter used to correlate logs from several components") @RequestHeader(
            value = "Request-Id",
            required = false
        ) UUID requestId,
        @Parameter(
            name = "LignesAnnuaireEtCodesRoutageIdRequeteGetRequest",
            description = ""
        ) @Valid @RequestBody(required = false) LignesAnnuaireEtCodesRoutageIdRequeteGetRequest updateStatusRequestDTO
    ) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    /**
     * POST /lignes-annuaire-et-codes-routage : Dépot multiple de codes routages et de lignes d&#39;annuaire
     *
     * @param requestId          Header parameter used to correlate logs from several components (optional)
     * @param sirenDemandeur     (optional)
     * @param batchImportContent Insertion par lot de codes routage et lignes d&#39;adressage (optional)
     * @return Reponse a une demande d&#39;insertion par lot (status code 202) or Mauvaise requête. La requête est invalide ou ne peut
     *     aboutir. (status code 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401)
     *     or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or Non
     *     trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or
     *     Erreur de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429)
     *     or Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible. (status code 503)
     *     or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information. (status code 200)
     */
    @Operation(
        operationId = "lignesAnnuaireEtCodesRoutagePost",
        summary = "Dépot multiple de codes routages et de lignes d'annuaire",
        description = "Dépot multiple de codes routages et de lignes d'annuaire",
        tags = { "code-routage", "Ligne annuaire", "Extensions Flux 13" },
        responses = {
            @ApiResponse(
                responseCode = "202",
                description = "Reponse a une demande d'insertion par lot",
                content = {
                    @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = LignesAnnuaireEtCodesRoutageGet202Response.class)
                    ),
                }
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
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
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
                description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information.",
                headers = @Header(name = "Content-Language", description = "Langue de la ressource"),
                content = @Content(
                    mediaType = "application/problem+json",
                    schema = @Schema(implementation = Erreur.class),
                    examples = @ExampleObject(
                        value = """
                        {
                          "type": "/chemin/url-de-reference",
                          "titre": "Le titre de l’erreur",
                          "statut": 599,
                          "detail": "La description de l’erreur",
                          "instance": "/chemin/url-de-reference#instance-du-contexte"
                        }
                        """
                    )
                )
            ),
        },
        security = { @SecurityRequirement(name = "bearer_auth") }
    )
    @RequestMapping(
        method = RequestMethod.POST,
        value = "",
        produces = { "application/json", "application/problem+json" },
        consumes = { "application/json" }
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER', 'LEGALREF_BUSINESS')")
    default ResponseEntity<LignesAnnuaireEtCodesRoutageGet202Response> lignesAnnuaireEtCodesRoutagePost(
        @Pattern(regexp = "^\\d{9}$") @Size(max = 9) @Parameter(
            name = "Siren-Demandeur",
            description = "Indique le numéro de la SIREN."
        ) @RequestHeader(value = "Siren-Demandeur") String sirenDemandeur,
        @Parameter(name = "Request-Id", description = "Header parameter used to correlate logs from several components") @RequestHeader(
            value = "Request-Id",
            required = false
        ) UUID requestId,
        @Parameter(
            name = "BatchImportContent",
            description = "Insertion par lot de codes routage et lignes d'adressage"
        ) @Valid @RequestBody(required = true) BatchImportContent batchImportContent
    ) {
        getRequest()
            .ifPresent(request -> {
                for (MediaType mediaType : MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                    if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                        String exampleString = "{ \"Request-Id\" : \"046b6c7f-0b8a-43b9-b35d-6489e6daee91\" }";
                        ApiUtil.setExampleResponse(request, "application/json", exampleString);
                        break;
                    }
                    if (mediaType.isCompatibleWith(MediaType.valueOf("application/problem+json"))) {
                        String exampleString = "Custom MIME type example not yet supported: application/problem+json";
                        ApiUtil.setExampleResponse(request, "application/problem+json", exampleString);
                        break;
                    }
                }
            });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }
}
