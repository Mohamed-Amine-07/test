package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.shared.Constants.COMPANY_NAME;
import static com.generix.legalreferential.shared.Constants.ENTITY_TYPE;
import static com.generix.legalreferential.shared.Constants.ETAT_ADMINISTRATIF;
import static com.generix.legalreferential.shared.Constants.RAISON_SOCIALE;
import static com.generix.legalreferential.shared.Constants.STATUS;
import static com.generix.legalreferential.shared.Constants.TYPE_ENTITY;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestSirenTrisDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.specification.SirenSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.SirenMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireSirenMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestSirenMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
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
 * Service Implementation for managing {@link Siren}.
 */
@Service
@Transactional
public class SirenServiceImpl implements SirenService {

    private static final Logger log = LoggerFactory.getLogger(SirenServiceImpl.class);
    private static final String ENTITY_NAME = "AnnuaireSiren";

    private final SirenRepository sirenRepository;

    private final SirenMapper sirenMapper;

    private final AnnuaireSirenMapper annuaireSirenMapper;

    private final RequestSirenMapper requestSirenMapper;
    private final AddressLineRepository addressLineRepository;

    private final SiretRepository siretRepository;

    public SirenServiceImpl(
        SirenRepository sirenRepository,
        SirenMapper sirenMapper,
        AnnuaireSirenMapper annuaireSirenMapper,
        RequestSirenMapper requestSirenMapper,
        AddressLineRepository addressLineRepository,
        SiretRepository siretRepository
    ) {
        this.sirenRepository = sirenRepository;
        this.sirenMapper = sirenMapper;
        this.annuaireSirenMapper = annuaireSirenMapper;
        this.requestSirenMapper = requestSirenMapper;
        this.addressLineRepository = addressLineRepository;
        this.siretRepository = siretRepository;
    }

    @Override
    public SirenDTO save(SirenDTO sirenDTO) {
        log.debug("Request to save Siren : {}", sirenDTO);
        Siren siren = this.sirenMapper.toEntity(sirenDTO);
        siren = this.sirenRepository.save(siren);
        return this.sirenMapper.toDto(siren);
    }

    @Override
    public SirenDTO update(SirenDTO sirenDTO) {
        log.debug("Request to update Siren : {}", sirenDTO);
        Siren siren = this.sirenMapper.toEntity(sirenDTO);
        siren = this.sirenRepository.save(siren);
        return this.sirenMapper.toDto(siren);
    }

    @Override
    public Optional<SirenDTO> partialUpdate(SirenDTO sirenDTO) {
        log.debug("Request to partially update Siren : {}", sirenDTO);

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
        log.debug("Request to get all Sirens");
        return this.sirenRepository.findAll(pageable).map(this.sirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SirenDTO> findOne(Long id) {
        log.debug("Request to get Siren : {}", id);
        return this.sirenRepository.findById(id).map(this.sirenMapper::toDto);
    }

    @Override
    public Optional<SirenDTO> findBySiren(String siren) {
        log.debug("Request to get Siren : {}", siren);
        return this.sirenRepository.findBySiren(siren).map(this.sirenMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Siren : {}", id);
        this.sirenRepository.deleteById(id);
    }

    @Override
    public Optional<AnnuaireSirenResponse> findByCodeInseeAndEnvigueur(String siren, LocalDate dateObservation, List<String> champs) {
        log.debug("Request to get Siren by siren : {},{},[{}]", siren, dateObservation, champs);
        if (champs != null && !champs.isEmpty()) {
            return this.sirenRepository.findByCodeInseeAndEnvigueur(siren, dateObservation).map(el ->
                    this.annuaireSirenMapper.sirenToAnnuaireSirenDTO(el, champs)
                );
        } else {
            return this.sirenRepository.findByCodeInseeAndEnvigueur(siren, dateObservation).map(el ->
                    this.annuaireSirenMapper.sirenToAnnuaireSirenDTO(el)
                );
        }
    }

    @Override
    public Optional<AnnuaireSirenResponse> findByIdInstance(Long instanceID, List<String> champs) {
        log.debug("Request to get Siren by idInstance : {},[{}]", instanceID, champs);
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
        case RAISON_SOCIALE:
            return COMPANY_NAME;
        case TYPE_ENTITY:
            return ENTITY_TYPE;
            default:
                return requestField;
        }
    }

    @Override
    public SearchAnnuaireSirenResponse searchByCriteria(AnnuaireSirenRequestFiltresDTO annuaireSirenRequestFiltresDTO) {
        if (annuaireSirenRequestFiltresDTO == null) {
            throw new AnnuaireException("Search request cannot be null", ENTITY_NAME, "RequestNull", Status.BAD_REQUEST);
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
                ? annuaireSirenRequestFiltresDTO.getLimite().intValue()
                : Integer.MAX_VALUE,
            sort
        );
        Specification<Siren> specification = SirenSpecification.buildSpecification(annuaireSirenRequestFiltresDTO);
        Page<Siren> resultsPage = sirenRepository.findAll(specification, pageable);

        if (resultsPage.isEmpty()) {
            SearchAnnuaireSirenResponse response = new SearchAnnuaireSirenResponse();
            response.setRecherche(annuaireSirenRequestFiltresDTO);
            response.setNombre_total_resultats((long) 0);
            return response;
        }

        results = resultsPage.getContent();
        SearchAnnuaireSirenResponse response = new SearchAnnuaireSirenResponse();
        response.setRecherche(annuaireSirenRequestFiltresDTO);
        response.setResultats(results.stream().map(annuaireSirenMapper::sirenToAnnuaireSirenDTO).collect(Collectors.toList()));
        response.setNombre_total_resultats((long) results.size());
        return response;
    }

    private void updateRelatedAddressLinesAndSiret(Long idInstance, SirenDTO sirenDTO) {
        Siren siren = this.sirenMapper.toEntity(sirenDTO);
        // update addressLines
        List<AddressLine> addressLines = addressLineRepository.findByFkAddressLineSirenInstanceID(idInstance);
        addressLines.forEach(addressLine -> addressLine.setFkAddressLineSiren(siren));
        addressLineRepository.saveAll(addressLines);
        // update sirets
        List<Siret> sirets = siretRepository.findByFkSiretSirenInstanceID(idInstance);
        sirets.forEach(siret -> siret.setFkSiretSiren(siren));
        siretRepository.saveAll(sirets);
    }

    public void checkExistingSiren(SirenDTO sirenDTO) {
        SirenDTO existingSirenDto = this.findBySiren(sirenDTO.getSiren()).orElse(null);
        save(sirenDTO);
        if (Objects.nonNull(existingSirenDto) && !existingSirenDto.getInstanceID().equals(sirenDTO.getInstanceID())) {
            updateRelatedAddressLinesAndSiret(existingSirenDto.getInstanceID(), sirenDTO);
            Siren existingSiren = this.sirenMapper.toEntity(existingSirenDto);
            existingSiren.setPkAddressLines(null);
            existingSiren.setPkSirets(null);
            sirenRepository.save(existingSiren);
            delete(existingSiren.getInstanceID());
        }
    }

    private void checkExisitingSirenWithInstanceID(RequestFlux14SirenDTO requestFlux14SirenDTO) {
        this.findOne(requestFlux14SirenDTO.getIdInstance()).ifPresent(existing -> {
                if (!existing.getSiren().equals(requestFlux14SirenDTO.getSiren())) {
                    throw new AnnuaireException(
                        "Instance id est déja lié a une autre siren",
                        "SIREN",
                        "SirenAlreadyExists",
                        Status.UNPROCESSABLE_ENTITY
                    );
                }
            });
    }

    public SirenDTO updateSirenFromFlux14(RequestFlux14SirenDTO requestFlux14SirenDTO) {
        checkExisitingSirenWithInstanceID(requestFlux14SirenDTO);
        SirenDTO sirenDTO = requestSirenMapper.toSirenDTO(requestFlux14SirenDTO);
        Motif motif = requestFlux14SirenDTO.getMotif();
        switch (motif) {
            case C:
            case P:
                checkExistingSiren(sirenDTO);
                return sirenDTO;
            case S:
                Optional<SirenDTO> sirenToDelete = this.findOne(sirenDTO.getInstanceID());
                if (sirenToDelete.isPresent()) {
                    delete(sirenDTO.getInstanceID());
                    return null; // Return nothing for deletion
                }
                throw new AnnuaireException("SIREN NOT FOUND ", "SIREN", "notfound", Status.NOT_FOUND);
            default:
                throw new AnnuaireException("Invalid Motif", "SIREN", "invalidmotif", Status.UNPROCESSABLE_ENTITY);
        }
    }

    @Override
    public Optional<SirenDTO> findLatestActiveSiren(String siren) {
        log.debug("Request to get Siren : {}", siren);
        List<Siren> latestSiren = this.sirenRepository.findLatestActiveSiren(siren);

        return latestSiren.isEmpty() ? Optional.empty() : Optional.of(this.sirenMapper.toDto(latestSiren.get(0)));
    }
}
