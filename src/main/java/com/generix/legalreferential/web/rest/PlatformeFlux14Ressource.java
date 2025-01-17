package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.service.PlatformFlux14Service;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.dto.PlatformFlux14DTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.HeaderUtil;

@Hidden
@RestController
@RequestMapping("/flux14/v1")
@PreAuthorize("hasAuthority('LEGALREF_SYNCHRONIZER')")
public class PlatformeFlux14Ressource {

    private final Logger log = LoggerFactory.getLogger(PlatformResource.class);

    private static final String ENTITY_NAME = "legalReferentialFlux14Platform";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PlatformFlux14Service platformFlux14Service;

    public PlatformeFlux14Ressource(PlatformFlux14Service platformFlux14Service) {
        this.platformFlux14Service = platformFlux14Service;
    }

    @PutMapping("/plateforme")
    public ResponseEntity<PlatformFlux14DTO> updatePlatformFromPpf(@Valid @RequestBody PlatformFlux14DTO platformFlux14DTO) {
        this.log.debug("REST request to update Platform from Flux 14 : {}", platformFlux14DTO);
        if (platformFlux14DTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        PlatformFlux14DTO result = this.platformFlux14Service.updatePlatformFlux14(platformFlux14DTO);
        return ResponseEntity
            .ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, platformFlux14DTO.getIdInstance().toString())
            )
            .body(result);
    }
}
