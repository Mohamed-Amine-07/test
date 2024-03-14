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
        log.debug("find by criteria : {}", criteria);
        final Specification<Siret> specification = createSpecification(criteria);
        return siretMapper.toDto(siretRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SiretDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SiretDTO> findByCriteria(SiretCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Siret> specification = createSpecification(criteria);
        return siretRepository.findAll(specification, page).map(siretMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SiretCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Siret> specification = createSpecification(criteria);
        return siretRepository.count(specification);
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


    @Transactional(readOnly = true)
    public Page<SiretDTO> findAllSiret(SiretCriteria criteria , Pageable page , Integer count) {
        final Specification<Siret> specification = createSpecification(criteria);
        if(specification.equals(Specification.where(null))) {
            List<SiretDTO> dtoList = siretMapper.toDto(siretRepository.findAllSirets(page).getContent());
            return new PageImpl<>(dtoList, page, count);
        }
        else {
            return siretRepository.findAll(specification, page).map(siretMapper::toDto);

        }
    }
}
