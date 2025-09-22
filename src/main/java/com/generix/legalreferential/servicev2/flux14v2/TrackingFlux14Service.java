package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.*;
import org.springframework.data.domain.Page;

/**
 * Service Interface for managing TrackingFlux14.
 */
public interface TrackingFlux14Service {
  /**
   * Save a flux14Integration.
   *
   * @param request the entity to save.
   */
  void save(TrackingFlux14Request request);

  Page<TrackingFlux14DTO> getAllFlux14(int limit, int offset);

}
