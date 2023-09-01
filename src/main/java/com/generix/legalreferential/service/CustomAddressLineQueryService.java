package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.AddressLine_;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.RoutingCode_;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siren_;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.Siret_;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.security.AuthoritiesConstants;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.criteria.CustomAddressLineCriteria;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import com.generix.legalreferential.service.mapper.CustomAddressLineMapper;
import com.generix.legalreferential.service.todelete.AddressLineResourceIT;
import com.generix.legalreferential.service.todelete.RoutingCodeResourceIT;
import com.generix.legalreferential.service.todelete.SirenResourceIT;
import com.generix.legalreferential.service.todelete.SiretResourceIT;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;
import tech.jhipster.service.filter.StringFilter;

/**
 * Service for executing complex queries for {@link AddressLine} entities in the database. The main
 * input is a {@link CustomAddressLineCriteria} which gets converted to {@link Specification}, in a
 * way that all the filters must apply. It returns a {@link List} of {@link CustomAddressLineDTO} or
 * a {@link Page} of {@link CustomAddressLineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class CustomAddressLineQueryService extends QueryService<AddressLine> {

    private final Logger log = LoggerFactory.getLogger(CustomAddressLineQueryService.class);

    private final AddressLineRepository addressLineRepository;

    public final SirenRepository sirenRepository;
    public final SiretRepository siretRepository;
    public final RoutingCodeRepository routingCodeRepository;
    private final CustomAddressLineMapper customAddressLineMapper;

    private final EntityManager em;

    public CustomAddressLineQueryService(
        AddressLineRepository addressLineRepository,
        SirenRepository sirenRepository,
        SiretRepository siretRepository,
        RoutingCodeRepository routingCodeRepository,
        CustomAddressLineMapper customAddressLineMapper,
        EntityManager em
    ) {
        this.addressLineRepository = addressLineRepository;
        this.sirenRepository = sirenRepository;
        this.siretRepository = siretRepository;
        this.routingCodeRepository = routingCodeRepository;
        this.customAddressLineMapper = customAddressLineMapper;
        this.em = em;
    }

    /**
     * Return a {@link Page} of {@link CustomAddressLineCriteria} which matches the criteria from the
     * database.
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page     The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<CustomAddressLineDTO> findByCriteria(CustomAddressLineCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        Specification<AddressLine> specification = createSpecification(criteria);
        Pageable pageToBeUsed;
        if (page.getSort().isSorted()) {
            if ("sirenNum".equals(page.getSort().stream().iterator().next().getProperty())) {
                specification = specification.and(orderBySirenNum(page.getSort().stream().iterator().next().getDirection()));
                pageToBeUsed = PageRequest.of(page.getPageNumber(), page.getPageSize());
            } else if ("siretNum".equals(page.getSort().stream().iterator().next().getProperty())) {
                specification = specification.and(orderBySiretNum(page.getSort().stream().iterator().next().getDirection()));
                pageToBeUsed = PageRequest.of(page.getPageNumber(), page.getPageSize());
            } else if ("companyName".equals(page.getSort().stream().iterator().next().getProperty())) {
                specification = specification.and(orderByCompanyName(page.getSort().stream().iterator().next().getDirection()));
                pageToBeUsed = PageRequest.of(page.getPageNumber(), page.getPageSize());
            } else if ("routingCode".equals(page.getSort().stream().iterator().next().getProperty())) {
                specification = specification.and(orderByRoutingCode(page.getSort().stream().iterator().next().getDirection()));
                pageToBeUsed = PageRequest.of(page.getPageNumber(), page.getPageSize());
            } else {
                //nothingtodo
                pageToBeUsed = page;
            }
        } else {
            pageToBeUsed = page;
        }
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN)) {
            specification = addSecuritySpecification().and(specification);
        }

        return addressLineRepository.findAll(specification, pageToBeUsed).map(customAddressLineMapper::addressLineToCustomAddressLineDTO);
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

    /**
     * Function to convert {@link CustomAddressLineCriteria} to a {@link Specification}
     *
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AddressLine> createSpecification(CustomAddressLineCriteria criteria) {
        Specification<AddressLine> specificationRoot = Specification.where(null);
        if (null != criteria) {
            if (criteria.getDistinct() != null) {
                specificationRoot = specificationRoot.and(distinct(criteria.getDistinct()));
            }
            if (criteria.addressLineCode() != null) {
                specificationRoot =
                    specificationRoot.and(buildStringSpecification(criteria.addressLineCode(), AddressLine_.addressLineCode));
            }

            if (criteria.getSirenNum() != null) {
                Specification<AddressLine> specification1 = Specification.where(null);
                specification1 =
                    specification1.and(
                        buildSpecification(
                            criteria.getSirenNum(),
                            root -> root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT).get(Siren_.SIREN_NUM)
                        )
                    );

                Specification<AddressLine> specification2 = Specification.where(null);
                specification2 =
                    specification2.and(
                        buildSpecification(
                            criteria.getSirenNum(),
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
                            criteria.getSirenNum(),
                            root ->
                                root
                                    .join(AddressLine_.pkRoutingCode, JoinType.LEFT)
                                    .join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT)
                                    .join(Siret_.fkSiretSiren, JoinType.LEFT)
                                    .get(Siren_.SIREN_NUM)
                        )
                    );

                specificationRoot = specificationRoot.and(specification1.or(specification2).or(specification3));
            }

            if (criteria.getSiretNum() != null) {
                Specification<AddressLine> specification1 = Specification.where(null);
                specification1 =
                    specification1.and(
                        buildSpecification(
                            criteria.getSiretNum(),
                            root -> root.join(AddressLine_.fkAddressLineSiret, JoinType.LEFT).get(Siret_.siretNum)
                        )
                    );

                Specification<AddressLine> specification2 = Specification.where(null);
                specification2 =
                    specification2.and(
                        buildSpecification(
                            criteria.getSiretNum(),
                            root ->
                                root
                                    .join(AddressLine_.pkRoutingCode, JoinType.LEFT)
                                    .join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT)
                                    .get(Siret_.siretNum)
                        )
                    );
                specificationRoot = specificationRoot.and(specification1.or(specification2));
            }

            if (criteria.getCompanyName() != null) {
                Specification<AddressLine> specification1 = Specification.where(null);
                specification1 =
                    specification1.and(
                        buildSpecification(
                            criteria.getCompanyName(),
                            root -> root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT).get(Siren_.companyName)
                        )
                    );

                Specification<AddressLine> specification2 = Specification.where(null);
                specification2 =
                    specification2.and(
                        buildSpecification(
                            criteria.getCompanyName(),
                            root ->
                                root
                                    .join(AddressLine_.fkAddressLineSiret, JoinType.LEFT)
                                    .join(Siret_.fkSiretSiren, JoinType.LEFT)
                                    .get(Siren_.companyName)
                        )
                    );
                Specification<AddressLine> specification3 = Specification.where(null);
                specification3 =
                    specification3.and(
                        buildSpecification(
                            criteria.getCompanyName(),
                            root ->
                                root
                                    .join(AddressLine_.pkRoutingCode, JoinType.LEFT)
                                    .join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT)
                                    .join(Siret_.fkSiretSiren, JoinType.LEFT)
                                    .get(Siren_.companyName)
                        )
                    );

                specificationRoot = specificationRoot.and(specification1.or(specification2).or(specification3));
            }
            if (criteria.getRoutingCode() != null) {
                Specification<AddressLine> specification1 = Specification.where(null);
                specification1 =
                    specification1.and(
                        buildSpecification(
                            criteria.routingCode(),
                            root -> root.join(AddressLine_.pkRoutingCode, JoinType.LEFT).get(RoutingCode_.routingCode)
                        )
                    );
                specificationRoot = specificationRoot.and(specification1);
            }
        }
        return specificationRoot;
    }

    private Specification<AddressLine> orderBySirenNum(Direction direction) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            Join<AddressLine, Siren> owners = root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT);

            Join<AddressLine, Siret> ownerSiret1 = root.join(AddressLine_.fkAddressLineSiret, JoinType.LEFT);
            Join<Siret, Siren> ownerSiren1 = ownerSiret1.join(Siret_.fkSiretSiren, JoinType.LEFT);

            Join<AddressLine, RoutingCode> ownerRouting = root.join(AddressLine_.pkRoutingCode, JoinType.LEFT);
            Join<RoutingCode, Siret> ownerSiret = ownerRouting.join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT);
            Join<Siret, Siren> ownerSiren2 = ownerSiret.join(Siret_.fkSiretSiren, JoinType.LEFT);

            if (direction.equals(Direction.ASC)) {
                return criteriaQuery
                    .orderBy(
                        criteriaBuilder.asc(owners.get("sirenNum")),
                        criteriaBuilder.asc(ownerSiren1.get("sirenNum")),
                        criteriaBuilder.asc(ownerSiren2.get("sirenNum"))
                    )
                    .getRestriction();
            } else {
                return criteriaQuery
                    .orderBy(
                        criteriaBuilder.desc(owners.get("sirenNum")),
                        criteriaBuilder.desc(ownerSiren1.get("sirenNum")),
                        criteriaBuilder.desc(ownerSiren2.get("sirenNum"))
                    )
                    .getRestriction();
            }
        };
    }

    private Specification<AddressLine> orderByRoutingCode(Direction direction) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            Join<AddressLine, RoutingCode> ownerRouting = root.join(AddressLine_.pkRoutingCode, JoinType.LEFT);
            if (direction.equals(Direction.ASC)) {
                return criteriaQuery.orderBy(criteriaBuilder.asc(ownerRouting.get("routingCode"))).getRestriction();
            } else {
                return criteriaQuery.orderBy(criteriaBuilder.desc(ownerRouting.get("routingCode"))).getRestriction();
            }
        };
    }

    private Specification<AddressLine> orderByCompanyName(Direction direction) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            Join<AddressLine, Siren> owners = root.join(AddressLine_.fkAddressLineSiren, JoinType.LEFT);

            Join<AddressLine, Siret> ownerSiret1 = root.join(AddressLine_.fkAddressLineSiret, JoinType.LEFT);

            Join<Siret, Siren> ownerSiren1 = ownerSiret1.join(Siret_.fkSiretSiren, JoinType.LEFT);

            Join<AddressLine, RoutingCode> ownerRouting = root.join(AddressLine_.pkRoutingCode, JoinType.LEFT);
            Join<RoutingCode, Siret> ownerSiret = ownerRouting.join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT);
            Join<Siret, Siren> ownerSiren2 = ownerSiret.join(Siret_.fkSiretSiren, JoinType.LEFT);

            if (direction.equals(Direction.ASC)) {
                return criteriaQuery
                    .orderBy(
                        criteriaBuilder.asc(owners.get("companyName")),
                        criteriaBuilder.asc(ownerSiren1.get("companyName")),
                        criteriaBuilder.asc(ownerSiren2.get("companyName"))
                    )
                    .getRestriction();
            } else {
                return criteriaQuery
                    .orderBy(
                        criteriaBuilder.desc(owners.get("companyName")),
                        criteriaBuilder.desc(ownerSiren1.get("companyName")),
                        criteriaBuilder.desc(ownerSiren2.get("companyName"))
                    )
                    .getRestriction();
            }
        };
    }

    private Specification<AddressLine> orderBySiretNum(Direction direction) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            Join<AddressLine, Siret> owners = root.join(AddressLine_.fkAddressLineSiret, JoinType.LEFT);
            Join<AddressLine, RoutingCode> ownerRouting = root.join(AddressLine_.pkRoutingCode, JoinType.LEFT);
            Join<RoutingCode, Siret> ownerSiret = ownerRouting.join(RoutingCode_.fkRoutingCodeSiret, JoinType.LEFT);
            if (direction.equals(Direction.ASC)) {
                return criteriaQuery
                    .orderBy(criteriaBuilder.asc(owners.get("siretNum")), criteriaBuilder.asc(ownerSiret.get("siretNum")))
                    .getRestriction();
            } else {
                return criteriaQuery
                    .orderBy(criteriaBuilder.desc(owners.get("siretNum")), criteriaBuilder.desc(ownerSiret.get("siretNum")))
                    .getRestriction();
            }
        };
    }

    public void createBigDb() {
        new Thread(() -> createBigDbThread()).start();
    }

    public void createBigDbThread() {
        for (int i = 1; i <= 900000; i++) {
            if (i <= 300000) {
                Siren siren = SirenResourceIT.createEntity(em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AA" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                AddressLine addressLine = AddressLineResourceIT.createEntity(em);
                addressLine.setAddressLineCode(addressLine.getAddressLineCode() + i);
                addressLine.setFkAddressLineSiren(sirenSaved);
                AddressLine addrSaved = this.addressLineRepository.save(addressLine);
            } else if (i <= 600000) {
                Siren siren = SirenResourceIT.createEntity(em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AB" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 20; j++) {
                    Siret siret = SiretResourceIT.createEntity(em);
                    siret.siretNum(i + "s" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    Siret siretSaved = this.siretRepository.save(siret);
                    AddressLine addressLine = AddressLineResourceIT.createEntity(em);
                    addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j);
                    addressLine.setFkAddressLineSiret(siretSaved);
                    AddressLine addrSaved = this.addressLineRepository.save(addressLine);
                }
            } else if (i <= 900000) {
                Siren siren = SirenResourceIT.createEntity(em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AC" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 20; j++) {
                    Siret siret = SiretResourceIT.createEntity(em);
                    siret.siretNum(i + "ss" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    Siret siretSaved = this.siretRepository.save(siret);
                    for (int k = 1; k <= 20; k++) {
                        RoutingCode routingCode = RoutingCodeResourceIT.createEntity(em);
                        routingCode.setRoutingCode("Z" + i + k + j);
                        routingCode.setFkRoutingCodeSiret(siretSaved);
                        RoutingCode routingSaved = this.routingCodeRepository.save(routingCode);
                        AddressLine addressLine = AddressLineResourceIT.createEntity(em);
                        addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j + "A" + k);
                        addressLine.setPkRoutingCode(routingSaved);
                        AddressLine addrSaved = this.addressLineRepository.save(addressLine);
                    }
                }
            }
        }
        this.em.flush();
    }
}
