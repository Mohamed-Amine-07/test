package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.security.AuthoritiesConstants;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.criteria.RoutingCodeCriteria;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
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
import tech.jhipster.service.filter.StringFilter;

/**
 * Service for executing complex queries for {@link RoutingCode} entities in the database. The main
 * input is a {@link RoutingCodeCriteria} which gets converted to {@link Specification}, in a way
 * that all the filters must apply. It returns a {@link List} of {@link RoutingCodeDTO} or a
 * {@link Page} of {@link RoutingCodeDTO} which fulfills the criteria.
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
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<RoutingCodeDTO> findByCriteria(RoutingCodeCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        Specification<RoutingCode> specification = createSpecification(criteria);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }
        return routingCodeMapper.toDto(routingCodeRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link RoutingCodeDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page     The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RoutingCodeDTO> findByCriteria(RoutingCodeCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        Specification<RoutingCode> specification = createSpecification(criteria);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }
        return routingCodeRepository.findAll(specification, page).map(routingCodeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RoutingCodeCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        Specification<RoutingCode> specification = createSpecification(criteria);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }
        return routingCodeRepository.count(specification);
    }

    /**
     * Function to convert {@link RoutingCodeCriteria} to a {@link Specification}
     *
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
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), RoutingCode_.id));
            }
            if (criteria.getRoutingCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getRoutingCode(), RoutingCode_.routingCode));
            }
            if (criteria.getLabel() != null) {
                specification = specification.and(buildStringSpecification(criteria.getLabel(), RoutingCode_.label));
            }
            if (criteria.getType() != null) {
                specification = specification.and(buildSpecification(criteria.getType(), RoutingCode_.type));
            }
            if (criteria.getModificationDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getModificationDate(), RoutingCode_.modificationDate));
            }
            if (criteria.getFkRoutingCodeAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkRoutingCodeAddressLineId(),
                            root -> root.join(RoutingCode_.fkRoutingCodeAddressLine, JoinType.LEFT).get(AddressLine_.id)
                        )
                    );
            }
            if (criteria.getFkRoutingCodeSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkRoutingCodeSiretId(),
                            root -> root.join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT).get(Siret_.id)
                        )
                    );
            }
        }
        return specification;
    }

    private Specification<RoutingCode> addSecuritySpecification() {
        Specification<RoutingCode> specificationRoot = Specification.where(null);

        StringFilter sirenFilter = new StringFilter();
        sirenFilter.setIn(SecurityUtils.getListAuthorizedSirenForUserConnected());

        specificationRoot =
            specificationRoot.and(
                buildSpecification(
                    sirenFilter,
                    root ->
                        root
                            .join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT)
                            .join(Siret_.fkSiretSiren, JoinType.LEFT)
                            .get(Siren_.SIREN_NUM)
                )
            );

        return specificationRoot;
    }
}
