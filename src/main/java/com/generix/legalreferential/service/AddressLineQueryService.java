package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.criteria.AddressLineCriteria;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AddressLine} entities in the database.
 * The main input is a {@link AddressLineCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link AddressLineDTO} or a {@link Page} of {@link AddressLineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AddressLineQueryService extends QueryService<AddressLine> {

    private final Logger log = LoggerFactory.getLogger(AddressLineQueryService.class);

    private final AddressLineRepository addressLineRepository;

    private final AddressLineMapper addressLineMapper;
    private final EntityManager entityManager;

    public AddressLineQueryService(
        AddressLineRepository addressLineRepository,
        AddressLineMapper addressLineMapper,
        EntityManager entityManager
    ) {
        this.addressLineRepository = addressLineRepository;
        this.addressLineMapper = addressLineMapper;
        this.entityManager = entityManager;
    }

    /**
     * Return a {@link List} of {@link AddressLineDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<AddressLineDTO> findByCriteria(AddressLineCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<AddressLine> specification = createSpecification(criteria);
        return addressLineMapper.toDto(addressLineRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link AddressLineDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AddressLineDTO> findByCriteria(AddressLineCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AddressLine> specification = createSpecification(criteria);
        return addressLineRepository.findAll(specification, page).map(addressLineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AddressLineCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<AddressLine> specification = createSpecification(criteria);
        return addressLineRepository.count(specification);
    }

    /**
     * Function to convert {@link AddressLineCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AddressLine> createSpecification(AddressLineCriteria criteria) {
        Specification<AddressLine> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), AddressLine_.id));
            }
            if (criteria.getAddressLineCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLineCode(), AddressLine_.addressLineCode));
            }
            if (criteria.getApplicationDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getApplicationDate(), AddressLine_.applicationDate));
            }
            if (criteria.getCodeTypeModification() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getCodeTypeModification(), AddressLine_.codeTypeModification));
            }
            if (criteria.getModificationId() != null) {
                specification = specification.and(buildStringSpecification(criteria.getModificationId(), AddressLine_.modificationId));
            }
            if (criteria.getEntityType() != null) {
                specification = specification.and(buildSpecification(criteria.getEntityType(), AddressLine_.entityType));
            }
            if (criteria.getInvoicingLineStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getInvoicingLineStatus(), AddressLine_.invoicingLineStatus));
            }
            if (criteria.getPlatformType() != null) {
                specification = specification.and(buildSpecification(criteria.getPlatformType(), AddressLine_.platformType));
            }
            if (criteria.getPlatformReceptionRegNumber() != null) {
                specification =
                    specification.and(
                        buildRangeSpecification(criteria.getPlatformReceptionRegNumber(), AddressLine_.platformReceptionRegNumber)
                    );
            }
            if (criteria.getPdpSocialRaison() != null) {
                specification = specification.and(buildStringSpecification(criteria.getPdpSocialRaison(), AddressLine_.pdpSocialRaison));
            }
            if (criteria.getPdpCommercialName() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getPdpCommercialName(), AddressLine_.pdpCommercialName));
            }
            if (criteria.getPlatformReceptionDataContact() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getPlatformReceptionDataContact(), AddressLine_.platformReceptionDataContact)
                    );
            }
            if (criteria.getPlatformPeriodStart() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getPlatformPeriodStart(), AddressLine_.platformPeriodStart));
            }
            if (criteria.getPlatformPeriodEnd() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPlatformPeriodEnd(), AddressLine_.platformPeriodEnd));
            }
            if (criteria.getPlatformReceptionState() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getPlatformReceptionState(), AddressLine_.platformReceptionState));
            }
            if (criteria.getManagementLegalEngagement() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getManagementLegalEngagement(), AddressLine_.managementLegalEngagement));
            }
            if (criteria.getManagementService() != null) {
                specification = specification.and(buildSpecification(criteria.getManagementService(), AddressLine_.managementService));
            }
            if (criteria.getManagementServiceOrLegal() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getManagementServiceOrLegal(), AddressLine_.managementServiceOrLegal));
            }
            if (criteria.getMoa() != null) {
                specification = specification.and(buildSpecification(criteria.getMoa(), AddressLine_.moa));
            }
            if (criteria.getMoaOnly() != null) {
                specification = specification.and(buildSpecification(criteria.getMoaOnly(), AddressLine_.moaOnly));
            }
            if (criteria.getManagementStatePayment() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getManagementStatePayment(), AddressLine_.managementStatePayment));
            }
            if (criteria.getPkRoutingCodeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkRoutingCodeId(),
                            root -> root.join(AddressLine_.pkRoutingCode, JoinType.LEFT).get(RoutingCode_.id)
                        )
                    );
            }
            if (criteria.getFkAddressLineSirenId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkAddressLineSirenId(),
                            root -> root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT).get(Siren_.id)
                        )
                    );
            }
            if (criteria.getFkAddressLineSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkAddressLineSiretId(),
                            root -> root.join(AddressLine_.fkAddressLineSiret, JoinType.LEFT).get(Siret_.id)
                        )
                    );
            }
        }
        return specification;
    }

    void setQueryCriteria(StringBuilder sqlString, AddressLineCriteria criteria, Pageable page) {
        if (criteria != null) {
            if (criteria.getPkRoutingCodeId() != null) {
                sqlString.append(" LEFT JOIN RoutingCode rc ON al.pk_routing_code_id = rc.id");
            }
            if (criteria.getFkAddressLineSirenId() != null) {
                sqlString.append(" LEFT JOIN Siren sr ON al.fk_address_line_siren_id = sr.id");
            }
            if (criteria.getFkAddressLineSiretId() != null) {
                sqlString.append(" LEFT JOIN Siret st ON al.fk_address_line_siret_id = st.id");
            }

            sqlString.append(" WHERE 1=1 ");

            if (criteria.getId() != null) {
                sqlString.append(" AND id = :id");
            }
            if (criteria.getAddressLineCode() != null) {
                sqlString.append(" AND address_line_code = :addressLineCode");
            }
            if (criteria.getApplicationDate() != null) {
                sqlString.append(" AND application_date = :applicationDate");
            }
            if (criteria.getCodeTypeModification() != null) {
                sqlString.append(" AND code_type_modification = :codeTypeModification");
            }
            if (criteria.getModificationId() != null) {
                sqlString.append(" AND modification_id = :modificationId");
            }
            if (criteria.getEntityType() != null) {
                sqlString.append(" AND entity_type = :entityType");
            }
            if (criteria.getInvoicingLineStatus() != null) {
                sqlString.append(" AND invoicing_line_status = :invoicingLineStatus");
            }
            if (criteria.getPlatformType() != null) {
                sqlString.append(" AND platform_type = :platformType");
            }
            if (criteria.getPlatformReceptionRegNumber() != null) {
                sqlString.append(" AND platform_reception_reg_number = :platformReceptionRegNumber");
            }
            if (criteria.getPdpSocialRaison() != null) {
                sqlString.append(" AND pdp_social_raison = :pdpSocialRaison");
            }
            if (criteria.getPdpCommercialName() != null) {
                sqlString.append(" AND pdp_commercial_name = :pdpCommercialName");
            }
            if (criteria.getPlatformReceptionDataContact() != null) {
                sqlString.append(" AND platform_reception_data_contact = :platformReceptionDataContact");
            }
            if (criteria.getPlatformPeriodStart() != null) {
                sqlString.append(" AND platform_period_start = :platformPeriodStart");
            }
            if (criteria.getPlatformPeriodEnd() != null) {
                sqlString.append(" AND platform_period_end = :platformPeriodEnd");
            }
            if (criteria.getPlatformReceptionState() != null) {
                sqlString.append(" AND platform_reception_state = :platformReceptionState");
            }
            if (criteria.getManagementLegalEngagement() != null) {
                sqlString.append(" AND management_legal_engagement = :managementLegalEngagement");
            }
            if (criteria.getManagementService() != null) {
                sqlString.append(" AND management_service = :managementService");
            }
            if (criteria.getManagementServiceOrLegal() != null) {
                sqlString.append(" AND management_service_or_legal = :managementServiceOrLegal");
            }
            if (criteria.getMoa() != null) {
                sqlString.append(" AND moa = :moa");
            }
            if (criteria.getMoaOnly() != null) {
                sqlString.append(" AND moa_only = :moaOnly");
            }
            if (criteria.getManagementStatePayment() != null) {
                sqlString.append(" AND management_state_payment = :managementStatePayment");
            }
        }
        if (page != null) {
            int pageNumber = page.getPageNumber();
            int pageSize = page.getPageSize();
            Sort sort = page.getSort();

            if (pageNumber >= 0 && pageSize > 0) {
                sqlString.append(
                    " AND al.id > (SELECT MAX(z.id) FROM (SELECT x.id FROM address_line x ORDER BY x.id ASC LIMIT :offset) z) "
                );
            }

            if (sort != null) {
                sqlString
                    .append(" order by ")
                    .append(sort.get().map(order -> order.getProperty() + " " + order.getDirection()).collect(Collectors.joining(", ")));
            }

            if (pageSize > 0) {
                sqlString.append(" limit :pageSize ");
            }
        }
    }

    void setQueryParameter(Query query, AddressLineCriteria criteria, Pageable page) {
        if (criteria != null) {
            if (criteria.getId() != null) {
                query.setParameter("id", criteria.getId());
            }
            if (criteria.getAddressLineCode() != null) {
                query.setParameter("addressLineCode", criteria.getAddressLineCode());
            }
            if (criteria.getApplicationDate() != null) {
                query.setParameter("applicationDate", criteria.getApplicationDate());
            }
            if (criteria.getCodeTypeModification() != null) {
                query.setParameter("codeTypeModification", criteria.getCodeTypeModification());
            }
            if (criteria.getModificationId() != null) {
                query.setParameter("modificationId", criteria.getModificationId());
            }
            if (criteria.getEntityType() != null) {
                query.setParameter("entityType", criteria.getEntityType());
            }
            if (criteria.getInvoicingLineStatus() != null) {
                query.setParameter("invoicingLineStatus", criteria.getInvoicingLineStatus());
            }
            if (criteria.getPlatformType() != null) {
                query.setParameter("platformType", criteria.getPlatformType());
            }
            if (criteria.getPlatformReceptionRegNumber() != null) {
                query.setParameter("platformReceptionRegNumber", criteria.getPlatformReceptionRegNumber());
            }
            if (criteria.getPdpSocialRaison() != null) {
                query.setParameter("pdpSocialRaison", criteria.getPdpSocialRaison());
            }
            if (criteria.getPdpCommercialName() != null) {
                query.setParameter("pdpCommercialName", criteria.getPdpCommercialName());
            }
            if (criteria.getPlatformReceptionDataContact() != null) {
                query.setParameter("platformReceptionDataContact", criteria.getPlatformReceptionDataContact());
            }
            if (criteria.getPlatformPeriodStart() != null) {
                query.setParameter("platformPeriodStart", criteria.getPlatformPeriodStart());
            }
            if (criteria.getPlatformPeriodEnd() != null) {
                query.setParameter("platformPeriodEnd", criteria.getPlatformPeriodEnd());
            }
            if (criteria.getPlatformReceptionState() != null) {
                query.setParameter("platformReceptionState", criteria.getPlatformReceptionState());
            }
            if (criteria.getManagementLegalEngagement() != null) {
                query.setParameter("managementLegalEngagement", criteria.getManagementLegalEngagement());
            }
            if (criteria.getManagementService() != null) {
                query.setParameter("managementService", criteria.getManagementService());
            }
            if (criteria.getManagementServiceOrLegal() != null) {
                query.setParameter("managementServiceOrLegal", criteria.getManagementServiceOrLegal());
            }
            if (criteria.getMoa() != null) {
                query.setParameter("moa", criteria.getMoa());
            }
            if (criteria.getMoaOnly() != null) {
                query.setParameter("moaOnly", criteria.getMoaOnly());
            }
            if (criteria.getManagementStatePayment() != null) {
                query.setParameter("managementStatePayment", criteria.getManagementStatePayment());
            }
        }

        if (page != null) {
            int pageNumber = page.getPageNumber();
            int pageSize = page.getPageSize();

            if (pageNumber == 0) {
                pageNumber = 1;
            }

            if (pageNumber > 0 && pageSize > 0) {
                query.setParameter("offset", pageNumber * pageSize);
            }

            if (pageSize > 0) {
                query.setParameter("pageSize", pageSize);
            }
        }
    }

    Query createSelectQuery(AddressLineCriteria criteria, Pageable page) {
        StringBuilder sqlString = new StringBuilder("SELECT * FROM address_line al ");
        setQueryCriteria(sqlString, criteria, page);
        Query sqlQuery = entityManager.createNativeQuery(sqlString.toString(), AddressLine.class);
        setQueryParameter(sqlQuery, criteria, page);
        return sqlQuery;
    }

    Query createCountQuery(AddressLineCriteria criteria) {
        StringBuilder sqlString = new StringBuilder("SELECT count(*) FROM address_line al ");
        setQueryCriteria(sqlString, criteria, null);
        Query sqlQuery = entityManager.createNativeQuery(sqlString.toString());
        setQueryParameter(sqlQuery, criteria, null);
        return sqlQuery;
    }

    public Page<AddressLineDTO> findByCriteriaNative(AddressLineCriteria criteria, Pageable page) {
        try {
            Query selectQuery = createSelectQuery(criteria, page);

            List<AddressLine> resultList = (List<AddressLine>) selectQuery.getResultList();

            List<AddressLineDTO> resultListDTO = resultList.stream().map(addressLineMapper::toDto).collect(Collectors.toList());

            Query countQuery = createCountQuery(criteria);
            BigInteger totalElements = (BigInteger) countQuery.getSingleResult();

            return new PageImpl<>(resultListDTO, page, totalElements.longValueExact());
        } catch (Exception e) {
            log.error("Error in AddressLineQueryService/findByCriteriaNative, error:: " + e);
            return Page.empty();
        } finally {
            entityManager.close();
        }
    }
}
