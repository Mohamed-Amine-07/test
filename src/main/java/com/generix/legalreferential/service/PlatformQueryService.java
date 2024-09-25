package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.domain.Platform_;
import com.generix.legalreferential.repository.PlatformRepository;
import com.generix.legalreferential.service.criteria.PlatformCriteria;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.mapper.PlatformMapper;
import java.util.List;
import javax.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Platform} entities in the database. The main
 * input is a {@link PlatformCriteria} which gets converted to {@link Specification}, in a way that
 * all the filters must apply. It returns a {@link List} of {@link PlatformDTO} or a {@link Page} of
 * {@link PlatformDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PlatformQueryService extends QueryService<Platform> {

    private final Logger log = LoggerFactory.getLogger(PlatformQueryService.class);

    private final PlatformRepository platformRepository;

    private final PlatformMapper platformMapper;

    public PlatformQueryService(PlatformRepository platformRepository, PlatformMapper platformMapper) {
        this.platformRepository = platformRepository;
        this.platformMapper = platformMapper;
    }

    /**
     * Return a {@link List} of {@link PlatformDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<PlatformDTO> findByCriteria(PlatformCriteria criteria) {
        this.log.debug("find by criteria : {}", criteria);
        final Specification<Platform> specification = createSpecification(criteria);
        return this.platformMapper.toDto(this.platformRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link PlatformDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page     The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PlatformDTO> findByCriteria(PlatformCriteria criteria, Pageable page) {
        this.log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Platform> specification = createSpecification(criteria);
        return this.platformRepository.findAll(specification, page).map(this.platformMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PlatformCriteria criteria) {
        this.log.debug("count by criteria : {}", criteria);
        final Specification<Platform> specification = createSpecification(criteria);
        return this.platformRepository.count(specification);
    }

    /**
     * Function to convert {@link PlatformCriteria} to a {@link Specification}
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Platform> createSpecification(PlatformCriteria criteria) {
        Specification<Platform> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getInstanceID() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInstanceID(), Platform_.instanceID));
            }
            if (criteria.getPlatformID() != null) {
                specification = specification.and(buildStringSpecification(criteria.getPlatformID(), Platform_.platformID));
            }
            if (criteria.getPlatformType() != null) {
                specification = specification.and(buildSpecification(criteria.getPlatformType(), Platform_.platformType));
            }
            if (criteria.getPlatformStatus() != null) {
                specification = specification.and(buildStringSpecification(criteria.getPlatformStatus(), Platform_.platformStatus));
            }
            if (criteria.getPlatformSiren() != null) {
                specification = specification.and(buildStringSpecification(criteria.getPlatformSiren(), Platform_.platformSiren));
            }
            if (criteria.getPlatformCompanyName() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getPlatformCompanyName(), Platform_.platformCompanyName));
            }
            if (criteria.getPlatformCommercialName() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getPlatformCommercialName(), Platform_.platformCommercialName));
            }
            if (criteria.getPlatformContactOrUrl() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getPlatformContactOrUrl(), Platform_.platformContactOrUrl));
            }
            if (criteria.getRegistrationBeginDate() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getRegistrationBeginDate(), Platform_.registrationBeginDate));
            }
            if (criteria.getRegistrationEndDate() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getRegistrationEndDate(), Platform_.registrationEndDate));
            }
            if (criteria.getPkAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkAddressLineId(),
                            root -> root.join(Platform_.pkAddressLines, JoinType.LEFT).get(AddressLine_.instanceID)
                        )
                    );
            }
        }
        return specification;
    }
}
