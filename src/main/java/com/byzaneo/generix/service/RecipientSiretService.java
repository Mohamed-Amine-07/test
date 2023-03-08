package com.byzaneo.generix.service;

import com.byzaneo.generix.service.dto.RecipientSiretDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.byzaneo.generix.domain.RecipientSiret}.
 */
public interface RecipientSiretService {
    /**
     * Save a recipientSiret.
     *
     * @param recipientSiretDTO the entity to save.
     * @return the persisted entity.
     */
    RecipientSiretDTO save(RecipientSiretDTO recipientSiretDTO);

    /**
     * Updates a recipientSiret.
     *
     * @param recipientSiretDTO the entity to update.
     * @return the persisted entity.
     */
    RecipientSiretDTO update(RecipientSiretDTO recipientSiretDTO);

    /**
     * Partially updates a recipientSiret.
     *
     * @param recipientSiretDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RecipientSiretDTO> partialUpdate(RecipientSiretDTO recipientSiretDTO);

    /**
     * Get all the recipientSirets.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RecipientSiretDTO> findAll(Pageable pageable);

    /**
     * Get the "id" recipientSiret.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RecipientSiretDTO> findOne(Long id);

    /**
     * Delete the "id" recipientSiret.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
