package com.generix.legalreferential.web.rest.flux14.v2;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.servicev2.flux14v2.SirenFlux14v2Service;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing Siren in Flux14v2.
 */
@RestController
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN')")
public class SirenFlux14v2Resource implements SirenApi {

    private static final Logger log = LoggerFactory.getLogger(SirenFlux14v2Resource.class);
    private static final String ENTITY_NAME = "legalReferentialSiren";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SirenFlux14v2Service sirenFlux14v2Service;

    public SirenFlux14v2Resource(SirenFlux14v2Service sirenFlux14v2Service) {
        this.sirenFlux14v2Service = sirenFlux14v2Service;
    }

    @Override
    public ResponseEntity<Void> putSiren(String requestId, SirenPutRequest sirenPutRequest) throws InvalidFormatException {
        requestId = RequestIdAspect.getRequestId();
        log.info("REST request to update Legal entity (siren) v2 with requestId {} : {}", requestId, sirenPutRequest);

        try {
            sirenFlux14v2Service.putSiren(sirenPutRequest);
            return ResponseEntity.ok()
                .headers(
                    HeaderUtil.createEntityUpdateAlert(
                        applicationName,
                        true,
                        ENTITY_NAME,
                        sirenPutRequest.getIdInstance() != null ? sirenPutRequest.getIdInstance().toString() : "unknown"
                    )
                )
                .build();
        } catch (Exception e) {
            log.error("Error processing siren update for instance {}: {}", sirenPutRequest.getIdInstance(), e.getMessage(), e);
            throw e;
        }
    }
}
