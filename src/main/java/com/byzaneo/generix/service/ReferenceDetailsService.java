package com.byzaneo.generix.service;

import com.byzaneo.generix.service.dto.ReferenceDetailsDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.byzaneo.generix.domain.ReferenceDetails}.
 */
public interface ReferenceDetailsService {
    /**
     * Save a referenceDetails.
     *
     * @param referenceDetailsDTO the entity to save.
     * @return the persisted entity.
     */
    ReferenceDetailsDTO save(ReferenceDetailsDTO referenceDetailsDTO);

    /**
     * Updates a referenceDetails.
     *
     * @param referenceDetailsDTO the entity to update.
     * @return the persisted entity.
     */
    ReferenceDetailsDTO update(ReferenceDetailsDTO referenceDetailsDTO);

    /**
     * Partially updates a referenceDetails.
     *
     * @param referenceDetailsDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ReferenceDetailsDTO> partialUpdate(ReferenceDetailsDTO referenceDetailsDTO);

    /**
     * Get all the referenceDetails.
     *
     * @return the list of entities.
     */
    List<ReferenceDetailsDTO> findAll();

    /**
     * Get the "id" referenceDetails.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ReferenceDetailsDTO> findOne(Long id);

    /**
     * Delete the "id" referenceDetails.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
