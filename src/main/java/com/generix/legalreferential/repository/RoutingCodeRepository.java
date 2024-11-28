package com.generix.legalreferential.repository;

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


    @Query("SELECT rout FROM RoutingCode rout JOIN Siret s ON s.instanceID = rout.fkRoutingCodeSiret.instanceID " +
        "WHERE s.siret = :siret " +
        "AND rout.routingCodeID = :routingCodeId " +
        "AND (rout.createdDate IS NOT NULL OR rout.createdDate > :createdDate)")
    Optional<RoutingCode> findRoutingCodeWithSiretAndConditions(
        @Param("siret") String siret,
        @Param("routingCodeId") String routingCodeId,
        @Param("createdDate") LocalDate createdDate);


    @Query("SELECT MAX(rc.instanceID) FROM RoutingCode rc")
    Long findMaxInstanceID();


    Optional<RoutingCode> findByInstanceID (Long idInstance);
}



