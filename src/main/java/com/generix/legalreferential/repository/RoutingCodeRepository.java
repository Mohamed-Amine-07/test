package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Optional;

import com.generix.legalreferential.domain.Siret;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RoutingCode entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RoutingCodeRepository extends JpaRepository<RoutingCode, Long>, JpaSpecificationExecutor<RoutingCode> {
    Optional<RoutingCode> findByRoutingCodeID(String routingCodeID);

    @Query("SELECT MAX(rc.instanceID) FROM RoutingCode rc")
    Long findMaxInstanceID();

    Optional<RoutingCode> findByInstanceID(Long idInstance);



    @Query(
        value = "SELECT rout.* FROM routing_code rout " +
        "LEFT JOIN address_line ad1 ON ad1.fk_address_line_routing_code_instance_id = rout.instance_id " +
        "LEFT JOIN siret st ON rout.fk_routing_code_siret_instance_id = st.instance_id " +
        "LEFT JOIN address_line ad2 ON ad2.fk_address_line_siret_instance_id = st.instance_id " +
        "WHERE " +
        "rout.routing_code_id = ?1 AND st.siret = ?2 " +
        "AND (" +
        "   (" +
        "       ad1.effect_begin_date <= ?3 AND " +
        "       (" +
        "           (ad1.effective_end_date IS NOT NULL AND ?3 <= ad1.effective_end_date) OR " +
        "           (ad1.effective_end_date IS NULL AND ad1.effect_end_date IS NOT NULL AND ?3 <= ad1.effect_end_date) OR " +
        "           (ad1.effective_end_date IS NULL AND ad1.effect_end_date IS NULL) " +
        "       )" +
        "   ) OR " +
        "   (" +
        "       ad2.effect_begin_date <= ?3 AND " +
        "       (" +
        "           (ad2.effective_end_date IS NOT NULL AND ?3 <= ad2.effective_end_date) OR " +
        "           (ad2.effective_end_date IS NULL AND ad2.effect_end_date IS NOT NULL AND ?3 <= ad2.effect_end_date) OR " +
        "           (ad2.effective_end_date IS NULL AND ad2.effect_end_date IS NULL) " +
        "       )" +
        "   )" +
        ")",
        nativeQuery = true
    )
    Optional<RoutingCode> findRoutingCodeWithSiretRoutingCodeID(String routingCodeId, String siret, LocalDate dateObservation);


    @Query(
        value = "SELECT rout.*" +
            "FROM routing_code rout " +
            "LEFT JOIN siret st ON rout.fk_routing_code_siret_instance_id = st.instance_id " +
            "WHERE rout.routing_code_id = ?1 AND st.siret = ?2",
        nativeQuery = true
    )
    Optional<RoutingCode> findRoutingCodeByRoutingCodeIDAndSiret(String routingCodeId, String siret);



    List<RoutingCode> findByFkRoutingCodeSiret_InstanceID(Long instanceId);


}
