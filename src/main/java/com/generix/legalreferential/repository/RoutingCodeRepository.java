package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.RoutingCode;
import java.time.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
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
        "LEFT JOIN siret st ON rout.fk_routing_code_siret_instance_id = st.instance_id " +
        "WHERE " +
        "rout.routing_code_id = ?1 AND st.siret = ?2 AND st.created_date <= ?3 ",
        nativeQuery = true
    )
    Optional<RoutingCode> findRoutingCodeWithSiretRoutingCodeID(String routingCodeId, String siret, LocalDateTime dateObservation);

    @Query(
        value = "SELECT rout.*" +
        "FROM routing_code rout " +
        "LEFT JOIN siret st ON rout.fk_routing_code_siret_instance_id = st.instance_id " +
        "WHERE rout.routing_code_id = ?1 AND st.siret = ?2 AND rout.status = 'A'",
        nativeQuery = true
    )
    Optional<RoutingCode> findLatestActiveRoutingCodeAndSiret(String routingCodeId, String siret);

    @Query(
        value = "SELECT rout.*" +
        "FROM routing_code rout " +
        "LEFT JOIN siret st ON rout.fk_routing_code_siret_instance_id = st.instance_id " +
        "WHERE rout.routing_code_id = ?1 AND st.siret = ?2",
        nativeQuery = true
    )
    Optional<RoutingCode> findByRoutingCodeAndSiret(String routingCodeId, String siret);

    List<RoutingCode> findByFkRoutingCodeSiretInstanceID(Long instanceId);
}
