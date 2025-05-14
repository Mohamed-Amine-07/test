package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SiretQueryService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.criteria.SiretCriteria;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
@PreAuthorize("hasAuthority('LEGALREF_ADMIN')")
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
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new
     * siretDTO, or with status {@code 400 (Bad Request)} if the siret has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/sirets")
    @Hidden
    public ResponseEntity<SiretDTO> createSiret(@Valid @RequestBody SiretDTO siretDTO) throws URISyntaxException {
        this.log.debug("REST request to save Siret : {}", siretDTO);
        if (siretDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("A new siret cannot have not an ID", ENTITY_NAME, "idexists");
        }
        SiretDTO result = this.siretService.save(siretDTO);
        return ResponseEntity
            .created(new URI("/api/sirets/" + result.getInstanceID()))
            .headers(HeaderUtil.createEntityCreationAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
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
    @Hidden
    public ResponseEntity<SiretDTO> updateSiret(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SiretDTO siretDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to update Siret : {}, {}", id, siretDTO);
        if (siretDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, siretDTO.getInstanceID())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!this.siretRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SiretDTO result = this.siretService.update(siretDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, siretDTO.getInstanceID().toString()))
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
    @Hidden
    public ResponseEntity<SiretDTO> partialUpdateSiret(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SiretDTO siretDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to partial update Siret partially : {}, {}", id, siretDTO);
        if (siretDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, siretDTO.getInstanceID())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!this.siretRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SiretDTO> result = this.siretService.partialUpdate(siretDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, siretDTO.getInstanceID().toString())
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
    @Hidden
    public ResponseEntity<List<SiretDTO>> getAllSirets(
        SiretCriteria criteria,
        @ParameterObject Pageable pageable
    ) {
        this.log.debug("REST request to get Sirets by criteria: {}", criteria);
        Page<SiretDTO> page = this.siretQueryService.findByCriteria(criteria, pageable);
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
    @Hidden
    public ResponseEntity<Long> countSirets(SiretCriteria criteria) {
        this.log.debug("REST request to count Sirets by criteria: {}", criteria);
        return ResponseEntity.ok().body(this.siretQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /sirets/:id} : get the "id" siret.
     *
     * @param id the id of the siretDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the siretDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/sirets/{id}")
    @Hidden
    public ResponseEntity<SiretDTO> getSiret(@PathVariable Long id) {
        this.log.debug("REST request to get Siret : {}", id);
        Optional<SiretDTO> siretDTO = this.siretService.findOne(id);
        return ResponseUtil.wrapOrNotFound(siretDTO);
    }

    /**
     * {@code DELETE  /sirets/:id} : delete the "id" siret.
     *
     * @param id the id of the siretDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/sirets/{id}")
    @Hidden
    public ResponseEntity<Void> deleteSiret(@PathVariable Long id) {
        this.log.debug("REST request to delete Siret : {}", id);
        this.siretService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(this.applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
