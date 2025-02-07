package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Siret entity.
 */
@Repository
public interface SiretRepository extends JpaRepository<Siret, Long>, JpaSpecificationExecutor<Siret> {
    @Query(
        value = "SELECT st.* FROM siret st " +
        "LEFT JOIN address_line ad1 ON ad1.fk_address_line_siret_instance_id = st.instance_id " +
        "LEFT JOIN routing_code rt1 ON rt1.fk_routing_code_siret_instance_id = st.instance_id " +
        "LEFT JOIN address_line ad2 ON ad2.fk_address_line_routing_code_instance_id = rt1.instance_id " +
        "WHERE " +
        "st.siret = ?1 " +
        "AND (" +
        "   (" +
        "       ad1.effect_begin_date <= ?2 AND " +
        "       (" +
        "           (ad1.effective_end_date IS NOT NULL AND ?2 <= ad1.effective_end_date) OR " +
        "           (ad1.effective_end_date IS NULL AND ad1.effect_end_date IS NOT NULL AND ?2 <= ad1.effect_end_date) OR " +
        "           (ad1.effective_end_date IS NULL AND ad1.effect_end_date IS NULL) " +
        "       )" +
        "   ) OR " +
        "   (" +
        "       ad2.effect_begin_date <= ?2 AND " +
        "       (" +
        "           (ad2.effective_end_date IS NOT NULL AND ?2 <= ad2.effective_end_date) OR " +
        "           (ad2.effective_end_date IS NULL AND ad2.effect_end_date IS NOT NULL AND ?2 <= ad2.effect_end_date) OR " +
        "           (ad2.effective_end_date IS NULL AND ad2.effect_end_date IS NULL) " +
        "       )" +
        "   )" +
        ")",
        nativeQuery = true
    )
    Optional<Siret> findByCodeInseeAndEnvigueur(String codeInsee, LocalDate dateObservation);

    Optional<Siret> findBySiret(String siret);

    @Query("SELECT s FROM Siret s WHERE s.siret = :siret ORDER BY s.instanceID DESC")
    List<Siret> findLatestSiret(@Param("siret") String siret);



    List<Siret> findByFkSiretSiren_InstanceID(Long instanceId);

}
