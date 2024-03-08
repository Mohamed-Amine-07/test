package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RoutingCode entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RoutingCodeRepository extends JpaRepository<RoutingCode, Long>, JpaSpecificationExecutor<RoutingCode> {
    @Query(value = "SELECT r.id FROM routing_code r WHERE r.origin_insert = 'fake' ", nativeQuery = true)
    List<Long> findAllFakeData();

    @Modifying
    @Query(value = "DELETE FROM RoutingCode adr WHERE adr.id in ?1")
    void dropAllFakeData(List<Long> ids);


    @Query(value = "SELECT rc FROM RoutingCode rc " +
        "order by  rc.id")
    Slice<RoutingCode> findAllRoutingCode(Pageable pageable);
}
