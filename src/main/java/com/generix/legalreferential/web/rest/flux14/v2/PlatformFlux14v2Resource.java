package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.flux14v2.PlatformPutRequest;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.flux14v2.PlatformFlux14v2Service;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

/**
 * REST controller for managing Platform in Flux14v2.
 */
@RestController
@Component
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN')")
@Validated
public class PlatformFlux14v2Resource implements PlatformApi {

    private static final Logger log = LoggerFactory.getLogger(PlatformFlux14v2Resource.class);
    private static final String ENTITY_NAME = "legalReferentialPlatform";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PlatformFlux14v2Service platformFlux14v2Service;

    public PlatformFlux14v2Resource(PlatformFlux14v2Service platformFlux14v2Service) {
        this.platformFlux14v2Service = platformFlux14v2Service;
    }

    @Override
    public ResponseEntity<Void> putPlateforme(String requestId, @Valid PlatformPutRequest platformPutRequest) {
        requestId = RequestIdAspect.getRequestId();
        log.info("REST request to update Platform v2 with requestId {} : {}", requestId, platformPutRequest);

        if (platformPutRequest.getIdInstance() == null) {
            throw new AnnuaireException("L'identifiant d'instance ne peut pas être nul", "Platform", "ID_INSTANCE_NULL", Status.BAD_REQUEST);
        }

        try {
            platformFlux14v2Service.updatePlatform(platformPutRequest);
            log.info("Successfully updated Platform v2 with requestId: {}", requestId);
            return ResponseEntity.ok().build();
        } catch (AnnuaireException e) {
            // Re-throw AnnuaireException to preserve specific business error details
            log.error(
                "Business logic error processing platform update for instance {}: {}",
                platformPutRequest.getIdInstance().getValue(),
                e.getMessage(),
                e
            );
            throw e;
        } catch (Exception e) {
            log.error(
                "Unexpected error processing platform update for instance {}: {}",
                platformPutRequest.getIdInstance() != null ? platformPutRequest.getIdInstance().getValue() : null,
                e.getMessage(),
                e
            );
            throw new AnnuaireException("Erreur inattendue lors du traitement de la plateforme", "Platform", "PROCESSING_ERROR", Status.INTERNAL_SERVER_ERROR);
        }
    }
}
