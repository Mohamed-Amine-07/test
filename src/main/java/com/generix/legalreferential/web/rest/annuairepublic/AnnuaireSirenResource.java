package com.generix.legalreferential.web.rest.annuairepublic;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireSirenFields;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireErrorDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSirenResponse;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.ResponseUtil;

@RestController
@RequestMapping("/ppf/annuaire-public/v1/siren")
@Tag(
    name = "Siren",
    description = "Entreprise par numéro de Siren",
    extensions = {
        @Extension(
            name = Constants.OPENAPI_ORDER_EXTENTION,
            properties = { @ExtensionProperty(name = Constants.OPENAPI_ORDER_PROPERTY, value = "1") }
        ),
    }
)
public class AnnuaireSirenResource {

    private final Logger log = LoggerFactory.getLogger(AnnuaireSirenResource.class);
    private final SirenService sirenService;

    public AnnuaireSirenResource(SirenService sirenService) {
        this.sirenService = sirenService;
    }

    /**
     * {@code GET  /code-insee:{siren}} : get the "siren" siren.
     *
     * @param siren the siren of the sirenDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the sirenDTO, or
     * with status {@code 404 (Not Found)}.
     */

    @PostMapping("/recherche")
    @Operation(summary = "Rechercher un siren (unité légale)", description = "Recherche multi-critères d’entreprises.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne une entreprise ou plusieurs.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchAnnuaireSirenResponse.class))
            ),
            @ApiResponse(
                responseCode = "206",
                description = "Requête traitée sans erreur, mais dont le volume d’information renvoyée a été réduit.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchAnnuaireSirenResponse.class))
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
    public ResponseEntity<SearchAnnuaireSirenResponse> searchEtablissement(
        @RequestHeader(value = "Accept-Language", defaultValue = "fr", required = false) @Parameter(
            description = "Indique la langue dans laquelle la ressource est demandée.\n" + "\n" + "Available values : fr, en\n",
            in = ParameterIn.QUERY,
            schema = @Schema(type = "string", allowableValues = { "fr", "en" }, defaultValue = "fr")
        ) String acceptLanguage,
        @RequestBody @Valid @Parameter(description = "Critères de recherche") AnnuaireSirenRequestFiltresDTO searchRequest,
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
        log.debug("REST request to search Siret with requestId: {} and search criteria: {}", requestId, searchRequest);
        SearchAnnuaireSirenResponse response = sirenService.searchByCriteria(searchRequest);
        if (response.getNombre_total_resultats() <= searchRequest.getLimite()) {
            return ResponseEntity.ok().body(response);
        } else {
            return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).body(response);
        }
    }

    @GetMapping("/code-insee:{siren}")
    @Operation(
        summary = "Consulter un siren (unité légale) par SIREN",
        description = "Retourne le détail d’une entreprise (unité légale) identifiée par le SIREN passé en paramètre."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne une entreprise.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireSirenResponse.class))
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
    public ResponseEntity<AnnuaireSirenResponse> getSirenByCodeInsee(
        @Parameter(description = "Correspond au numéro SIREN d’une unité légale") @PathVariable String siren,
        @Parameter(
            description = "Lorsque la date d'observation est indiquée, ce sont les informations en vigueur à cette date qui sont retournées. Lorsque qu'elle ne l'est pas, ce sont les informations en vigueur à la date courante. " +
            "<br> Example : 2024-01-01 "
        ) @RequestParam(value = "dateObservation", defaultValue = "#{T(java.time.LocalDate).now()}", required = false) @DateTimeFormat(
            pattern = "yyyy-MM-dd"
        ) LocalDate dateObservation,
        @RequestParam(value = "champs", required = false) @Parameter(
            description = "Champs de la ressource Siren. <br>" +
            "Available values : siren, raisonSociale, typeEntite, etatAdministratif, dateDefinition, dateDebutEffet, masque, idInstance, creePar\n" +
            "\n" +
            "Example : List [ \"siren\", \"raisonSociale\", \"typeEntite\", \"etatAdministratif\", \"idInstance\" ]",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AnnuaireSirenFields.class))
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
        this.log.debug("REST request to retrieve Siren by siren: {} with requestId: {}", siren, requestId);
        if (champs != null && !champs.isEmpty()) {
            List<String> listAllFields = Arrays.stream(AnnuaireSirenFields.values()).map(Enum::toString).collect(Collectors.toList());
            if (!champs.stream().filter(el -> !el.isEmpty() && !listAllFields.contains(el)).collect(Collectors.toList()).isEmpty()) {
                throw new BadRequestAlertException("One or More Champs is not defined", "Siren", "champs");
            }
        }
        Optional<AnnuaireSirenResponse> sirenDTO = this.sirenService.findByCodeInseeAndEnvigueur(siren, dateObservation, champs);
        return ResponseUtil.wrapOrNotFound(sirenDTO);
    }

    /**
     * {@code GET  /id-instance:{id-instance}} : get the "siren" by id-instance.
     *
     * @param id-instance the siren of the sirenDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the sirenDTO, or
     * with status {@code 404 (Not Found)}.
     */
    @GetMapping("/id-instance:{id-instance}")
    @Operation(
        summary = "Consulter un siren (unité légale) par id-instance",
        description = "Retourne le détail d’une entreprise (unité légale) identifiée par l'id-instance passé en paramètre."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne une entreprise.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireSirenResponse.class))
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
    public ResponseEntity<AnnuaireSirenResponse> getSirenByIdInstance(
        @Parameter(description = "Correspond a l'id instance d’une unité légale.") @PathVariable(value = "id-instance") Long idInstance,
        @RequestParam(value = "champs", required = false) @Parameter(
            description = "Champs de la ressource Siren. <br>" +
            "Available values : siren, raisonSociale, typeEntite, etatAdministratif, dateDefinition, dateDebutEffet, masque, idInstance, creePar\n" +
            "\n" +
            "Example : List [ \"siren\", \"raisonSociale\", \"typeEntite\", \"etatAdministratif\", \"idInstance\" ]",
            in = ParameterIn.QUERY,
            array = @ArraySchema(schema = @Schema(implementation = AnnuaireSirenFields.class))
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
        this.log.debug("REST request to retrieve Siren by id-instance: {} with requestId: {}", idInstance, requestId);
        if (champs != null && !champs.isEmpty()) {
            List<String> listAllFields = Arrays.stream(AnnuaireSirenFields.values()).map(Enum::toString).collect(Collectors.toList());
            if (!champs.stream().filter(el -> !el.isEmpty() && !listAllFields.contains(el)).collect(Collectors.toList()).isEmpty()) {
                throw new BadRequestAlertException("One or More Champs is not defined", "Siren", "champs");
            }
        }
        Optional<AnnuaireSirenResponse> sirenDTO = this.sirenService.findByIdInstance(idInstance, champs);
        return ResponseUtil.wrapOrNotFound(sirenDTO);
    }
}
