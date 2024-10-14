package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Siret;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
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
        "and ( " +
        "(ad1.effect_begin_date < ?2 AND (ad1.effect_end_date IS NULL OR  ad1.effect_end_date > ?2 )) " +
        "OR " +
        "(ad2.effect_begin_date < ?2 AND (ad2.effect_end_date IS NULL OR  ad2.effect_end_date > ?2 )) " +
        ") ",
        nativeQuery = true
    )
    Optional<Siret> findByCodeInseeAndEnvigueur(String codeInsee, LocalDate dateObservation);


    Optional<Siret> findBySiret(String siret);

}
