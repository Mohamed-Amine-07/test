package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.dtov2.response.ResponseTrackingFlux14;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.flux14v2.TrackingFlux14Service;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

/**
 * REST controller for managing TrackingFlux14 in Flux14v2.
 */
@RestController
@Component
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@Validated
public class TrackingFlux14Resource implements TrackingFlux14Api {

  private static final Logger log = LoggerFactory.getLogger(TrackingFlux14Resource.class);
  private static final String ENTITY_NAME = "legalReferentialTrackingFlux14";

  @Value("${jhipster.clientApp.name}")
  private String applicationName;

  private final TrackingFlux14Service trackingFlux14Service;

  public TrackingFlux14Resource(TrackingFlux14Service trackingFlux14Service) {
    this.trackingFlux14Service = trackingFlux14Service;
  }

  @Override
  @PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN')")
  @PostMapping("/tracking-flux14")
  public ResponseEntity<Void> postTrackingFlux14(
      @RequestHeader(value = "Request-Id", required = false) String requestId,
      @Valid @RequestBody TrackingFlux14Request trackingFlux14Request
  ) {
    requestId = RequestIdAspect.getRequestId();
    log.info("REST request to create TrackingFlux14 v2 with requestId {} : {}", requestId, trackingFlux14Request);

    try {
      trackingFlux14Service.save(trackingFlux14Request);
      return ResponseEntity.ok()
          .build();
    }
    catch (AnnuaireException e) {
      throw e;
    }
    catch (Exception e) {
      log.error("Error saving TrackingFlux14", e);
      throw new AnnuaireException(
          "Erreur inattendue lors du traitement du tracking Flux 14",
          ENTITY_NAME,
          "PROCESSING_ERROR",
          Status.INTERNAL_SERVER_ERROR
      );
    }
  }

  @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
  @Override
  public ResponseEntity<ResponseTrackingFlux14> getTrackingFlux14(Integer limit, Integer offset) {
    log.info("REST request to get TrackingFlux14 v2 with limit {} and offset {}", limit, offset);

    int effectiveLimit = (limit != null) ? limit : 10;
    int effectiveOffset = (offset != null) ? offset : 0;

    try {
      Page<TrackingFlux14DTO> result = trackingFlux14Service.getAllFlux14(effectiveLimit, effectiveOffset);
      ResponseTrackingFlux14 responseTrackingFlux14 = new ResponseTrackingFlux14();
      responseTrackingFlux14.setContent(result.getContent());
      responseTrackingFlux14.setTotalElements(result.getTotalElements());

      if (result.isEmpty()) {
        return ResponseEntity.noContent()
            .build();
      }

      boolean hasMore = (effectiveOffset + effectiveLimit) < responseTrackingFlux14.getTotalElements();

      HttpStatus status = hasMore ? HttpStatus.PARTIAL_CONTENT : HttpStatus.OK;

      return ResponseEntity
          .status(status)
          .body(responseTrackingFlux14);

    }
    catch (AnnuaireException e) {
      throw e;
    }
    catch (Exception e) {
      log.error("Error getting TrackingFlux14", e);
      throw new AnnuaireException(
          "Erreur inattendue lors du listage du tracking Flux 14",
          ENTITY_NAME,
          "PROCESSING_LIST_ERROR",
          Status.INTERNAL_SERVER_ERROR
      );
    }
  }
}
