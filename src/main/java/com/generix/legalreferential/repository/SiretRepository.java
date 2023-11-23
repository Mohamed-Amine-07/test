package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Siret;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Siret entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SiretRepository extends JpaRepository<Siret, Long>, JpaSpecificationExecutor<Siret> {
    @Query(value = "SELECT s.id FROM siret s WHERE s.origin_insert = 'fake'", nativeQuery = true)
    List<Long> findAllFakeData();

    @Modifying
    @Query(value = "DELETE FROM Siret adr WHERE adr.id in ?1")
    void dropAllFakeData(List<Long> ids);
}
