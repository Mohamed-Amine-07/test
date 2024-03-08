package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.AddressLineQueryService;
import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.criteria.AddressLineCriteria;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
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
 * REST controller for managing {@link com.generix.legalreferential.domain.AddressLine}.
 */
@Hidden
@RestController
@RequestMapping("/api")
public class AddressLineResource {

    private final Logger log = LoggerFactory.getLogger(AddressLineResource.class);

    private static final String ENTITY_NAME = "legalReferentialAddressLine";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AddressLineService addressLineService;

    private final AddressLineRepository addressLineRepository;

    private final AddressLineQueryService addressLineQueryService;

    public AddressLineResource(
        AddressLineService addressLineService,
        AddressLineRepository addressLineRepository,
        AddressLineQueryService addressLineQueryService
    ) {
        this.addressLineService = addressLineService;
        this.addressLineRepository = addressLineRepository;
        this.addressLineQueryService = addressLineQueryService;
    }

    /**
     * {@code POST  /address-lines} : Create a new addressLine.
     *
     * @param addressLineDTO the addressLineDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new addressLineDTO, or with status {@code 400 (Bad Request)} if the addressLine has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/address-lines")
    public ResponseEntity<AddressLineDTO> createAddressLine(@Valid @RequestBody AddressLineDTO addressLineDTO) throws URISyntaxException {
        log.debug("REST request to save AddressLine : {}", addressLineDTO);
        if (addressLineDTO.getId() != null) {
            throw new BadRequestAlertException("A new addressLine cannot already have an ID", ENTITY_NAME, "idexists");
        }

        if (addressLineDTO.getPlatformPeriodStart().compareTo(addressLineDTO.getPlatformPeriodEnd()) > 0) {
            throw new BadRequestAlertException("Platform period start must be before Platform period end", ENTITY_NAME, "maxDateExceeded");
        }

        AddressLineDTO result;
        try {
            result = addressLineService.save(addressLineDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_address_line_code")) throw new BadRequestAlertException(
                "Address Line Code already in use",
                ENTITY_NAME,
                "codeExists"
            ); else throw e;
        }

        return ResponseEntity
            .created(new URI("/api/address-lines/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /address-lines/:id} : Updates an existing addressLine.
     *
     * @param id the id of the addressLineDTO to save.
     * @param addressLineDTO the addressLineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated addressLineDTO,
     * or with status {@code 400 (Bad Request)} if the addressLineDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the addressLineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/address-lines/{id}")
    public ResponseEntity<AddressLineDTO> updateAddressLine(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AddressLineDTO addressLineDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AddressLine : {}, {}", id, addressLineDTO);
        if (addressLineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, addressLineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!addressLineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        if (addressLineDTO.getPlatformPeriodStart().compareTo(addressLineDTO.getPlatformPeriodEnd()) > 0) {
            throw new BadRequestAlertException("Platform period start must be before Platform period end", ENTITY_NAME, "maxDateExceeded");
        }

        AddressLineDTO result;
        try {
            result = addressLineService.update(addressLineDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_address_line_code")) throw new BadRequestAlertException(
                "Address Line Code already in use",
                ENTITY_NAME,
                "codeExists"
            ); else throw e;
        }

        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, addressLineDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /address-lines/:id} : Partial updates given fields of an existing addressLine, field will ignore if it is null
     *
     * @param id the id of the addressLineDTO to save.
     * @param addressLineDTO the addressLineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated addressLineDTO,
     * or with status {@code 400 (Bad Request)} if the addressLineDTO is not valid,
     * or with status {@code 404 (Not Found)} if the addressLineDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the addressLineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/address-lines/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AddressLineDTO> partialUpdateAddressLine(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AddressLineDTO addressLineDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AddressLine partially : {}, {}", id, addressLineDTO);
        if (addressLineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, addressLineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!addressLineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        if (addressLineDTO.getPlatformPeriodStart().compareTo(addressLineDTO.getPlatformPeriodEnd()) > 0) {
            throw new BadRequestAlertException("Platform period start must be before Platform period end", ENTITY_NAME, "maxDateExceeded");
        }

        Optional<AddressLineDTO> result;
        try {
            result = addressLineService.partialUpdate(addressLineDTO);
        } catch (DataIntegrityViolationException e) {
            if (e.getRootCause().getMessage().contains("unique_address_line_code")) throw new BadRequestAlertException(
                "Address Line Code already in use",
                ENTITY_NAME,
                "codeExists"
            ); else throw e;
        }

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, addressLineDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /address-lines} : get all the addressLines.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of addressLines in body.
     */
    @GetMapping("/address-lines")
    public ResponseEntity<List<AddressLineDTO>> getAllAddressLines(
        AddressLineCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get AddressLines by criteria: {}", criteria);
        Page<AddressLineDTO> page = addressLineQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /address-lines/count} : count all the addressLines.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/address-lines/count")
    public ResponseEntity<Long> countAddressLines(AddressLineCriteria criteria) {
        log.debug("REST request to count AddressLines by criteria: {}", criteria);
        return ResponseEntity.ok().body(addressLineQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /address-lines/:id} : get the "id" addressLine.
     *
     * @param id the id of the addressLineDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the addressLineDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/address-lines/{id}")
    public ResponseEntity<AddressLineDTO> getAddressLine(@PathVariable Long id) {
        log.debug("REST request to get AddressLine : {}", id);
        Optional<AddressLineDTO> addressLineDTO = addressLineService.findOne(id);
        return ResponseUtil.wrapOrNotFound(addressLineDTO);
    }

    /**
     * {@code DELETE  /address-lines/:id} : delete the "id" addressLine.
     *
     * @param id the id of the addressLineDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/address-lines/{id}")
    public ResponseEntity<Void> deleteAddressLine(@PathVariable Long id) {
        log.debug("REST request to delete AddressLine : {}", id);
        addressLineService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    @GetMapping("/address-lines/get-all-data")
    public ResponseEntity<List<AddressLineDTO>> getAllAddressLines(
        @org.springdoc.api.annotations.ParameterObject Pageable pageable,
        AddressLineCriteria criteria,
        int count
    ) {
        log.debug("REST request to get AddressLines ");
        Page<AddressLineDTO> page = addressLineQueryService.findAllAdresseLine(criteria, pageable, count);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
}
