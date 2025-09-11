package com.generix.legalreferential.web.rest.annuairepublic.v2;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.extensions.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Generated;
import java.util.Optional;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
@Validated
@Tag(
    name = "healthcheck",
    description = "Réservé au superviseur",
    extensions = @Extension(name = "x-order", properties = @ExtensionProperty(name = "position", value = "5"))
)
@RequestMapping("/ppf/annuaire-public/v2")
public interface HealthcheckApi {
    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /healthcheck : Vérifier si la connexion API est opérationnelle.
     * Vérifier si la connexion API est opérationnelle.
     *
     * @return La connexion vers l’API est fonctionnelle. (status code 200)
     *         or Erreur interne du serveur. (status code 500)
     *         or Service indisponible. (status code 503)
     */
    @Operation(
        operationId = "getHealth",
        summary = "Vérifier si la connexion API est opérationnelle.",
        description = "Vérifier si la connexion API est opérationnelle.",
        tags = { "healthcheck" },
        responses = {
            @ApiResponse(responseCode = "200", description = "La connexion vers l’API est fonctionnelle."),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur."),
            @ApiResponse(responseCode = "503", description = "Service indisponible."),
        },
        security = { @SecurityRequirement(name = "bearer_auth") }
    )
    @RequestMapping(method = RequestMethod.GET, value = "/healthcheck")
    default ResponseEntity<Void> getHealth() {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }
}
