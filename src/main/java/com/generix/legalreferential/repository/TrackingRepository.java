package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Tracking;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Platform entity.
 */
@Repository
public interface TrackingRepository extends JpaRepository<Tracking, UUID>, JpaSpecificationExecutor<Tracking> {
    /**
     * Finds all tracking records for a given requester SIREN within a specified date range.
     *
     * @param siren The SIREN number of the requester.
     * @param startDate      The start date of the request date range.
     * @param endDate        The end date of the request date range.
     * @return A list of TrackingDTO matching the given SIREN and date range.
     */
    List<Tracking> findByRequesterSirenAndRequestDateBetween(String siren, LocalDateTime startDate, LocalDateTime endDate);
}
