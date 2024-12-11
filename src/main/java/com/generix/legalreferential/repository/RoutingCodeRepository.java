package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

import java.util.Optional;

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
        value = "SELECT rout.* " +
            "FROM routing_code rout " +
            "LEFT JOIN  siret s ON s.instance_id = rout.fk_routing_code_siret_instance_id " +
            "WHERE s.siret = ?1 " +
            "AND rout.routing_code_id = ?2 " +
            "AND (rout.created_date IS NULL OR rout.created_date > ?3)",
        nativeQuery = true
    )
    Optional<RoutingCode> findRoutingCodeWithSiretRoutingCodeID(
        String siret,
        String routingCodeId,
        LocalDate createdDate
    );
}



