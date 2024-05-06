package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.criteria.SiretCriteria;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.mapper.SiretMapper;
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
 * Service for executing complex queries for {@link Siret} entities in the database.
 * The main input is a {@link SiretCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SiretDTO} or a {@link Page} of {@link SiretDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SiretQueryService extends QueryService<Siret> {

    private final Logger log = LoggerFactory.getLogger(SiretQueryService.class);

    private final SiretRepository siretRepository;

    private final SiretMapper siretMapper;

    private final EntityManager em;

    public SiretQueryService(SiretRepository siretRepository, SiretMapper siretMapper, EntityManager em) {
        this.siretRepository = siretRepository;
        this.siretMapper = siretMapper;
        this.em = em;
    }

    /**
     * Return a {@link List} of {@link SiretDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SiretDTO> findByCriteria(SiretCriteria criteria) {
        this.log.debug("find by criteria : {}", criteria);
        final Specification<Siret> specification = createSpecification(criteria);
        return this.siretMapper.toDto(this.siretRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SiretDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SiretDTO> findByCriteria(SiretCriteria criteria, Pageable page) {
        this.log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Siret> specification = createSpecification(criteria);
        Long totalRecords = this.countByCriteria(criteria);
        SiretCriteria criteriaId = new SiretCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setIn(getIDToInclude(specification, page));
        criteriaId.setId(longFilter);
        final Specification<Siret> specificationID = createSpecification(criteriaId);
        List resultList = this.siretRepository.findAll(specificationID).stream().map(this.siretMapper::toDto).collect(Collectors.toList());

        return new PageImpl<>(resultList, page, totalRecords);
    }

    private List<Long> getIDToInclude(Specification<Siret> specification, Pageable page) {
        CriteriaBuilder criteriaBuilder = this.em.getCriteriaBuilder();
        CriteriaQuery<Long> criteriaBuilderQuery = criteriaBuilder.createQuery(Long.class);
        Root<Siret> root = criteriaBuilderQuery.from(Siret.class);
        criteriaBuilderQuery.select(root.get(Siret_.id));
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
    public long countByCriteria(SiretCriteria criteria) {
        this.log.debug("count by criteria : {}", criteria);
        final Specification<Siret> specification = createSpecification(criteria);
        return this.siretRepository.count(specification);
    }

    /**
     * Function to convert {@link SiretCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Siret> createSpecification(SiretCriteria criteria) {
        Specification<Siret> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Siret_.id));
            }
            if (criteria.getSiretNum() != null) {
                specification = specification.and(buildStringSpecification(criteria.getSiretNum(), Siret_.siretNum));
            }
            if (criteria.getPrincipalEstablishment() != null) {
                specification = specification.and(buildSpecification(criteria.getPrincipalEstablishment(), Siret_.principalEstablishment));
            }
            if (criteria.getLabel() != null) {
                specification = specification.and(buildStringSpecification(criteria.getLabel(), Siret_.label));
            }
            if (criteria.getAddressLigne1() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLigne1(), Siret_.addressLigne1));
            }
            if (criteria.getAddressLigne2() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLigne2(), Siret_.addressLigne2));
            }
            if (criteria.getAddressLigne3() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLigne3(), Siret_.addressLigne3));
            }
            if (criteria.getTown() != null) {
                specification = specification.and(buildStringSpecification(criteria.getTown(), Siret_.town));
            }
            if (criteria.getPostalCode() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPostalCode(), Siret_.postalCode));
            }
            if (criteria.getCountry() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCountry(), Siret_.country));
            }
            if (criteria.getPkRoutingCodeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkRoutingCodeId(),
                            root -> root.join(Siret_.pkRoutingCodes, JoinType.LEFT).get(RoutingCode_.id)
                        )
                    );
            }
            if (criteria.getPkAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkAddressLineId(),
                            root -> root.join(Siret_.pkAddressLines, JoinType.LEFT).get(AddressLine_.id)
                        )
                    );
            }
            if (criteria.getFkSiretSirenId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkSiretSirenId(),
                            root -> root.join(Siret_.fkSiretSiren, JoinType.LEFT).get(Siren_.id)
                        )
                    );
            }
        }
        return specification;
    }
}
