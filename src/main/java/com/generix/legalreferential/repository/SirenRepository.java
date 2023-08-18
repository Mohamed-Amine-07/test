package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Siren;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Siren entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SirenRepository extends JpaRepository<Siren, Long>, JpaSpecificationExecutor<Siren> {}
