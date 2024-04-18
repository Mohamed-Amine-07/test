package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.custom.CustomSiretDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.ResponseUtil;

@RestController
@RequestMapping("/api/v1/siret")
@Tag(name = "siret", description = "Établissement par numéro de Siret")
public class AnnuaireSireTResource {

    private final Logger log = LoggerFactory.getLogger(AnnuaireSireTResource.class);

    private final SiretService siretService;

    public AnnuaireSireTResource(SiretService siretService) {
        this.siretService = siretService;
    }

    /**
     * {@code GET  /:siretNum} : get the "siretNum" siret.
     *
     * @param id the siretNum of the siretDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the siretDTO, or
     * with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Consulter un établissement selon un siret.", description = "Retourne le détail d'un établissement.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Retourne une entreprise.",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomSiretDTO.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Mauvaise requête. La requête était invalide ou ne peut aboutir.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Non autorisé. La requête nécessite l'authentification de l'utilisateur.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Non autorisé. Le serveur a compris la requête mais la refuse ou l'accès n'est pas autorisé.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Non trouvée. Il n'y a pas de ressource à l'URI donnée",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "408",
                description = "Délai de la requête dépassé.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "422",
                description = "Erreur de validation des données.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "429",
                description = "Le client a émis trop d'appels dans un délai donné.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur.",
                content = @Content(mediaType = "application/json")
            ),
            @ApiResponse(responseCode = "501", description = "Non implémenté.", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "503", description = "Service indisponible.", content = @Content(mediaType = "application/json")),
            @ApiResponse(
                responseCode = "default",
                description = "Une erreur est survenue - voir le code status et le json problem pour plus d’information.",
                content = @Content(mediaType = "application/json")
            ),
        }
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity<CustomSiretDTO> getSiretBySirenNum(
        @Parameter(description = "Correspond à l’id d’un établissement.<br>" + "Example : dcsc456sdcsdcs556") @PathVariable String id
    ) {
        log.debug("REST request to get Siret by siretNum: {}", id);
        Optional<CustomSiretDTO> siretDTO = siretService.findBySiretNum(id);
        return ResponseUtil.wrapOrNotFound(siretDTO);
    }
}
