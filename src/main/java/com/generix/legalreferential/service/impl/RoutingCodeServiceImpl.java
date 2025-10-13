package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.shared.Constants.ADDRESS_LINE;
import static com.generix.legalreferential.shared.Constants.ADMINISTRATIVE_STATUS;
import static com.generix.legalreferential.shared.Constants.LEGAL_ENGAGEMENT_MANAGEMENT;
import static com.generix.legalreferential.shared.Constants.ROUTING_CODE_ID;
import static com.generix.legalreferential.shared.Constants.ROUTING_CODE_LABEL;
import static com.generix.legalreferential.shared.Constants.ROUTING_CODE_TYPE;
import static com.generix.legalreferential.shared.Constants.SIREN_ROOT;
import static com.generix.legalreferential.shared.Constants.SIRET_PATH;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.fasterxml.jackson.databind.*;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.repository.*;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.dto.custom.annuaire.common.*;
import com.generix.legalreferential.service.dto.custom.enumeration.*;
import com.generix.legalreferential.service.dto.custom.filter.v1.*;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.request.common.*;
import com.generix.legalreferential.service.dto.custom.request.v1.*;
import com.generix.legalreferential.service.dto.custom.response.*;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireResponse;
import com.generix.legalreferential.service.dto.custom.specification.RoutingCodeSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.feignclient.PPFInterfaceRoutingCode;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireRoutingCodeMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestRoutingCodeMapper;
import com.generix.legalreferential.service.version.*;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.data.domain.*;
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

    private static final String ENTITY_NAME = "routingCode";
    private final Logger log = LoggerFactory.getLogger(RoutingCodeServiceImpl.class);

    protected final RoutingCodeRepository routingCodeRepository;
    protected final PPFInterfaceRoutingCode ppfInterfaceRoutingCode;
    protected final SiretService siretService;
    protected final ObjectMapper objectMapper;
    protected final AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper;

    protected final AddressLineRepository addressLineRepository;
    protected final RoutingCodeMapper routingCodeMapper;
    protected final RequestRoutingCodeMapper requestRoutingCodeMapper;

    @Value("${application.ppf.enabled}")
    protected boolean ppfEnabled;

    public RoutingCodeServiceImpl(
        RoutingCodeRepository routingCodeRepository,
        PPFInterfaceRoutingCode ppfInterfaceRoutingCode,
        @Qualifier("siretServiceImpl") SiretService siretService,
        ObjectMapper objectMapper,
        AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper,
        AddressLineRepository addressLineRepository,
        RoutingCodeMapper routingCodeMapper,
        RequestRoutingCodeMapper requestRoutingCodeMapper
    ) {
        this.routingCodeRepository = routingCodeRepository;
        this.ppfInterfaceRoutingCode = ppfInterfaceRoutingCode;
        this.siretService = siretService;
        this.objectMapper = objectMapper;
        this.annuaireRoutingCodeMapper = annuaireRoutingCodeMapper;
        this.addressLineRepository = addressLineRepository;
        this.routingCodeMapper = routingCodeMapper;
        this.requestRoutingCodeMapper = requestRoutingCodeMapper;
    }

    @Override
    public RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to save RoutingCode : {}", routingCodeDTO);

        // Set default value for legalEngagementManagement if not present
        if (routingCodeDTO.getLegalEngagementManagement() == null) {
            routingCodeDTO.setLegalEngagementManagement(false);
        }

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
    public Optional<RoutingCodeDTO> findLatestActiveRoutingCodeAndSiret(String routingCodeID, String siret) {
        log.debug("Request to get RoutingCode : {}", routingCodeID);
        return routingCodeRepository.findLatestActiveRoutingCodeAndSiret(routingCodeID, siret).map(routingCodeMapper::toDto);
    }

    @Override
    public Optional<RoutingCodeDTO> findByRoutingCodeAndSiret(String routingCodeID, String siret) {
        log.debug("Request to get RoutingCode : {}", routingCodeID);
        return routingCodeRepository.findByRoutingCodeAndSiret(routingCodeID, siret).map(routingCodeMapper::toDto);
    }

    @Override
    @Transactional
    public AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(
        String language,
        @Valid AnnuaireCodeRoutageCreateRequestCommon annuaireCodeRoutageCreateRequestCommon
    ) {
        log.debug("Request to create AnnuaireCodeRoutage: {}", annuaireCodeRoutageCreateRequestCommon);

        if (!(annuaireCodeRoutageCreateRequestCommon instanceof AnnuaireCodeRoutageCreateRequest annuaireCodeRoutageRequest)) {
            throw new AnnuaireException(
                "Corps de la requête invalide pour AnnuaireCodeRoutageRequest.",
                ENTITY_NAME,
                "INVALID_REQUEST_BODY",
                Status.BAD_REQUEST
            );
        }

        return handleRoutingCodeCreationV1(language, annuaireCodeRoutageRequest);
    }

    public AnnuaireCodeRoutageResponse handleRoutingCodeCreationV1(
        String language,
        AnnuaireCodeRoutageCreateRequest annuaireCodeRoutageRequest
    ) {
        try {
            AnnuaireCodeRoutageResponse annuaireCodeRoutageResponse;
            if (ppfEnabled) {
                ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.createCodeRoutageV1(
                    language,
                    null,
                    annuaireCodeRoutageRequest
                );

                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Réponse infructueuse reçue du service PPF lors de la création du code de routage de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_UNSUCCESSFUL_RESPONSE",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireCodeRoutageResponse = ppfResponse.getBody();
            } else {
                // Generate a random positive instance ID
                long randomInstanceID = ThreadLocalRandom.current().nextLong(1_000_0L, 10_000_000_000L);
                annuaireCodeRoutageResponse = new AnnuaireCodeRoutageResponse(
                    randomInstanceID,
                    annuaireCodeRoutageRequest.getSiret(),
                    annuaireCodeRoutageRequest.getIdentifiantRoutage()
                );
            }
            RoutingCodeDTO codeRoutageCodeDTO = annuaireRoutingCodeMapper.annuaireCodeRoutageRequestToDto(annuaireCodeRoutageRequest);
            codeRoutageCodeDTO.setInstanceID(annuaireCodeRoutageResponse.getIdInstance());
            codeRoutageCodeDTO.setRoutingCodeID(annuaireCodeRoutageResponse.getIdentifiantRoutage());
            codeRoutageCodeDTO = save(codeRoutageCodeDTO);
            AnnuaireCodeRoutageResponse response = new AnnuaireCodeRoutageResponse();
            response.setIdInstance(codeRoutageCodeDTO.getInstanceID());
            response.setIdentifiantRoutage(codeRoutageCodeDTO.getRoutingCodeID());
            response.setSiret(codeRoutageCodeDTO.getFkRoutingCodeSiret().getSiret());

            return response;
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while creating Annuaire Code Routage: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Impossible de créer le code de routage de l'annuaire en raison d'une erreur inattendue : " + e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_ERROR",
                Status.BAD_GATEWAY
            );
        }
    }

    protected AnnuaireException extractDetailsFromFeignException(FeignException e) {
        try {
            String responseBody = e.contentUTF8();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            return new AnnuaireException(
                jsonNode.path("detail").asText(), // Assuming detail from response is the technical message
                ENTITY_NAME,
                jsonNode.path("title").asText(), // Assuming title from response is the error key
                Status.valueOf(e.status())
            );
        } catch (IOException ex) {
            return new AnnuaireException(
                "Échec de l'analyse du corps de la réponse de l'exception Feign.",
                ENTITY_NAME,
                "FEIGN_EXCEPTION_PARSING_ERROR",
                Status.valueOf(e.status())
            );
        }
    }

    @Override
    public AnnuaireRoutingCodeDTOCommon getCodeRoutageByIdInstance(Long idInstance, List<String> champs) {
        if (champs != null && !champs.isEmpty()) {
            return this.routingCodeRepository.findByInstanceID(idInstance)
                .map(el -> this.annuaireRoutingCodeMapper.entitytoAnnuaireCodeRoutageRequestWithFields(el, champs))
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Code de routage avec l'idInstance '" + idInstance + "' non trouvé.",
                        ENTITY_NAME,
                        "ROUTING_CODE_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                );
        } else {
            return this.routingCodeRepository.findByInstanceID(idInstance)
                .map(this.annuaireRoutingCodeMapper::entitytoAnnuaireCodeRoutageRequest)
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Code de routage avec l'idInstance '" + idInstance + "' non trouvé.",
                        ENTITY_NAME,
                        "ROUTING_CODE_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                );
        }
    }

    @Override
    @Transactional
    public AnnuaireCodeRoutageResponse updateCodeRoutage(
        String language,
        Long idInstance,
        @Valid AnnuaireCodeRoutageUpdateRequestCommon annuaireCodeRoutageUpdateRequestCommon,
        List<String> rattachements
    ) {
        log.debug("Request to update Code routage: {}", annuaireCodeRoutageUpdateRequestCommon);

        if (!(annuaireCodeRoutageUpdateRequestCommon instanceof AnnuaireCodeRoutageUpdateRequest updateBody)) {
            throw new AnnuaireException(
                "Corps de la requête invalide pour AnnuaireCodeRoutageUpdateRequest.",
                ENTITY_NAME,
                "INVALID_REQUEST_BODY",
                Status.BAD_REQUEST
            );
        }

        try {
            RoutingCodeDTO routingCodeDTO = findAndUpdateRoutingCode(idInstance, updateBody);
            AnnuaireCodeRoutageResponse response = ppfEnabled
                ? updateCodeRoutageInPPF(language, idInstance, updateBody)
                : generateMockResponse(routingCodeDTO);

            persistUpdatedRoutingCode(idInstance, routingCodeDTO, response);

            return response;
        } catch (EntityNotFoundException e) {
            log.error("Routing code not found: {}", e.getMessage());
            throw new AnnuaireException(e.getMessage(), ENTITY_NAME, "ROUTING_CODE_NOT_FOUND", Status.NOT_FOUND);
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        }
    }

    private RoutingCodeDTO findAndUpdateRoutingCode(Long idInstance, AnnuaireCodeRoutageUpdateRequest updateBody) {
        return routingCodeRepository
            .findByInstanceID(idInstance)
            .map(el -> annuaireRoutingCodeMapper.annuaireCodeRoutageUpdateRequestToDto(el, updateBody))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Code de routage avec l'idInstance '" + idInstance + "' non trouvé.",
                    ENTITY_NAME,
                    "ROUTING_CODE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );
    }

    private RoutingCodeDTO findAndPatchRoutingCode(Long idInstance, AnnuaireCodeRoutageUpdateRequest updateBody) {
        return routingCodeRepository
            .findByInstanceID(idInstance)
            .map(el -> annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToEntity(updateBody, el))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Code de routage avec l'idInstance '" + idInstance + "' non trouvé.",
                    ENTITY_NAME,
                    "ROUTING_CODE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );
    }

    protected AnnuaireCodeRoutageResponse updateCodeRoutageInPPF(
        String language,
        Long idInstance,
        AnnuaireCodeRoutageUpdateRequestCommon updateBody
    ) {
        ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.updatePutCodeRoutage(
            language,
            null,
            idInstance,
            updateBody
        );

        if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
            throw new AnnuaireException(
                "Réponse infructueuse du service PPF lors de la mise à jour.",
                ENTITY_NAME,
                "PPF_UNSUCCESSFUL_RESPONSE",
                Status.BAD_GATEWAY
            );
        }
        return ppfResponse.getBody();
    }

    protected AnnuaireCodeRoutageResponse patchCodeRoutageInPPF(
        String language,
        Long idInstance,
        AnnuaireCodeRoutageUpdateRequestCommon updateBody
    ) {
        ResponseEntity<AnnuaireCodeRoutageResponse> ppfResponse = ppfInterfaceRoutingCode.updatePatchCodeRoutage(
            language,
            null,
            idInstance,
            updateBody
        );

        if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
            throw new AnnuaireException(
                "Réponse infructueuse du service PPF lors du patch.",
                ENTITY_NAME,
                "PPF_UNSUCCESSFUL_RESPONSE",
                Status.BAD_GATEWAY
            );
        }
        return ppfResponse.getBody();
    }

    public AnnuaireCodeRoutageResponse generateMockResponse(RoutingCodeDTO routingCodeDTO) {
        AnnuaireCodeRoutageResponse response = new AnnuaireCodeRoutageResponse();
        response.setIdInstance(ThreadLocalRandom.current().nextLong(1000, 10000000));
        response.setIdentifiantRoutage(routingCodeDTO.getRoutingCodeID());
        response.setSiret(routingCodeDTO.getFkRoutingCodeSiret().getSiret());
        return response;
    }

    protected void persistUpdatedRoutingCode(Long idInstance, RoutingCodeDTO routingCodeDTO, AnnuaireCodeRoutageResponse response) {
        routingCodeDTO.setInstanceID(response.getIdInstance());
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

    @Override
    @Transactional
    public AnnuaireCodeRoutageResponse patchCodeRoutage(
        String language,
        Long idInstance,
        @Valid AnnuaireCodeRoutageUpdateRequestCommon annuaireCodeRoutageUpdateRequestCommon,
        List<String> rattachements
    ) {
        log.debug("Request to partially update Routing Code: {}", annuaireCodeRoutageUpdateRequestCommon);

        if (!(annuaireCodeRoutageUpdateRequestCommon instanceof AnnuaireCodeRoutageUpdateRequest updateBody)) {
            throw new AnnuaireException(
                "Corps de la requête invalide pour AnnuaireCodeRoutageUpdateRequest.",
                ENTITY_NAME,
                "INVALID_REQUEST_BODY",
                Status.BAD_REQUEST
            );
        }

        try {
            checkBodyForPatch(updateBody);
            RoutingCodeDTO routingCodeDTO = findAndPatchRoutingCode(idInstance, updateBody);
            AnnuaireCodeRoutageResponse response = ppfEnabled
                ? patchCodeRoutageInPPF(language, idInstance, updateBody)
                : generateMockResponse(routingCodeDTO);
            persistUpdatedRoutingCode(idInstance, routingCodeDTO, response);
            return response;
        } catch (EntityNotFoundException e) {
            log.error("Routing code not found: {}", e.getMessage());
            throw new AnnuaireException(e.getMessage(), ENTITY_NAME, "ROUTING_CODE_NOT_FOUND", Status.NOT_FOUND);
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        }
    }

    @Override
    public Optional<AnnuaireRoutingCodeWithSirenAndSiretCommon> findByIdentifiantRoutageAndSiret(
        String siret,
        String identifiantRoutage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        return Optional.ofNullable(
            this.routingCodeRepository.findRoutingCodeWithSiretRoutingCodeID(identifiantRoutage, siret, dateObservation.atTime(23, 59, 59))
                .map(routingCode ->
                    this.annuaireRoutingCodeMapper.entityToAnnuaireRoutingCodeWithSirenAndSiretDtoWithFields(
                            routingCode,
                            champs,
                            inclure,
                            false
                        )
                )
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Code de routage avec l'identifiantRoutage '" + identifiantRoutage + "' et le siret '" + siret + "' non trouvé.",
                        ENTITY_NAME,
                        "ROUTING_CODE_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                )
        );
    }

    @Override
    public IAnnuaireResponse searchByCriteria(AnnuaireRoutingCodeFiltresDTO searchRequest) {
        log.debug("Request to searchByCriteria : {}", searchRequest);

        SearchByCriteriaResult result = getSearchByCriteriaResult(searchRequest);

        return buildSearchAnnuaireRoutingCodeResponsV1(searchRequest, result.resultsPage(), result.totalResults());
    }

    public SearchByCriteriaResult getSearchByCriteriaResult(AnnuaireRoutingCodeFiltresDTO searchRequest) {
        if (searchRequest == null) {
            throw new AnnuaireException(
                "La requête de recherche ne peut pas être nulle.",
                ENTITY_NAME,
                "NULL_SEARCH_REQUEST",
                Status.BAD_REQUEST
            );
        }

        List<RoutingCode> results;
        List<Sort.Order> orders = new ArrayList<>();
        if (searchRequest.getTris() != null && !searchRequest.getTris().isEmpty()) {
            for (RequestRoutingCodeTrisDTO tri : searchRequest.getTris()) {
                Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().name())
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
                orders.add(new Sort.Order(direction, mapRequestFieldToEntityPath(tri.getChamp())));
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
        long totalResults = routingCodeRepository.count(specification);
        return new SearchByCriteriaResult(resultsPage, totalResults);
    }

    public record SearchByCriteriaResult(Page<RoutingCode> resultsPage, long totalResults) {}

    private SearchAnnuaireRoutingCodeResponse buildSearchAnnuaireRoutingCodeResponsV1(
        AnnuaireRoutingCodeFiltresDTO searchRequest,
        Page<RoutingCode> resultsPage,
        long nombreTotalRésultats
    ) {
        List<RoutingCode> results;
        if (resultsPage.isEmpty()) {
            SearchAnnuaireRoutingCodeResponse response = new SearchAnnuaireRoutingCodeResponse();
            response.setRecherche(searchRequest);
            response.setNombre_total_resultats((long) 0);
            return response;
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
        response.setNombre_total_resultats(nombreTotalRésultats);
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
                "Le corps de la requête doit contenir au moins un champ à mettre à jour pour une opération PATCH.",
                ENTITY_NAME,
                "INVALID_PATCH_REQUEST_BODY",
                Status.UNPROCESSABLE_ENTITY
            );
        }
    }

    private String mapRequestFieldToEntityPath(RequestTrisChampRoutingCode requestField) {
        if (requestField == null) return null;

        switch (requestField) {
            case identifiantRoutage:
                return ROUTING_CODE_ID;
            case siren:
                return SIREN_ROOT;
            case siret:
                return SIRET_PATH;
            case typeIdentifiantRoutage:
                return ROUTING_CODE_TYPE;
            case libelleCodeRoutage:
                return ROUTING_CODE_LABEL;
            case gestionEngagementJuridique:
                return LEGAL_ENGAGEMENT_MANAGEMENT;
            case etatAdministratif:
                return ADMINISTRATIVE_STATUS;
            case adresse:
                return ADDRESS_LINE;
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
                .findLatestActiveSiret(siret)
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Siret avec l'id '" + siret + "' non trouvé.",
                        "siret",
                        "SIRET_NOT_FOUND",
                        Status.UNPROCESSABLE_ENTITY
                    )
                );
        }

        if (typeIdentifiantRoutage == null || typeIdentifiantRoutage.isEmpty()) {
            throw new AnnuaireException(
                "Le champ 'typeIdentifiantRoutage' est obligatoire.",
                ENTITY_NAME,
                "ROUTING_CODE_TYPE_IS_MANDATORY",
                Status.BAD_REQUEST
            );
        } else if (!typeIdentifiantRoutage.equals(TYPE_IDENTIFIANT_ROUTAGE_CODE)) {
            throw new AnnuaireException(
                "Le 'typeIdentifiantRoutage' doit être '" + TYPE_IDENTIFIANT_ROUTAGE_CODE + "'.",
                ENTITY_NAME,
                "INVALID_ROUTING_CODE_TYPE",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (identifiantRoutage == null || identifiantRoutage.trim().isEmpty()) {
            throw new AnnuaireException(
                "Le champ 'identifiantRoutage' est obligatoire.",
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
                    "Un autre code de routage existe déjà avec le même siret '" +
                    siret +
                    "' et identifiantRoutage '" +
                    identifiantRoutage +
                    "'.",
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
                    "Un autre code de routage existe déjà avec le même siret '" +
                    siret +
                    "' et identifiantRoutage '" +
                    identifiantRoutage +
                    "'.",
                    ENTITY_NAME,
                    "ROUTING_CODE_ALREADY_EXISTS",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
    }

    private void checkExisitingRoutingCodeWithInstanceID(RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO) {
        this.findOne(requestFlux14RoutingCodeDTO.getIdInstance()).ifPresent(existing -> {
                if (
                    !existing.getRoutingCodeID().equals(requestFlux14RoutingCodeDTO.getIdentifiantRoutage()) &&
                    !existing.getFkRoutingCodeSiret().getSiret().equals(requestFlux14RoutingCodeDTO.getSiret())
                ) {
                    throw new AnnuaireException(
                        "L'instanceId '" + requestFlux14RoutingCodeDTO.getIdInstance() + "' est déjà lié à un autre code de routage.",
                        ENTITY_NAME,
                        "INSTANCE_ID_ALREADY_LINKED",
                        Status.UNPROCESSABLE_ENTITY
                    );
                }
            });
    }

    @Override
    public RoutingCodeDTO updateRoutingCodeFromFlux14(RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO) {
        // Verify the SIRET and ensure it exists
        String siret = requestFlux14RoutingCodeDTO.getSiret();
        SiretDTO siretToCheckOpt = siretService.findBySiret(siret).orElse(null);
        if (siret == null || Objects.isNull(siretToCheckOpt)) {
            throw new AnnuaireException("Siret avec l'id '" + siret + "' non trouvé.", "siret", "SIRET_NOT_FOUND", Status.NOT_FOUND);
        }

        SiretDTO siretDTO = siretToCheckOpt;
        checkExisitingRoutingCodeWithInstanceID(requestFlux14RoutingCodeDTO);
        RoutingCodeDTO routingCodeDTO = requestRoutingCodeMapper.toRoutingCodeDTO(requestFlux14RoutingCodeDTO);
        routingCodeDTO.setRoutingCodeType(TYPE_IDENTIFIANT_ROUTAGE_CODE);

        // Set default value for legalEngagementManagement if not present
        if (routingCodeDTO.getLegalEngagementManagement() == null) {
            routingCodeDTO.setLegalEngagementManagement(false);
        }

        switch (requestFlux14RoutingCodeDTO.getMotif()) {
            case C:
            case P:
                return handleCreateOrUpdateRoutingCode(routingCodeDTO, siretDTO);
            case S:
                handleRoutingCodeDeletion(routingCodeDTO, siretDTO.getSiret());
                return null;
            default:
                throw new AnnuaireException(
                    "Motif invalide dans la requête : '" + requestFlux14RoutingCodeDTO.getMotif() + "'.",
                    ENTITY_NAME,
                    "INVALID_MOTIF",
                    Status.UNPROCESSABLE_ENTITY
                );
        }
    }

    private RoutingCodeDTO updateExistingRoutingCode(RoutingCodeDTO routingCodeDTO, RoutingCodeDTO existing, SiretDTO siretDTO) {
        RoutingCodeDTO updated = updateFieldsRetainingOldValues(routingCodeDTO, existing);
        updated.setFkRoutingCodeSiret(siretDTO);
        return save(updated);
    }

    private RoutingCodeDTO replaceRoutingCode(RoutingCodeDTO routingCodeDTO, RoutingCodeDTO existing, SiretDTO siretDTO) {
        RoutingCodeDTO savedNew = save(routingCodeDTO);
        updateRelatedAddressLines(existing.getInstanceID(), savedNew);
        delete(existing.getInstanceID());
        savedNew.setFkRoutingCodeSiret(siretDTO);
        save(savedNew);
        return savedNew;
    }

    private RoutingCodeDTO handleCreateOrUpdateRoutingCode(RoutingCodeDTO routingCodeDTO, SiretDTO siretDTO) {
        return this.findByRoutingCodeAndSiret(routingCodeDTO.getRoutingCodeID(), siretDTO.getSiret())
            .map(existing -> {
                boolean isSameInstance = Objects.equals(existing.getInstanceID(), routingCodeDTO.getInstanceID());
                return isSameInstance
                    ? updateExistingRoutingCode(routingCodeDTO, existing, siretDTO)
                    : replaceRoutingCode(routingCodeDTO, existing, siretDTO);
            })
            .orElseGet(() -> {
                routingCodeDTO.setFkRoutingCodeSiret(siretDTO);
                return save(routingCodeDTO);
            });
    }

    private void handleRoutingCodeDeletion(RoutingCodeDTO routingCodeDTO, String siret) {
        final boolean[] deletedById = { false };
        final boolean[] deletedByRoutingCode = { false };

        // Always try deletion by idInstance
        if (routingCodeDTO.getInstanceID() != null) {
            findOne(routingCodeDTO.getInstanceID()).ifPresentOrElse(
                existing -> {
                    delete(routingCodeDTO.getInstanceID());
                    log.debug("Deleted Routing Code with ID: {}", routingCodeDTO.getInstanceID());
                    deletedById[0] = true;
                },
                () -> log.debug("Routing Code with ID {} not found", routingCodeDTO.getInstanceID())
            );
        }

        // Always try deletion by routingCodeID and SIRET (independent of idInstance result)
        if (routingCodeDTO.getRoutingCodeID() != null && siret != null) {
            this.findByRoutingCodeAndSiret(routingCodeDTO.getRoutingCodeID(), siret).ifPresentOrElse(
                    existing -> {
                        delete(existing.getInstanceID());
                        log.debug("Deleted Routing Code with routing code ID: {} and SIRET: {}", routingCodeDTO.getRoutingCodeID(), siret);
                        deletedByRoutingCode[0] = true;
                    },
                    () -> log.debug("Routing Code with routing code ID {} and SIRET {} not found", routingCodeDTO.getRoutingCodeID(), siret)
                );
        }

        if (!deletedById[0] && !deletedByRoutingCode[0]) {
            log.warn(
                "No Routing Code found to delete with ID: {}, routing code ID: {} and SIRET: {}",
                routingCodeDTO.getInstanceID(),
                routingCodeDTO.getRoutingCodeID(),
                siret
            );
        } else {
            log.info("Routing Code deletion completed - By ID: {}, By routing code: {}", deletedById[0], deletedByRoutingCode[0]);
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
        updatedTarget.setLegalEngagementManagement(
            target.getLegalEngagementManagement() != null ? target.getLegalEngagementManagement() : false
        );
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

        // Handle legalEngagementManagement specifically - use source value if present, otherwise keep target value or default to false
        updatedTarget.setLegalEngagementManagement(
            source.getLegalEngagementManagement() != null
                ? source.getLegalEngagementManagement()
                : (updatedTarget.getLegalEngagementManagement() != null ? updatedTarget.getLegalEngagementManagement() : false)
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
