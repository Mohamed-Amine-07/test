package com.generix.legalreferential.web.rest;

import static com.generix.legalreferential.service.dto.custom.flux13.Examples.*;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.config.Constants;
import com.generix.legalreferential.service.ExtentionFlux13Service;
import com.generix.legalreferential.service.dto.custom.flux13.*;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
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
import java.util.List;
import java.util.UUID;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/v1/lignes-annuaire-et-codes-routage")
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
public class SuperviseurRessource {

    private final Logger log = LoggerFactory.getLogger(SuperviseurRessource.class);

    private final ExtentionFlux13Service extentionFlux13Service;

    public SuperviseurRessource(ExtentionFlux13Service extentionFlux13Service) {
        this.extentionFlux13Service = extentionFlux13Service;
    }
    //
    //    @GetMapping("")
    //    //@formatter:off
    //    @ApiResponses(
    //        value = {
    //            @ApiResponse(responseCode = "200", description = "Résultat de recherche de demandes d'insertion par lot", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema = @Schema(implementation = DemandeResponseDTO.class)), examples = @ExampleObject(value = Examples.GET_LIST_DEMANDES_REQUEST_DTO_EXAMPLE))),
    //            @ApiResponse(responseCode = "400", description = "Mauvaise requête. La requête est invalide ou ne peut aboutir.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "401", description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "403", description = "Non autorisé. Le serveur comprend la requête mais la refuse ou l'accès n'est pas autorisé.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "404", description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "408", description = "Délai de la requête dépassé.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "422", description = "Erreur de validation des données.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "429", description = "Le client a émis trop d'appels dans un délai donné.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(schema = @Schema(hidden = true))),
    //            @ApiResponse(responseCode = "default", description = "Une erreur est survenue - Voir le code de statut et la réponse JSON pour plus d'information.", content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, examples = @ExampleObject(value = Examples.REST_ERROR_EXAMPLE))),
    //        }
    //    )
    //    @Operation(
    //        summary = "Recherche requetes basées sur le siren demandeur",
    //        description = "Recherche requetes basées sur le siren demandeur",
    //        operationId = "1",
    //        parameters = {
    //            @Parameter(in = ParameterIn.QUERY, name = "siren", description = "Indique le numéro de la SIREN.", schema = @Schema(type = "string", example = "702042755")),
    //            @Parameter(in = ParameterIn.QUERY, name = "date-debut", description = "Indique la date de début de l'intervalle.", schema = @Schema(type = "string", format = "date", example = "2025-01-01")),
    //            @Parameter(in = ParameterIn.QUERY, name = "date-fin", description = "Indique la date de fin de l'intervalle.", schema = @Schema(type = "string", format = "date", example = "2025-02-28")),
    //            @Parameter(in = ParameterIn.HEADER, name = "Request-Id", description = "Header parameter used to correlate logs from several components", schema = @Schema(type = "string", format = "uuid"))
    //        }
    //    )
    //    //@formatter:on
    //    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_CUSTOMER')")
    //    public ResponseEntity<List<DemandeResponseDTO>> getBySirenAndDatesRangeRest(
    //        @RequestParam(name = "siren", value = "siren") @Valid @SirenNumberConstraint String siren,
    //        @RequestParam(name = "date-debut", value = "date-debut", required = false) @Valid @DateFormatConstraint String dateDebut,
    //        @RequestParam(name = "date-fin", value = "date-fin", required = false) @Valid @DateFormatConstraint String dateFin,
    //        @RequestHeader(
    //            name = Constants.REQUEST_ID_HEADER_PARAM_NAME,
    //            value = Constants.REQUEST_ID_HEADER_PARAM_NAME,
    //            required = false
    //        ) @Valid UUID requestId
    //    ) {
    //        requestId = UUID.fromString(RequestIdAspect.getRequestId());
    //        log.info("REST request to search for tracking requests with requestId: {}", requestId);
    //
    //        List<DemandeResponseDTO> demandeResponseDTOList = extentionFlux13Service.getBySirenAndDatesRange(siren, dateDebut, dateFin);
    //
    //        log.info("REST request to search for tracking requests with requestId: {} is done successfully", requestId);
    //
    //        return ResponseEntity.status(HttpStatus.OK).body(demandeResponseDTOList);
    //    }
}
