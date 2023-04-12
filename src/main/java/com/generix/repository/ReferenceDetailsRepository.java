package com.generix.repository;

import com.generix.domain.ReferenceDetails;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ReferenceDetails entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ReferenceDetailsRepository extends JpaRepository<ReferenceDetails, Long>, JpaSpecificationExecutor<ReferenceDetails> {}
