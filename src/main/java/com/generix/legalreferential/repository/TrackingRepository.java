package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Tracking;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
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
    @Query(
        "SELECT t FROM Tracking t WHERE t.requesterSiren = :siren\n" +
        "        AND (CAST(:startDate AS timestamp) IS NULL OR t.requestDate >= :startDate)\n" +
        "        AND (CAST(:endDate AS timestamp) IS NULL OR t.requestDate <= :endDate)"
    )
    List<Tracking> findByRequesterSirenAndRequestDateBetween(
        @Param("siren") String siren,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
}
