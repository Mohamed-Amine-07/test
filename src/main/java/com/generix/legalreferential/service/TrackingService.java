package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.TrackingDTO;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Tracking}.
 */
public interface TrackingService {
    /**
     * Save a tracking entity.
     *
     * @param trackingDTO the entity to save.
     * @return the persisted entity.
     */
    TrackingDTO save(TrackingDTO trackingDTO);

    /**
     * Updates a tracking entity.
     *
     * @param trackingDTO the entity to update.
     * @return the persisted entity.
     */
    TrackingDTO update(TrackingDTO trackingDTO);

    /**
     * Partially updates a tracking entity.
     *
     * @param trackingDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TrackingDTO> partialUpdate(TrackingDTO trackingDTO);

    /**
     * Get all the tracking entities.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TrackingDTO> findAll(Pageable pageable);

    /**
     * Get the "id" tracking entity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TrackingDTO> findOne(UUID id);

    /**
     * Delete the "id" tracking entity.
     *
     * @param id the id of the entity.
     */
    void delete(UUID id);
}
