package com.generix.web.rest;

import com.generix.repository.RecipientSiretRepository;
import com.generix.service.RecipientSiretQueryService;
import com.generix.service.RecipientSiretService;
import com.generix.service.criteria.RecipientSiretCriteria;
import com.generix.service.dto.RecipientSiretDTO;
import com.generix.web.rest.errors.BadRequestAlertException;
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
 * REST controller for managing {@link com.generix.domain.RecipientSiret}.
 */
@RestController
@RequestMapping("/api")
public class RecipientSiretResource {

    private final Logger log = LoggerFactory.getLogger(RecipientSiretResource.class);

    private static final String ENTITY_NAME = "recipientSiret";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RecipientSiretService recipientSiretService;

    private final RecipientSiretRepository recipientSiretRepository;

    private final RecipientSiretQueryService recipientSiretQueryService;

    public RecipientSiretResource(
        RecipientSiretService recipientSiretService,
        RecipientSiretRepository recipientSiretRepository,
        RecipientSiretQueryService recipientSiretQueryService
    ) {
        this.recipientSiretService = recipientSiretService;
        this.recipientSiretRepository = recipientSiretRepository;
        this.recipientSiretQueryService = recipientSiretQueryService;
    }

    /**
     * {@code POST  /recipient-sirets} : Create a new recipientSiret.
     *
     * @param recipientSiretDTO the recipientSiretDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new recipientSiretDTO, or with status {@code 400 (Bad Request)} if the recipientSiret has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/recipient-sirets")
    public ResponseEntity<RecipientSiretDTO> createRecipientSiret(@Valid @RequestBody RecipientSiretDTO recipientSiretDTO)
        throws URISyntaxException {
        log.debug("REST request to save RecipientSiret : {}", recipientSiretDTO);
        if (recipientSiretDTO.getId() != null) {
            throw new BadRequestAlertException("A new recipientSiret cannot already have an ID", ENTITY_NAME, "idexists");
        }
        RecipientSiretDTO result = recipientSiretService.save(recipientSiretDTO);
        return ResponseEntity
            .created(new URI("/api/recipient-sirets/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /recipient-sirets/:id} : Updates an existing recipientSiret.
     *
     * @param id the id of the recipientSiretDTO to save.
     * @param recipientSiretDTO the recipientSiretDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recipientSiretDTO,
     * or with status {@code 400 (Bad Request)} if the recipientSiretDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the recipientSiretDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/recipient-sirets/{id}")
    public ResponseEntity<RecipientSiretDTO> updateRecipientSiret(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RecipientSiretDTO recipientSiretDTO
    ) throws URISyntaxException {
        log.debug("REST request to update RecipientSiret : {}, {}", id, recipientSiretDTO);
        if (recipientSiretDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recipientSiretDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recipientSiretRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        RecipientSiretDTO result = recipientSiretService.update(recipientSiretDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recipientSiretDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /recipient-sirets/:id} : Partial updates given fields of an existing recipientSiret, field will ignore if it is null
     *
     * @param id the id of the recipientSiretDTO to save.
     * @param recipientSiretDTO the recipientSiretDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recipientSiretDTO,
     * or with status {@code 400 (Bad Request)} if the recipientSiretDTO is not valid,
     * or with status {@code 404 (Not Found)} if the recipientSiretDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the recipientSiretDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/recipient-sirets/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RecipientSiretDTO> partialUpdateRecipientSiret(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RecipientSiretDTO recipientSiretDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update RecipientSiret partially : {}, {}", id, recipientSiretDTO);
        if (recipientSiretDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recipientSiretDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recipientSiretRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RecipientSiretDTO> result = recipientSiretService.partialUpdate(recipientSiretDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recipientSiretDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /recipient-sirets} : get all the recipientSirets.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of recipientSirets in body.
     */
    @GetMapping("/recipient-sirets")
    public ResponseEntity<List<RecipientSiretDTO>> getAllRecipientSirets(
        RecipientSiretCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get RecipientSirets by criteria: {}", criteria);
        Page<RecipientSiretDTO> page = recipientSiretQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /recipient-sirets/count} : count all the recipientSirets.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/recipient-sirets/count")
    public ResponseEntity<Long> countRecipientSirets(RecipientSiretCriteria criteria) {
        log.debug("REST request to count RecipientSirets by criteria: {}", criteria);
        return ResponseEntity.ok().body(recipientSiretQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /recipient-sirets/:id} : get the "id" recipientSiret.
     *
     * @param id the id of the recipientSiretDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the recipientSiretDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/recipient-sirets/{id}")
    public ResponseEntity<RecipientSiretDTO> getRecipientSiret(@PathVariable Long id) {
        log.debug("REST request to get RecipientSiret : {}", id);
        Optional<RecipientSiretDTO> recipientSiretDTO = recipientSiretService.findOne(id);
        return ResponseUtil.wrapOrNotFound(recipientSiretDTO);
    }

    /**
     * {@code DELETE  /recipient-sirets/:id} : delete the "id" recipientSiret.
     *
     * @param id the id of the recipientSiretDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/recipient-sirets/{id}")
    public ResponseEntity<Void> deleteRecipientSiret(@PathVariable Long id) {
        log.debug("REST request to delete RecipientSiret : {}", id);
        recipientSiretService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
