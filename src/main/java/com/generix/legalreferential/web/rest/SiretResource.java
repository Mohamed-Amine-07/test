package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SiretQueryService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.criteria.SiretCriteria;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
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
 * REST controller for managing {@link com.generix.legalreferential.domain.Siret}.
 */
@Hidden
@RestController
@RequestMapping("/api")
public class SiretResource {

    private final Logger log = LoggerFactory.getLogger(SiretResource.class);

    private static final String ENTITY_NAME = "legalReferentialSiret";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SiretService siretService;

    private final SiretRepository siretRepository;

    private final SiretQueryService siretQueryService;

    public SiretResource(SiretService siretService, SiretRepository siretRepository, SiretQueryService siretQueryService) {
        this.siretService = siretService;
        this.siretRepository = siretRepository;
        this.siretQueryService = siretQueryService;
    }

    /**
     * {@code POST  /sirets} : Create a new siret.
     *
     * @param siretDTO the siretDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new siretDTO, or with status {@code 400 (Bad Request)} if the siret has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/sirets")
    public ResponseEntity<SiretDTO> createSiret(@Valid @RequestBody SiretDTO siretDTO) throws URISyntaxException {
        log.debug("REST request to save Siret : {}", siretDTO);
        if (siretDTO.getId() != null) {
            throw new BadRequestAlertException("A new siret cannot already have an ID", ENTITY_NAME, "idexists");
        }

        SiretDTO result;
        try {
            result = siretService.save(siretDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_siret_num")) throw new BadRequestAlertException(
                "Siret Num already in use",
                ENTITY_NAME,
                "numExists"
            ); else throw e;
        }

        return ResponseEntity
            .created(new URI("/api/sirets/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /sirets/:id} : Updates an existing siret.
     *
     * @param id the id of the siretDTO to save.
     * @param siretDTO the siretDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated siretDTO,
     * or with status {@code 400 (Bad Request)} if the siretDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the siretDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/sirets/{id}")
    public ResponseEntity<SiretDTO> updateSiret(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SiretDTO siretDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Siret : {}, {}", id, siretDTO);
        if (siretDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, siretDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!siretRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SiretDTO result;
        try {
            result = siretService.update(siretDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_siret_num")) throw new BadRequestAlertException(
                "Siret Num already in use",
                ENTITY_NAME,
                "numExists"
            ); else throw e;
        }

        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, siretDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /sirets/:id} : Partial updates given fields of an existing siret, field will ignore if it is null
     *
     * @param id the id of the siretDTO to save.
     * @param siretDTO the siretDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated siretDTO,
     * or with status {@code 400 (Bad Request)} if the siretDTO is not valid,
     * or with status {@code 404 (Not Found)} if the siretDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the siretDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/sirets/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SiretDTO> partialUpdateSiret(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SiretDTO siretDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Siret partially : {}, {}", id, siretDTO);
        if (siretDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, siretDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!siretRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SiretDTO> result;
        try {
            result = siretService.partialUpdate(siretDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_siret_num")) throw new BadRequestAlertException(
                "Siret Num already in use",
                ENTITY_NAME,
                "numExists"
            ); else throw e;
        }

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, siretDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /sirets} : get all the sirets.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of sirets in body.
     */
    @GetMapping("/sirets")
    public ResponseEntity<List<SiretDTO>> getAllSirets(
        SiretCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Sirets by criteria: {}", criteria);
        Page<SiretDTO> page = siretQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /sirets/count} : count all the sirets.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/sirets/count")
    public ResponseEntity<Long> countSirets(SiretCriteria criteria) {
        log.debug("REST request to count Sirets by criteria: {}", criteria);
        return ResponseEntity.ok().body(siretQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /sirets/:id} : get the "id" siret.
     *
     * @param id the id of the siretDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the siretDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/sirets/{id}")
    public ResponseEntity<SiretDTO> getSiret(@PathVariable Long id) {
        log.debug("REST request to get Siret : {}", id);
        Optional<SiretDTO> siretDTO = siretService.findOne(id);
        return ResponseUtil.wrapOrNotFound(siretDTO);
    }

    /**
     * {@code DELETE  /sirets/:id} : delete the "id" siret.
     *
     * @param id the id of the siretDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/sirets/{id}")
    public ResponseEntity<Void> deleteSiret(@PathVariable Long id) {
        log.debug("REST request to delete Siret : {}", id);
        siretService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }


    @GetMapping("/sirets/get-all-data")
    public ResponseEntity<List<SiretDTO>> getAllSiren(
        @org.springdoc.api.annotations.ParameterObject Pageable pageable,
        SiretCriteria criteria,
        int  count
    ) {
        log.debug("REST request to get sirets ");
        Page<SiretDTO> page = siretQueryService.findAllSiret(criteria, pageable ,count);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
