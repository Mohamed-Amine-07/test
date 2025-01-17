package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.PlatformFlux14DTO;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Platform}.
 */
public interface PlatformFlux14Service {
    /**
     * Updates a platform.
     *
     * @param platformFlux14DTO the entity to update.
     * @return the persisted entity.
     */
    PlatformFlux14DTO updatePlatformFlux14(PlatformFlux14DTO platformFlux14DTO);
}
