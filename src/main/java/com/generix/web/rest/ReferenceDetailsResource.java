package com.generix.web.rest;

import com.generix.repository.ReferenceDetailsRepository;
import com.generix.service.ReferenceDetailsQueryService;
import com.generix.service.ReferenceDetailsService;
import com.generix.service.criteria.FullReferenceDetailsCriteria;
import com.generix.service.criteria.ReferenceDetailsCriteria;
import com.generix.service.dto.ReferenceDetailsDTO;
import com.generix.service.dto.custom.CustomReferenceDetailsDTO;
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
 * REST controller for managing {@link com.generix.domain.ReferenceDetails}.
 */
@RestController
@RequestMapping("/api")
public class ReferenceDetailsResource {

    private final Logger log = LoggerFactory.getLogger(ReferenceDetailsResource.class);

    private static final String ENTITY_NAME = "referenceDetails";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ReferenceDetailsService referenceDetailsService;

    private final ReferenceDetailsRepository referenceDetailsRepository;

    private final ReferenceDetailsQueryService referenceDetailsQueryService;

    public ReferenceDetailsResource(
        ReferenceDetailsService referenceDetailsService,
        ReferenceDetailsRepository referenceDetailsRepository,
        ReferenceDetailsQueryService referenceDetailsQueryService
    ) {
        this.referenceDetailsService = referenceDetailsService;
        this.referenceDetailsRepository = referenceDetailsRepository;
        this.referenceDetailsQueryService = referenceDetailsQueryService;
    }

    /**
     * {@code POST  /reference-details} : Create a new referenceDetails.
     *
     * @param referenceDetailsDTO the referenceDetailsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new referenceDetailsDTO, or with status {@code 400 (Bad Request)} if the referenceDetails has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/reference-details")
    public ResponseEntity<ReferenceDetailsDTO> createReferenceDetails(@Valid @RequestBody ReferenceDetailsDTO referenceDetailsDTO)
        throws URISyntaxException {
        log.debug("REST request to save ReferenceDetails : {}", referenceDetailsDTO);
        if (referenceDetailsDTO.getId() != null) {
            throw new BadRequestAlertException("A new referenceDetails cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ReferenceDetailsDTO result = referenceDetailsService.save(referenceDetailsDTO);
        return ResponseEntity
            .created(new URI("/api/reference-details/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /reference-details/:id} : Updates an existing referenceDetails.
     *
     * @param id the id of the referenceDetailsDTO to save.
     * @param referenceDetailsDTO the referenceDetailsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated referenceDetailsDTO,
     * or with status {@code 400 (Bad Request)} if the referenceDetailsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the referenceDetailsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/reference-details/{id}")
    public ResponseEntity<ReferenceDetailsDTO> updateReferenceDetails(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ReferenceDetailsDTO referenceDetailsDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ReferenceDetails : {}, {}", id, referenceDetailsDTO);
        if (referenceDetailsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, referenceDetailsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!referenceDetailsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ReferenceDetailsDTO result = referenceDetailsService.update(referenceDetailsDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, referenceDetailsDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /reference-details/:id} : Partial updates given fields of an existing referenceDetails, field will ignore if it is null
     *
     * @param id the id of the referenceDetailsDTO to save.
     * @param referenceDetailsDTO the referenceDetailsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated referenceDetailsDTO,
     * or with status {@code 400 (Bad Request)} if the referenceDetailsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the referenceDetailsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the referenceDetailsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/reference-details/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ReferenceDetailsDTO> partialUpdateReferenceDetails(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ReferenceDetailsDTO referenceDetailsDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update ReferenceDetails partially : {}, {}", id, referenceDetailsDTO);
        if (referenceDetailsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, referenceDetailsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!referenceDetailsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ReferenceDetailsDTO> result = referenceDetailsService.partialUpdate(referenceDetailsDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, referenceDetailsDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /reference-details} : get all the referenceDetails.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of referenceDetails in body.
     */
    @GetMapping("/reference-details")
    public ResponseEntity<List<ReferenceDetailsDTO>> getAllReferenceDetails(
        ReferenceDetailsCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get ReferenceDetails by criteria: {}", criteria);
        Page<ReferenceDetailsDTO> page = referenceDetailsQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /reference-details/count} : count all the referenceDetails.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/reference-details/count")
    public ResponseEntity<Long> countReferenceDetails(ReferenceDetailsCriteria criteria) {
        log.debug("REST request to count ReferenceDetails by criteria: {}", criteria);
        return ResponseEntity.ok().body(referenceDetailsQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /reference-details/:id} : get the "id" referenceDetails.
     *
     * @param id the id of the referenceDetailsDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the referenceDetailsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/reference-details/{id}")
    public ResponseEntity<ReferenceDetailsDTO> getReferenceDetails(@PathVariable Long id) {
        log.debug("REST request to get ReferenceDetails : {}", id);
        Optional<ReferenceDetailsDTO> referenceDetailsDTO = referenceDetailsService.findOne(id);
        return ResponseUtil.wrapOrNotFound(referenceDetailsDTO);
    }

    /**
     * {@code DELETE  /reference-details/:id} : delete the "id" referenceDetails.
     *
     * @param id the id of the referenceDetailsDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/reference-details/{id}")
    public ResponseEntity<Void> deleteReferenceDetails(@PathVariable Long id) {
        log.debug("REST request to delete ReferenceDetails : {}", id);
        referenceDetailsService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * {@code GET  /reference-details} : search for a referenceDetails.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of referenceDetails in body.
     */
    @GetMapping("/full-reference-details")
    public ResponseEntity<List<ReferenceDetailsDTO>> searchReferenceDetails(
        FullReferenceDetailsCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get ReferenceDetails by criteria: {}", criteria);
        Page<ReferenceDetailsDTO> page = referenceDetailsQueryService.findByCriteriaFull(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/searchCustomReferenceDetails")
    public ResponseEntity<List<CustomReferenceDetailsDTO>> searchCustomReferenceDetails(
        FullReferenceDetailsCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get ReferenceDetails by criteria: {}", criteria);
        Page<CustomReferenceDetailsDTO> page = referenceDetailsQueryService.findByCriteriaCustom(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
