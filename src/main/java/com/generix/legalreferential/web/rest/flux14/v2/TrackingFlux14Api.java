package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.dtov2.response.ResponseTrackingFlux14;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * API for TrackingFlux14 operations
 */
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
public interface TrackingFlux14Api {
  /**
   * POST /v2/tracking-flux14 : Enregistrer une intégration Flux 14
   *
   * @param requestId Request ID Header (optional)
   * @param trackingFlux14Request  (required)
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
      operationId = "postTrackingFlux14",
      summary = "Enregistrer une intégration Flux 14",
      description = "Permet d'enregistrer les détails et résultats d'une opération d'intégration Flux 14",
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
  @RequestMapping(
      method = RequestMethod.POST,
      value = "/tracking-flux14",
      produces = { "application/json" },
      consumes = { "application/json" }
  )
  ResponseEntity<Void> postTrackingFlux14(
      @Parameter(
          name = "Request-Id",
          description = "Header parameter used to correlate logs from several components",
          in = ParameterIn.HEADER,
          schema = @Schema(type = "string", format = "uuid")
      ) @RequestHeader(value = "Request-Id", required = false) String requestId,
      @Parameter(
          name = "TrackingFlux14Request",
          description = "Données de l'intégration Flux 14",
          required = true
      ) @Valid @RequestBody TrackingFlux14Request trackingFlux14Request
  );

  @Operation(
      operationId = "getTrackingFlux14",
      summary = "Lister Flux 14",
      description = "Retourne une liste paginée des enregistrements Flux 14.",
      tags = { "Actualisation annuaire" },
      parameters = {
          @Parameter(
              name = "limit",
              description = "Taille de page (nombre maximum d'éléments renvoyés).",
              required = false,
              schema = @Schema(type = "integer", minimum = "1", defaultValue = "10"),
              example = "10"
          ),
          @Parameter(
              name = "offset",
              description = "Décalage (index de départ, basé sur 0).",
              required = false,
              schema = @Schema(type = "integer", minimum = "0", defaultValue = "0"),
              example = "0"
          )
      },
      responses = {
          @ApiResponse(
              responseCode = "200",
              description = "Liste complète renvoyée (fin des données).",
              content = @Content(
                  mediaType = "application/json",
                  array = @ArraySchema(schema = @Schema(implementation = ResponseTrackingFlux14.class))
              )
          ),
          @ApiResponse(
              responseCode = "206",
              description = "Partial Content : d'autres éléments existent au-delà de cette page.",
              content = @Content(
                  mediaType = "application/json",
                  array = @ArraySchema(schema = @Schema(implementation = ResponseTrackingFlux14.class))
              )
          ),
          @ApiResponse(
              responseCode = "204",
              description = "Liste vide (aucun élément à renvoyer).",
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
              description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
              content = @Content(schema = @Schema(implementation = Void.class))
          ),
          @ApiResponse(
              responseCode = "404",
              description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée.",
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
              description = "Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information.",
              headers = @Header(
                  name = "Content-Language",
                  description = "Indique la langue dans laquelle la ressource est renvoyée.",
                  schema = @Schema(type = "string")
              ),
              content = @Content(
                  mediaType = "application/problem+json",
                  schema = @Schema(implementation = com.generix.legalreferential.dtov2.response.Erreur.class),
                  examples = @ExampleObject(
                      value = "{ \"type\": \"/chemin/url-de-reference\", \"titre\": \"Le titre de l’erreur\", \"statut\": 599, \"detail\": \"La description de l’erreur\", \"instance\": \"/chemin/url-de-reference#instance-du-contexte\" }"
                  )
              )
          ),
      }
  )
  @RequestMapping(
      method = RequestMethod.GET,
      value = "/tracking-flux14/list",
      produces = { "application/json" }
  )
  ResponseEntity<ResponseTrackingFlux14> getTrackingFlux14(
      @RequestParam(value = "limit", required = false) Integer limit,
      @RequestParam(value = "offset", required = false) Integer offset
  );

}
