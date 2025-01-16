package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.PlatformRepository;
import com.generix.legalreferential.service.PlatformQueryService;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.criteria.PlatformCriteria;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.PpfPlatformDTO;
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
 * REST controller for managing {@link com.generix.legalreferential.domain.Platform}.
 */
@Hidden
@RestController
@RequestMapping("/api")
@PreAuthorize("hasAuthority('LEGALREF_ADMIN')")
public class PlatformResource {

    private final Logger log = LoggerFactory.getLogger(PlatformResource.class);

    private static final String ENTITY_NAME = "legalReferentialPlatform";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PlatformService platformService;

    private final PlatformRepository platformRepository;

    private final PlatformQueryService platformQueryService;

    public PlatformResource(
        PlatformService platformService,
        PlatformRepository platformRepository,
        PlatformQueryService platformQueryService
    ) {
        this.platformService = platformService;
        this.platformRepository = platformRepository;
        this.platformQueryService = platformQueryService;
    }

    /**
     * {@code POST  /platforms} : Create a new platform.
     *
     * @param platformDTO the platformDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new
     * platformDTO, or with status {@code 400 (Bad Request)} if the platform has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/platforms")
    @Hidden
    public ResponseEntity<PlatformDTO> createPlatform(@Valid @RequestBody PlatformDTO platformDTO) throws URISyntaxException {
        this.log.debug("REST request to save Platform : {}", platformDTO);
        if (platformDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("A new platform cannot have not an ID", ENTITY_NAME, "idexists");
        }
        PlatformDTO result = this.platformService.save(platformDTO);
        return ResponseEntity
            .created(new URI("/api/platforms/" + result.getInstanceID()))
            .headers(HeaderUtil.createEntityCreationAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /platforms/:id} : Updates an existing platform.
     *
     * @param id          the id of the platformDTO to save.
     * @param platformDTO the platformDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated
     * platformDTO, or with status {@code 400 (Bad Request)} if the platformDTO is not valid, or with
     * status {@code 500 (Internal Server Error)} if the platformDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/platforms/{id}")
    @Hidden
    public ResponseEntity<PlatformDTO> updatePlatform(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PlatformDTO platformDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to update Platform : {}, {}", id, platformDTO);
        if (platformDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, platformDTO.getInstanceID())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!this.platformRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        PlatformDTO result = this.platformService.update(platformDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, platformDTO.getInstanceID().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /platforms/:id} : Partial updates given fields of an existing platform, field
     * will ignore if it is null
     *
     * @param id          the id of the platformDTO to save.
     * @param platformDTO the platformDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated
     * platformDTO, or with status {@code 400 (Bad Request)} if the platformDTO is not valid, or with
     * status {@code 404 (Not Found)} if the platformDTO is not found, or with status
     * {@code 500 (Internal Server Error)} if the platformDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/platforms/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @Hidden
    public ResponseEntity<PlatformDTO> partialUpdatePlatform(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PlatformDTO platformDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to partial update Platform partially : {}, {}", id, platformDTO);
        if (platformDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, platformDTO.getInstanceID())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!this.platformRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PlatformDTO> result = this.platformService.partialUpdate(platformDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, platformDTO.getInstanceID().toString())
        );
    }

    /**
     * {@code GET  /platforms} : get all the platforms.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of platforms in
     * body.
     */
    @GetMapping("/platforms")
    @Hidden
    public ResponseEntity<List<PlatformDTO>> getAllPlatforms(
        PlatformCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        this.log.debug("REST request to get Platforms by criteria: {}", criteria);
        Page<PlatformDTO> page = this.platformQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /platforms/count} : count all the platforms.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/platforms/count")
    @Hidden
    public ResponseEntity<Long> countPlatforms(PlatformCriteria criteria) {
        this.log.debug("REST request to count Platforms by criteria: {}", criteria);
        return ResponseEntity.ok().body(this.platformQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /platforms/:id} : get the "id" platform.
     *
     * @param id the id of the platformDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the platformDTO,
     * or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/platforms/{id}")
    @Hidden
    public ResponseEntity<PlatformDTO> getPlatform(@PathVariable Long id) {
        this.log.debug("REST request to get Platform : {}", id);
        Optional<PlatformDTO> platformDTO = this.platformService.findOne(id);
        return ResponseUtil.wrapOrNotFound(platformDTO);
    }

    /**
     * {@code DELETE  /platforms/:id} : delete the "id" platform.
     *
     * @param id the id of the platformDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/platforms/{id}")
    @Hidden
    public ResponseEntity<Void> deletePlatform(@PathVariable Long id) {
        this.log.debug("REST request to delete Platform : {}", id);
        this.platformService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(this.applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    ///internal apis

    @PutMapping("/v1/plateforme")
    public ResponseEntity<PpfPlatformDTO> updatePlatformFromPpf(@Valid @RequestBody PpfPlatformDTO ppfPlatformDTO) {
        if (ppfPlatformDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        PpfPlatformDTO result = this.platformService.updatePlatformFromPPF(ppfPlatformDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, ppfPlatformDTO.getInstanceID().toString()))
            .body(result);
    }
}
