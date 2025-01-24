package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14PlatformDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Platform}.
 */
public interface PlatformService {
    /**
     * Save a platform.
     *
     * @param platformDTO the entity to save.
     * @return the persisted entity.
     */
    PlatformDTO save(PlatformDTO platformDTO);

    /**
     * Updates a platform.
     *
     * @param platformDTO the entity to update.
     * @return the persisted entity.
     */
    PlatformDTO update(PlatformDTO platformDTO);

    /**
     * Partially updates a platform.
     *
     * @param platformDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PlatformDTO> partialUpdate(PlatformDTO platformDTO);

    /**
     * Get all the platforms.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<PlatformDTO> findAll(Pageable pageable);

    /**
     * Get the "id" platform.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PlatformDTO> findOne(Long id);

    /**
     * Delete the "id" platform.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    Optional<PlatformDTO> findByMatricule(String matricule);

    RequestFlux14PlatformDTO updatePlatformFlux14(RequestFlux14PlatformDTO requestFlux14PlatformDTO);
}
