package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.criteria.SirenCriteria;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.mapper.SirenMapper;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Siren} entities in the database.
 * The main input is a {@link SirenCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SirenDTO} or a {@link Page} of {@link SirenDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SirenQueryService extends QueryService<Siren> {

    private final Logger log = LoggerFactory.getLogger(SirenQueryService.class);

    private final SirenRepository sirenRepository;

    private final SirenMapper sirenMapper;

    public SirenQueryService(SirenRepository sirenRepository, SirenMapper sirenMapper) {
        this.sirenRepository = sirenRepository;
        this.sirenMapper = sirenMapper;
    }

    /**
     * Return a {@link List} of {@link SirenDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SirenDTO> findByCriteria(SirenCriteria criteria) {
        this.log.debug("find by criteria : {}", criteria);
        final Specification<Siren> specification = createSpecification(criteria);
        return this.sirenMapper.toDto(this.sirenRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SirenDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SirenDTO> findByCriteria(SirenCriteria criteria, Pageable page) {
        this.log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Siren> specification = createSpecification(criteria);
        return this.sirenRepository.findAll(specification, page).map(this.sirenMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SirenCriteria criteria) {
        this.log.debug("count by criteria : {}", criteria);
        final Specification<Siren> specification = createSpecification(criteria);
        return this.sirenRepository.count(specification);
    }

    /**
     * Function to convert {@link SirenCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Siren> createSpecification(SirenCriteria criteria) {
        Specification<Siren> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getInstanceID() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInstanceID(), Siren_.instanceID));
            }
            if (criteria.getSiren() != null) {
                specification = specification.and(buildStringSpecification(criteria.getSiren(), Siren_.siren));
            }
            if (criteria.getCompanyName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCompanyName(), Siren_.companyName));
            }
            if (criteria.getEntityType() != null) {
                specification = specification.and(buildSpecification(criteria.getEntityType(), Siren_.entityType));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Siren_.status));
            }
            if (criteria.getPkSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkSiretId(),
                            root -> root.join(Siren_.pkSirets, JoinType.LEFT).get(Siret_.instanceID)
                        )
                    );
            }
            if (criteria.getPkAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkAddressLineId(),
                            root -> root.join(Siren_.pkAddressLines, JoinType.LEFT).get(AddressLine_.instanceID)
                        )
                    );
            }
        }
        return specification;
    }
}
