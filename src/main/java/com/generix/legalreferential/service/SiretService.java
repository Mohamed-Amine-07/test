package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.CustomSiretDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Siret}.
 */
public interface SiretService {
    /**
     * Save a siret.
     *
     * @param siretDTO the entity to save.
     * @return the persisted entity.
     */
    SiretDTO save(SiretDTO siretDTO);

    /**
     * Updates a siret.
     *
     * @param siretDTO the entity to update.
     * @return the persisted entity.
     */
    SiretDTO update(SiretDTO siretDTO);

    /**
     * Partially updates a siret.
     *
     * @param siretDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SiretDTO> partialUpdate(SiretDTO siretDTO);

    /**
     * Get all the sirets.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SiretDTO> findAll(Pageable pageable);

    /**
     * Get the "id" siret.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SiretDTO> findOne(Long id);

    /**
     * Delete the "id" siret.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    /**
     * Find Siret By sirenNum
     *
     * @param siretNum sirenNum
     * @return the entity
     */
    Optional<CustomSiretDTO> findBySiretNum(String siretNum);
}
