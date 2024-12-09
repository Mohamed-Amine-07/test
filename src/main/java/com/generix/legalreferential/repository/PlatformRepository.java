package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.service.dto.PlatformDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for the Platform entity.
 */
@Repository
public interface PlatformRepository extends JpaRepository<Platform, Long>, JpaSpecificationExecutor<Platform> {


    Optional<Platform> findByPlatformMatricule(String matricule);
}
