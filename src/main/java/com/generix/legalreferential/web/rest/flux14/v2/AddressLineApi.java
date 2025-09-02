package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.dtov2.flux14v2.AddressLinePutRequest;
import com.generix.legalreferential.dtov2.flux14v2.Erreur;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * API for Address Line operations
 */
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
public interface AddressLineApi {
    /**
     * PUT /v1/ligne-adressage : Ligne d'adressage
     *
     * @param requestId Header parameter used to correlate logs from several components (optional)
     * @param addressLinePutRequest  (required)
     * @return OK - Operation succeeded (status code 200)
     *         or Mauvaise requête. La requête est invalide ou ne peut aboutir. (status code 400)
     *         or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401)
     *         or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403)
     *         or Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404)
     *         or Délai de la requête dépassé. (status code 408)
     *         or Erreur de validation des données. (status code 422)
     *         or Le client a émis trop d&#39;appels dans un délai donné. (status code 429)
     *         or Erreur interne du serveur. (status code 500)
     *         or Non implémenté. (status code 501)
     *         or Service indisponible. (status code 503)
     *         or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d&#39;information. (status code default)
     */
    @Operation(
        operationId = "putLigneAdressage",
        summary = "Ligne d'adressage",
        tags = { "Actualisation annuaire" },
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
                description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d'information.",
                content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = Erreur.class))
            ),
        }
    )
    @RequestMapping(method = RequestMethod.PUT, value = "/ligne-adressage", consumes = { "application/json" })
    ResponseEntity<Void> putLigneAdressage(
        @Parameter(
            name = "Request-Id",
            description = "Header parameter used to correlate logs from several components",
            in = ParameterIn.HEADER,
            schema = @Schema(type = "string", format = "uuid")
        ) @RequestHeader(value = "Request-Id", required = false) String requestId,
        @Parameter(
            name = "AddressLinePutRequest",
            description = "",
            required = true
        ) @Valid @org.springframework.web.bind.annotation.RequestBody AddressLinePutRequest addressLinePutRequest
    );
}
