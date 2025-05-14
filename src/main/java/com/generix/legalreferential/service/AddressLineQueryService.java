package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.Platform_;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.criteria.AddressLineCriteria;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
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
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<AddressLineDTO> findByCriteria(AddressLineCriteria criteria) {
        this.log.debug("find by criteria : {}", criteria);
        final Specification<AddressLine> specification = createSpecification(criteria);
        return this.addressLineMapper.toDto(this.addressLineRepository.findAll(specification));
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
        this.log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AddressLine> specification = createSpecification(criteria);
        return this.addressLineRepository.findAll(specification, page).map(this.addressLineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AddressLineCriteria criteria) {
        this.log.debug("count by criteria : {}", criteria);
        final Specification<AddressLine> specification = createSpecification(criteria);
        return this.addressLineRepository.count(specification);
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
            if (criteria.getInstanceID() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInstanceID(), AddressLine_.instanceID));
            }
            if (criteria.getAddressLineID() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressLineID(), AddressLine_.addressLineID));
            }
            if (criteria.getAddressSuffix() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddressSuffix(), AddressLine_.addressSuffix));
            }
            if (criteria.getEffectBeginDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getEffectBeginDate(), AddressLine_.effectBeginDate));
            }
            if (criteria.getEffectEndDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getEffectEndDate(), AddressLine_.effectEndDate));
            }
            if (criteria.getCreationDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreationDate(), AddressLine_.creationDate));
            }
            if (criteria.getCreationBy() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCreationBy(), AddressLine_.creationBy));
            }
            if (criteria.getLastModificationDate() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getLastModificationDate(), AddressLine_.lastModificationDate));
            }
            if (criteria.getModifiedBy() != null) {
                specification = specification.and(buildStringSpecification(criteria.getModifiedBy(), AddressLine_.modifiedBy));
            }
            if (criteria.getFkAddressLineRoutingCodeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkAddressLineRoutingCodeId(),
                            root -> root.join(AddressLine_.fkAddressLineRoutingCode, JoinType.LEFT).get(RoutingCode_.instanceID)
                        )
                    );
            }
            if (criteria.getFkAddressLineSirenId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkAddressLineSirenId(),
                            root -> root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT).get(Siren_.instanceID)
                        )
                    );
            }
            if (criteria.getFkAddressLineSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkAddressLineSiretId(),
                            root -> root.join(AddressLine_.fkAddressLineSiret, JoinType.LEFT).get(Siret_.instanceID)
                        )
                    );
            }
            if (criteria.getFkAddressLinePlatformId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getFkAddressLinePlatformId(),
                            root -> root.join(AddressLine_.fkAddressLinePlatform, JoinType.LEFT).get(Platform_.instanceID)
                        )
                    );
            }
        }
        return specification;
    }
}
