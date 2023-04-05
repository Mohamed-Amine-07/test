package com.generix.service;

import com.generix.domain.*; // for static metamodels
import com.generix.domain.ReferenceDetails;
import com.generix.domain.enumeration.TypeEntiteDestinataire;
import com.generix.repository.*;
import com.generix.service.criteria.FullReferenceDetailsCriteria;
import com.generix.service.criteria.ReferenceDetailsCriteria;
import com.generix.service.dto.ReferenceDetailsDTO;
import com.generix.service.dto.custom.CustomReferenceDetailsDTO;
import com.generix.service.mapper.ReferenceDetailsCustomMapper;
import com.generix.service.mapper.ReferenceDetailsMapper;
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
 * Service for executing complex queries for {@link ReferenceDetails} entities in the database.
 * The main input is a {@link ReferenceDetailsCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link ReferenceDetailsDTO} or a {@link Page} of {@link ReferenceDetailsDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ReferenceDetailsQueryService extends QueryService<ReferenceDetails> {

    private final Logger log = LoggerFactory.getLogger(ReferenceDetailsQueryService.class);

    private final ReferenceDetailsRepository referenceDetailsRepository;

    private final RecipientSiretRepository recipientSiretRepository;

    private final RecipientSirenRepository recipientSirenRepository;

    private final RecipientRoutingCodeRepository recipientRoutingCodeRepository;

    private final ReferenceDetailsMapper referenceDetailsMapper;
    private final ReferenceDetailsCustomMapper referenceDetailsCustomMapper;

    public ReferenceDetailsQueryService(
        ReferenceDetailsRepository referenceDetailsRepository,
        RecipientSiretRepository recipientSiretRepository,
        RecipientSirenRepository recipientSirenRepository,
        RecipientRoutingCodeRepository recipientRoutingCodeRepository,
        ReferenceDetailsMapper referenceDetailsMapper,
        ReferenceDetailsCustomMapper referenceDetailsCustomMapper
    ) {
        this.referenceDetailsRepository = referenceDetailsRepository;
        this.recipientSiretRepository = recipientSiretRepository;
        this.recipientSirenRepository = recipientSirenRepository;
        this.recipientRoutingCodeRepository = recipientRoutingCodeRepository;
        this.referenceDetailsMapper = referenceDetailsMapper;
        this.referenceDetailsCustomMapper = referenceDetailsCustomMapper;
    }

    /**
     * Return a {@link List} of {@link ReferenceDetailsDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<ReferenceDetailsDTO> findByCriteria(ReferenceDetailsCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<ReferenceDetails> specification = createSpecification(criteria);
        return referenceDetailsMapper.toDto(referenceDetailsRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link ReferenceDetailsDTO} which matches the criteria from the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page     The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ReferenceDetailsDTO> findByCriteria(ReferenceDetailsCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ReferenceDetails> specification = createSpecification(criteria);
        return referenceDetailsRepository.findAll(specification, page).map(referenceDetailsMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ReferenceDetailsDTO> findByCriteriaFull(FullReferenceDetailsCriteria criteria, Pageable page) {
        final Specification<ReferenceDetails> specification = createSpecificationFullDetails(criteria);
        Page<ReferenceDetails> referenceDetailsPage = referenceDetailsRepository
            .findAll(specification, page)
            .map(refDetail -> loadChildren(refDetail));
        Page<ReferenceDetailsDTO> referenceDetailsDTOPage = referenceDetailsPage.map(referenceDetailsMapper::toDto);
        return referenceDetailsPage.map(referenceDetailsMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<CustomReferenceDetailsDTO> findByCriteriaCustom(FullReferenceDetailsCriteria criteria, Pageable page) {
        final Specification<ReferenceDetails> specification = createSpecificationFullDetails(criteria);
        Page<ReferenceDetails> referenceDetailsPage = referenceDetailsRepository
            .findAll(specification, page)
            .map(refDetail -> loadChildren(refDetail));
        Page<CustomReferenceDetailsDTO> referenceDetailsDTOPage = referenceDetailsPage.map(referenceDetailsCustomMapper::toDto);
        return referenceDetailsDTOPage;
    }

    private ReferenceDetails loadChildren(ReferenceDetails refDetail) {
        if (refDetail == null) return null;
        RecipientRoutingCode recipientRoutingCode = refDetail.getRecipientRoutingCode() != null &&
            refDetail.getRecipientRoutingCode().getId() != null
            ? recipientRoutingCodeRepository.findById(refDetail.getRecipientRoutingCode().getId()).orElse(null)
            : null;
        RecipientSiren recipientSirenDetails = refDetail.getRecipientSirenDetails() != null &&
            refDetail.getRecipientSirenDetails().getId() != null
            ? recipientSirenRepository.findById(refDetail.getRecipientSirenDetails().getId()).orElse(null)
            : null;
        RecipientSiret recipientSiretDetails = refDetail.getRecipientSiretDetails() != null &&
            refDetail.getRecipientSiretDetails().getId() != null
            ? recipientSiretRepository.findById(refDetail.getRecipientSiretDetails().getId()).orElse(null)
            : null;
        if (recipientSiretDetails != null) {
            refDetail.setRecipientSiretDetails(recipientSiretDetails);
        }
        if (recipientSirenDetails != null) {
            refDetail.setRecipientSirenDetails(recipientSirenDetails);
        }
        if (recipientRoutingCode != null) {
            refDetail.setRecipientRoutingCode(recipientRoutingCode);
        }
        return refDetail;
    }

    /**
     * Return the number of matching entities in the database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ReferenceDetailsCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<ReferenceDetails> specification = createSpecification(criteria);
        return referenceDetailsRepository.count(specification);
    }

    /**
     * Function to convert {@link ReferenceDetailsCriteria} to a {@link Specification}
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ReferenceDetails> createSpecification(ReferenceDetailsCriteria criteria) {
        Specification<ReferenceDetails> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), ReferenceDetails_.id));
            }
            if (criteria.getStatutLigneFacturation() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getStatutLigneFacturation(), ReferenceDetails_.statutLigneFacturation)
                    );
            }
            if (criteria.getFlagDestinationPdp() != null) {
                specification =
                    specification.and(buildSpecification(criteria.getFlagDestinationPdp(), ReferenceDetails_.flagDestinationPdp));
            }
            if (criteria.getIdentifiantDestinatairePdp() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getIdentifiantDestinatairePdp(), ReferenceDetails_.identifiantDestinatairePdp)
                    );
            }
            if (criteria.getDesignationLibellePdp() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getDesignationLibellePdp(), ReferenceDetails_.designationLibellePdp)
                    );
            }
            if (criteria.getContactDestinatairePdp() != null) {
                specification =
                    specification.and(
                        buildStringSpecification(criteria.getContactDestinatairePdp(), ReferenceDetails_.contactDestinatairePdp)
                    );
            }
            if (criteria.getDateDebutUtilisation() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getDateDebutUtilisation(), ReferenceDetails_.dateDebutUtilisation));
            }
            if (criteria.getDateFinUtilisation() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getDateFinUtilisation(), ReferenceDetails_.dateFinUtilisation));
            }
            if (criteria.getStatutPdp() != null) {
                specification = specification.and(buildSpecification(criteria.getStatutPdp(), ReferenceDetails_.statutPdp));
            }
            if (criteria.getStatutEngagement() != null) {
                specification = specification.and(buildSpecification(criteria.getStatutEngagement(), ReferenceDetails_.statutEngagement));
            }
            if (criteria.getStatutService() != null) {
                specification = specification.and(buildSpecification(criteria.getStatutService(), ReferenceDetails_.statutService));
            }
            if (criteria.getGestionEngagementService() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getGestionEngagementService(), ReferenceDetails_.gestionEngagementService)
                    );
            }
            if (criteria.getStatutMoa() != null) {
                specification = specification.and(buildSpecification(criteria.getStatutMoa(), ReferenceDetails_.statutMoa));
            }
            if (criteria.getStatutMoaUnique() != null) {
                specification = specification.and(buildSpecification(criteria.getStatutMoaUnique(), ReferenceDetails_.statutMoaUnique));
            }
            if (criteria.getGetsionStatutMisePaiement() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getGetsionStatutMisePaiement(), ReferenceDetails_.getsionStatutMisePaiement)
                    );
            }
            if (criteria.getModificationDate() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getModificationDate(), ReferenceDetails_.modificationDate));
            }
            if (criteria.getRecipientRoutingCodeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientRoutingCodeId(),
                            root -> root.join(ReferenceDetails_.recipientRoutingCode, JoinType.LEFT).get(RecipientRoutingCode_.id)
                        )
                    );
            }
            if (criteria.getRecipientSirenDetailsId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientSirenDetailsId(),
                            root -> root.join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT).get(RecipientSiren_.id)
                        )
                    );
            }
            if (criteria.getRecipientSiretDetailsId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getRecipientSiretDetailsId(),
                            root -> root.join(ReferenceDetails_.recipientSiretDetails, JoinType.LEFT).get(RecipientSiret_.id)
                        )
                    );
            }
        }
        return specification;
    }

    protected Specification<ReferenceDetails> createSpecificationFullDetails(FullReferenceDetailsCriteria criteria) {
        Specification<ReferenceDetails> specification = Specification.where(null);
        if (criteria != null) {
            if (criteria.getSiret() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getSiret(),
                            root -> root.join(ReferenceDetails_.recipientSiretDetails, JoinType.LEFT).get(RecipientSiret_.siretDestinataire)
                        )
                    );
            }
            if (criteria.getSiren() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getSiren(),
                            root -> root.join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT).get(RecipientSiren_.sirenDestinataire)
                        )
                    );
            }

            if (criteria.getDenominationEntreprise() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getDenominationEntreprise(),
                            root ->
                                root
                                    .join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT)
                                    .get(RecipientSiren_.raisonSocialeDestinataire)
                        )
                    );
            }

            if (criteria.getCodeLigneAdressage() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getCodeLigneAdressage(),
                            root ->
                                root
                                    .join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT)
                                    .get(RecipientSiren_.identifiantLigneAdressage)
                        )
                    );
            }

            if (criteria.getCodeRoutage() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getCodeRoutage(),
                            root ->
                                root
                                    .join(ReferenceDetails_.recipientRoutingCode, JoinType.LEFT)
                                    .get(RecipientRoutingCode_.codeRoutageDestinataire)
                        )
                    );
            }

            if (criteria.getTypeCodeRoutage() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getTypeCodeRoutage(),
                            root ->
                                root
                                    .join(ReferenceDetails_.recipientRoutingCode, JoinType.LEFT)
                                    .get(RecipientRoutingCode_.typeCodeRoutageDestinataire)
                        )
                    );
            }

            /* if (criteria.getTypeEntite() != null) {
                TypeEntiteDestinataire typeEntite = TypeEntiteDestinataire.valueOf(criteria.getTypeEntite().getContains());

                specification = specification.and((root, query, builder) ->
                    builder.equal(
                        root.join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT)
                            .get(RecipientSiren_.typeEntiteDestinataire),
                        typeEntite
                    )
                );
            }*/

            if (criteria.getTypeEntite() != null) {
                if (criteria.getTypeEntite().getDoesNotContain() != null) {
                    final String notContainsValue = criteria.getTypeEntite().getDoesNotContain();
                    specification =
                        specification.and((root, query, builder) ->
                            builder.not(
                                builder.like(
                                    root
                                        .join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT)
                                        .get(RecipientSiren_.typeEntiteDestinataire)
                                        .as(String.class),
                                    "%" + notContainsValue + "%"
                                )
                            )
                        );
                } else {
                    final String typeEntiteValue = criteria.getTypeEntite().getContains();
                    try {
                        TypeEntiteDestinataire typeEntite = TypeEntiteDestinataire.valueOf(typeEntiteValue);
                        specification =
                            specification.and((root, query, builder) ->
                                builder.equal(
                                    root
                                        .join(ReferenceDetails_.recipientSirenDetails, JoinType.LEFT)
                                        .get(RecipientSiren_.typeEntiteDestinataire),
                                    typeEntite
                                )
                            );
                    } catch (IllegalArgumentException ex) {
                        // handle invalid enum value here
                        throw new IllegalArgumentException("Invalid value for typeEntite: " + typeEntiteValue);
                    }
                }
            }

            if (criteria.getDateDebutValidite() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getDateDebutValidite(), ReferenceDetails_.dateDebutUtilisation));
            }

            if (criteria.getDateFinValidite() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getDateFinValidite(), ReferenceDetails_.dateFinUtilisation));
            }
        }

        return specification;
    }
}
