package com.byzaneo.generix.repository;

import com.byzaneo.generix.domain.RecipientSiren;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RecipientSiren entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RecipientSirenRepository extends JpaRepository<RecipientSiren, Long>, JpaSpecificationExecutor<RecipientSiren> {}
