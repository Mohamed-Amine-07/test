package com.generix.legalreferential.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.feignClient.Interfaces.PPFInterfaceRoutingCode;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.SiretService;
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

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.generix.legalreferential.service.mapper.annuaire.AnnuaireRoutingCodeMapper;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import feign.FeignException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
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
    private static final String ENTITY_NAME = "AnnuaireRoutingCode";

    private final Logger log = LoggerFactory.getLogger(RoutingCodeServiceImpl.class);
    private final RoutingCodeRepository routingCodeRepository;
    private final PPFInterfaceRoutingCode ppfInterfaceRoutingCode;

    private static final String ENTITY_NAME = "RoutingCode";

    private final SiretService siretService;
    private final ObjectMapper objectMapper ;
    private final AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper;

    private final RoutingCodeMapper routingCodeMapper;
    @Value("${app.ppf.enabled}")
    private boolean usePpfCall;

    public RoutingCodeServiceImpl(RoutingCodeRepository routingCodeRepository, AnnuaireRoutingCodeMapper annuaireCodeRoutageRequest, PPFInterfaceRoutingCode ppfInterfaceRoutingCode, SiretService siretService, ObjectMapper objectMapper, AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper, RoutingCodeMapper routingCodeMapper) {
        this.routingCodeRepository = routingCodeRepository;
        this.ppfInterfaceRoutingCode = ppfInterfaceRoutingCode;
        this.siretService = siretService;
        this.objectMapper = objectMapper;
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
    @Transactional
    public AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(String language , @Valid AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest) {
        log.debug("Request to create AnnuaireCodeRoutage: {}", annuaireCodeRoutageRequest);

        try {
            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse =null;
            if(usePpfCall) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.createCodeRoutage(
                    language,
                    null,
                    annuaireCodeRoutageRequest
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException("Received a null response from PPF service when creating Annuaire Code Routage",
                        ENTITY_NAME,
                        "ppfNullResponse",
                        Status.BAD_GATEWAY);
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            }
            else {
                annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse(routingCodeRepository.findMaxInstanceID() ,
                    annuaireCodeRoutageRequest.getSiret(),
                    annuaireCodeRoutageRequest.getIdentifiantRoutage());
            }
            RoutingCodeDTO codeRoutageCodeDTO = annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToDto(annuaireCodeRoutageRequest);
            codeRoutageCodeDTO.setInstanceID(annuaireCodeRoutageResponse.getIdInstance());
            codeRoutageCodeDTO.setRoutingCodeID(annuaireCodeRoutageResponse.getIdentifiantRoutage());
            codeRoutageCodeDTO = save(codeRoutageCodeDTO);
            AnnuaireCodeRoutageResponse response = new AnnuaireCodeRoutageResponse();
            response.setIdInstance(codeRoutageCodeDTO.getInstanceID());
            response.setIdentifiantRoutage(codeRoutageCodeDTO.getRoutingCodeID());
            response.setSiret(codeRoutageCodeDTO.getFkRoutingCodeSiret().getSiret());

            return response;
        }
        catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw  extractDetailsFromFeignException(e);
        }
        catch (Exception e) {
            log.error("Unexpected error while creating Annuaire Code Routage: {}", e.getMessage(), e);
            throw new AnnuaireException("Unable to create Annuaire Code Routage due to an unexpected error", ENTITY_NAME, "serviceError", Status.BAD_GATEWAY);
        }
    }
    private AnnuaireException extractDetailsFromFeignException(FeignException e) {
        try {
            String responseBody = e.contentUTF8();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            return new AnnuaireException(jsonNode.path("title").asText() , ENTITY_NAME ,jsonNode.path("message").asText() , Status.valueOf(e.status()));

        } catch (IOException ex) {
            return new AnnuaireException("error" , ENTITY_NAME ,"error" , Status.valueOf(e.status()));
        }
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
    @Transactional
    public AnnuaireCodeRoutageResponse updateCodeRoutage(String language , Long idInstance, @Valid AnnuaireCodeRoutageRequest updateBody, List<String> rattachements) {
        log.debug("Request to update Code routage: {}", updateBody);

        try {
            // Update the routing code locally
            RoutingCodeDTO routingCodeDTO = routingCodeRepository.findByInstanceID(idInstance)
                .map(el -> annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToDto(updateBody))
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found"));
            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse = null;

            if (usePpfCall) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.updatePutCodeRoutage(
                    language,
                    null,
                    idInstance,
                    updateBody
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException("Received a null or unsuccessful response from PPF service when updating Annuaire Code Routage",
                        ENTITY_NAME,
                        "ppfNullResponse",
                        Status.BAD_GATEWAY);
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            } else {
                annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse();
                annuaireCodeRoutageResponse.setIdInstance(routingCodeDTO.getInstanceID());
                annuaireCodeRoutageResponse.setIdentifiantRoutage(routingCodeDTO.getRoutingCodeID());
                annuaireCodeRoutageResponse.setSiret(routingCodeDTO.getFkRoutingCodeSiret().getSiret());
            }
            routingCodeDTO.setInstanceID(idInstance);
            save(routingCodeDTO);

            return annuaireCodeRoutageResponse;
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while updating Annuaire Code Routage: {}", e.getMessage(), e);
            throw new AnnuaireException("Unable to update Annuaire Code Routage due to an unexpected error", ENTITY_NAME, "serviceError", Status.BAD_GATEWAY);
        }
    }

    @Override
    @Transactional
    public AnnuaireCodeRoutageResponse patchCodeRoutage( String language , Long idInstance, @Valid AnnuaireCodeRoutageRequest updateBody, List<String> rattachements) {
        log.debug("Request to partially update Routing Code: {}", updateBody);

        try {
            checkBodyForPatch(updateBody);

            RoutingCode existingRoutingCode = routingCodeRepository.findByInstanceID(idInstance)
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found with instance ID: " + idInstance));

            RoutingCodeDTO updatedRoutingCode = annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToEntity(updateBody, existingRoutingCode);

            validateRequestRoutingcode(
                updatedRoutingCode.getFkRoutingCodeSiret().getSiret(),
                updatedRoutingCode.getRoutingCodeType(),
                updatedRoutingCode.getRoutingCodeID(),
                true,
                existingRoutingCode.getInstanceID()
            );

            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse = null;

            if (usePpfCall) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.updatePatchCodeRoutage(
                    language,
                    null,
                    idInstance,
                    updateBody
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException("Received a null or unsuccessful response from PPF service when partially updating Annuaire Code Routage",
                        ENTITY_NAME,
                        "ppfNullResponse",
                        Status.BAD_GATEWAY);
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            } else {
                annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse();
                annuaireCodeRoutageResponse.setIdInstance(updatedRoutingCode.getInstanceID());
                annuaireCodeRoutageResponse.setIdentifiantRoutage(updatedRoutingCode.getRoutingCodeID());
                annuaireCodeRoutageResponse.setSiret(updatedRoutingCode.getFkRoutingCodeSiret() != null ? updatedRoutingCode.getFkRoutingCodeSiret().getSiret() : null);
            }
            save(updatedRoutingCode);
            return annuaireCodeRoutageResponse;

        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while partially updating Annuaire Code Routage: {}", e.getMessage(), e);
            throw new AnnuaireException("Unable to partially update Annuaire Code Routage due to an unexpected error", ENTITY_NAME, "serviceError", Status.BAD_GATEWAY);
        }
    }

    @Override
    public Optional<AnnuaireRoutingCodeWithSirenAndSiret> findByIdentifiantRoutageAndSiret(String siret, String identifiantRoutage, LocalDate dateObservation, List<String> champs, List<String> inclure) {
        return Optional.ofNullable(this.routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(identifiantRoutage,siret,  dateObservation)
                .map(routingCode -> this.annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(routingCode, champs ,inclure,false)).orElseThrow(() -> new EntityNotFoundException("Routing code not found")));
    }

    @Override
    public SearchAnnuaireRoutingCodeResponse searchByCriteria(AnnuaireRoutingCodeFiltresDTO searchRequest) {
        if (searchRequest == null) {
            throw new AnnuaireException("Search request cannot be null", ENTITY_NAME, "RequestNull",Status.BAD_REQUEST);

        }
        List<RoutingCode> results;
        List<Sort.Order> orders = new ArrayList<>();
        if (searchRequest.getTris() != null && !searchRequest.getTris().isEmpty()) {
            for (RequestRoutingCodeTrisDTO tri : searchRequest.getTris()) {
                Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().name())
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
                orders.add(new Sort.Order(direction, mapRequestFieldToEntityPath(tri.getChamp().name())));
            }
        }
        Sort sort = Sort.by(orders);

        Pageable pageable = PageRequest.of(
            searchRequest.getIgnorer() != null ? searchRequest.getIgnorer().intValue() : 0,
            searchRequest.getLimite() != null && searchRequest.getLimite() > 0
                ? searchRequest.getLimite().intValue()
                : Integer.MAX_VALUE,
            sort
        );
        Specification<RoutingCode> specification = RoutingCodeSpecification.buildSpecification(searchRequest);
        Page<RoutingCode> resultsPage = routingCodeRepository.findAll(specification, pageable);
        if (resultsPage.isEmpty()) {
            throw new AnnuaireException("No Routing Code records found for the given criteria.", ENTITY_NAME, "noRoutingCodeFound",Status.NOT_FOUND);

        }
        results = resultsPage.getContent();
        SearchAnnuaireRoutingCodeResponse response = new SearchAnnuaireRoutingCodeResponse();
        response.setRecherche(searchRequest);
        response.setResultats(results.stream()
            .map(entity -> annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(entity,null,null, true))
            .collect(Collectors.toList()));
        response.setNombre_total_resultats((long) resultsPage.getContent().size());
        return response;
    }
    private  void checkBodyForPatch(AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest){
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
    private String mapRequestFieldToEntityPath(String requestField) {
        switch (requestField) {
            case IDENTIFIANT_ROUTAGE:
                return ROUTING_CODE_ID;
            case SIREN:
                return SIREN_ROOT;
            default:
                return null;
        }
    }

    public void validateRequestRoutingcode(String siret, String typeIdentifiantRoutage, String identifiantRoutage, Boolean update, Long routingCodeId) {
        if (siret != null && !siret.isEmpty()) {
            siretService.findBySiret(siret)
                .orElseThrow(() -> new AnnuaireException("SIRET non trouvé", "Routing Code", "siret", Status.UNPROCESSABLE_ENTITY));
        }

        if (typeIdentifiantRoutage == null || typeIdentifiantRoutage.isEmpty()) {
            throw new AnnuaireException("Le TypeIdentifiantRoutage est obligatoire.", "Routing Code", "TypeIdentifiantRoutage est null", Status.BAD_REQUEST);
        } else if (!typeIdentifiantRoutage.equals(TYPE_IDENTIFIANT_ROUTAGE_CODE)) {
            throw new AnnuaireException("Type Identifiant Routage doit être 224", "Routing Code", "TypeIdentifiantRoutage", Status.UNPROCESSABLE_ENTITY);
        }
        if (identifiantRoutage == null ||  identifiantRoutage.trim().isEmpty()) {
            throw new AnnuaireException("Le identifiantRoutage est obligatoire.", "Routing Code", "identifiantRoutage est null", Status.BAD_REQUEST);
        }
        if (!update) {
            Optional<RoutingCode> existingRoutingCode = routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(identifiantRoutage,siret,  LocalDate.now());
            if (existingRoutingCode.isPresent()) {
                throw new AnnuaireException("Un autre Routing code existe déjà avec le même SIRET et Identifiant-Routage.", "Routing Code", "IdentifiantRoutage", Status.UNPROCESSABLE_ENTITY);
            }
        } else {
            Optional<RoutingCode> existingRoutingCode = routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(identifiantRoutage,siret, LocalDate.now());
            if (existingRoutingCode.isPresent() && !existingRoutingCode.get().getInstanceID().equals(routingCodeId)) {
                throw new AnnuaireException("Un autre Routing code existe déjà avec le même SIRET et Identifiant-Routage.", "Routing Code", "IdentifiantRoutage", Status.UNPROCESSABLE_ENTITY);
            }
        }
    }

}
