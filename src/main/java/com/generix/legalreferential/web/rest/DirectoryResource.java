package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.CustomAddressLineQueryService;
import com.generix.legalreferential.service.criteria.CustomAddressLineCriteria;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.PaginationUtil;

@RestController
@RequestMapping("/api/v1/ligne-annuaire")
@Tag(name = "annuaires-adresse", description = "Recherche des lignes d'annuaires selon des paramètres")
public class DirectoryResource {

    private final Logger log = LoggerFactory.getLogger(DirectoryResource.class);

    private final CustomAddressLineQueryService customAddressLineQueryService;

    public DirectoryResource(CustomAddressLineQueryService customAddressLineQueryService) {
        this.customAddressLineQueryService = customAddressLineQueryService;
    }

    @GetMapping("/recherche")
    @Operation(
        summary = "API de recherche dans l'annuaire",
        description = "Recherche des adresses détaillées dans l'annuaire en fonction des critères de recherche fournis. " +
        "Les critères de recherche peuvent inclure les éléments suivants :\n" +
        "- addressLineCode : filtre de type chaîne de caractères pour le code ligne d'adressage de la référence détaillée.\n" +
        "- sirenNum : filtre de type chaîne de caractères pour le numéro SIREN de l'entreprise liée à la référence détaillée.\n" +
        "- siretNum : filtre de type chaîne de caractères pour la dénomination de l'entreprise liée à la référence détaillée.\n" +
        "- companyName: filter by type chaîne de caractères  pour le nom d'entreprise \n" +
        " \n <b>Note: </b>" +
        "<br/> les critères de recherche sont de type StringFilter: " +
        "<br/> Class for filtering attributes with {@link java.lang.String} type. " +
        "<br/> It can be added to a criteria class as a member, to support the following query parameters: " +
        "<br/><code> " +
        "<br/> fieldName.equals='something' " +
        "<br/> fieldName.notEquals='something' " +
        "<br/> fieldName.specified=true " +
        "<br/> fieldName.specified=false " +
        "<br/> fieldName.in='something','other' " +
        "<br/> fieldName.notIn='something','other'" +
        "<br/> fieldName.contains='thing'" +
        "<br/> fieldName.doesNotContain='thing'" +
        "<br/> </code> " +
        "<br /> To search using the 'contains' operator, use the special character '%' to replace a set of characters and the '_' character to replace a single character."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Successful operation",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomAddressLineDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Params error", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(mediaType = "application/json")),
        }
    )
    public ResponseEntity<List<CustomAddressLineDTO>> searchAddressDetails(
        CustomAddressLineCriteria criteria,
        @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get CustomAddressLineDTO by criteria: {}", criteria);
        if (criteria == null || criteria.isEmpty()) {
            throw new BadRequestAlertException("Min. one criteria is mandatory", "CustomAddressLineDTO", "criteria");
        }
        Page<CustomAddressLineDTO> page = customAddressLineQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/createbigdb")
    public boolean createBigDB() {
        customAddressLineQueryService.createBigDb();
        return true;
    }
}
