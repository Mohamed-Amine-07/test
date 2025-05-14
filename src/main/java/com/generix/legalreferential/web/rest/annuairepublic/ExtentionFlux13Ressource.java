package com.generix.legalreferential.web.rest.annuairepublic;

import static com.generix.legalreferential.service.dto.custom.flux13.Examples.ANNUAIRE_ACTUALISATION_REQUEST_DTO_EXAMPLE;
import static com.generix.legalreferential.service.dto.custom.flux13.Examples.ANNUAIRE_ACTUALISATION_UPDATE_STATUS_REQUEST_DTO_EXAMPLE;
import static com.generix.legalreferential.service.dto.custom.flux13.Examples.REST_ERROR_EXAMPLE;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.domain.validation.SirenNumberConstraint;
import com.generix.legalreferential.service.ExtentionFlux13Service;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.DemandeResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.Examples;
import com.generix.legalreferential.service.dto.custom.flux13.UpdateStatusRequestDTO;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import com.generix.legalreferential.shared.Constants;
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
import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/ppf/annuaire-public/v1/lignes-annuaire-et-codes-routage")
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
public class ExtentionFlux13Ressource {

    private final Logger log = LoggerFactory.getLogger(ExtentionFlux13Ressource.class);

    private final ExtentionFlux13Service extentionFlux13Service;

    public ExtentionFlux13Ressource(ExtentionFlux13Service extentionFlux13Service) {
        this.extentionFlux13Service = extentionFlux13Service;
    }

    @PostMapping("")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "202", description = "Réponse à une demande d'insertion par lot", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AnnuaireActualisationResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "422", description = "Erreur de validation des données.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "default", description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.", content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,schema = @Schema(example = REST_ERROR_EXAMPLE))),
        }
    )
    @Operation(
        summary = "Dépot multiple de codes routages et de lignes d'annuaire",
        description = "Dépot multiple de codes routages et de lignes d'annuaire",
        operationId = "1",
        parameters = {
            @Parameter(in = ParameterIn.HEADER, name = "Siren-Demandeur", description = "Indique le numéro de la SIREN.", schema = @Schema(type = "string", example = "702042755") ),
            @Parameter(in = ParameterIn.HEADER, name = "Request-Id", description = "Header parameter used to correlate logs from several components", schema = @Schema(type = "string", format = "uuid")),
        },
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = AnnuaireActualisationRequestDTO.class), examples = @ExampleObject(value = ANNUAIRE_ACTUALISATION_REQUEST_DTO_EXAMPLE)))
    )
    //@formatter:on
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER', 'LEGALREF_BUSINESS')")
    public ResponseEntity<AnnuaireActualisationResponseDTO> actualisationAnnuaireRest(
        @RequestHeader(name = "Siren-Demandeur", value = "Siren-Demandeur") @Valid @SirenNumberConstraint String sirenDemandeur,
        @RequestHeader(
            name = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            value = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            required = false
        ) @Valid UUID requestId,
        @RequestBody @Valid AnnuaireActualisationRequestDTO annuaireActualisationRequestDTO
    ) throws Exception {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info("REST request to generate an xml file with multiple routing codes and address lines with requestId: {}", requestId);

        AnnuaireActualisationServiceResponseDTO annuaireActualisationServiceResponseDTO = extentionFlux13Service.actualisationAnnuaire(
            annuaireActualisationRequestDTO,
            sirenDemandeur
        );

        log.info(
            "Generating xml file with address lines and routing codes for REST request with requestId: {}, has been done successfully at: {}",
            requestId,
            annuaireActualisationServiceResponseDTO.getXmlFilePath()
        );

        AnnuaireActualisationResponseDTO annuaireActualisationResponseDTO = new AnnuaireActualisationResponseDTO();
        annuaireActualisationResponseDTO.setIdRequete(annuaireActualisationServiceResponseDTO.getTrackingDTO().getRequestId());

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(annuaireActualisationResponseDTO);
    }

    @PatchMapping("/{id-requete}")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "OK - Operation succeeded", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "422", description = "Erreur de validation des données.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "default", description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.", content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(example = REST_ERROR_EXAMPLE))),
        }
    )
    @Operation(
        summary = "Actualisation du dépôt client par le PPF uniquement. - Des droits différents sont necessaires pour cette operation.",
        description = "Actualisation du dépôt client par le PPF uniquement. - Des droits différents sont necessaires pour cette operation.",
        operationId = "4",
        parameters = {
            @Parameter(in = ParameterIn.PATH, name = "id-requete", description = "Indique l'id de la requête de dépot.", schema = @Schema(type = "string", format = "uuid") ),
            @Parameter(in = ParameterIn.HEADER, name = "Request-Id", description = "Header parameter used to correlate logs from several components", schema = @Schema(type = "string", format = "uuid")),
        },
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = UpdateStatusRequestDTO.class), examples = @ExampleObject(value = ANNUAIRE_ACTUALISATION_UPDATE_STATUS_REQUEST_DTO_EXAMPLE)))
    )
    //@formatter:on
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_SYNCHRONIZER')")
    public ResponseEntity<AnnuaireActualisationResponseDTO> updateStatusRest(
        @PathVariable(name = "id-requete", value = "id-requete") @Valid UUID trackingRequestId,
        @RequestHeader(
            name = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            value = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            required = false
        ) @Valid UUID requestId,
        @RequestBody @Valid UpdateStatusRequestDTO updateStatusRequestDTO
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info(
            "REST request to update status du demande de dépot multiple de codes routages et de lignes d'annuaire avec requestId: {}",
            requestId
        );

        extentionFlux13Service.updateStatus(trackingRequestId, updateStatusRequestDTO);

        log.info(
            "Status a été maj avec succés pour la demande de dépot multiple de codes routages et de lignes d'annuaire avec requestId: {}",
            requestId
        );

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Résultat de recherche de demandes d'insertion par lot", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema = @Schema(implementation = DemandeResponseDTO.class)), examples = @ExampleObject(value = Examples.GET_LIST_DEMANDES_REQUEST_DTO_EXAMPLE))),
            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "422", description = "Erreur de validation des données.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "default", description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.", content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, examples = @ExampleObject(value = Examples.REST_ERROR_EXAMPLE))),
        }
    )
    @Operation(
        summary = "Recherche requetes basées sur le siren demandeur",
        description = "Recherche requetes basées sur le siren demandeur",
        operationId = "2",
        parameters = {
            @Parameter(in = ParameterIn.QUERY, name = "siren", description = "Indique le numéro de la SIREN.", schema = @Schema(type = "string", example = "702042755")),
            @Parameter(in = ParameterIn.QUERY, name = "date-debut", description = "Indique la date de début de l'intervalle.", schema = @Schema(type = "string", format = "date", example = "2025-01-01")),
            @Parameter(in = ParameterIn.QUERY, name = "date-fin", description = "Indique la date de fin de l'intervalle.", schema = @Schema(type = "string", format = "date", example = "2025-02-28")),
            @Parameter(in = ParameterIn.HEADER, name = "Request-Id", description = "Header parameter used to correlate logs from several components", schema = @Schema(type = "string", format = "uuid"))
        }
    )
    //@formatter:on
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER')")
    public ResponseEntity<List<DemandeResponseDTO>> getBySirenAndDatesRangeRest(
        @RequestParam(name = "siren", value = "siren") @Valid @SirenNumberConstraint String siren,
        @RequestParam(name = "date-debut", value = "date-debut", required = false) @Valid @DateFormatConstraint String dateDebut,
        @RequestParam(name = "date-fin", value = "date-fin", required = false) @Valid @DateFormatConstraint String dateFin,
        @RequestHeader(
            name = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            value = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            required = false
        ) @Valid UUID requestId
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info("REST request to search for tracking requests with requestId: {}", requestId);

        List<DemandeResponseDTO> demandeResponseDTOList = extentionFlux13Service.getBySirenAndDatesRange(siren, dateDebut, dateFin);

        log.info("REST request to search for tracking requests with requestId: {} is done successfully", requestId);

        return ResponseEntity.status(HttpStatus.OK).body(demandeResponseDTOList);
    }

    @GetMapping("/{id-requete}")
    //@formatter:off
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Detail d'une demande d'insertion par lot", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = DemandeResponseDTO.class), examples = @ExampleObject(value = Examples.GET_DEMANDE_REQUEST_DTO_EXAMPLE))),
            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "422", description = "Erreur de validation des données.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
            @ApiResponse(responseCode = "default", description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.", content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, examples = @ExampleObject(value = Examples.REST_ERROR_EXAMPLE))),
        }
    )
    @Operation(
        summary = "Detail d'une demande d'insertion par lot",
        description = "Detail d'une demande d'insertion par lot",
        operationId = "3",
        parameters = {
            @Parameter(in = ParameterIn.PATH, name = "id-requete", description = "Indique le numéro de la demande d'insertion par lot.", schema = @Schema(type = "string", format = "uuid")),
            @Parameter(in = ParameterIn.HEADER, name = "Request-Id", description = "Header parameter used to correlate logs from several components", schema = @Schema(type = "string", format = "uuid"))
        }
    )
    //@formatter:on
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER')")
    public ResponseEntity<DemandeResponseDTO> getBySirenAndDatesRangeRest(
        @PathVariable(name = "id-requete", value = "id-requete") @Valid UUID ediRequestId,
        @RequestHeader(
            name = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            value = Constants.REQUEST_ID_HEADER_PARAM_NAME,
            required = false
        ) @Valid UUID requestId
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info("REST request to search for specific tracking request with requestId: {}", requestId);

        DemandeResponseDTO demandeResponseDTO = extentionFlux13Service.getByEdiRequestId(ediRequestId);

        log.info("REST request to search for specific tracking requess with requestId: {} is done successfully", requestId);

        return ResponseEntity.status(HttpStatus.OK).body(demandeResponseDTO);
    }
}
