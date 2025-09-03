package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Siren;
import java.time.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Siren entity.
 */
@Repository
public interface SirenRepository extends JpaRepository<Siren, Long>, JpaSpecificationExecutor<Siren> {
    @Query(
        value = "SELECT sn.* FROM siren sn " +
        "WHERE " +
        "sn.siren = ?1 " +
        "AND " +
         "sn.created_date <= ?2 ",
        nativeQuery = true
    )
    Optional<Siren> findByCodeInseeAndEnvigueur(String sirenNum, LocalDateTime dateObservation);

    Optional<Siren> findBySiren(String siren);

    @Query("SELECT s FROM Siren s WHERE s.siren = :siren and s.status = 'A' ORDER BY s.instanceID DESC")
    List<Siren> findLatestActiveSiren(@Param("siren") String siren);

    /**
     * Check if a SIREN number exists with a different instance ID
     */
    @Query("SELECT CASE WHEN EXISTS (SELECT 1 FROM Siren s WHERE s.siren = :siren AND s.instanceID != :instanceId) THEN true ELSE false END")
    boolean existsBySirenAndInstanceIdNot(@Param("siren") String siren, @Param("instanceId") Long instanceId);
}
