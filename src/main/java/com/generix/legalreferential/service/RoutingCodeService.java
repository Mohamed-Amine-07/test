package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.RoutingCode}.
 */
public interface RoutingCodeService {
    /**
     * Save a routingCode.
     *
     * @param routingCodeDTO the entity to save.
     * @return the persisted entity.
     */
    RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO);

    /**
     * Updates a routingCode.
     *
     * @param routingCodeDTO the entity to update.
     * @return the persisted entity.
     */
    RoutingCodeDTO update(RoutingCodeDTO routingCodeDTO);

    /**
     * Partially updates a routingCode.
     *
     * @param routingCodeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RoutingCodeDTO> partialUpdate(RoutingCodeDTO routingCodeDTO);

    /**
     * Get all the routingCodes.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RoutingCodeDTO> findAll(Pageable pageable);
    /**
     * Get all the RoutingCodeDTO where FkRoutingCodeAddressLine is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<RoutingCodeDTO> findAllWhereFkRoutingCodeAddressLineIsNull();

    /**
     * Get the "id" routingCode.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RoutingCodeDTO> findOne(Long id);

    /**
     * Delete the "id" routingCode.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
