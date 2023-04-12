package com.generix.service;

import com.generix.service.dto.RecipientRoutingCodeDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.domain.RecipientRoutingCode}.
 */
public interface RecipientRoutingCodeService {
    /**
     * Save a recipientRoutingCode.
     *
     * @param recipientRoutingCodeDTO the entity to save.
     * @return the persisted entity.
     */
    RecipientRoutingCodeDTO save(RecipientRoutingCodeDTO recipientRoutingCodeDTO);

    /**
     * Updates a recipientRoutingCode.
     *
     * @param recipientRoutingCodeDTO the entity to update.
     * @return the persisted entity.
     */
    RecipientRoutingCodeDTO update(RecipientRoutingCodeDTO recipientRoutingCodeDTO);

    /**
     * Partially updates a recipientRoutingCode.
     *
     * @param recipientRoutingCodeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RecipientRoutingCodeDTO> partialUpdate(RecipientRoutingCodeDTO recipientRoutingCodeDTO);

    /**
     * Get all the recipientRoutingCodes.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RecipientRoutingCodeDTO> findAll(Pageable pageable);
    /**
     * Get all the RecipientRoutingCodeDTO where ReferenceDetails is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<RecipientRoutingCodeDTO> findAllWhereReferenceDetailsIsNull();

    /**
     * Get the "id" recipientRoutingCode.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RecipientRoutingCodeDTO> findOne(Long id);

    /**
     * Delete the "id" recipientRoutingCode.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
