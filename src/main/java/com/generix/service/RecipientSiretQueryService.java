package com.generix.service;

import com.generix.domain.*; // for static metamodels
import com.generix.domain.RecipientSiret;
import com.generix.repository.RecipientSiretRepository;
import com.generix.service.criteria.RecipientSiretCriteria;
import com.generix.service.dto.RecipientSiretDTO;
import com.generix.service.mapper.RecipientSiretMapper;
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

/**
 * Service for executing complex queries for {@link RecipientSiret} entities in the database.
 * The main input is a {@link RecipientSiretCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link RecipientSiretDTO} or a {@link Page} of {@link RecipientSiretDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RecipientSiretQueryService extends QueryService<RecipientSiret> {

    private final Logger log = LoggerFactory.getLogger(RecipientSiretQueryService.class);

    private final RecipientSiretRepository recipientSiretRepository;

    private final RecipientSiretMapper recipientSiretMapper;

    public RecipientSiretQueryService(RecipientSiretRepository recipientSiretRepository, RecipientSiretMapper recipientSiretMapper) {
        this.recipientSiretRepository = recipientSiretRepository;
        this.recipientSiretMapper = recipientSiretMapper;
    }

    /**
     * Return a {@link List} of {@link RecipientSiretDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<RecipientSiretDTO> findByCriteria(RecipientSiretCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<RecipientSiret> specification = createSpecification(criteria);
        return recipientSiretMapper.toDto(recipientSiretRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link RecipientSiretDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RecipientSiretDTO> findByCriteria(RecipientSiretCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RecipientSiret> specification = createSpecification(criteria);
        return recipientSiretRepository.findAll(specification, page).map(recipientSiretMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RecipientSiretCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<RecipientSiret> specification = createSpecification(criteria);
        return recipientSiretRepository.count(specification);
    }

    /**
     * Function to convert {@link RecipientSiretCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RecipientSiret> createSpecification(RecipientSiretCriteria criteria) {
        Specification<RecipientSiret> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), RecipientSiret_.id));
            }
            if (criteria.getSiretDestinataire() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getSiretDestinataire(), RecipientSiret_.siretDestinataire));
            }
            if (criteria.getType() != null) {
                specification = specification.and(buildSpecification(criteria.getType(), RecipientSiret_.type));
            }
            if (criteria.getRecipientRoutingCodeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientRoutingCodeId(),
                            root -> root.join(RecipientSiret_.recipientRoutingCodes, JoinType.LEFT).get(RecipientRoutingCode_.id)
                        )
                    );
            }
            if (criteria.getReferenceDetailsId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getReferenceDetailsId(),
                            root -> root.join(RecipientSiret_.referenceDetails, JoinType.LEFT).get(ReferenceDetails_.id)
                        )
                    );
            }
            if (criteria.getRecipientSirenId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientSirenId(),
                            root -> root.join(RecipientSiret_.recipientSiren, JoinType.LEFT).get(RecipientSiren_.id)
                        )
                    );
            }
        }
        return specification;
    }
}
