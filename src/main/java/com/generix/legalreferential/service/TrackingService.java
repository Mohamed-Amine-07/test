package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.TrackingDTO;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Tracking}.
 */
public interface TrackingService {
    /**
     * Save a tracking entity.
     *
     * @param trackingDTO the entity to save.
     * @return the persisted entity.
     */
    TrackingDTO save(TrackingDTO trackingDTO);

    /**
     * Updates a tracking entity.
     *
     * @param trackingDTO the entity to update.
     * @return the persisted entity.
     */
    TrackingDTO update(TrackingDTO trackingDTO);

    /**
     * Partially updates a tracking entity.
     *
     * @param trackingDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TrackingDTO> partialUpdate(TrackingDTO trackingDTO);

    /**
     * Get all the tracking entities.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TrackingDTO> findAll(Pageable pageable);

    /**
     * Get the "id" tracking entity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TrackingDTO> findOne(UUID id);

    /**
     * Delete the "id" tracking entity.
     *
     * @param id the id of the entity.
     */
    void delete(UUID id);

    /**
     * Retrieves a list of TrackingDTO based on the provided SIREN number
     * and a date range for the request date.
     *
     * @param siren     The SIREN number of the requester.
     * @param startDate The start date of the search range in ISO-8601 format (yyyy-MM-dd'T'HH:mm:ss).
     * @param endDate   The end date of the search range in ISO-8601 format (yyyy-MM-dd'T'HH:mm:ss).
     * @return A list of Tracking entities that match the given SIREN and date range.
     * @throws DateTimeParseException if dateDebut or dateFin cannot be parsed into LocalDateTime.
     */
    List<TrackingDTO> findBySirenAndRequestDateBetween(String siren, LocalDateTime startDate, LocalDateTime endDate);
}
