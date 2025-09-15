package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.TrackingFlux14;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TrackingFlux14 entity.
 */
@Repository
public interface TrackingFlux14Repository extends JpaRepository<TrackingFlux14, Long>, JpaSpecificationExecutor<TrackingFlux14> {}
