package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.criteria.CustomAddressLineCriteria;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import com.generix.legalreferential.service.mapper.CustomAddressLineMapper;
import java.util.List;
import java.util.Optional;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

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
    private final CustomAddressLineMapper customAddressLineMapper;

    public CustomAddressLineQueryService(AddressLineRepository addressLineRepository, CustomAddressLineMapper customAddressLineMapper) {
        this.addressLineRepository = addressLineRepository;
        this.customAddressLineMapper = customAddressLineMapper;
    }

    @Transactional(readOnly = true)
    public Page<CustomAddressLineDTO> findByCriteria(CustomAddressLineCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, body page: {}", criteria, page);

        return addressLineRepository
            .findAllByCriteria(
                criteria.getSirenDestinataire(),
                ObjectUtils.isEmpty(criteria.getSirenDestinataire()),
                addPercentForLike(criteria.getRaisonSocialeDestinataire()),
                ObjectUtils.isEmpty(criteria.getRaisonSocialeDestinataire()),
                criteria.getTypeEntiteDestinataireString(),
                ObjectUtils.isEmpty(criteria.getTypeEntiteDestinataire()),
                criteria.getSiretDestinataire(),
                ObjectUtils.isEmpty(criteria.getSiretDestinataire()),
                criteria.isStricteRecherche()
                    ? criteria.getCodeRoutageDestinataire()
                    : addPercentForLike(criteria.getCodeRoutageDestinataire()),
                ObjectUtils.isEmpty(criteria.getCodeRoutageDestinataire()),
                criteria.isStricteRecherche(),
                criteria.getLibelleCodeRoutageDestinataire(),
                ObjectUtils.isEmpty(criteria.getLibelleCodeRoutageDestinataire()),
                addPercentForLike(criteria.getLibelleAdresse()),
                ObjectUtils.isEmpty(criteria.getLibelleAdresse()),
                addPercentForLike(criteria.getCodePostal()),
                ObjectUtils.isEmpty(criteria.getCodePostal()),
                addPercentForLike(criteria.getLibelleCommune()),
                ObjectUtils.isEmpty(criteria.getLibelleCommune()),
                addPercentForLike(criteria.getLibellePays()),
                ObjectUtils.isEmpty(criteria.getLibellePays()),
                page
            )
            .map(customAddressLineMapper::addressLineToCustomAddressLineDTO);
    }

    private String addPercentForLike(String value) {
        if (ObjectUtils.isEmpty(value)) {
            return value;
        } else {
            return "%" + value + "%";
        }
    }

    @Transactional(readOnly = true)
    public Optional<CustomAddressLineDTO> findByAddressCode(String adresseCode) {
        log.debug("Request to get CustomAddressLineDTO : {}", adresseCode);
        Optional<AddressLine> optionalAddressLine = addressLineRepository.findByAddressLineCode(adresseCode);
        if (optionalAddressLine.isPresent()) {
            CustomAddressLineDTO customAddressLineDTO = customAddressLineMapper.addressLineToCustomAddressLineDTO(
                optionalAddressLine.get()
            );
            return Optional.of(customAddressLineDTO);
        } else {
            return Optional.empty();
        }
    }
}
