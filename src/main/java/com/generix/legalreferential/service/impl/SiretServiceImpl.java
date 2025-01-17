package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireSiretWithSirenDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChampRoutingCode;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.*;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SiretDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSiretResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireRoutingCodeResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSiretResponse;
import com.generix.legalreferential.service.dto.custom.specification.SiretSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.RequestFlux14SiretDTOMapper;
import com.generix.legalreferential.service.mapper.SiretMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireSiretMapper;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.persistence.EntityNotFoundException;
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

/**
 * Service Implementation for managing {@link Siret}.
 */
@Service
@Transactional
public class SiretServiceImpl implements SiretService {

    private final Logger log = LoggerFactory.getLogger(SiretServiceImpl.class);

    private final SiretRepository siretRepository;

    private final SiretMapper siretMapper;

    private final AnnuaireSiretMapper annuaireSiretMapper;

    private final RequestFlux14SiretDTOMapper requestFlux14SiretDTOMapper;

    public SiretServiceImpl(
        SiretRepository siretRepository,
        SiretMapper siretMapper,
        AnnuaireSiretMapper annuaireSiretMapper,
        RequestFlux14SiretDTOMapper requestFlux14SiretDTOMapper
    ) {
        this.siretRepository = siretRepository;
        this.siretMapper = siretMapper;
        this.annuaireSiretMapper = annuaireSiretMapper;
        this.requestFlux14SiretDTOMapper = requestFlux14SiretDTOMapper;
    }

    @Override
    public SiretDTO save(SiretDTO siretDTO) {
        this.log.debug("Request to save Siret : {}", siretDTO);
        Siret siret = this.siretMapper.toEntity(siretDTO);
        siret = this.siretRepository.save(siret);
        return this.siretMapper.toDto(siret);
    }

    @Override
    public SiretDTO findBysiret(String siret) {
        this.log.debug("Request to get by Siret : {}", siret);
        return this.siretMapper.toDto(
                this.siretRepository.findBySiret(siret)
                    .orElseThrow(() -> new AnnuaireException("SIRET non trouvé", "Routing Code", "siret", Status.UNPROCESSABLE_ENTITY))
            );
    }

    @Override
    public SiretDTO update(SiretDTO siretDTO) {
        this.log.debug("Request to update Siret : {}", siretDTO);
        Siret siret = this.siretMapper.toEntity(siretDTO);
        siret = this.siretRepository.save(siret);
        return this.siretMapper.toDto(siret);
    }

    @Override
    public Optional<SiretDTO> partialUpdate(SiretDTO siretDTO) {
        this.log.debug("Request to partially update Siret : {}", siretDTO);

        return this.siretRepository.findById(siretDTO.getInstanceID())
            .map(existingSiret -> {
                this.siretMapper.partialUpdate(existingSiret, siretDTO);

                return existingSiret;
            })
            .map(this.siretRepository::save)
            .map(this.siretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SiretDTO> findAll(Pageable pageable) {
        this.log.debug("Request to get all Sirets");
        return this.siretRepository.findAll(pageable).map(this.siretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SiretDTO> findOne(Long id) {
        this.log.debug("Request to get Siret : {}", id);
        return this.siretRepository.findById(id).map(this.siretMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        this.log.debug("Request to delete Siret : {}", id);
        this.siretRepository.deleteById(id);
    }

    /**
     * Find Siret By instanceID
     *
     * @param instanceID siretNum
     * @param champs
     * @return the entity
     */
    @Override
    public Optional<AnnuaireSiretResponse> findByIdInstance(Long instanceID, List<String> champs) {
        this.log.debug("Request to get Siret by idInstance : {},[{}]", instanceID, champs);
        if (champs != null && !champs.isEmpty()) {
            return this.siretRepository.findById(instanceID).map(el -> this.annuaireSiretMapper.siretToAnnuaireSiretDTO(el, champs));
        } else {
            return this.siretRepository.findById(instanceID).map(el -> this.annuaireSiretMapper.siretToAnnuaireSiretDTO(el));
        }
    }

    @Override
    public Optional<AnnuaireSiretWithSirenDTO> findByCodeInseeAndEnvigueur(
        String codeInsee,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        this.log.debug("Request to get Siret by codeInsee : {}, {}, [{}], [{}]", codeInsee, dateObservation, champs, inclure);
        if (champs != null && !champs.isEmpty()) {
            return this.siretRepository.findByCodeInseeAndEnvigueur(codeInsee, dateObservation)
                .map(el -> this.annuaireSiretMapper.siretToAnnuaireSiretDTO(el, champs, inclure));
        } else {
            return this.siretRepository.findByCodeInseeAndEnvigueur(codeInsee, dateObservation)
                .map(el -> this.annuaireSiretMapper.siretToAnnuaireSiretWithSirenDTO(el));
        }
    }

    @Override
    public SearchAnnuaireSiretResponse searchByCriteria(AnnuaireSiretRequestFiltresDTO searchRequest) {
        if (searchRequest == null) {
            throw new BadRequestAlertException("Search request cannot be null");
        }
        List<Siret> results;
        List<Sort.Order> orders = new ArrayList<>();
        if (searchRequest.getTris() != null && !searchRequest.getTris().isEmpty()) {
            for (RequestSiretTrisDTO tri : searchRequest.getTris()) {
                Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().name())
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
                orders.add(new Sort.Order(direction, tri.getChamp().name()));
            }
        }
        Sort sort = Sort.by(orders);
        Pageable pageable = PageRequest.of(
            searchRequest.getIgnorer() != null ? searchRequest.getIgnorer().intValue() : 0,
            searchRequest.getLimite() != null && searchRequest.getLimite() > 0 ? searchRequest.getLimite().intValue() : Integer.MAX_VALUE,
            sort
        );
        Specification<Siret> specification = SiretSpecification.buildSpecification(searchRequest);
        Page<Siret> resultsPage = siretRepository.findAll(specification, pageable);

        if (resultsPage.isEmpty()) {
            throw new BadRequestAlertException("No Siret records found for the given criteria.");
        }

        results = resultsPage.getContent();
        SearchAnnuaireSiretResponse response = new SearchAnnuaireSiretResponse();
        response.setRecherche(searchRequest);
        response.setResultats(results.stream().map(annuaireSiretMapper::siretToAnnuaireSiretWithSirenDTO).collect(Collectors.toList()));
        response.setNombre_total_resultats((long) results.size());
        return response;
    }

    @Override
    public Optional<SiretDTO> findBySiret(String siret) {
        this.log.debug("Request to get Siret : {}", siret);
        return this.siretRepository.findBySiret(siret).map(this.siretMapper::toDto);
    }

    @Override
    public SiretDTO updateSiretFromFlux14(RequestFlux14SiretDTO requestFlux14SiretDTO) {
        SiretDTO siretDTO = requestFlux14SiretDTOMapper.toSiretDTO(requestFlux14SiretDTO);
        Motif motif = requestFlux14SiretDTO.getMotif();

        switch (motif) {
            case C:
            case P:
                update(siretDTO);
                return siretDTO;
            case S:
                delete(siretDTO.getInstanceID());
                return null; // Return nothing for deletion
            default:
                throw new AnnuaireException("Invalid Motif", "SIRET", "invalidmotif", Status.UNPROCESSABLE_ENTITY);
        }
    }
}
