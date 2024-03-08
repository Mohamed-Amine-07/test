package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Siren entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SirenRepository extends JpaRepository<Siren, Long>, JpaSpecificationExecutor<Siren> {
    @Query(value = "SELECT s.* FROM siren s WHERE s.origin_insert = 'fake'", nativeQuery = true)
    List<Long> findAllFakeData();

    @Modifying
    @Query(value = "DELETE FROM Siren adr WHERE adr.id in ?1")
    void dropAllFakeData(List<Long> ids);

    @Query(value = "SELECT s.* FROM siren s WHERE s.siren_num = ?1", nativeQuery = true)
    Optional<Siren> findBySirenNum(String sirenNum);


    @Query(value = "SELECT sn FROM Siren sn ")
    Slice<Siren> findAllSirens(Pageable pageable);
}
