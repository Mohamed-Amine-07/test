package com.generix.repository;

import com.generix.domain.RecipientSiret;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RecipientSiret entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RecipientSiretRepository extends JpaRepository<RecipientSiret, Long>, JpaSpecificationExecutor<RecipientSiret> {}
