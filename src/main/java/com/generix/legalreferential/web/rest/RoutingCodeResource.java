package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.RoutingCodeQueryService;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.criteria.RoutingCodeCriteria;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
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
 * REST controller for managing {@link com.generix.legalreferential.domain.RoutingCode}.
 */
@Hidden
@RestController
@RequestMapping("/api")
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
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new routingCodeDTO, or with status {@code 400 (Bad Request)} if the routingCode has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/routing-codes")
    public ResponseEntity<RoutingCodeDTO> createRoutingCode(@Valid @RequestBody RoutingCodeDTO routingCodeDTO) throws URISyntaxException {
        log.debug("REST request to save RoutingCode : {}", routingCodeDTO);
        if (routingCodeDTO.getId() != null) {
            throw new BadRequestAlertException("A new routingCode cannot already have an ID", ENTITY_NAME, "idexists");
        }

        RoutingCodeDTO result;
        try {
            result = routingCodeService.save(routingCodeDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_routing_code")) throw new BadRequestAlertException(
                "Routing Code already in use",
                ENTITY_NAME,
                "codeExists"
            ); else throw e;
        }
        return ResponseEntity
            .created(new URI("/api/routing-codes/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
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
    public ResponseEntity<RoutingCodeDTO> updateRoutingCode(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RoutingCodeDTO routingCodeDTO
    ) throws URISyntaxException {
        log.debug("REST request to update RoutingCode : {}, {}", id, routingCodeDTO);
        if (routingCodeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, routingCodeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!routingCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        RoutingCodeDTO result;
        try {
            result = routingCodeService.update(routingCodeDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_routing_code")) throw new BadRequestAlertException(
                "Routing Code already in use",
                ENTITY_NAME,
                "codeExists"
            ); else throw e;
        }

        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, routingCodeDTO.getId().toString()))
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
    public ResponseEntity<RoutingCodeDTO> partialUpdateRoutingCode(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RoutingCodeDTO routingCodeDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update RoutingCode partially : {}, {}", id, routingCodeDTO);
        if (routingCodeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, routingCodeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!routingCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RoutingCodeDTO> result;
        try {
            result = routingCodeService.partialUpdate(routingCodeDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_routing_code")) throw new BadRequestAlertException(
                "Routing Code already in use",
                ENTITY_NAME,
                "codeExists"
            ); else throw e;
        }

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, routingCodeDTO.getId().toString())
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
    public ResponseEntity<List<RoutingCodeDTO>> getAllRoutingCodes(
        RoutingCodeCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get RoutingCodes by criteria: {}", criteria);
        Page<RoutingCodeDTO> page = routingCodeQueryService.findByCriteria(criteria, pageable);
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
    public ResponseEntity<Long> countRoutingCodes(RoutingCodeCriteria criteria) {
        log.debug("REST request to count RoutingCodes by criteria: {}", criteria);
        return ResponseEntity.ok().body(routingCodeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /routing-codes/:id} : get the "id" routingCode.
     *
     * @param id the id of the routingCodeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the routingCodeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/routing-codes/{id}")
    public ResponseEntity<RoutingCodeDTO> getRoutingCode(@PathVariable Long id) {
        log.debug("REST request to get RoutingCode : {}", id);
        Optional<RoutingCodeDTO> routingCodeDTO = routingCodeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(routingCodeDTO);
    }

    /**
     * {@code DELETE  /routing-codes/:id} : delete the "id" routingCode.
     *
     * @param id the id of the routingCodeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/routing-codes/{id}")
    public ResponseEntity<Void> deleteRoutingCode(@PathVariable Long id) {
        log.debug("REST request to delete RoutingCode : {}", id);
        routingCodeService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }



    @GetMapping("/routing-codes/get-all-data")
    public ResponseEntity<List<RoutingCodeDTO>> getAllRoutingCode(
        @org.springdoc.api.annotations.ParameterObject Pageable pageable,
        RoutingCodeCriteria criteria,
        int  count
    ) {
        log.debug("REST request to get RoutingCodes ");
        Page<RoutingCodeDTO> page = routingCodeQueryService.findAllRoutingCode(criteria, pageable ,count);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
