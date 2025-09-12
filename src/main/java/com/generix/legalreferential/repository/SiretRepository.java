package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Siret;
import java.time.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Siret entity.
 */
@Repository
public interface SiretRepository extends JpaRepository<Siret, Long>, JpaSpecificationExecutor<Siret> {
    @Query(
        value = "SELECT st.* FROM siret st " +
        "WHERE " +
        "st.siret = ?1 " +
        "AND st.created_date <= ?2",
        nativeQuery = true
    )
    Optional<Siret> findByCodeInseeAndEnvigueur(String codeInsee, LocalDateTime dateObservation);

    Optional<Siret> findBySiret(String siret);

    @Query("SELECT s FROM Siret s WHERE s.siret = :siret and s.status = 'A' ORDER BY s.instanceID DESC")
    List<Siret> findLatestActiveSiret(@Param("siret") String siret);

    List<Siret> findByFkSiretSirenInstanceID(Long instanceId);
}
