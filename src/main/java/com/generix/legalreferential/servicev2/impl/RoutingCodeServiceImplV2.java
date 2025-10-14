package com.generix.legalreferential.servicev2.impl;

import static com.generix.legalreferential.service.common.UtilsService.validateAndReturn;
import static com.generix.legalreferential.shared.Constants.ADDRESS_LINE;
import static com.generix.legalreferential.shared.Constants.ADMINISTRATIVE_STATUS;
import static com.generix.legalreferential.shared.Constants.ID_INSTANCE;
import static com.generix.legalreferential.shared.Constants.LEGAL_ENGAGEMENT_MANAGEMENT;
import static com.generix.legalreferential.shared.Constants.ROUTING_CODE_ID;
import static com.generix.legalreferential.shared.Constants.ROUTING_CODE_LABEL;
import static com.generix.legalreferential.shared.Constants.ROUTING_CODE_TYPE;
import static com.generix.legalreferential.shared.Constants.SIRET_PATH;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.fasterxml.jackson.databind.*;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.ChampCodeRoutage;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.repository.*;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.feignclient.PPFInterfaceRoutingCode;
import com.generix.legalreferential.service.impl.RoutingCodeServiceImpl.SearchByCriteriaResult;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import com.generix.legalreferential.servicev2.*;
import com.generix.legalreferential.servicev2.mapper.AnnuaireRoutingCodeMapperV2;
import com.generix.legalreferential.servicev2.specification.RoutingCodeSpecificationV2;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import java.io.IOException;
import java.time.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

@Service
@Transactional
public class RoutingCodeServiceImplV2 implements IRoutingCodeServiceV2 {

    private static final Logger log = LoggerFactory.getLogger(RoutingCodeServiceImplV2.class);
    private static final String ENTITY_NAME = "routingCode";

    @Value("${application.ppf.enabled}")
    protected boolean ppfEnabled;

    protected final RoutingCodeRepository routingCodeRepository;
    private final AddressLineRepository addressLineRepository;
    protected final AnnuaireRoutingCodeMapperV2 annuaireRoutingCodeMapperV2;
    protected final PPFInterfaceRoutingCode ppfInterfaceRoutingCode;
    protected final RoutingCodeMapper routingCodeMapper;
    protected final ObjectMapper objectMapper;
    protected final ISiretServiceV2 siretService;

    public RoutingCodeServiceImplV2(
        RoutingCodeRepository routingCodeRepository,
        AddressLineRepository addressLineRepository,
        AnnuaireRoutingCodeMapperV2 annuaireRoutingCodeMapperV2,
        PPFInterfaceRoutingCode ppfInterfaceRoutingCode,
        RoutingCodeMapper routingCodeMapper,
        ObjectMapper objectMapper,
        ISiretServiceV2 siretService
    ) {
        this.routingCodeRepository = routingCodeRepository;
        this.addressLineRepository = addressLineRepository;
        this.annuaireRoutingCodeMapperV2 = annuaireRoutingCodeMapperV2;
        this.ppfInterfaceRoutingCode = ppfInterfaceRoutingCode;
        this.routingCodeMapper = routingCodeMapper;
        this.objectMapper = objectMapper;
        this.siretService = siretService;
    }

    public RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to save RoutingCode : {}", routingCodeDTO);
        if (routingCodeDTO.getLegalEngagementManagement() == null) {
            routingCodeDTO.setLegalEngagementManagement(false);
        }
        RoutingCode routingCode = routingCodeMapper.toEntity(routingCodeDTO);
        routingCode = routingCodeRepository.save(routingCode);
        return routingCodeMapper.toDto(routingCode);
    }

    public void delete(Long id) {
        log.debug("Request to delete RoutingCode : {}", id);
        routingCodeRepository.deleteById(id);
    }

    @Override
    public void validateRequestRoutingcode(
        String siret,
        String typeIdentifiantRoutage,
        String identifiantRoutage,
        Boolean update,
        Long routingCodeId
    ) {
        if (siret != null && !siret.isEmpty()) {
            siretService
                .findLatestActiveSiret(siret)
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Le SIRET '" + siret + "' n'a pas été trouvé ou n'est pas actif.",
                        ENTITY_NAME,
                        "SIRET_NOT_FOUND",
                        Status.UNPROCESSABLE_ENTITY
                    )
                );
        }

        if (typeIdentifiantRoutage == null || typeIdentifiantRoutage.isEmpty()) {
            throw new AnnuaireException(
                "Le TypeIdentifiantRoutage est obligatoire.",
                ENTITY_NAME,
                "ROUTING_CODE_TYPE_IS_MANDATORY",
                Status.BAD_REQUEST
            );
        } else if (!typeIdentifiantRoutage.equals(TYPE_IDENTIFIANT_ROUTAGE_CODE)) {
            throw new AnnuaireException(
                "Le TypeIdentifiantRoutage doit être '" + TYPE_IDENTIFIANT_ROUTAGE_CODE + "'.",
                ENTITY_NAME,
                "INVALID_ROUTING_CODE_TYPE",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (identifiantRoutage == null || identifiantRoutage.trim().isEmpty()) {
            throw new AnnuaireException(
                "L'identifiantRoutage est obligatoire.",
                ENTITY_NAME,
                "ROUTING_CODE_ID_IS_MANDATORY",
                Status.BAD_REQUEST
            );
        }
        if (!update) {
            Optional<RoutingCode> existingRoutingCode = routingCodeRepository.findLatestActiveRoutingCodeAndSiret(
                identifiantRoutage,
                siret
            );
            if (existingRoutingCode.isPresent()) {
                throw new AnnuaireException(
                    "Un code de routage avec le même SIRET et Identifiant-Routage existe déjà.",
                    ENTITY_NAME,
                    "ROUTING_CODE_ALREADY_EXISTS",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        } else {
            RoutingCode existingRoutingCode = routingCodeRepository
                .findLatestActiveRoutingCodeAndSiret(identifiantRoutage, siret)
                .orElse(null);
            if (Objects.nonNull(existingRoutingCode) && !existingRoutingCode.getInstanceID().equals(routingCodeId)) {
                throw new AnnuaireException(
                    "Un code de routage avec le même SIRET et Identifiant-Routage existe déjà.",
                    ENTITY_NAME,
                    "ROUTING_CODE_ALREADY_EXISTS",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
    }

    @Override
    public CodeRoutagePayloadHisto getCodeRoutageByIdInstance(Integer idInstance, List<ChampCodeRoutage> champs) {
        RoutingCode routingCode = routingCodeRepository
            .findByInstanceID(idInstance.longValue())
            .orElseThrow(() ->
                new AnnuaireException(
                    "Code de routage avec l'id-instance '" + idInstance + "' non trouvé.",
                    ENTITY_NAME,
                    "ROUTING_CODE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );

        if (champs != null && !champs.isEmpty()) {
            return annuaireRoutingCodeMapperV2.routingCodeToCodeRoutagePayloadHisto(routingCode, champs);
        } else {
            return annuaireRoutingCodeMapperV2.routingCodeToCodeRoutagePayloadHisto(routingCode);
        }
    }

    @Override
    public CodeRoutagePost201Response patchCodeRoutage(
        String acceptLanguage,
        Integer idInstance,
        UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody,
        List<String> ppFRattachements
    ) {
        log.debug("Request to partially update Routing Code: {}", updatePatchCodeRoutageBody);

        try {
            checkBodyForPatch(updatePatchCodeRoutageBody);
            RoutingCodeDTO routingCodeDTO = findAndPatchRoutingCode(idInstance.longValue(), updatePatchCodeRoutageBody);
            CodeRoutagePost201Response response = ppfEnabled
                ? patchCodeRoutageInPPF(acceptLanguage, idInstance.longValue(), updatePatchCodeRoutageBody)
                : generateMockResponse(routingCodeDTO);
            persistUpdatedRoutingCode(idInstance.longValue(), routingCodeDTO, response);
            return response;
        } catch (EntityNotFoundException e) {
            log.error("Code de routage non trouvé: {}", e.getMessage());
            throw new AnnuaireException(
                "Code de routage non trouvé: " + e.getMessage(),
                ENTITY_NAME,
                "ROUTING_CODE_NOT_FOUND",
                Status.NOT_FOUND
            );
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        }
    }

    @Override
    public CodeRoutagePost201Response updateCodeRoutage(
        String acceptLanguage,
        Integer idInstance,
        UpdatePutCodeRoutageBody updatePutCodeRoutageBody,
        List<String> ppFRattachements
    ) {
        log.debug("Request to update Code routage: {}", updatePutCodeRoutageBody);

        try {
            RoutingCodeDTO routingCodeDTO = findAndUpdateRoutingCode(idInstance.longValue(), updatePutCodeRoutageBody);
            CodeRoutagePost201Response response = ppfEnabled
                ? updateCodeRoutageInPPF(acceptLanguage, idInstance.longValue(), updatePutCodeRoutageBody)
                : generateMockResponse(routingCodeDTO);

            persistUpdatedRoutingCode(idInstance.longValue(), routingCodeDTO, response);

            return response;
        } catch (EntityNotFoundException e) {
            log.error("Code de routage non trouvé: {}", e.getMessage());
            throw new AnnuaireException(
                "Code de routage non trouvé: " + e.getMessage(),
                ENTITY_NAME,
                "ROUTING_CODE_NOT_FOUND",
                Status.NOT_FOUND
            );
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        }
    }

    @Override
    public CodeRoutagePost201Response createAnnuaireCodeRoutage(String acceptLanguage, CreateCodeRoutageBody createCodeRoutageBody) {
        log.debug("Request to create AnnuaireCodeRoutage: {}", createCodeRoutageBody);
        return handleRoutingCodeCreationV2(acceptLanguage, createCodeRoutageBody);
    }

    @Override
    public CodeRoutageRecherchePost200Response searchByCriteria(SearchCodeRoutage searchCodeRoutage) {
        log.debug("Request to searchByCriteria : {}", searchCodeRoutage);
        SearchByCriteriaResult result = getSearchByCriteriaResult(searchCodeRoutage);
        return buildSearchAnnuaireRoutingCodeResponsV2(searchCodeRoutage, result.resultsPage(), (int) result.totalResults());
    }

    @Override
    public Optional<CodeRoutagePayloadHistoUleEta> findByIdentifiantRoutageAndSiret(
        String siret,
        String identifiantRoutage,
        Date dateObservation,
        List<ChampCodeRoutage> champs,
        List<String> inclure
    ) {
        // Use current date if dateObservation is null
        LocalDate localDate = dateObservation != null
            ? dateObservation.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
            : LocalDate.now();

        return Optional.ofNullable(
            this.routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(identifiantRoutage, siret, localDate.atTime(23, 59, 59))
                .map(routingCode ->
                    this.annuaireRoutingCodeMapperV2.mapRoutingCodeToCodeRoutagePayloadHistoUleEta(routingCode, champs, inclure)
                )
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Code de routage avec le siret '" +
                        siret +
                        "' et l'identifiantRoutage '" +
                        identifiantRoutage +
                        "' non trouvé pour la date d'observation '" +
                        (dateObservation != null ? dateObservation : "date courante") +
                        "'.",
                        ENTITY_NAME,
                        "ROUTING_CODE_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                )
        );
    }

    @Override
    public Optional<CodeRoutageExistingInfo> findExistingInfoByIdentifiantRoutageAndSiret(String identifiantRoutage, String siret) {
        return routingCodeRepository
            .findByRoutingCodeAndSiret(identifiantRoutage, siret)
            .map(rc -> new CodeRoutageExistingInfo(rc.getInstanceID().intValue(), rc.getAdministrativeStatus()));
    }


    public CodeRoutagePost201Response handleRoutingCodeCreationV2(String language, CreateCodeRoutageBody createCodeRoutageBody) {
        try {
            CodeRoutagePost201Response codeRoutagePost201Response;
            if (ppfEnabled) {
                ResponseEntity<CodeRoutagePost201Response> ppfResponse = ppfInterfaceRoutingCode.createCodeRoutageV2(
                    language,
                    null,
                    createCodeRoutageBody
                );

                if (ppfResponse == null || !ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Réponse nulle ou non réussie reçue du service PPF lors de la création du code de routage de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_NULL_RESPONSE",
                        Status.BAD_GATEWAY
                    );
                }
                codeRoutagePost201Response = ppfResponse.getBody();
            } else {
                codeRoutagePost201Response = new CodeRoutagePost201Response();
                // Generate a random positive instance ID
                int randomInstanceID = ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE);
                codeRoutagePost201Response.setIdInstance(randomInstanceID);
                codeRoutagePost201Response.setSiret(createCodeRoutageBody.getSiret());
                codeRoutagePost201Response.setIdentifiantRoutage(createCodeRoutageBody.getIdentifiantRoutage());
            }
            RoutingCodeDTO codeRoutageCodeDTO = annuaireRoutingCodeMapperV2.createCodeRoutageBodyToDto(createCodeRoutageBody);
            codeRoutageCodeDTO.setInstanceID(codeRoutagePost201Response.getIdInstance().longValue());
            codeRoutageCodeDTO.setRoutingCodeID(codeRoutagePost201Response.getIdentifiantRoutage());
            codeRoutageCodeDTO = save(codeRoutageCodeDTO);
            CodeRoutagePost201Response response = new CodeRoutagePost201Response();
            response.setIdInstance(codeRoutageCodeDTO.getInstanceID().intValue());
            response.setIdentifiantRoutage(codeRoutageCodeDTO.getRoutingCodeID());
            response.setSiret(codeRoutageCodeDTO.getFkRoutingCodeSiret().getSiret());

            return response;
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Erreur inattendue lors de la création du code de routage de l'annuaire: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Impossible de créer le code de routage de l'annuaire en raison d'une erreur inattendue : " + e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_CREATE_ERROR",
                Status.BAD_GATEWAY
            );
        }
    }

    public SearchByCriteriaResult getSearchByCriteriaResult(SearchCodeRoutage searchCodeRoutageRequest) {
        SearchCodeRoutage searchCodeRoutage;
        try {
            searchCodeRoutage = validateAndReturn(searchCodeRoutageRequest);
        } catch (AnnuaireException e) {
            throw new AnnuaireException(e.getMessage(), e.getTitle(), Status.BAD_REQUEST);
        } catch (Exception e) {
            throw new AnnuaireException(
                "Impossible de traiter la demande en raison d'une erreur inattendue.",
                "PROBLEM_PROCESSING_REQUEST",
                Status.INTERNAL_SERVER_ERROR
            );
        }

        List<Sort.Order> orders = new ArrayList<>();
        for (SearchCodeRoutageTrisInner tri : searchCodeRoutage.getTris()) {
            Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().toString())
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
            orders.add(new Sort.Order(direction, mapRequestFieldToEntityPath(tri.getChamp())));
        }
        Sort sort = Sort.by(orders);

        Pageable pageable = PageRequest.of(searchCodeRoutage.getIgnorer(), searchCodeRoutage.getLimite(), sort);
        Specification<RoutingCode> specification = RoutingCodeSpecificationV2.buildSpecification(searchCodeRoutage);
        Page<RoutingCode> resultsPage = routingCodeRepository.findAll(specification, pageable);
        long totalResults = routingCodeRepository.count(specification);
        return new SearchByCriteriaResult(resultsPage, totalResults);
    }

    private CodeRoutageRecherchePost200Response buildSearchAnnuaireRoutingCodeResponsV2(
        SearchCodeRoutage searchCodeRoutage,
        Page<RoutingCode> resultsPage,
        Integer nombreTotalRésultats
    ) {
        List<RoutingCode> results;
        if (resultsPage.isEmpty()) {
            CodeRoutageRecherchePost200Response response = new CodeRoutageRecherchePost200Response();
            response.setRecherche(searchCodeRoutage);
            response.setNombreTotalResultats(0);
            return response;
        }
        results = resultsPage.getContent();
        CodeRoutageRecherchePost200Response response = new CodeRoutageRecherchePost200Response();
        response.setRecherche(searchCodeRoutage);
        response.setResultats(
            results
                .stream()
                .map(entity ->
                    annuaireRoutingCodeMapperV2.entityToCodeRoutagePayloadHistoUleEta(
                        entity,
                        searchCodeRoutage.getChamps(),
                        searchCodeRoutage.getInclure()
                    )
                )
                .collect(Collectors.toList())
        );
        response.setNombreTotalResultats(nombreTotalRésultats);
        return response;
    }

    private String mapRequestFieldToEntityPath(ChampCodeRoutage champCodeRoutage) {
        if (champCodeRoutage == null) return null;

        switch (champCodeRoutage) {
            case IDENTIFIANTROUTAGE:
                return ROUTING_CODE_ID;
            case SIRET:
                return SIRET_PATH;
            case TYPEIDENTIFIANTROUTAGE:
                return ROUTING_CODE_TYPE;
            case LIBELLECODEROUTAGE:
                return ROUTING_CODE_LABEL;
            case GESTIONENGAGEMENTJURIDIQUE:
                return LEGAL_ENGAGEMENT_MANAGEMENT;
            case ETATADMINISTRATIF:
                return ADMINISTRATIVE_STATUS;
            case ADRESSE:
                return ADDRESS_LINE;
            case IDINSTANCE:
                return ID_INSTANCE;
            default:
                return null;
        }
    }

    protected CodeRoutagePost201Response updateCodeRoutageInPPF(
        String language,
        Long idInstance,
        UpdatePutCodeRoutageBody updatePutCodeRoutageBody
    ) {
        ResponseEntity<CodeRoutagePost201Response> ppfResponse = ppfInterfaceRoutingCode.updatePutCodeRoutage(
            language,
            null,
            idInstance,
            updatePutCodeRoutageBody
        );

        if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
            throw new AnnuaireException(
                "Réponse non réussie reçue du service PPF.",
                ENTITY_NAME,
                "PPF_UNSUCCESSFUL_RESPONSE",
                Status.BAD_GATEWAY
            );
        }
        return ppfResponse.getBody();
    }

    private RoutingCodeDTO findAndUpdateRoutingCode(Long idInstance, UpdatePutCodeRoutageBody updatePutCodeRoutageBody) {
        return routingCodeRepository
            .findByInstanceID(idInstance)
            .map(el -> annuaireRoutingCodeMapperV2.annuaireCodeRoutagePutRequestToDto(el, updatePutCodeRoutageBody))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Code de routage avec l'id-instance '" + idInstance + "' non trouvé.",
                    ENTITY_NAME,
                    "ROUTING_CODE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );
    }

    private void checkBodyForPatch(UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody) {
        if (
            updatePatchCodeRoutageBody.getAdresse() == null &&
            updatePatchCodeRoutageBody.getLibelleCodeRoutage() == null &&
            updatePatchCodeRoutageBody.getTypeIdentifiantRoutage() == null &&
            updatePatchCodeRoutageBody.getEtatAdministratif() == null
        ) {
            throw new AnnuaireException(
                "Le corps de la requête pour le patch n'est pas valide. Au moins un champ doit être fourni.",
                ENTITY_NAME,
                "INVALID_PATCH_REQUEST_BODY",
                Status.UNPROCESSABLE_ENTITY
            );
        }
    }

    private RoutingCodeDTO findAndPatchRoutingCode(Long idInstance, UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody) {
        return routingCodeRepository
            .findByInstanceID(idInstance)
            .map(el -> annuaireRoutingCodeMapperV2.annuaireCodeRoutageRequestToEntity(updatePatchCodeRoutageBody, el))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Code de routage avec l'id-instance '" + idInstance + "' non trouvé.",
                    ENTITY_NAME,
                    "ROUTING_CODE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );
    }

    protected CodeRoutagePost201Response patchCodeRoutageInPPF(
        String language,
        Long idInstance,
        UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody
    ) {
        ResponseEntity<CodeRoutagePost201Response> ppfResponse = ppfInterfaceRoutingCode.updatePatchCodeRoutageV2(
            language,
            null,
            idInstance,
            updatePatchCodeRoutageBody
        );

        if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
            throw new AnnuaireException(
                "Réponse non réussie reçue du service PPF.",
                ENTITY_NAME,
                "PPF_UNSUCCESSFUL_RESPONSE",
                Status.BAD_GATEWAY
            );
        }
        return ppfResponse.getBody();
    }

    public CodeRoutagePost201Response generateMockResponse(RoutingCodeDTO routingCodeDTO) {
        CodeRoutagePost201Response response = new CodeRoutagePost201Response();
        response.setIdInstance(ThreadLocalRandom.current().nextInt(1000, 10000000));
        response.setIdentifiantRoutage(routingCodeDTO.getRoutingCodeID());
        response.setSiret(routingCodeDTO.getFkRoutingCodeSiret().getSiret());
        return response;
    }

    protected void persistUpdatedRoutingCode(Long idInstance, RoutingCodeDTO routingCodeDTO, CodeRoutagePost201Response response) {
        routingCodeDTO.setInstanceID(response.getIdInstance().longValue());
        save(routingCodeDTO);
        updateRelatedAddressLines(idInstance, routingCodeDTO);
        routingCodeDTO.setInstanceID(idInstance);
        RoutingCode routingCode = routingCodeMapper.toEntity(routingCodeDTO);
        routingCode.setPkAddressLines(null);
        routingCodeRepository.save(routingCode);
        delete(routingCodeDTO.getInstanceID());
    }

    private void updateRelatedAddressLines(Long idInstance, RoutingCodeDTO updatedRoutingCodeDTO) {
        RoutingCode updatedRoutingCode = routingCodeMapper.toEntity(updatedRoutingCodeDTO);
        List<AddressLine> addressLines = addressLineRepository.findByFkAddressLineRoutingCodeInstanceID(idInstance);
        addressLines.forEach(addressLine -> addressLine.setFkAddressLineRoutingCode(updatedRoutingCode));
        addressLineRepository.saveAll(addressLines);
    }

    protected AnnuaireException extractDetailsFromFeignException(FeignException e) {
        try {
            String responseBody = e.contentUTF8();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            String detail = jsonNode.path("detail").asText("Aucun détail disponible");
            return new AnnuaireException(
                "Erreur lors de l'appel au service PPF : " + detail,
                ENTITY_NAME,
                "PPF_SERVICE_ERROR",
                Status.valueOf(e.status())
            );
        } catch (IOException ex) {
            return new AnnuaireException(
                "Erreur lors de l'analyse de la réponse de l'exception Feign : " + ex.getMessage(),
                ENTITY_NAME,
                "FEIGN_ERROR_PARSING_FAILED",
                Status.valueOf(e.status())
            );
        }
    }
}
