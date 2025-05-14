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

    public SiretQueryService(SiretRepository siretRepository, SiretMapper siretMapper) {
        this.siretRepository = siretRepository;
        this.siretMapper = siretMapper;
    }

    /**
     * Return a {@link List} of {@link SiretDTO} which matches the criteria from the database.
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
        return this.siretRepository.findAll(specification, page).map(this.siretMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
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
            if (criteria.getInstanceID() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInstanceID(), Siret_.instanceID));
            }
            if (criteria.getSiret() != null) {
                specification = specification.and(buildStringSpecification(criteria.getSiret(), Siret_.siret));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Siret_.status));
            }
            if (criteria.getEstablishmentType() != null) {
                specification = specification.and(buildSpecification(criteria.getEstablishmentType(), Siret_.establishmentType));
            }
            if (criteria.getDenomination() != null) {
                specification = specification.and(buildStringSpecification(criteria.getDenomination(), Siret_.denomination));
            }
            if (criteria.getAddressLine1() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLine1(), Siret_.addressLine1));
            }
            if (criteria.getAddressLine2() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLine2(), Siret_.addressLine2));
            }
            if (criteria.getAddressLine3() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLine3(), Siret_.addressLine3));
            }
            if (criteria.getAddressCity() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressCity(), Siret_.addressCity));
            }
            if (criteria.getAddressCountrySubdivision() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getAddressCountrySubdivision(), Siret_.addressCountrySubdivision));
            }
            if (criteria.getAddressCountryCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressCountryCode(), Siret_.addressCountryCode));
            }
            if (criteria.getAddressCountryLabel() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressCountryLabel(), Siret_.addressCountryLabel));
            }
            if (criteria.getb2gMoa() != null) {
                specification = specification.and(buildSpecification(criteria.getb2gMoa(), Siret_.b2gMoa));
            }
            if (criteria.getb2gMoaOnly() != null) {
                specification = specification.and(buildSpecification(criteria.getb2gMoaOnly(), Siret_.b2gMoaOnly));
            }
            if (criteria.getb2gPaymentStatusManagement() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getb2gPaymentStatusManagement(), Siret_.b2gPaymentStatusManagement));
            }
            if (criteria.getb2gLegalEngagementManagement() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getb2gLegalEngagementManagement(), Siret_.b2gLegalEngagementManagement));
            }
            if (criteria.getb2gLegalOrServiceEngagementManagement() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getb2gLegalOrServiceEngagementManagement(),
                            Siret_.b2gLegalOrServiceEngagementManagement
                        )
                    );
            }
            if (criteria.getb2gServiceCodeManagement() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getb2gServiceCodeManagement(), Siret_.b2gServiceCodeManagement));
            }
            if (criteria.getDiffusible() != null) {
                specification = specification.and(buildSpecification(criteria.getDiffusible(), Siret_.diffusible));
            }
            if (criteria.getAddressPostalCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressPostalCode(), Siret_.addressPostalCode));
            }
            if (criteria.getPkRoutingCodeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkRoutingCodeId(),
                            root -> root.join(Siret_.pkRoutingCodes, JoinType.LEFT).get(RoutingCode_.instanceID)
                        )
                    );
            }
            if (criteria.getPkAddressLineId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getPkAddressLineId(),
                            root -> root.join(Siret_.pkAddressLines, JoinType.LEFT).get(AddressLine_.instanceID)
                        )
                    );
            }
            if (criteria.getFkSiretSirenId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkSiretSirenId(),
                            root -> root.join(Siret_.fkSiretSiren, JoinType.LEFT).get(Siren_.instanceID)
                        )
                    );
            }
        }
        return specification;
    }
}
