package com.generix.service;

import com.generix.domain.*; // for static metamodels
import com.generix.domain.RecipientRoutingCode;
import com.generix.repository.RecipientRoutingCodeRepository;
import com.generix.service.criteria.RecipientRoutingCodeCriteria;
import com.generix.service.dto.RecipientRoutingCodeDTO;
import com.generix.service.mapper.RecipientRoutingCodeMapper;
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
 * Service for executing complex queries for {@link RecipientRoutingCode} entities in the database.
 * The main input is a {@link RecipientRoutingCodeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link RecipientRoutingCodeDTO} or a {@link Page} of {@link RecipientRoutingCodeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RecipientRoutingCodeQueryService extends QueryService<RecipientRoutingCode> {

    private final Logger log = LoggerFactory.getLogger(RecipientRoutingCodeQueryService.class);

    private final RecipientRoutingCodeRepository recipientRoutingCodeRepository;

    private final RecipientRoutingCodeMapper recipientRoutingCodeMapper;

    public RecipientRoutingCodeQueryService(
        RecipientRoutingCodeRepository recipientRoutingCodeRepository,
        RecipientRoutingCodeMapper recipientRoutingCodeMapper
    ) {
        this.recipientRoutingCodeRepository = recipientRoutingCodeRepository;
        this.recipientRoutingCodeMapper = recipientRoutingCodeMapper;
    }

    /**
     * Return a {@link List} of {@link RecipientRoutingCodeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<RecipientRoutingCodeDTO> findByCriteria(RecipientRoutingCodeCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<RecipientRoutingCode> specification = createSpecification(criteria);
        return recipientRoutingCodeMapper.toDto(recipientRoutingCodeRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link RecipientRoutingCodeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RecipientRoutingCodeDTO> findByCriteria(RecipientRoutingCodeCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RecipientRoutingCode> specification = createSpecification(criteria);
        return recipientRoutingCodeRepository.findAll(specification, page).map(recipientRoutingCodeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RecipientRoutingCodeCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<RecipientRoutingCode> specification = createSpecification(criteria);
        return recipientRoutingCodeRepository.count(specification);
    }

    /**
     * Function to convert {@link RecipientRoutingCodeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RecipientRoutingCode> createSpecification(RecipientRoutingCodeCriteria criteria) {
        Specification<RecipientRoutingCode> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), RecipientRoutingCode_.id));
            }
            if (criteria.getCodeRoutageDestinataire() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getCodeRoutageDestinataire(), RecipientRoutingCode_.codeRoutageDestinataire)
                    );
            }
            if (criteria.getLibelleCodeRoutageDestinataire() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(
                            criteria.getLibelleCodeRoutageDestinataire(),
                            RecipientRoutingCode_.libelleCodeRoutageDestinataire
                        )
                    );
            }
            if (criteria.getTypeCodeRoutageDestinataire() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(
                            criteria.getTypeCodeRoutageDestinataire(),
                            RecipientRoutingCode_.typeCodeRoutageDestinataire
                        )
                    );
            }
            if (criteria.getReferenceDetailsId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getReferenceDetailsId(),
                            root -> root.join(RecipientRoutingCode_.referenceDetails, JoinType.LEFT).get(ReferenceDetails_.id)
                        )
                    );
            }
            if (criteria.getRecipientSiretId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientSiretId(),
                            root -> root.join(RecipientRoutingCode_.recipientSiret, JoinType.LEFT).get(RecipientSiret_.id)
                        )
                    );
            }
        }
        return specification;
    }
}
