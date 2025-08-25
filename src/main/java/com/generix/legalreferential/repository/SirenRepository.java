package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Siren;
import java.time.LocalDate;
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
        "LEFT JOIN address_line ad1 ON ad1.fk_address_line_siren_instance_id = sn.instance_id " +
        "LEFT JOIN siret st1 ON st1.fk_siret_siren_instance_id = sn.instance_id " +
        "LEFT JOIN address_line ad2 ON ad2.fk_address_line_siret_instance_id = st1.instance_id " +
        "LEFT JOIN siret st2 ON st2.fk_siret_siren_instance_id = sn.instance_id " +
        "LEFT JOIN routing_code rt1 ON rt1.fk_routing_code_siret_instance_id = st2.instance_id " +
        "LEFT JOIN address_line ad3 ON ad3.fk_address_line_routing_code_instance_id = rt1.instance_id " +
        "WHERE " +
        "sn.siren = ?1 " +
        "AND (" +
        "   (" +
        "       (ad1.effect_begin_date <= ?2 AND " +
        "           (" +
        "               (ad1.effective_end_date IS NOT NULL AND ?2 <= ad1.effective_end_date) OR " +
        "               (ad1.effective_end_date IS NULL AND ad1.effect_end_date IS NOT NULL AND ?2 <= ad1.effect_end_date) OR " +
        "               (ad1.effective_end_date IS NULL AND ad1.effect_end_date IS NULL) " +
        "           )" +
        "       )" +
        "   ) OR " +
        "   (" +
        "       (ad2.effect_begin_date <= ?2 AND " +
        "           (" +
        "               (ad2.effective_end_date IS NOT NULL AND ?2 <= ad2.effective_end_date) OR " +
        "               (ad2.effective_end_date IS NULL AND ad2.effect_end_date IS NOT NULL AND ?2 <= ad2.effect_end_date) OR " +
        "               (ad2.effective_end_date IS NULL AND ad2.effect_end_date IS NULL) " +
        "           )" +
        "       )" +
        "   ) OR " +
        "   (" +
        "       (ad3.effect_begin_date <= ?2 AND " +
        "           (" +
        "               (ad3.effective_end_date IS NOT NULL AND ?2 <= ad3.effective_end_date) OR " +
        "               (ad3.effective_end_date IS NULL AND ad3.effect_end_date IS NOT NULL AND ?2 <= ad3.effect_end_date) OR " +
        "               (ad3.effective_end_date IS NULL AND ad3.effect_end_date IS NULL) " +
        "           )" +
        "       )" +
        "   )" +
        ")",
        nativeQuery = true
    )
    Optional<Siren> findByCodeInseeAndEnvigueur(String sirenNum, LocalDate dateObservation);

    Optional<Siren> findBySiren(String siren);

    @Query("SELECT s FROM Siren s WHERE s.siren = :siren and s.status = 'A' ORDER BY s.instanceID DESC")
    List<Siren> findLatestActiveSiren(@Param("siren") String siren);

    /**
     * Check if a SIREN number exists with a different instance ID
     */
    @Query("SELECT CASE WHEN EXISTS (SELECT 1 FROM Siren s WHERE s.siren = :siren AND s.instanceID != :instanceId) THEN true ELSE false END")
    boolean existsBySirenAndInstanceIdNot(@Param("siren") String siren, @Param("instanceId") Long instanceId);
}
