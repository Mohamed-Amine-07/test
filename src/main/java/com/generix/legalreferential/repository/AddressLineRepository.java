package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AddressLine entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AddressLineRepository extends JpaRepository<AddressLine, Long>, JpaSpecificationExecutor<AddressLine> {}
