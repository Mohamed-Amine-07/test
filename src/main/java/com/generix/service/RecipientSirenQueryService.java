package com.generix.service;

import com.generix.domain.*; // for static metamodels
import com.generix.domain.RecipientSiren;
import com.generix.repository.RecipientSirenRepository;
import com.generix.service.criteria.RecipientSirenCriteria;
import com.generix.service.dto.RecipientSirenDTO;
import com.generix.service.mapper.RecipientSirenMapper;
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
 * Service for executing complex queries for {@link RecipientSiren} entities in the database.
 * The main input is a {@link RecipientSirenCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link RecipientSirenDTO} or a {@link Page} of {@link RecipientSirenDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RecipientSirenQueryService extends QueryService<RecipientSiren> {

    private final Logger log = LoggerFactory.getLogger(RecipientSirenQueryService.class);

    private final RecipientSirenRepository recipientSirenRepository;

    private final RecipientSirenMapper recipientSirenMapper;

    public RecipientSirenQueryService(RecipientSirenRepository recipientSirenRepository, RecipientSirenMapper recipientSirenMapper) {
        this.recipientSirenRepository = recipientSirenRepository;
        this.recipientSirenMapper = recipientSirenMapper;
    }

    /**
     * Return a {@link List} of {@link RecipientSirenDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<RecipientSirenDTO> findByCriteria(RecipientSirenCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<RecipientSiren> specification = createSpecification(criteria);
        return recipientSirenMapper.toDto(recipientSirenRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link RecipientSirenDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RecipientSirenDTO> findByCriteria(RecipientSirenCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RecipientSiren> specification = createSpecification(criteria);
        return recipientSirenRepository.findAll(specification, page).map(recipientSirenMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RecipientSirenCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<RecipientSiren> specification = createSpecification(criteria);
        return recipientSirenRepository.count(specification);
    }

    /**
     * Function to convert {@link RecipientSirenCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RecipientSiren> createSpecification(RecipientSirenCriteria criteria) {
        Specification<RecipientSiren> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), RecipientSiren_.id));
            }
            if (criteria.getIdentifiantLigneAdressage() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getIdentifiantLigneAdressage(), RecipientSiren_.identifiantLigneAdressage)
                    );
            }
            if (criteria.getSirenDestinataire() != null) {
                specification =
                    specification.and(buildStringSpecification(criteria.getSirenDestinataire(), RecipientSiren_.sirenDestinataire));
            }
            if (criteria.getRaisonSocialeDestinataire() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getRaisonSocialeDestinataire(), RecipientSiren_.raisonSocialeDestinataire)
                    );
            }
            if (criteria.getTypeEntiteDestinataire() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getTypeEntiteDestinataire(), RecipientSiren_.typeEntiteDestinataire));
            }
            if (criteria.getRecipientSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientSiretId(),
                            root -> root.join(RecipientSiren_.recipientSirets, JoinType.LEFT).get(RecipientSiret_.id)
                        )
                    );
            }
            if (criteria.getReferenceDetailsId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getReferenceDetailsId(),
                            root -> root.join(RecipientSiren_.referenceDetails, JoinType.LEFT).get(ReferenceDetails_.id)
                        )
                    );
            }
        }
        return specification;
    }
}
