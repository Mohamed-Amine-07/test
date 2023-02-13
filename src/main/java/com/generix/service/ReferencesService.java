package com.generix.service;

import com.generix.service.dto.ReferencesDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.domain.References}.
 */
public interface ReferencesService {
    /**
     * Save a references.
     *
     * @param referencesDTO the entity to save.
     * @return the persisted entity.
     */
    ReferencesDTO save(ReferencesDTO referencesDTO);

    /**
     * Updates a references.
     *
     * @param referencesDTO the entity to update.
     * @return the persisted entity.
     */
    ReferencesDTO update(ReferencesDTO referencesDTO);

    /**
     * Partially updates a references.
     *
     * @param referencesDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ReferencesDTO> partialUpdate(ReferencesDTO referencesDTO);

    /**
     * Get all the references.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ReferencesDTO> findAll(Pageable pageable);

    /**
     * Get the "id" references.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ReferencesDTO> findOne(Long id);

    /**
     * Delete the "id" references.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
