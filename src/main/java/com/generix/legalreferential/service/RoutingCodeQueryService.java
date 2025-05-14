package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.criteria.RoutingCodeCriteria;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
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
 * Service for executing complex queries for {@link RoutingCode} entities in the database.
 * The main input is a {@link RoutingCodeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link RoutingCodeDTO} or a {@link Page} of {@link RoutingCodeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RoutingCodeQueryService extends QueryService<RoutingCode> {

    private final Logger log = LoggerFactory.getLogger(RoutingCodeQueryService.class);

    private final RoutingCodeRepository routingCodeRepository;

    private final RoutingCodeMapper routingCodeMapper;

    public RoutingCodeQueryService(RoutingCodeRepository routingCodeRepository, RoutingCodeMapper routingCodeMapper) {
        this.routingCodeRepository = routingCodeRepository;
        this.routingCodeMapper = routingCodeMapper;
    }

    /**
     * Return a {@link List} of {@link RoutingCodeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<RoutingCodeDTO> findByCriteria(RoutingCodeCriteria criteria) {
        this.log.debug("find by criteria : {}", criteria);
        final Specification<RoutingCode> specification = createSpecification(criteria);
        return this.routingCodeMapper.toDto(this.routingCodeRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link RoutingCodeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RoutingCodeDTO> findByCriteria(RoutingCodeCriteria criteria, Pageable page) {
        this.log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RoutingCode> specification = createSpecification(criteria);
        return this.routingCodeRepository.findAll(specification, page).map(this.routingCodeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RoutingCodeCriteria criteria) {
        this.log.debug("count by criteria : {}", criteria);
        final Specification<RoutingCode> specification = createSpecification(criteria);
        return this.routingCodeRepository.count(specification);
    }

    /**
     * Function to convert {@link RoutingCodeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RoutingCode> createSpecification(RoutingCodeCriteria criteria) {
        Specification<RoutingCode> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getInstanceID() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInstanceID(), RoutingCode_.instanceID));
            }
            if (criteria.getRoutingCodeID() != null) {
                specification = specification.and(buildStringSpecification(criteria.getRoutingCodeID(), RoutingCode_.routingCodeID));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), RoutingCode_.status));
            }
            if (criteria.getRoutingCodeLabel() != null) {
                specification = specification.and(buildStringSpecification(criteria.getRoutingCodeLabel(), RoutingCode_.routingCodeLabel));
            }
            if (criteria.getRoutingCodeType() != null) {
                specification = specification.and(buildStringSpecification(criteria.getRoutingCodeType(), RoutingCode_.routingCodeType));
            }
            if (criteria.getAdministrativeStatus() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getAdministrativeStatus(), RoutingCode_.administrativeStatus));
            }
            if (criteria.getLegalEngagementManagement() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getLegalEngagementManagement(), RoutingCode_.legalEngagementManagement));
            }
            if (criteria.getAddressLine1() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLine1(), RoutingCode_.addressLine1));
            }
            if (criteria.getAddressLine2() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLine2(), RoutingCode_.addressLine2));
            }
            if (criteria.getAddressLine3() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLine3(), RoutingCode_.addressLine3));
            }
            if (criteria.getAddressPostalCode() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getAddressPostalCode(), RoutingCode_.addressPostalCode));
            }
            if (criteria.getAddressCity() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressCity(), RoutingCode_.addressCity));
            }
            if (criteria.getAddressCountrySubdivision() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getAddressCountrySubdivision(), RoutingCode_.addressCountrySubdivision)
                    );
            }
            if (criteria.getAddressCountryCode() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getAddressCountryCode(), RoutingCode_.addressCountryCode));
            }
            if (criteria.getAddressCountryLabel() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getAddressCountryLabel(), RoutingCode_.addressCountryLabel));
            }
            if (criteria.getPkAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkAddressLineId(),
                            root -> root.join(RoutingCode_.pkAddressLines, JoinType.LEFT).get(AddressLine_.instanceID)
                        )
                    );
            }
            if (criteria.getFkRoutingCodeSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkRoutingCodeSiretId(),
                            root -> root.join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT).get(Siret_.instanceID)
                        )
                    );
            }
        }
        return specification;
    }
}
