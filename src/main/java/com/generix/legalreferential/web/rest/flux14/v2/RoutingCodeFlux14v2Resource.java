package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.flux14v2.RoutingCodePutRequest;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.flux14v2.RoutingCodeFlux14v2Service;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;
import tech.jhipster.web.util.HeaderUtil;

/**
 * REST controller for managing Routing Code in Flux14v2.
 */
@RestController
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
public class RoutingCodeFlux14v2Resource implements RoutingCodeApi {

    private static final Logger log = LoggerFactory.getLogger(RoutingCodeFlux14v2Resource.class);
    private static final String ENTITY_NAME = "legalReferentialRoutingCode";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RoutingCodeFlux14v2Service routingCodeFlux14v2Service;

    public RoutingCodeFlux14v2Resource(RoutingCodeFlux14v2Service routingCodeFlux14v2Service) {
        this.routingCodeFlux14v2Service = routingCodeFlux14v2Service;
    }

    @Override
    public ResponseEntity<Void> putCodeRoutage(String requestId, @Valid RoutingCodePutRequest routingCodePutRequest) {
        requestId = RequestIdAspect.getRequestId();
        log.info("REST request to update Routing Code v2 with requestId {} : {}", requestId, routingCodePutRequest);

        if (routingCodePutRequest.getIdInstance() == null || routingCodePutRequest.getIdInstance().getValue() == null) {
            throw new AnnuaireException(
                "L'identifiant d'instance ne peut pas être nul",
                "RoutingCode",
                "ID_INSTANCE_NULL",
                Status.BAD_REQUEST
            );
        }

        try {
            routingCodeFlux14v2Service.updateRoutingCode(routingCodePutRequest);
            String instanceId = routingCodePutRequest.getIdInstance().getValue().toString();

            log.info("Successfully processed Routing Code v2 update with requestId: {}", requestId);
            return ResponseEntity.ok().headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, instanceId)).build();
        } catch (AnnuaireException e) {
            // Re-throw AnnuaireException to preserve specific business error details
            log.error(
                "Business logic error processing routing code update for instance {}: {}",
                routingCodePutRequest.getIdInstance() != null ? routingCodePutRequest.getIdInstance().getValue() : null,
                e.getMessage(),
                e
            );
            throw e;
        } catch (Exception e) {
            log.error(
                "Unexpected error processing routing code update for instance {}: {}",
                routingCodePutRequest.getIdInstance() != null ? routingCodePutRequest.getIdInstance().getValue() : null,
                e.getMessage(),
                e
            );
            throw new AnnuaireException(
                "Erreur inattendue lors du traitement du code routage",
                "RoutingCode",
                "PROCESSING_ERROR",
                Status.INTERNAL_SERVER_ERROR
            );
        }
    }
}
