package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestRoutingCodeTrisDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireRoutingCodeResponse;
import com.generix.legalreferential.service.dto.custom.specification.RoutingCodeSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.generix.legalreferential.service.mapper.annuaire.AnnuaireRoutingCodeMapper;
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

import javax.persistence.EntityNotFoundException;
import javax.validation.Valid;

import static com.generix.legalreferential.config.Constants.*;

/**
 * Service Implementation for managing {@link RoutingCode}.
 */
@Service
@Transactional
public class RoutingCodeServiceImpl implements RoutingCodeService {

    private final Logger log = LoggerFactory.getLogger(RoutingCodeServiceImpl.class);
    private final RoutingCodeRepository routingCodeRepository;
    private final AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper;

    private final RoutingCodeMapper routingCodeMapper;

    public RoutingCodeServiceImpl(RoutingCodeRepository routingCodeRepository, AnnuaireRoutingCodeMapper annuaireCodeRoutageRequest, AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper, RoutingCodeMapper routingCodeMapper) {
        this.routingCodeRepository = routingCodeRepository;
        this.annuaireRoutingCodeMapper = annuaireRoutingCodeMapper;
        this.routingCodeMapper = routingCodeMapper;
    }

    @Override
    public RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to save RoutingCode : {}", routingCodeDTO);
        RoutingCode routingCode = routingCodeMapper.toEntity(routingCodeDTO);
        routingCode = routingCodeRepository.save(routingCode);
        return routingCodeMapper.toDto(routingCode);
    }

    @Override
    public RoutingCodeDTO update(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to update RoutingCode : {}", routingCodeDTO);
        RoutingCode routingCode = routingCodeMapper.toEntity(routingCodeDTO);
        routingCode = routingCodeRepository.save(routingCode);
        return routingCodeMapper.toDto(routingCode);
    }

    @Override
    public Optional<RoutingCodeDTO> partialUpdate(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to partially update RoutingCode : {}", routingCodeDTO);

        return routingCodeRepository
            .findById(routingCodeDTO.getInstanceID())
            .map(existingRoutingCode -> {
                routingCodeMapper.partialUpdate(existingRoutingCode, routingCodeDTO);

                return existingRoutingCode;
            })
            .map(routingCodeRepository::save)
            .map(routingCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoutingCodeDTO> findAll(Pageable pageable) {
        log.debug("Request to get all RoutingCodes");
        return routingCodeRepository.findAll(pageable).map(routingCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RoutingCodeDTO> findOne(Long id) {
        log.debug("Request to get RoutingCode : {}", id);
        return routingCodeRepository.findById(id).map(routingCodeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete RoutingCode : {}", id);
        routingCodeRepository.deleteById(id);
    }

    @Override
    public Optional<RoutingCodeDTO> findByRoutingCodeID(String routingCodeID) {
        log.debug("Request to get RoutingCode : {}", routingCodeID);
        return routingCodeRepository.findByRoutingCodeID(routingCodeID).map(routingCodeMapper::toDto);
    }

    @Override
    public AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage( @Valid AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest) {
        AnnuaireCodeRoutageResponse response = new AnnuaireCodeRoutageResponse();
        RoutingCodeDTO codeRoutageCodeDTO=  annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToDto(annuaireCodeRoutageRequest);
        codeRoutageCodeDTO.setInstanceID( routingCodeRepository.findMaxInstanceID()+1);

        codeRoutageCodeDTO= save(codeRoutageCodeDTO);
        // Map saved entity to response DTO
        response.setIdInstance(codeRoutageCodeDTO.getInstanceID());
        response.setIdentifiantRoutage(codeRoutageCodeDTO.getRoutingCodeID());
        response.setSiret(codeRoutageCodeDTO.getFkRoutingCodeSiret().getSiret());

        return response;
    }

    @Override
    public AnnuaireCodeRoutageRequest getCodeRoutageByIdInstance(Long idInstance , List<String> champs) {
        if (champs != null && !champs.isEmpty()) {
            return this.routingCodeRepository.findByInstanceID(idInstance)
                .map(el -> this.annuaireRoutingCodeMapper.entitytoAnnuaireCodeRoutageRequestWithFields(el, champs)).orElseThrow(() -> new EntityNotFoundException("Routing code not found"));
        }
        else{   return this.routingCodeRepository.findByInstanceID(idInstance)
            .map(this.annuaireRoutingCodeMapper::entitytoAnnuaireCodeRoutageRequest).orElseThrow(() -> new EntityNotFoundException("Routing code not found"));    }
}

    @Override
    public AnnuaireCodeRoutageResponse updateCodeRoutage(Long idInstance, AnnuaireCodeRoutageRequest updateBody, List<String> rattachements) {
        this.log.debug("Request to update Code routage : {}", updateBody);
        AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse();
            RoutingCodeDTO routingCodeDTO = this.routingCodeRepository.findByInstanceID(idInstance)
                .map(el -> this.annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToDto(updateBody)).orElseThrow(() -> new EntityNotFoundException("Routing code not found"));
        routingCodeDTO.setInstanceID(idInstance);
            this.save(routingCodeDTO);
        annuaireCodeRoutageResponse.setIdInstance(routingCodeDTO.getInstanceID());
        annuaireCodeRoutageResponse.setIdentifiantRoutage(routingCodeDTO.getRoutingCodeID());
        annuaireCodeRoutageResponse.setSiret(routingCodeDTO.getFkRoutingCodeSiret().getSiret());
        return annuaireCodeRoutageResponse;
    }

    @Override
    public AnnuaireCodeRoutageResponse patchCodeRoutage(Long idInstance, AnnuaireCodeRoutageRequest updateBody, List<String> rattachements) {

        checkBodyForPatch(updateBody);
        this.log.debug("Request to partially update Routing Code: {}", updateBody);
        return this.routingCodeRepository.findByInstanceID(idInstance)
            .map(existingRoutingCode -> {
                RoutingCodeDTO updatedRoutingCode = this.annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToEntity(updateBody, existingRoutingCode);
                save(updatedRoutingCode);
                AnnuaireCodeRoutageResponse response = new AnnuaireCodeRoutageResponse();
                response.setIdInstance(updatedRoutingCode.getInstanceID());
                response.setIdentifiantRoutage(updatedRoutingCode.getRoutingCodeID());
                response.setSiret(updatedRoutingCode.getFkRoutingCodeSiret() != null ? updatedRoutingCode.getFkRoutingCodeSiret().getSiret() : null);
                return response;
            }).orElseThrow(() -> new EntityNotFoundException("Routing code not found with instance ID: " + idInstance));

    }

    @Override
    public Optional<AnnuaireRoutingCodeWithSirenAndSiret> findByIdentifiantRoutageAndSiret(String siret, String identifiantRoutage, LocalDate dateObservation, List<String> champs, List<String> inclure) {
        return Optional.ofNullable(this.routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(siret, identifiantRoutage, dateObservation)
                .map(routingCode -> this.annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(routingCode, champs ,inclure,false)).orElseThrow(() -> new EntityNotFoundException("Routing code not found")));
    }

    private String mapRequestFieldToEntityPath(String requestField) {
        switch (requestField) {
            case identifiantRoutage:
                return routingCodeID;
            case SIREN:
                return SIRENROOT;
            default:
                return null;
        }
    }

    @Override
    public SearchAnnuaireRoutingCodeResponse searchByCriteria(AnnuaireRoutingCodeFiltresDTO searchRequest) {
        if (searchRequest == null) {
            throw new BadRequestAlertException("Search request cannot be null");
        }

        List<RoutingCode> results;
        List<Sort.Order> orders = new ArrayList<>();

        // Sorting logic
        if (searchRequest.getTris() != null && !searchRequest.getTris().isEmpty()) {
            for (RequestRoutingCodeTrisDTO tri : searchRequest.getTris()) {
                Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().name())
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
                orders.add(new Sort.Order(direction, mapRequestFieldToEntityPath(tri.getChamp().name())));
            }
        }
        Sort sort = Sort.by(orders);

        // Pagination logic
        Pageable pageable = PageRequest.of(
            searchRequest.getIgnorer() != null ? searchRequest.getIgnorer().intValue() : 0,
            searchRequest.getLimite() != null && searchRequest.getLimite() > 0
                ? searchRequest.getLimite().intValue()
                : Integer.MAX_VALUE,
            sort
        );

        // Building the Specification for dynamic filters
        Specification<RoutingCode> specification = RoutingCodeSpecification.buildSpecification(searchRequest);
        Page<RoutingCode> resultsPage = routingCodeRepository.findAll(specification, pageable);

        if (resultsPage.isEmpty()) {
            throw new BadRequestAlertException("No Routing Code records found for the given criteria.");
        }

        results = resultsPage.getContent();

        // Mapping to DTO and preparing response
        SearchAnnuaireRoutingCodeResponse response = new SearchAnnuaireRoutingCodeResponse();
        response.setRecherche(searchRequest);
        response.setResultats(results.stream()
            .map(entity -> annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(entity,null,null, true))
            .collect(Collectors.toList()));
        response.setNombre_total_resultats((long) resultsPage.getContent().size());

        return response;
    }
public  void checkBodyForPatch(AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest){
        if (annuaireCodeRoutageRequest.getAdresse() ==null &&
            annuaireCodeRoutageRequest.getIdentifiantRoutage() ==null &&
            annuaireCodeRoutageRequest.getGestionEngagementJuridique() ==null &&
            annuaireCodeRoutageRequest.getLibelleCodeRoutage() ==null &&
            annuaireCodeRoutageRequest.getTypeIdentifiantRoutage() ==null &&
            annuaireCodeRoutageRequest.getEtatAdministratif() ==null &&
            annuaireCodeRoutageRequest.getNatureEtablissement() ==null )
        {
            throw new AnnuaireException("Les corps du request n'est pas valide ", "RoutingCode", "valideRequest", Status.UNPROCESSABLE_ENTITY);
        }
}

}
