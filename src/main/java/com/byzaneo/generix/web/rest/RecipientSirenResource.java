package com.byzaneo.generix.web.rest;

import com.byzaneo.generix.repository.RecipientSirenRepository;
import com.byzaneo.generix.service.RecipientSirenQueryService;
import com.byzaneo.generix.service.RecipientSirenService;
import com.byzaneo.generix.service.criteria.RecipientSirenCriteria;
import com.byzaneo.generix.service.dto.RecipientSirenDTO;
import com.byzaneo.generix.web.rest.errors.BadRequestAlertException;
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
 * REST controller for managing {@link com.byzaneo.generix.domain.RecipientSiren}.
 */
@RestController
@RequestMapping("/api")
public class RecipientSirenResource {

    private final Logger log = LoggerFactory.getLogger(RecipientSirenResource.class);

    private static final String ENTITY_NAME = "recipientSiren";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RecipientSirenService recipientSirenService;

    private final RecipientSirenRepository recipientSirenRepository;

    private final RecipientSirenQueryService recipientSirenQueryService;

    public RecipientSirenResource(
        RecipientSirenService recipientSirenService,
        RecipientSirenRepository recipientSirenRepository,
        RecipientSirenQueryService recipientSirenQueryService
    ) {
        this.recipientSirenService = recipientSirenService;
        this.recipientSirenRepository = recipientSirenRepository;
        this.recipientSirenQueryService = recipientSirenQueryService;
    }

    /**
     * {@code POST  /recipient-sirens} : Create a new recipientSiren.
     *
     * @param recipientSirenDTO the recipientSirenDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new recipientSirenDTO, or with status {@code 400 (Bad Request)} if the recipientSiren has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/recipient-sirens")
    public ResponseEntity<RecipientSirenDTO> createRecipientSiren(@Valid @RequestBody RecipientSirenDTO recipientSirenDTO)
        throws URISyntaxException {
        log.debug("REST request to save RecipientSiren : {}", recipientSirenDTO);
        if (recipientSirenDTO.getId() != null) {
            throw new BadRequestAlertException("A new recipientSiren cannot already have an ID", ENTITY_NAME, "idexists");
        }
        RecipientSirenDTO result = recipientSirenService.save(recipientSirenDTO);
        return ResponseEntity
            .created(new URI("/api/recipient-sirens/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /recipient-sirens/:id} : Updates an existing recipientSiren.
     *
     * @param id the id of the recipientSirenDTO to save.
     * @param recipientSirenDTO the recipientSirenDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recipientSirenDTO,
     * or with status {@code 400 (Bad Request)} if the recipientSirenDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the recipientSirenDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/recipient-sirens/{id}")
    public ResponseEntity<RecipientSirenDTO> updateRecipientSiren(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RecipientSirenDTO recipientSirenDTO
    ) throws URISyntaxException {
        log.debug("REST request to update RecipientSiren : {}, {}", id, recipientSirenDTO);
        if (recipientSirenDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recipientSirenDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recipientSirenRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        RecipientSirenDTO result = recipientSirenService.update(recipientSirenDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recipientSirenDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /recipient-sirens/:id} : Partial updates given fields of an existing recipientSiren, field will ignore if it is null
     *
     * @param id the id of the recipientSirenDTO to save.
     * @param recipientSirenDTO the recipientSirenDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recipientSirenDTO,
     * or with status {@code 400 (Bad Request)} if the recipientSirenDTO is not valid,
     * or with status {@code 404 (Not Found)} if the recipientSirenDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the recipientSirenDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/recipient-sirens/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RecipientSirenDTO> partialUpdateRecipientSiren(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RecipientSirenDTO recipientSirenDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update RecipientSiren partially : {}, {}", id, recipientSirenDTO);
        if (recipientSirenDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recipientSirenDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recipientSirenRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RecipientSirenDTO> result = recipientSirenService.partialUpdate(recipientSirenDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recipientSirenDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /recipient-sirens} : get all the recipientSirens.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of recipientSirens in body.
     */
    @GetMapping("/recipient-sirens")
    public ResponseEntity<List<RecipientSirenDTO>> getAllRecipientSirens(
        RecipientSirenCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get RecipientSirens by criteria: {}", criteria);
        Page<RecipientSirenDTO> page = recipientSirenQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /recipient-sirens/count} : count all the recipientSirens.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/recipient-sirens/count")
    public ResponseEntity<Long> countRecipientSirens(RecipientSirenCriteria criteria) {
        log.debug("REST request to count RecipientSirens by criteria: {}", criteria);
        return ResponseEntity.ok().body(recipientSirenQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /recipient-sirens/:id} : get the "id" recipientSiren.
     *
     * @param id the id of the recipientSirenDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the recipientSirenDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/recipient-sirens/{id}")
    public ResponseEntity<RecipientSirenDTO> getRecipientSiren(@PathVariable Long id) {
        log.debug("REST request to get RecipientSiren : {}", id);
        Optional<RecipientSirenDTO> recipientSirenDTO = recipientSirenService.findOne(id);
        return ResponseUtil.wrapOrNotFound(recipientSirenDTO);
    }

    /**
     * {@code DELETE  /recipient-sirens/:id} : delete the "id" recipientSiren.
     *
     * @param id the id of the recipientSirenDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/recipient-sirens/{id}")
    public ResponseEntity<Void> deleteRecipientSiren(@PathVariable Long id) {
        log.debug("REST request to delete RecipientSiren : {}", id);
        recipientSirenService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
