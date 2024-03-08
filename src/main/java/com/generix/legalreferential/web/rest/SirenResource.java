package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.SirenQueryService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.criteria.SirenCriteria;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.ConstraintViolationException;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.generix.legalreferential.domain.Siren}.
 */
@Hidden
@RestController
@RequestMapping("/api")
public class SirenResource {

    private final Logger log = LoggerFactory.getLogger(SirenResource.class);

    private static final String ENTITY_NAME = "legalReferentialSiren";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SirenService sirenService;

    private final SirenRepository sirenRepository;

    private final SirenQueryService sirenQueryService;

    public SirenResource(SirenService sirenService, SirenRepository sirenRepository, SirenQueryService sirenQueryService) {
        this.sirenService = sirenService;
        this.sirenRepository = sirenRepository;
        this.sirenQueryService = sirenQueryService;
    }

    /**
     * {@code POST  /sirens} : Create a new siren.
     *
     * @param sirenDTO the sirenDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new sirenDTO, or with status {@code 400 (Bad Request)} if the siren has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/sirens")
    public ResponseEntity<SirenDTO> createSiren(@Valid @RequestBody SirenDTO sirenDTO) throws URISyntaxException {
        log.debug("REST request to save Siren : {}", sirenDTO);
        if (sirenDTO.getId() != null) {
            throw new BadRequestAlertException("A new siren cannot already have an ID", ENTITY_NAME, "idexists");
        }

        SirenDTO result;
        try {
            result = sirenService.save(sirenDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_siren_num")) throw new BadRequestAlertException(
                "Siren Num already in use",
                ENTITY_NAME,
                "numExists"
            ); else throw e;
        }

        return ResponseEntity
            .created(new URI("/api/sirens/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /sirens/:id} : Updates an existing siren.
     *
     * @param id       the id of the sirenDTO to save.
     * @param sirenDTO the sirenDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated sirenDTO,
     * or with status {@code 400 (Bad Request)} if the sirenDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the sirenDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/sirens/{id}")
    public ResponseEntity<SirenDTO> updateSiren(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SirenDTO sirenDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Siren : {}, {}", id, sirenDTO);
        if (sirenDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, sirenDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!sirenRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SirenDTO result;
        try {
            result = sirenService.update(sirenDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_siren_num")) throw new BadRequestAlertException(
                "Siren Num already in use",
                ENTITY_NAME,
                "numExists"
            ); else throw e;
        }

        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, sirenDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /sirens/:id} : Partial updates given fields of an existing siren, field will ignore if it is null
     *
     * @param id       the id of the sirenDTO to save.
     * @param sirenDTO the sirenDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated sirenDTO,
     * or with status {@code 400 (Bad Request)} if the sirenDTO is not valid,
     * or with status {@code 404 (Not Found)} if the sirenDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the sirenDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/sirens/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SirenDTO> partialUpdateSiren(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SirenDTO sirenDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Siren partially : {}, {}", id, sirenDTO);
        if (sirenDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, sirenDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!sirenRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SirenDTO> result;
        try {
            result = sirenService.partialUpdate(sirenDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_siren_num")) throw new BadRequestAlertException(
                "Siren Num already in use",
                ENTITY_NAME,
                "numExists"
            ); else throw e;
        }

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, sirenDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /sirens} : get all the sirens.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of sirens in body.
     */
    @GetMapping("/sirens")
    public ResponseEntity<List<SirenDTO>> getAllSirens(
        SirenCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Sirens by criteria: {}", criteria);
        Page<SirenDTO> page = sirenQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /sirens/count} : count all the sirens.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/sirens/count")
    public ResponseEntity<Long> countSirens(SirenCriteria criteria) {
        log.debug("REST request to count Sirens by criteria: {}", criteria);
        return ResponseEntity.ok().body(sirenQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /sirens/:id} : get the "id" siren.
     *
     * @param id the id of the sirenDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the sirenDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/sirens/{id}")
    public ResponseEntity<SirenDTO> getSiren(@PathVariable Long id) {
        log.debug("REST request to get Siren : {}", id);
        Optional<SirenDTO> sirenDTO = sirenService.findOne(id);
        return ResponseUtil.wrapOrNotFound(sirenDTO);
    }

    /**
     * {@code DELETE  /sirens/:id} : delete the "id" siren.
     *
     * @param id the id of the sirenDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/sirens/{id}")
    public ResponseEntity<Void> deleteSiren(@PathVariable Long id) {
        log.debug("REST request to delete Siren : {}", id);
        sirenService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }


    @GetMapping("/sirens/get-all-data")
    public ResponseEntity<List<SirenDTO>> getAllSiren(
        @org.springdoc.api.annotations.ParameterObject Pageable pageable,
        SirenCriteria criteria,
        int  count
    ) {
        log.debug("REST request to get sirens ");
        Page<SirenDTO> page = sirenQueryService.findAllSiren( criteria , pageable ,count);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
