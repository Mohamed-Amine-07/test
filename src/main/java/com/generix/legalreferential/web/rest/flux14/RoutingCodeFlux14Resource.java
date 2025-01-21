package com.generix.legalreferential.web.rest.flux14;

import static org.hibernate.id.IdentifierGenerator.ENTITY_NAME;

import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing routing codes.
 */
@RestController
@RequestMapping("/flux14/v1")
@Tag(name = "Actualisation annuaire", description = "flux 14")
public class RoutingCodeFlux14Resource {

    private static final Logger log = LoggerFactory.getLogger(RoutingCodeFlux14Resource.class);
    private final RoutingCodeService routingCodeService;

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    @Autowired
    public RoutingCodeFlux14Resource(RoutingCodeService routingCodeService) {
        this.routingCodeService = routingCodeService;
    }

    @PutMapping("/code-routage")
    public ResponseEntity<RequestFlux14RoutingCodeDTO> updateRoutingCode(
        @Valid @RequestBody RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO
    ) {
        //routingCodeService.update(requestFlux14RoutingCodeDTO);
        this.log.info("REST request to update Routing Code : {}", requestFlux14RoutingCodeDTO);

        if (requestFlux14RoutingCodeDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }
        routingCodeService.findOne(requestFlux14RoutingCodeDTO.getIdInstance());
        RoutingCodeDTO result = routingCodeService.updateRoutingCodeFromFlux14(requestFlux14RoutingCodeDTO);
        if (result != null) {
            requestFlux14RoutingCodeDTO.setIdInstance(result.getInstanceID());
            return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
                .body(requestFlux14RoutingCodeDTO);
        } else {
            return ResponseEntity
                .ok()
                .headers(
                    HeaderUtil.createEntityDeletionAlert(
                        applicationName,
                        true,
                        "SIRET",
                        requestFlux14RoutingCodeDTO.getIdInstance().toString()
                    )
                )
                .build();
        }
    }
}
