package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.RoutingCodeQueryService;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.criteria.RoutingCodeCriteria;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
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
 * REST controller for managing {@link com.generix.legalreferential.domain.RoutingCode}.
 */
@Hidden
@RestController
@RequestMapping("/api")
@PreAuthorize("hasAuthority('LEGALREF_ADMIN')")
public class RoutingCodeResource {

    private final Logger log = LoggerFactory.getLogger(RoutingCodeResource.class);

    private static final String ENTITY_NAME = "legalReferentialRoutingCode";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RoutingCodeService routingCodeService;

    private final RoutingCodeRepository routingCodeRepository;

    private final RoutingCodeQueryService routingCodeQueryService;

    public RoutingCodeResource(
        RoutingCodeService routingCodeService,
        RoutingCodeRepository routingCodeRepository,
        RoutingCodeQueryService routingCodeQueryService
    ) {
        this.routingCodeService = routingCodeService;
        this.routingCodeRepository = routingCodeRepository;
        this.routingCodeQueryService = routingCodeQueryService;
    }

    /**
     * {@code POST  /routing-codes} : Create a new routingCode.
     *
     * @param routingCodeDTO the routingCodeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new
     * routingCodeDTO, or with status {@code 400 (Bad Request)} if the routingCode has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/routing-codes")
    @Hidden
    public ResponseEntity<RoutingCodeDTO> createRoutingCode(@Valid @RequestBody RoutingCodeDTO routingCodeDTO) throws URISyntaxException {
        this.log.debug("REST request to save RoutingCode : {}", routingCodeDTO);
        if (routingCodeDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("A new routingCode cannot have not an ID", ENTITY_NAME, "idexists");
        }
        RoutingCodeDTO result = this.routingCodeService.save(routingCodeDTO);
        return ResponseEntity
            .created(new URI("/api/routing-codes/" + result.getInstanceID()))
            .headers(HeaderUtil.createEntityCreationAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /routing-codes/:id} : Updates an existing routingCode.
     *
     * @param id the id of the routingCodeDTO to save.
     * @param routingCodeDTO the routingCodeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated routingCodeDTO,
     * or with status {@code 400 (Bad Request)} if the routingCodeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the routingCodeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/routing-codes/{id}")
    @Hidden
    public ResponseEntity<RoutingCodeDTO> updateRoutingCode(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RoutingCodeDTO routingCodeDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to update RoutingCode : {}, {}", id, routingCodeDTO);
        if (routingCodeDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, routingCodeDTO.getInstanceID())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!this.routingCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        RoutingCodeDTO result = this.routingCodeService.update(routingCodeDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, routingCodeDTO.getInstanceID().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /routing-codes/:id} : Partial updates given fields of an existing routingCode, field will ignore if it is null
     *
     * @param id the id of the routingCodeDTO to save.
     * @param routingCodeDTO the routingCodeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated routingCodeDTO,
     * or with status {@code 400 (Bad Request)} if the routingCodeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the routingCodeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the routingCodeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/routing-codes/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @Hidden
    public ResponseEntity<RoutingCodeDTO> partialUpdateRoutingCode(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RoutingCodeDTO routingCodeDTO
    ) throws URISyntaxException {
        this.log.debug("REST request to partial update RoutingCode partially : {}, {}", id, routingCodeDTO);
        if (routingCodeDTO.getInstanceID() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, routingCodeDTO.getInstanceID())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!this.routingCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RoutingCodeDTO> result = this.routingCodeService.partialUpdate(routingCodeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, routingCodeDTO.getInstanceID().toString())
        );
    }

    /**
     * {@code GET  /routing-codes} : get all the routingCodes.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of routingCodes in body.
     */
    @GetMapping("/routing-codes")
    @Hidden
    public ResponseEntity<List<RoutingCodeDTO>> getAllRoutingCodes(
        RoutingCodeCriteria criteria,
        @ParameterObject Pageable pageable
    ) {
        this.log.debug("REST request to get RoutingCodes by criteria: {}", criteria);
        Page<RoutingCodeDTO> page = this.routingCodeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /routing-codes/count} : count all the routingCodes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/routing-codes/count")
    @Hidden
    public ResponseEntity<Long> countRoutingCodes(RoutingCodeCriteria criteria) {
        this.log.debug("REST request to count RoutingCodes by criteria: {}", criteria);
        return ResponseEntity.ok().body(this.routingCodeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /routing-codes/:id} : get the "id" routingCode.
     *
     * @param id the id of the routingCodeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the routingCodeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/routing-codes/{id}")
    @Hidden
    public ResponseEntity<RoutingCodeDTO> getRoutingCode(@PathVariable Long id) {
        this.log.debug("REST request to get RoutingCode : {}", id);
        Optional<RoutingCodeDTO> routingCodeDTO = this.routingCodeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(routingCodeDTO);
    }

    /**
     * {@code DELETE  /routing-codes/:id} : delete the "id" routingCode.
     *
     * @param id the id of the routingCodeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/routing-codes/{id}")
    @Hidden
    public ResponseEntity<Void> deleteRoutingCode(@PathVariable Long id) {
        this.log.debug("REST request to delete RoutingCode : {}", id);
        this.routingCodeService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(this.applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
