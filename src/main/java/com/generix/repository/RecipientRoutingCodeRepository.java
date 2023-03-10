package com.generix.repository;

import com.generix.domain.RecipientRoutingCode;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RecipientRoutingCode entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RecipientRoutingCodeRepository
    extends JpaRepository<RecipientRoutingCode, Long>, JpaSpecificationExecutor<RecipientRoutingCode> {}
