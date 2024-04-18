package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.PermissionsMatrixDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service interface for mapping {@link com.generix.legalreferential.domain.PermissionsMatrix}
 */
public interface PermissionsMatrixService {
    /**
     * Save a PermissionsMatrix.
     *
     * @param permissionsMatrixDTO the entity to save.
     * @return the persisted entity.
     */
    PermissionsMatrixDTO save(PermissionsMatrixDTO permissionsMatrixDTO);

    /**
     * Updates a PermissionsMatrix.
     *
     * @param permissionsMatrixDTO the entity to update.
     * @return the persisted entity.
     */
    PermissionsMatrixDTO update(PermissionsMatrixDTO permissionsMatrixDTO);

    /**
     * Partially updates a PermissionsMatrix.
     *
     * @param permissionsMatrixDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PermissionsMatrixDTO> partialUpdate(PermissionsMatrixDTO permissionsMatrixDTO);

    /**
     * Get all the PermissionsMatrix.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<PermissionsMatrixDTO> findAll(Pageable pageable);

    /**
     * Get the "id" PermissionsMatrix.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PermissionsMatrixDTO> findOne(Long id);

    /**
     * Delete the "id" PermissionsMatrix.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
