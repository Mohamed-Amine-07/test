package com.generix.web.rest;

import com.generix.repository.ReferenceDetailsRepository;
import com.generix.service.ReferenceDetailsQueryService;
import com.generix.service.ReferenceDetailsService;
import com.generix.service.criteria.FullReferenceDetailsCriteria;
import com.generix.service.criteria.ReferenceDetailsCriteria;
import com.generix.service.dto.ReferenceDetailsDTO;
import com.generix.service.dto.custom.CustomReferenceDetailsDTO;
import com.generix.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.generix.domain.ReferenceDetails}.
 */
@RestController
@RequestMapping("/api/v1")
@Tag(name = "lignes-annuaires", description = "Recherche des lignes d'annuaires selon des paramètres")
public class ReferenceResource {

    private final Logger log = LoggerFactory.getLogger(ReferenceResource.class);

    private static final String ENTITY_NAME = "Annuaires";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ReferenceDetailsQueryService referenceDetailsQueryService;

    public ReferenceResource(ReferenceDetailsQueryService referenceDetailsQueryService) {
        this.referenceDetailsQueryService = referenceDetailsQueryService;
    }

    @GetMapping("/LignesAnnuaires")
    @Operation(
        summary = "API de recherche dans l'annuaire",
        description = "Recherche des références détaillées dans l'annuaire en fonction des critères de recherche fournis. " +
        "Les critères de recherche peuvent inclure les éléments suivants :\n" +
        "- codeLigneAdressage : filtre de type chaîne de caractères pour le code ligne d'adressage de la référence détaillée.\n" +
        "- Siren : filtre de type chaîne de caractères pour le numéro SIREN de l'entreprise liée à la référence détaillée.\n" +
        "- DenominationEntreprise : filtre de type chaîne de caractères pour la dénomination de l'entreprise liée à la référence détaillée.\n" +
        "- typeEntite: filter by type of destination entity (PUBLIQUE, ASSUJETTI)\n" +
        "- siret : filtre de type chaîne de caractères pour le numéro SIRET de l'entreprise liée à la référence détaillée.\n" +
        "- codeRoutage : filtre de type chaîne de caractères pour le code de routage de la référence détaillée.\n" +
        "- typeCodeRoutage : filtre de type chaîne de caractères pour le type de code de routage de la référence détaillée.\n" +
        "- dateDebutValidite : filtre pour la date de début de validité de la référence détaillée.\n" +
        "- dateFinValidite : filtre pour la date de fin de validité de la référence détaillée.\n\n" +
        "Note: To search using the 'contains' operator, use the special character '%' to replace a set of characters and the '_' character to replace a single character."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Successful operation",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomReferenceDetailsDTO.class))
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(mediaType = "application/json")),
        }
    )
    public ResponseEntity<List<CustomReferenceDetailsDTO>> searchReferenceDetails(
        FullReferenceDetailsCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get ReferenceDetails by criteria: {}", criteria);
        Page<CustomReferenceDetailsDTO> page = referenceDetailsQueryService.findByCriteriaCustom(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
