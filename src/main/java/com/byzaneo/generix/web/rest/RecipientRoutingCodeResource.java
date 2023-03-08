package com.byzaneo.generix.web.rest;

import com.byzaneo.generix.repository.RecipientRoutingCodeRepository;
import com.byzaneo.generix.service.RecipientRoutingCodeQueryService;
import com.byzaneo.generix.service.RecipientRoutingCodeService;
import com.byzaneo.generix.service.criteria.RecipientRoutingCodeCriteria;
import com.byzaneo.generix.service.dto.RecipientRoutingCodeDTO;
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
 * REST controller for managing {@link com.byzaneo.generix.domain.RecipientRoutingCode}.
 */
@RestController
@RequestMapping("/api")
public class RecipientRoutingCodeResource {

    private final Logger log = LoggerFactory.getLogger(RecipientRoutingCodeResource.class);

    private static final String ENTITY_NAME = "recipientRoutingCode";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RecipientRoutingCodeService recipientRoutingCodeService;

    private final RecipientRoutingCodeRepository recipientRoutingCodeRepository;

    private final RecipientRoutingCodeQueryService recipientRoutingCodeQueryService;

    public RecipientRoutingCodeResource(
        RecipientRoutingCodeService recipientRoutingCodeService,
        RecipientRoutingCodeRepository recipientRoutingCodeRepository,
        RecipientRoutingCodeQueryService recipientRoutingCodeQueryService
    ) {
        this.recipientRoutingCodeService = recipientRoutingCodeService;
        this.recipientRoutingCodeRepository = recipientRoutingCodeRepository;
        this.recipientRoutingCodeQueryService = recipientRoutingCodeQueryService;
    }

    /**
     * {@code POST  /recipient-routing-codes} : Create a new recipientRoutingCode.
     *
     * @param recipientRoutingCodeDTO the recipientRoutingCodeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new recipientRoutingCodeDTO, or with status {@code 400 (Bad Request)} if the recipientRoutingCode has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/recipient-routing-codes")
    public ResponseEntity<RecipientRoutingCodeDTO> createRecipientRoutingCode(
        @Valid @RequestBody RecipientRoutingCodeDTO recipientRoutingCodeDTO
    ) throws URISyntaxException {
        log.debug("REST request to save RecipientRoutingCode : {}", recipientRoutingCodeDTO);
        if (recipientRoutingCodeDTO.getId() != null) {
            throw new BadRequestAlertException("A new recipientRoutingCode cannot already have an ID", ENTITY_NAME, "idexists");
        }
        RecipientRoutingCodeDTO result = recipientRoutingCodeService.save(recipientRoutingCodeDTO);
        return ResponseEntity
            .created(new URI("/api/recipient-routing-codes/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /recipient-routing-codes/:id} : Updates an existing recipientRoutingCode.
     *
     * @param id the id of the recipientRoutingCodeDTO to save.
     * @param recipientRoutingCodeDTO the recipientRoutingCodeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recipientRoutingCodeDTO,
     * or with status {@code 400 (Bad Request)} if the recipientRoutingCodeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the recipientRoutingCodeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/recipient-routing-codes/{id}")
    public ResponseEntity<RecipientRoutingCodeDTO> updateRecipientRoutingCode(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RecipientRoutingCodeDTO recipientRoutingCodeDTO
    ) throws URISyntaxException {
        log.debug("REST request to update RecipientRoutingCode : {}, {}", id, recipientRoutingCodeDTO);
        if (recipientRoutingCodeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recipientRoutingCodeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recipientRoutingCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        RecipientRoutingCodeDTO result = recipientRoutingCodeService.update(recipientRoutingCodeDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recipientRoutingCodeDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /recipient-routing-codes/:id} : Partial updates given fields of an existing recipientRoutingCode, field will ignore if it is null
     *
     * @param id the id of the recipientRoutingCodeDTO to save.
     * @param recipientRoutingCodeDTO the recipientRoutingCodeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recipientRoutingCodeDTO,
     * or with status {@code 400 (Bad Request)} if the recipientRoutingCodeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the recipientRoutingCodeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the recipientRoutingCodeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/recipient-routing-codes/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RecipientRoutingCodeDTO> partialUpdateRecipientRoutingCode(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RecipientRoutingCodeDTO recipientRoutingCodeDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update RecipientRoutingCode partially : {}, {}", id, recipientRoutingCodeDTO);
        if (recipientRoutingCodeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recipientRoutingCodeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recipientRoutingCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RecipientRoutingCodeDTO> result = recipientRoutingCodeService.partialUpdate(recipientRoutingCodeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recipientRoutingCodeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /recipient-routing-codes} : get all the recipientRoutingCodes.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of recipientRoutingCodes in body.
     */
    @GetMapping("/recipient-routing-codes")
    public ResponseEntity<List<RecipientRoutingCodeDTO>> getAllRecipientRoutingCodes(
        RecipientRoutingCodeCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get RecipientRoutingCodes by criteria: {}", criteria);
        Page<RecipientRoutingCodeDTO> page = recipientRoutingCodeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /recipient-routing-codes/count} : count all the recipientRoutingCodes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/recipient-routing-codes/count")
    public ResponseEntity<Long> countRecipientRoutingCodes(RecipientRoutingCodeCriteria criteria) {
        log.debug("REST request to count RecipientRoutingCodes by criteria: {}", criteria);
        return ResponseEntity.ok().body(recipientRoutingCodeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /recipient-routing-codes/:id} : get the "id" recipientRoutingCode.
     *
     * @param id the id of the recipientRoutingCodeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the recipientRoutingCodeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/recipient-routing-codes/{id}")
    public ResponseEntity<RecipientRoutingCodeDTO> getRecipientRoutingCode(@PathVariable Long id) {
        log.debug("REST request to get RecipientRoutingCode : {}", id);
        Optional<RecipientRoutingCodeDTO> recipientRoutingCodeDTO = recipientRoutingCodeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(recipientRoutingCodeDTO);
    }

    /**
     * {@code DELETE  /recipient-routing-codes/:id} : delete the "id" recipientRoutingCode.
     *
     * @param id the id of the recipientRoutingCodeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/recipient-routing-codes/{id}")
    public ResponseEntity<Void> deleteRecipientRoutingCode(@PathVariable Long id) {
        log.debug("REST request to delete RecipientRoutingCode : {}", id);
        recipientRoutingCodeService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
