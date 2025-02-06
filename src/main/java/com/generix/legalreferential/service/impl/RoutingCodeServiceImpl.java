package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.config.Constants.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestRoutingCodeTrisDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageUpdateRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireRoutingCodeResponse;
import com.generix.legalreferential.service.dto.custom.specification.RoutingCodeSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.feignClient.Interfaces.PPFInterfaceRoutingCode;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireRoutingCodeMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestRoutingCodeMapper;
import feign.FeignException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.persistence.EntityNotFoundException;
import javax.validation.Valid;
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
    private final SiretService siretService;
    private final ObjectMapper objectMapper;
    private final AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper;

    private final RoutingCodeMapper routingCodeMapper;

    @Value("${ppf.enabled}")
    private boolean ppfEnabled;

    private final RequestRoutingCodeMapper requestRoutingCodeMapper;

    public RoutingCodeServiceImpl(
        RoutingCodeRepository routingCodeRepository,
        AnnuaireRoutingCodeMapper annuaireCodeRoutageRequest,
        PPFInterfaceRoutingCode ppfInterfaceRoutingCode,
        SiretService siretService,
        ObjectMapper objectMapper,
        AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper,
        RoutingCodeMapper routingCodeMapper,
        RequestRoutingCodeMapper requestRoutingCodeMapper
    ) {
        this.routingCodeRepository = routingCodeRepository;
        this.ppfInterfaceRoutingCode = ppfInterfaceRoutingCode;
        this.siretService = siretService;
        this.objectMapper = objectMapper;
        this.annuaireRoutingCodeMapper = annuaireRoutingCodeMapper;
        this.routingCodeMapper = routingCodeMapper;
        this.requestRoutingCodeMapper = requestRoutingCodeMapper;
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
    public AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(
        String language,
        @Valid AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest
    ) {
        log.debug("Request to create AnnuaireCodeRoutage: {}", annuaireCodeRoutageRequest);

        try {
            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse = null;
            if (ppfEnabled) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.createCodeRoutage(
                    language,
                    null,
                    annuaireCodeRoutageRequest
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null response from PPF service when creating Annuaire Code Routage",
                        ENTITY_NAME,
                        "ppfNullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            } else {
                annuaireCodeRoutageResponse =
                    new AnnuaireCodeRoutageResponse(
                        routingCodeRepository.findMaxInstanceID() + 1,
                        annuaireCodeRoutageRequest.getSiret(),
                        annuaireCodeRoutageRequest.getIdentifiantRoutage()
                    );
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
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while creating Annuaire Code Routage: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Unable to create Annuaire Code Routage due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
    }

    private AnnuaireException extractDetailsFromFeignException(FeignException e) {
        try {
            String responseBody = e.contentUTF8();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            return new AnnuaireException(
                jsonNode.path("title").asText(),
                ENTITY_NAME,
                jsonNode.path("detail").asText(),
                Status.valueOf(e.status())
            );
        } catch (IOException ex) {
            return new AnnuaireException("error", ENTITY_NAME, "error", Status.valueOf(e.status()));
        }
    }

    @Override
    public AnnuaireCodeRoutageRequest getCodeRoutageByIdInstance(Long idInstance, List<String> champs) {
        if (champs != null && !champs.isEmpty()) {
            return this.routingCodeRepository.findByInstanceID(idInstance)
                .map(el -> this.annuaireRoutingCodeMapper.entitytoAnnuaireCodeRoutageRequestWithFields(el, champs))
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found"));
        } else {
            return this.routingCodeRepository.findByInstanceID(idInstance)
                .map(this.annuaireRoutingCodeMapper::entitytoAnnuaireCodeRoutageRequest)
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found"));
        }
    }

    @Override
    @Transactional
    public AnnuaireCodeRoutageResponse updateCodeRoutage(
        String language,
        Long idInstance,
        @Valid AnnuaireCodeRoutageUpdateRequest updateBody,
        List<String> rattachements
    ) {
        log.debug("Request to update Code routage: {}", updateBody);

        try {
            // Update the routing code locally
            RoutingCodeDTO routingCodeDTO = routingCodeRepository
                .findByInstanceID(idInstance)
                .map(el -> annuaireRoutingCodeMapper.AnnuaireCodeRoutageUpdateRequestToDto(el, updateBody))
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found"));
            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse = null;

            if (ppfEnabled) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.updatePutCodeRoutage(
                    language,
                    null,
                    idInstance,
                    updateBody
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null or unsuccessful response from PPF service when updating Annuaire Code Routage",
                        ENTITY_NAME,
                        "ppfNullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            } else {
                annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse();
                annuaireCodeRoutageResponse.setIdInstance(idInstance);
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
            throw new AnnuaireException(
                "Unable to update Annuaire Code Routage due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
    }

    @Override
    @Transactional
    public AnnuaireCodeRoutageResponse patchCodeRoutage(
        String language,
        Long idInstance,
        @Valid AnnuaireCodeRoutageUpdateRequest updateBody,
        List<String> rattachements
    ) {
        log.debug("Request to partially update Routing Code: {}", updateBody);

        try {
            checkBodyForPatch(updateBody);

            RoutingCode existingRoutingCode = routingCodeRepository
                .findByInstanceID(idInstance)
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found with instance ID: " + idInstance));

            RoutingCodeDTO updatedRoutingCode = annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToEntity(
                updateBody,
                existingRoutingCode
            );

            validateRequestRoutingcode(
                updatedRoutingCode.getFkRoutingCodeSiret().getSiret(),
                updatedRoutingCode.getRoutingCodeType(),
                updatedRoutingCode.getRoutingCodeID(),
                true,
                existingRoutingCode.getInstanceID()
            );

            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse = null;

            if (ppfEnabled) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.updatePatchCodeRoutage(
                    language,
                    null,
                    idInstance,
                    updateBody
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null or unsuccessful response from PPF service when partially updating Annuaire Code Routage",
                        ENTITY_NAME,
                        "ppfNullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            } else {
                annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse();
                annuaireCodeRoutageResponse.setIdInstance(updatedRoutingCode.getInstanceID());
                annuaireCodeRoutageResponse.setIdentifiantRoutage(updatedRoutingCode.getRoutingCodeID());
                annuaireCodeRoutageResponse.setSiret(
                    updatedRoutingCode.getFkRoutingCodeSiret() != null ? updatedRoutingCode.getFkRoutingCodeSiret().getSiret() : null
                );
            }
            save(updatedRoutingCode);
            return annuaireCodeRoutageResponse;
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while partially updating Annuaire Code Routage: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Unable to partially update Annuaire Code Routage due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
    }

    @Override
    public Optional<AnnuaireRoutingCodeWithSirenAndSiret> findByIdentifiantRoutageAndSiret(
        String siret,
        String identifiantRoutage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        return Optional.ofNullable(
            this.routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(identifiantRoutage, siret, dateObservation)
                .map(routingCode ->
                    this.annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(
                            routingCode,
                            champs,
                            inclure,
                            false
                        )
                )
                .orElseThrow(() -> new EntityNotFoundException("Routing code not found"))
        );
    }

    @Override
    public SearchAnnuaireRoutingCodeResponse searchByCriteria(AnnuaireRoutingCodeFiltresDTO searchRequest) {
        if (searchRequest == null) {
            throw new AnnuaireException("Search request cannot be null", ENTITY_NAME, "RequestNull", Status.BAD_REQUEST);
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
            searchRequest.getLimite() != null && searchRequest.getLimite() > 0 ? searchRequest.getLimite().intValue() : Integer.MAX_VALUE,
            sort
        );
        Specification<RoutingCode> specification = RoutingCodeSpecification.buildSpecification(searchRequest);
        Page<RoutingCode> resultsPage = routingCodeRepository.findAll(specification, pageable);
        if (resultsPage.isEmpty()) {
            throw new AnnuaireException(
                "No Routing Code records found for the given criteria.",
                ENTITY_NAME,
                "noRoutingCodeFound",
                Status.NOT_FOUND
            );
        }
        results = resultsPage.getContent();
        SearchAnnuaireRoutingCodeResponse response = new SearchAnnuaireRoutingCodeResponse();
        response.setRecherche(searchRequest);
        response.setResultats(
            results
                .stream()
                .map(entity -> annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(entity, null, null, true)
                )
                .collect(Collectors.toList())
        );
        response.setNombre_total_resultats((long) resultsPage.getContent().size());
        return response;
    }

    private void checkBodyForPatch(AnnuaireCodeRoutageUpdateRequest annuaireCodeRoutageRequest) {
        if (
            annuaireCodeRoutageRequest.getAdresse() == null &&
            annuaireCodeRoutageRequest.getGestionEngagementJuridique() == null &&
            annuaireCodeRoutageRequest.getLibelleCodeRoutage() == null &&
            annuaireCodeRoutageRequest.getTypeIdentifiantRoutage() == null &&
            annuaireCodeRoutageRequest.getEtatAdministratif() == null
        ) {
            throw new AnnuaireException(
                "Les corps du request n'est pas valide ",
                "RoutingCode",
                "valideRequest",
                Status.UNPROCESSABLE_ENTITY
            );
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

    public void validateRequestRoutingcode(
        String siret,
        String typeIdentifiantRoutage,
        String identifiantRoutage,
        Boolean update,
        Long routingCodeId
    ) {
        if (siret != null && !siret.isEmpty()) {
            siretService
                .findBySiretLatest(siret)
                .orElseThrow(() -> new AnnuaireException("SIRET non trouvé", "Routing Code", "siret", Status.UNPROCESSABLE_ENTITY));
        }

        if (typeIdentifiantRoutage == null || typeIdentifiantRoutage.isEmpty()) {
            throw new AnnuaireException(
                "Le TypeIdentifiantRoutage est obligatoire.",
                "Routing Code",
                "TypeIdentifiantRoutage est null",
                Status.BAD_REQUEST
            );
        } else if (!typeIdentifiantRoutage.equals(TYPE_IDENTIFIANT_ROUTAGE_CODE)) {
            throw new AnnuaireException(
                "Type Identifiant Routage doit être " + TYPE_IDENTIFIANT_ROUTAGE_CODE,
                "Routing Code",
                "TypeIdentifiantRoutage",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (identifiantRoutage == null || identifiantRoutage.trim().isEmpty()) {
            throw new AnnuaireException(
                "Le identifiantRoutage est obligatoire.",
                "Routing Code",
                "identifiantRoutage est null",
                Status.BAD_REQUEST
            );
        }
        if (!update) {
            Optional<RoutingCode> existingRoutingCode = routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(
                identifiantRoutage,
                siret,
                LocalDate.now()
            );
            if (existingRoutingCode.isPresent()) {
                throw new AnnuaireException(
                    "Un autre Routing code existe déjà avec le même SIRET et Identifiant-Routage.",
                    "Routing Code",
                    "IdentifiantRoutage",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        } else {
            Optional<RoutingCode> existingRoutingCode = routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(
                identifiantRoutage,
                siret,
                LocalDate.now()
            );
            if (existingRoutingCode.isPresent() && !existingRoutingCode.get().getInstanceID().equals(routingCodeId)) {
                throw new AnnuaireException(
                    "Un autre Routing code existe déjà avec le même SIRET et Identifiant-Routage.",
                    "Routing Code",
                    "IdentifiantRoutage",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
    }

    @Override
    public RoutingCodeDTO updateRoutingCodeFromFlux14(RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO) {
        // Verify the SIRET and ensure it exists
        String siret = requestFlux14RoutingCodeDTO.getSiret();
        Optional<SiretDTO> siretToCheckOpt = siretService.findBySiretLatest(siret);
        if (siret == null || !siretToCheckOpt.isPresent()) {
            throw new AnnuaireException("NOT FOUND", "Siret", "notfound", Status.NOT_FOUND);
        }
        SiretDTO siretDTO = siretToCheckOpt.get();
        RoutingCodeDTO routingCodeDTO = requestRoutingCodeMapper.toRoutingCodeDTO(requestFlux14RoutingCodeDTO);
        routingCodeDTO.setRoutingCodeType(TYPE_IDENTIFIANT_ROUTAGE_CODE);
        Motif motif = requestFlux14RoutingCodeDTO.getMotif();

        switch (motif) {
            case C:
            case P:
                // Check if the record exists
                Optional<RoutingCodeDTO> existingRoutingCodeOpt = this.findOne(routingCodeDTO.getInstanceID());
                if (existingRoutingCodeOpt.isPresent()) {
                    // Update existing record, retaining old values for null fields
                    RoutingCodeDTO existingRoutingCode = existingRoutingCodeOpt.get();
                    routingCodeDTO = updateFieldsRetainingOldValues(routingCodeDTO, existingRoutingCode);
                    routingCodeDTO.setFkRoutingCodeSiret(siretDTO);
                    // Update record
                    return update(routingCodeDTO);
                } else {
                    routingCodeDTO.setFkRoutingCodeSiret(siretDTO);
                    // Create a new record if it doesn't exist
                    return save(routingCodeDTO);
                }
            case S:
                Optional<RoutingCodeDTO> routingCodeToDelete = this.findOne(routingCodeDTO.getInstanceID());
                if (routingCodeToDelete.isPresent()) {
                    delete(routingCodeDTO.getInstanceID());
                    return null; // Return nothing for deletion
                }
                throw new AnnuaireException("NOT FOUND", "RoutingCode", "notfound", Status.NOT_FOUND);
            default:
                throw new AnnuaireException("Invalid Motif", "RoutingCode", "invalidmotif", Status.UNPROCESSABLE_ENTITY);
        }
    }

    private RoutingCodeDTO updateFieldsRetainingOldValues(RoutingCodeDTO source, RoutingCodeDTO target) {
        RoutingCodeDTO updatedTarget = new RoutingCodeDTO();

        // Copy fields from the original target to the new object
        updatedTarget.setInstanceID(target.getInstanceID());
        updatedTarget.setRoutingCodeID(target.getRoutingCodeID());
        updatedTarget.setStatus(target.getStatus());
        updatedTarget.setRoutingCodeLabel(target.getRoutingCodeLabel());
        updatedTarget.setRoutingCodeType(target.getRoutingCodeType());
        updatedTarget.setAdministrativeStatus(target.getAdministrativeStatus());
        updatedTarget.setLegalEngagementManagement(target.getLegalEngagementManagement());
        updatedTarget.setAddressLine1(target.getAddressLine1());
        updatedTarget.setAddressLine2(target.getAddressLine2());
        updatedTarget.setAddressLine3(target.getAddressLine3());
        updatedTarget.setAddressPostalCode(target.getAddressPostalCode());
        updatedTarget.setAddressCity(target.getAddressCity());
        updatedTarget.setAddressCountrySubdivision(target.getAddressCountrySubdivision());
        updatedTarget.setAddressCountryCode(target.getAddressCountryCode());
        updatedTarget.setAddressCountryLabel(target.getAddressCountryLabel());
        updatedTarget.setFkRoutingCodeSiret(target.getFkRoutingCodeSiret());

        // Update the new object based on the non-null values from source
        if (source.getInstanceID() != null) updatedTarget.setInstanceID(source.getInstanceID());
        if (source.getRoutingCodeID() != null) updatedTarget.setRoutingCodeID(source.getRoutingCodeID());
        if (source.getStatus() != null) updatedTarget.setStatus(source.getStatus());
        if (source.getRoutingCodeLabel() != null) updatedTarget.setRoutingCodeLabel(source.getRoutingCodeLabel());
        if (source.getRoutingCodeType() != null) updatedTarget.setRoutingCodeType(source.getRoutingCodeType());
        if (source.getAdministrativeStatus() != null) updatedTarget.setAdministrativeStatus(source.getAdministrativeStatus());
        if (source.getLegalEngagementManagement() != null) updatedTarget.setLegalEngagementManagement(
            source.getLegalEngagementManagement()
        );
        if (source.getAddressLine1() != null) updatedTarget.setAddressLine1(source.getAddressLine1());
        if (source.getAddressLine2() != null) updatedTarget.setAddressLine2(source.getAddressLine2());
        if (source.getAddressLine3() != null) updatedTarget.setAddressLine3(source.getAddressLine3());
        if (source.getAddressPostalCode() != null) updatedTarget.setAddressPostalCode(source.getAddressPostalCode());
        if (source.getAddressCity() != null) updatedTarget.setAddressCity(source.getAddressCity());
        if (source.getAddressCountrySubdivision() != null) updatedTarget.setAddressCountrySubdivision(
            source.getAddressCountrySubdivision()
        );
        if (source.getAddressCountryCode() != null) updatedTarget.setAddressCountryCode(source.getAddressCountryCode());
        if (source.getAddressCountryLabel() != null) updatedTarget.setAddressCountryLabel(source.getAddressCountryLabel());
        if (source.getFkRoutingCodeSiret() != null) updatedTarget.setFkRoutingCodeSiret(source.getFkRoutingCodeSiret());

        return updatedTarget;
    }
}
