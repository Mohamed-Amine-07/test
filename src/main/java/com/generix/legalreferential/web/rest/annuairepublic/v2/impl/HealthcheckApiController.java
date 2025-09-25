package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import com.generix.legalreferential.web.rest.annuairepublic.v2.HealthcheckApi;
import org.slf4j.*;
import org.springframework.boot.actuate.health.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

@Controller
public class HealthcheckApiController implements HealthcheckApi {

    private final Logger log = LoggerFactory.getLogger(HealthcheckApiController.class);

    private final HealthEndpoint healthEndpoint;

    public HealthcheckApiController(HealthEndpoint healthEndpoint) {
        this.healthEndpoint = healthEndpoint;
    }

    /**
     * GET /healthcheck : Vérifier si la connexion API est opérationnelle. Vérifier si la connexion API est opérationnelle.
     *
     * @return La connexion vers l’API est fonctionnelle. (status code 200) or Erreur interne du serveur. (status code 500) or Service
     *     indisponible. (status code 503)
     */
    @Override
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN')")
    public ResponseEntity<Void> getHealth() {
        log.debug("REST request to check app health");

        HealthComponent healthComponent = this.healthEndpoint.health();
        Status status = healthComponent.getStatus();

        if (status.equals(Status.UP)) {
            return ResponseEntity.status(HttpStatus.OK).build();
        }

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }
}
