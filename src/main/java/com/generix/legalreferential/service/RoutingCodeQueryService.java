package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.criteria.RoutingCodeCriteria;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import java.util.List;
import java.util.stream.Collectors;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import org.hibernate.query.internal.QueryImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;
import tech.jhipster.service.filter.LongFilter;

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

    private final EntityManager em;

    public RoutingCodeQueryService(RoutingCodeRepository routingCodeRepository, RoutingCodeMapper routingCodeMapper, EntityManager em) {
        this.routingCodeRepository = routingCodeRepository;
        this.routingCodeMapper = routingCodeMapper;
        this.em = em;
    }

    /**
     * Return a {@link List} of {@link RoutingCodeDTO} which matches the criteria from the database.
     *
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
        Long totalRecords = this.countByCriteria(criteria);
        RoutingCodeCriteria criteriaId = new RoutingCodeCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setIn(getIDToInclude(specification, page));
        criteriaId.setId(longFilter);
        final Specification<RoutingCode> specificationID = createSpecification(criteriaId);
        List resultList =
            this.routingCodeRepository.findAll(specificationID).stream().map(this.routingCodeMapper::toDto).collect(Collectors.toList());

        return new PageImpl<>(resultList, page, totalRecords);
    }

    private List<Long> getIDToInclude(Specification<RoutingCode> specification, Pageable page) {
        CriteriaBuilder criteriaBuilder = this.em.getCriteriaBuilder();
        CriteriaQuery<Long> criteriaBuilderQuery = criteriaBuilder.createQuery(Long.class);
        Root<RoutingCode> root = criteriaBuilderQuery.from(RoutingCode.class);
        criteriaBuilderQuery.select(root.get(RoutingCode_.id));
        Sort.Order order = page.getSort().get().findFirst().orElse(null);
        if (null != order && null != order.getProperty()) {
            String property = order.getProperty();
            String dir = order.getDirection().name();
            Path path = root.get(property);
            criteriaBuilderQuery.orderBy(Direction.ASC.name().equals(dir) ? criteriaBuilder.asc(path) : criteriaBuilder.desc(path));
        }
        Predicate predicate = specification.toPredicate(root, criteriaBuilderQuery, criteriaBuilder);
        if (null != predicate) {
            criteriaBuilderQuery.where(predicate);
        }
        TypedQuery<Long> sirenTypedQuery = this.em.createQuery(criteriaBuilderQuery);
        QueryImpl<Long> query = (QueryImpl<Long>) sirenTypedQuery.unwrap(Query.class);
        query.setFirstResult(page.getPageNumber() * page.getPageSize());
        query.setMaxResults(page.getPageSize());

        return query.list();
    }

    /**
     * Return the number of matching entities in the database.
     *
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
}
