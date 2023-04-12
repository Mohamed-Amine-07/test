package com.generix.service;

import com.generix.service.dto.ReferenceDetailsDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.domain.ReferenceDetails}.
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
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ReferenceDetailsDTO> findAll(Pageable pageable);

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
