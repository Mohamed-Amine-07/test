package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Request;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Response;

/**
 * Service Interface for managing TrackingFlux14.
 */
public interface TrackingFlux14Service {
    /**
     * Save a flux14Integration.
     *
     * @param request the entity to save.
     * @return the persisted entity.
     */
    TrackingFlux14Response save(TrackingFlux14Request request);
}
