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
import java.util.List;
import javax.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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

    public AddressLineQueryService(AddressLineRepository addressLineRepository, AddressLineMapper addressLineMapper) {
        this.addressLineRepository = addressLineRepository;
        this.addressLineMapper = addressLineMapper;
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


    @Transactional(readOnly = true)
    public Page<AddressLineDTO> findAllAdresseLine(AddressLineCriteria criteria, Pageable page , Integer count) {
        final Specification<AddressLine> specification = createSpecification(criteria);
        if(specification.equals(Specification.where(null))){
            List<AddressLineDTO> dtoList = addressLineMapper.toDto(addressLineRepository.findAllAdresseLine(page).getContent());
            return new PageImpl<>(dtoList, page, count);
        }
        else {
            return addressLineRepository.findAll(specification, page).map(addressLineMapper::toDto);

        }
    }


}
