package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestSirenTrisDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestSiretTrisDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSiretResponse;
import com.generix.legalreferential.service.dto.custom.specification.SirenSpecification;
import com.generix.legalreferential.service.dto.custom.specification.SiretSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.SirenMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireSirenMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

import static com.generix.legalreferential.config.Constants.*;
import static com.generix.legalreferential.config.Constants.SIREN_ROOT;

/**
 * Service Implementation for managing {@link Siren}.
 */
@Service
@Transactional
public class SirenServiceImpl implements SirenService {

    private final Logger log = LoggerFactory.getLogger(SirenServiceImpl.class);
    private static final String ENTITY_NAME = "AnnuaireSiren";

    private final SirenRepository sirenRepository;

    private final SirenMapper sirenMapper;

    private final AnnuaireSirenMapper annuaireSirenMapper;

    public SirenServiceImpl(SirenRepository sirenRepository, SirenMapper sirenMapper, AnnuaireSirenMapper annuaireSirenMapper) {
        this.sirenRepository = sirenRepository;
        this.sirenMapper = sirenMapper;
        this.annuaireSirenMapper = annuaireSirenMapper;
    }

    @Override
    public SirenDTO save(SirenDTO sirenDTO) {
        this.log.debug("Request to save Siren : {}", sirenDTO);
        Siren siren = this.sirenMapper.toEntity(sirenDTO);
        siren = this.sirenRepository.save(siren);
        return this.sirenMapper.toDto(siren);
    }

    @Override
    public SirenDTO update(SirenDTO sirenDTO) {
        this.log.debug("Request to update Siren : {}", sirenDTO);
        Siren siren = this.sirenMapper.toEntity(sirenDTO);
        siren = this.sirenRepository.save(siren);
        return this.sirenMapper.toDto(siren);
    }

    @Override
    public Optional<SirenDTO> partialUpdate(SirenDTO sirenDTO) {
        this.log.debug("Request to partially update Siren : {}", sirenDTO);

        return this.sirenRepository.findById(sirenDTO.getInstanceID())
            .map(existingSiren -> {
                this.sirenMapper.partialUpdate(existingSiren, sirenDTO);

                return existingSiren;
            })
            .map(this.sirenRepository::save)
            .map(this.sirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SirenDTO> findAll(Pageable pageable) {
        this.log.debug("Request to get all Sirens");
        return this.sirenRepository.findAll(pageable).map(this.sirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SirenDTO> findOne(Long id) {
        this.log.debug("Request to get Siren : {}", id);
        return this.sirenRepository.findById(id).map(this.sirenMapper::toDto);
    }

    @Override
    public Optional<SirenDTO> findBySiern(String siren) {
        this.log.debug("Request to get Siren : {}", siren);
        return this.sirenRepository.findBySiren(siren).map(this.sirenMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        this.log.debug("Request to delete Siren : {}", id);
        this.sirenRepository.deleteById(id);
    }

    @Override
    public Optional<AnnuaireSirenResponse> findByCodeInseeAndEnvigueur(String siren, LocalDate dateObservation, List<String> champs) {
        this.log.debug("Request to get Siren by siren : {},{},[{}]", siren, dateObservation, champs);
        if (champs != null && !champs.isEmpty()) {
            return this.sirenRepository.findByCodeInseeAndEnvigueur(siren, dateObservation)
                .map(el -> this.annuaireSirenMapper.sirenToAnnuaireSirenDTO(el, champs));
        } else {
            return this.sirenRepository.findByCodeInseeAndEnvigueur(siren, dateObservation)
                .map(el -> this.annuaireSirenMapper.sirenToAnnuaireSirenDTO(el));
        }
    }

    @Override
    public Optional<AnnuaireSirenResponse> findByIdInstance(Long instanceID, List<String> champs) {
        this.log.debug("Request to get Siren by idInstance : {},[{}]", instanceID, champs);
        if (champs != null && !champs.isEmpty()) {
            return this.sirenRepository.findById(instanceID).map(el -> this.annuaireSirenMapper.sirenToAnnuaireSirenDTO(el, champs));
        } else {
            return this.sirenRepository.findById(instanceID).map(el -> this.annuaireSirenMapper.sirenToAnnuaireSirenDTO(el));
        }
    }
    private String mapRequestFieldToEntityPath(String requestField) {
        switch (requestField) {
            case ETAT_ADMINISTRATIF:
                return STATUS;
            default:
                return requestField;
        }
    }
    @Override
    public SearchAnnuaireSirenResponse searchByCriteria(AnnuaireSirenRequestFiltresDTO annuaireSirenRequestFiltresDTO) {

        if (annuaireSirenRequestFiltresDTO == null) {
            throw new AnnuaireException("Search request cannot be null", ENTITY_NAME, "RequestNull",Status.BAD_REQUEST);

        }
        List<Siren> results;
        List<Sort.Order> orders = new ArrayList<>();
        if (annuaireSirenRequestFiltresDTO.getTris() != null && !annuaireSirenRequestFiltresDTO.getTris().isEmpty()) {
            for (RequestSirenTrisDTO tri : annuaireSirenRequestFiltresDTO.getTris()) {
                Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().name())
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
                orders.add(new Sort.Order(direction, mapRequestFieldToEntityPath(tri.getChamp().name())));
            }
        }
        Sort sort = Sort.by(orders);
        Pageable pageable = PageRequest.of(
            annuaireSirenRequestFiltresDTO.getIgnorer() != null ? annuaireSirenRequestFiltresDTO.getIgnorer().intValue() : 0,
            annuaireSirenRequestFiltresDTO.getLimite() != null && annuaireSirenRequestFiltresDTO.getLimite() > 0
                ?  annuaireSirenRequestFiltresDTO.getLimite().intValue()
                : Integer.MAX_VALUE,
            sort
        );
        Specification<Siren> specification = SirenSpecification.buildSpecification(annuaireSirenRequestFiltresDTO);
        Page<Siren> resultsPage = sirenRepository.findAll(specification, pageable);

        if (resultsPage.isEmpty()) {
            throw new AnnuaireException("No Siren records found for the given criteria.", "SIREN", "nullResponse", Status.NOT_FOUND);
        }

        results = resultsPage.getContent();
        SearchAnnuaireSirenResponse response = new SearchAnnuaireSirenResponse();
        response.setRecherche(annuaireSirenRequestFiltresDTO);
        response.setResultats(results.stream()
            .map(annuaireSirenMapper::sirenToAnnuaireSirenDTO)
            .collect(Collectors.toList()));
        response.setNombre_total_resultats((long)results.size());
        return response;

    }
}
