package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.PlatformPutRequest;

/**
 * Service Interface for managing Platform in Flux14v2.
 */
public interface PlatformFlux14v2Service {

    /**
     * Update a platform.
     *
     * @param platformPutRequest the entity to update.
     * @return the persisted entity.
     */
    void updatePlatform(PlatformPutRequest platformPutRequest);
}
