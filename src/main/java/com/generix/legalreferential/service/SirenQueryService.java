package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.criteria.SirenCriteria;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.mapper.SirenMapper;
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

    private final EntityManager em;

    public SirenQueryService(SirenRepository sirenRepository, SirenMapper sirenMapper, EntityManager em) {
        this.sirenRepository = sirenRepository;
        this.sirenMapper = sirenMapper;
        this.em = em;
    }

    /**
     * Return a {@link List} of {@link SirenDTO} which matches the criteria from the database.
     *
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
        Long totalRecords = this.countByCriteria(criteria);
        SirenCriteria criteriaId = new SirenCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setIn(getIDToInclude(specification, page));
        criteriaId.setId(longFilter);
        final Specification<Siren> specificationID = createSpecification(criteriaId);
        List resultList = this.sirenRepository.findAll(specificationID).stream().map(this.sirenMapper::toDto).collect(Collectors.toList());

        return new PageImpl<>(resultList, page, totalRecords);
    }

    private List<Long> getIDToInclude(Specification<Siren> specification, Pageable page) {
        CriteriaBuilder criteriaBuilder = this.em.getCriteriaBuilder();
        CriteriaQuery<Long> criteriaBuilderQuery = criteriaBuilder.createQuery(Long.class);
        Root<Siren> root = criteriaBuilderQuery.from(Siren.class);
        criteriaBuilderQuery.select(root.get(Siren_.id));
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
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Siren_.id));
            }
            if (criteria.getSirenNum() != null) {
                specification = specification.and(buildStringSpecification(criteria.getSirenNum(), Siren_.sirenNum));
            }
            if (criteria.getCompanyName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCompanyName(), Siren_.companyName));
            }
            if (criteria.getEntityType() != null) {
                specification = specification.and(buildSpecification(criteria.getEntityType(), Siren_.entityType));
            }
            if (criteria.getPkSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getPkSiretId(), root -> root.join(Siren_.pkSirets, JoinType.LEFT).get(Siret_.id))
                    );
            }
            if (criteria.getPkAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkAddressLineId(),
                            root -> root.join(Siren_.pkAddressLines, JoinType.LEFT).get(AddressLine_.id)
                        )
                    );
            }
        }
        return specification;
    }
}
