package com.byzaneo.generix.service;

import com.byzaneo.generix.service.dto.RecipientSirenDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.byzaneo.generix.domain.RecipientSiren}.
 */
public interface RecipientSirenService {
    /**
     * Save a recipientSiren.
     *
     * @param recipientSirenDTO the entity to save.
     * @return the persisted entity.
     */
    RecipientSirenDTO save(RecipientSirenDTO recipientSirenDTO);

    /**
     * Updates a recipientSiren.
     *
     * @param recipientSirenDTO the entity to update.
     * @return the persisted entity.
     */
    RecipientSirenDTO update(RecipientSirenDTO recipientSirenDTO);

    /**
     * Partially updates a recipientSiren.
     *
     * @param recipientSirenDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RecipientSirenDTO> partialUpdate(RecipientSirenDTO recipientSirenDTO);

    /**
     * Get all the recipientSirens.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RecipientSirenDTO> findAll(Pageable pageable);

    /**
     * Get the "id" recipientSiren.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RecipientSirenDTO> findOne(Long id);

    /**
     * Delete the "id" recipientSiren.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
