package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.RoutingCode;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RoutingCode entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RoutingCodeRepository extends JpaRepository<RoutingCode, Long>, JpaSpecificationExecutor<RoutingCode> {}
