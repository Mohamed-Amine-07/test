package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.security.AuthoritiesConstants;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.criteria.AddressLineCriteria;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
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
 * Service for executing complex queries for {@link AddressLine} entities in the database. The main
 * input is a {@link AddressLineCriteria} which gets converted to {@link Specification}, in a way
 * that all the filters must apply. It returns a {@link List} of {@link AddressLineDTO} or a
 * {@link Page} of {@link AddressLineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AddressLineQueryService extends QueryService<AddressLine> {

    private final Logger log = LoggerFactory.getLogger(AddressLineQueryService.class);

    private final AddressLineRepository addressLineRepository;

    private final AddressLineMapper addressLineMapper;

    public AddressLineQueryService(AddressLineRepository addressLineRepository, AddressLineMapper addressLineMapper) {
        this.addressLineRepository = addressLineRepository;
        this.addressLineMapper = addressLineMapper;
    }

    /**
     * Return a {@link List} of {@link AddressLineDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<AddressLineDTO> findByCriteria(AddressLineCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        Specification<AddressLine> specification = createSpecification(criteria);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }
        return addressLineMapper.toDto(addressLineRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link AddressLineDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page     The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AddressLineDTO> findByCriteria(AddressLineCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        Specification<AddressLine> specification = createSpecification(criteria);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }
        return addressLineRepository.findAll(specification, page).map(addressLineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AddressLineCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        Specification<AddressLine> specification = createSpecification(criteria);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }
        return addressLineRepository.count(specification);
    }

    /**
     * Function to convert {@link AddressLineCriteria} to a {@link Specification}
     *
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
            if (criteria.getAddressLineId() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLineId(), AddressLine_.addressLineId));
            }
            if (criteria.getInvoicingLineStatus() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getInvoicingLineStatus(), AddressLine_.invoicingLineStatus));
            }
            if (criteria.getPdpDestinationFlag() != null) {
                specification = specification.and(buildSpecification(criteria.getPdpDestinationFlag(), AddressLine_.pdpDestinationFlag));
            }
            if (criteria.getPdpDestinationIdentifier() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getPdpDestinationIdentifier(), AddressLine_.pdpDestinationIdentifier)
                    );
            }
            if (criteria.getPdpLabelDesignation() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getPdpLabelDesignation(), AddressLine_.pdpLabelDesignation));
            }
            if (criteria.getPdpRecipientContact() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getPdpRecipientContact(), AddressLine_.pdpRecipientContact));
            }
            if (criteria.getDateOfUseStart() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDateOfUseStart(), AddressLine_.dateOfUseStart));
            }
            if (criteria.getDateOfUseEnd() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDateOfUseEnd(), AddressLine_.dateOfUseEnd));
            }
            if (criteria.getPdpStatus() != null) {
                specification = specification.and(buildStringSpecification(criteria.getPdpStatus(), AddressLine_.pdpStatus));
            }
            if (criteria.getEngagementStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getEngagementStatus(), AddressLine_.engagementStatus));
            }
            if (criteria.getServiceStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getServiceStatus(), AddressLine_.serviceStatus));
            }
            if (criteria.getEngagementServiceManagement() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getEngagementServiceManagement(), AddressLine_.engagementServiceManagement)
                    );
            }
            if (criteria.getMoaStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getMoaStatus(), AddressLine_.moaStatus));
            }
            if (criteria.getUniqueMoaStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getUniqueMoaStatus(), AddressLine_.uniqueMoaStatus));
            }
            if (criteria.getPaymentStatusManagement() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getPaymentStatusManagement(), AddressLine_.paymentStatusManagement));
            }
            if (criteria.getModificationDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getModificationDate(), AddressLine_.modificationDate));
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

    private Specification<AddressLine> addSecuritySpecification() {
        Specification<AddressLine> specificationRoot = Specification.where(null);

        StringFilter sirenFilter = new StringFilter();
        sirenFilter.setIn(SecurityUtils.getListAuthorizedSirenForUserConnected());

        Specification<AddressLine> specification1 = Specification.where(null);
        specification1 =
            specification1.and(
                buildSpecification(sirenFilter, root -> root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT).get(Siren_.SIREN_NUM))
            );

        Specification<AddressLine> specification2 = Specification.where(null);
        specification2 =
            specification2.and(
                buildSpecification(
                    sirenFilter,
                    root ->
                        root
                            .join(AddressLine_.fkAddressLineSiret, JoinType.LEFT)
                            .join(Siret_.fkSiretSiren, JoinType.LEFT)
                            .get(Siren_.SIREN_NUM)
                )
            );
        Specification<AddressLine> specification3 = Specification.where(null);
        specification3 =
            specification3.and(
                buildSpecification(
                    sirenFilter,
                    root ->
                        root
                            .join(AddressLine_.pkRoutingCode, JoinType.LEFT)
                            .join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT)
                            .join(Siret_.fkSiretSiren, JoinType.LEFT)
                            .get(Siren_.SIREN_NUM)
                )
            );

        specificationRoot = specificationRoot.and(specification1.or(specification2).or(specification3));

        return specificationRoot;
    }
}
