package com.generix.web.rest;

import com.generix.repository.ReferencesRepository;
import com.generix.service.ReferencesQueryService;
import com.generix.service.ReferencesService;
import com.generix.service.criteria.ReferencesCriteria;
import com.generix.service.dto.ReferencesDTO;
import com.generix.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Operation;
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
 * REST controller for managing {@link com.generix.domain.References}.
 */
@RestController
@RequestMapping("/api")
public class ReferencesResource {

    private final Logger log = LoggerFactory.getLogger(ReferencesResource.class);

    private static final String ENTITY_NAME = "references";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ReferencesService referencesService;

    private final ReferencesRepository referencesRepository;

    private final ReferencesQueryService referencesQueryService;

    public ReferencesResource(
        ReferencesService referencesService,
        ReferencesRepository referencesRepository,
        ReferencesQueryService referencesQueryService
    ) {
        this.referencesService = referencesService;
        this.referencesRepository = referencesRepository;
        this.referencesQueryService = referencesQueryService;
    }

    /**
     * {@code POST  /references} : Create a new references.
     *
     * @param referencesDTO the referencesDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new referencesDTO, or with status {@code 400 (Bad Request)} if the references has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/references")
    public ResponseEntity<ReferencesDTO> createReferences(@Valid @RequestBody ReferencesDTO referencesDTO) throws URISyntaxException {
        log.debug("REST request to save References : {}", referencesDTO);
        if (referencesDTO.getId() != null) {
            throw new BadRequestAlertException("A new references cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ReferencesDTO result = referencesService.save(referencesDTO);
        return ResponseEntity
            .created(new URI("/api/references/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /references/:id} : Updates an existing references.
     *
     * @param id the id of the referencesDTO to save.
     * @param referencesDTO the referencesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated referencesDTO,
     * or with status {@code 400 (Bad Request)} if the referencesDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the referencesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/references/{id}")
    public ResponseEntity<ReferencesDTO> updateReferences(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ReferencesDTO referencesDTO
    ) throws URISyntaxException {
        log.debug("REST request to update References : {}, {}", id, referencesDTO);
        if (referencesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, referencesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!referencesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ReferencesDTO result = referencesService.update(referencesDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, referencesDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /references/:id} : Partial updates given fields of an existing references, field will ignore if it is null
     *
     * @param id the id of the referencesDTO to save.
     * @param referencesDTO the referencesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated referencesDTO,
     * or with status {@code 400 (Bad Request)} if the referencesDTO is not valid,
     * or with status {@code 404 (Not Found)} if the referencesDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the referencesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/references/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ReferencesDTO> partialUpdateReferences(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ReferencesDTO referencesDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update References partially : {}, {}", id, referencesDTO);
        if (referencesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, referencesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!referencesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ReferencesDTO> result = referencesService.partialUpdate(referencesDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, referencesDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /references} : get all the references.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of references in body.
     */
    @GetMapping("/references")
    /* @Operation(
        summary = "Recherche dans l'annuaire",
        description = "Effectuer des recherches sur les critères."
    )*/
    @Operation(
        summary = "Recherche dans l'annuaire",
        description = "This overview provides information on the filter options available" +
        " for querying data related to a References entity. The following filters can be used:" +
        " \n\n- codeLigneAdressage: A string filter that searches for entities with a specific code for address lines." +
        " \n- numSIREN: A long filter that searches for entities with a specific SIREN number." +
        " \n- raisonSociale: A string filter that searches for entities with a specific company name." +
        " \n- typeEntit: A string filter that searches for entities with a specific type." +
        " \n- numSIRET: A long filter that searches for entities with a specific SIRET number." +
        " \n- codeRoutage: A string filter that searches for entities with a specific routing code." +
        " \n- typeCodeRoutage: A string filter that searches for entities with a specific type of routing code." +
        " \n- dateDebutValidite: An instant filter that searches for entities with a specific start date for validity." +
        " \n- dateFinValidite: An instant filter that searches for entities with a specific end date for validity." +
        " \n\nFilter options: \n- equals: Finds entities where the field is equal to the specified value." +
        " This filter is case sensitive. \n- notEquals: Finds entities where the field is not equal to the specified value." +
        " This filter is case sensitive. \n- contains: Finds entities where the field contains the specified value." +
        " Regular expressions can be used to replace characters with '%' to replace some characters and '_' to replace one character." +
        " \n- doesNotContain: Finds entities where the field does not contain the specified value." +
        " Regular expressions can be used to replace characters with '%' to replace some characters and '_' to replace one character." +
        " \n- in: Finds entities where the field exists in the specified values." +
        " \n- notIn: Finds entities where the field does not exist in the specified values."
    )
    public ResponseEntity<List<ReferencesDTO>> getAllReferences(
        ReferencesCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get References by criteria: {}", criteria);
        Page<ReferencesDTO> page = referencesQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        System.out.println(page.getContent());
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /references/count} : count all the references.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/references/count")
    public ResponseEntity<Long> countReferences(ReferencesCriteria criteria) {
        log.debug("REST request to count References by criteria: {}", criteria);
        return ResponseEntity.ok().body(referencesQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /references/:id} : get the "id" references.
     *
     * @param id the id of the referencesDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the referencesDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/references/{id}")
    public ResponseEntity<ReferencesDTO> getReferences(@PathVariable Long id) {
        log.debug("REST request to get References : {}", id);
        Optional<ReferencesDTO> referencesDTO = referencesService.findOne(id);
        return ResponseUtil.wrapOrNotFound(referencesDTO);
    }

    /**
     * {@code DELETE  /references/:id} : delete the "id" references.
     *
     * @param id the id of the referencesDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/references/{id}")
    public ResponseEntity<Void> deleteReferences(@PathVariable Long id) {
        log.debug("REST request to delete References : {}", id);
        referencesService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
