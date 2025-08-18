package com.generix.legalreferential.servicev2.impl;

import static com.generix.legalreferential.shared.Constants.ORIGIN_INSERT_APP;

import com.fasterxml.jackson.databind.*;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.search.SearchLigneAnnuaire;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.version.*;
import com.generix.legalreferential.servicev2.*;
import com.generix.legalreferential.servicev2.feignclient.PPFInterfaceLigneAnnuaireV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireAddressLineMapperV2;
import feign.FeignException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

@Service
@Transactional
public class AddressLineServiceImplV2 implements IAddressLineServiceV2 {

    private static final String ENTITY_NAME = "AnnuaireAddressLine";
    private final Logger log = LoggerFactory.getLogger(AddressLineServiceImplV2.class);
    private final PPFInterfaceLigneAnnuaireV2 ppfInterfaceLigneAnnuaireV2;
    private final AddressLineRepository addressLineRepository;
    private final ObjectMapper objectMapper;
    private final AddressLineMapper addressLineMapper;
    private final AnnuaireAddressLineMapperV2 annuaireAddressLineMapperV2;
    private final ILigneAnnuaireRepositoryCustomV2 LigneAnnuaireRepositoryCustomImplV2;
    private PlatformService platformService;
    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
    private final SirenService sirenService;

    private final SiretService siretService;

    private final RoutingCodeService routingCodeService;

    @Value("${application.ppf.enabled}")
    public boolean ppfEnabled;

    public AddressLineServiceImplV2(
        PPFInterfaceLigneAnnuaireV2 ppfInterfaceLigneAnnuaireV2,
        AddressLineRepository addressLineRepository,
        ObjectMapper objectMapper,
        AddressLineMapper addressLineMapper,
        AnnuaireAddressLineMapperV2 annuaireAddressLineMapperV2,
        ILigneAnnuaireRepositoryCustomV2 ligneAnnuaireRepositoryCustomImplV2,
        PlatformService platformService,
        SirenService sirenService,
        SiretService siretService,
        RoutingCodeService routingCodeService
    ) {
        this.ppfInterfaceLigneAnnuaireV2 = ppfInterfaceLigneAnnuaireV2;
        this.addressLineRepository = addressLineRepository;
        this.objectMapper = objectMapper;
        this.addressLineMapper = addressLineMapper;
        this.annuaireAddressLineMapperV2 = annuaireAddressLineMapperV2;
        LigneAnnuaireRepositoryCustomImplV2 = ligneAnnuaireRepositoryCustomImplV2;
        this.platformService = platformService;
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.routingCodeService = routingCodeService;
    }

    @Override
    public AddressLineDTO save(AddressLineDTO addressLineDTO) {
        this.log.debug("Request to save AddressLine : {}", addressLineDTO);
        AddressLine addressLine = this.addressLineMapper.toEntity(addressLineDTO);
        addressLine.setOriginInsert(ORIGIN_INSERT_APP);
        addressLine = this.addressLineRepository.save(addressLine);
        return this.addressLineMapper.toDto(addressLine);
    }

    @Override
    public InlineResponse200 findLigneAnnuaireByIdentifiantAdressage(
        String identifiantAdressage,
        LocalDate dateObservation,
        List<ChampLigneAnnuaire> champs,
        List<AddressLineInclureFields> inclure
    ) {
        AddressLine addressLine =
            this.addressLineRepository.findByIdentifiantAdressage(identifiantAdressage, dateObservation).orElseThrow(() ->
                    new AnnuaireException("Address line not found", ENTITY_NAME, "AddressLinenotFound", Status.NOT_FOUND)
                );

        if (((champs != null && !champs.isEmpty()) || (inclure != null && !inclure.isEmpty()))) {
            return this.annuaireAddressLineMapperV2.addressLineToInlineResponse200WithFields(addressLine, champs, inclure);
        } else {
            return this.annuaireAddressLineMapperV2.addressLineToInlineResponse200(addressLine);
        }
    }

    @Override
    public LigneAnnuairePayloadHisto findLigneAnnuaireByInstanceId(
        Integer idInstance,
        UUID requestId,
        String acceptLanguage,
        List<ChampLigneAnnuaire> champs
    ) {
        AddressLine addressLine =
            this.addressLineRepository.findByInstanceID(Long.valueOf(idInstance)).orElseThrow(() ->
                    new AnnuaireException("Address line not found", ENTITY_NAME, "AddressLinenotFound", Status.NOT_FOUND)
                );

        if (champs != null && !champs.isEmpty()) {
            return this.annuaireAddressLineMapperV2.addressLineToLigneAnnuairePayloadHistoWithFields(addressLine, champs);
        } else {
            return this.annuaireAddressLineMapperV2.addressLineToLigneAnnuairePayloadHisto(addressLine);
        }
    }

    @Override
    public void deleteAnnuaireAddresseLine(Integer idInstance, UUID requestId, String acceptLanguage, List<String> ppFRattachements) {
        this.log.debug("Request to delete AddressLine: {}", idInstance);

        // Find the line by idInstance
        AddressLine addressLine = addressLineRepository
            .findById(Long.valueOf(idInstance))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Annuaire Adresse Line not found for id-instance: " + idInstance,
                    ENTITY_NAME,
                    "AddressLinenotFound",
                    Status.NOT_FOUND
                )
            );

        if (!addressLine.getEffectBeginDate().isAfter(LocalDate.now())) {
            throw new AnnuaireException(
                "Impossible de supprimer une ligne d'adresse déjà commencée",
                ENTITY_NAME,
                "Suppression_impossible",
                Status.BAD_REQUEST
            );
        }

        try {
            if (ppfEnabled) {
                ResponseEntity<Void> response = ppfInterfaceLigneAnnuaireV2.deleteAnnuaireAddresseLine(
                    idInstance,
                    requestId,
                    acceptLanguage,
                    ppFRattachements
                );
                if (!response.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Failed to delete Annuaire Address Line via PPF service",
                        ENTITY_NAME,
                        "errorDelete",
                        Status.valueOf(response.getStatusCode().value())
                    );
                }
                addressLineRepository.delete(addressLine);
            } else {
                addressLineRepository.delete(addressLine);
            }
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            throw new AnnuaireException(
                "Unable to delete Annuaire Address Line due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
    }

    public AnnuaireException extractDetailsFromFeignException(FeignException e) {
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
    public LigneAnnuairePost201Response patchAnnuaireAdresseLine(
        Integer idInstance,
        UpdatePatchLigneAnnuaireBody updatePatchLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        this.log.debug("Request to update AddressLine: {}", updatePatchLigneAnnuaireBody);
        // 2. check address line exist in DB
        AddressLine existingAddressLine = addressLineRepository
            .findByInstanceID(Long.valueOf(idInstance))
            .orElseThrow(() -> new AnnuaireException("Address line not found", ENTITY_NAME, "AddressLinenotFound", Status.NOT_FOUND));
        // 3. cannot update address line dateFin when is already exist
        if (existingAddressLine.getEffectEndDate() != null) {
            throw new AnnuaireException(
                "La date de fin est déjà définie et ne peut pas être modifiée.",
                ENTITY_NAME,
                "endDateCanNotBeModified",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (updatePatchLigneAnnuaireBody.getDateFinEffet().isPresent()) {
            if (
                !checkEndDate(
                    existingAddressLine.getEffectBeginDate(),
                    LocalDate.parse(updatePatchLigneAnnuaireBody.getDateFinEffet().get().toString(), formatter)
                )
            ) {
                throw new AnnuaireException(
                    "La date de fin doit être supérieure à la date de début.",
                    ENTITY_NAME,
                    "endDateCanNotBeModified",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
        PlatformDTO platformDTO = null;
        if (updatePatchLigneAnnuaireBody.getMatriculePlateforme() != null) {
            if (
                existingAddressLine.getEffectBeginDate().isBefore(LocalDate.now()) &&
                !existingAddressLine
                    .getFkAddressLinePlatform()
                    .getPlatformMatricule()
                    .equals(updatePatchLigneAnnuaireBody.getMatriculePlateforme())
            ) {
                throw new AnnuaireException(
                    "Le matricule ne correspond pas à la plateforme enregistrée.",
                    ENTITY_NAME,
                    "wrongmatricule",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
            platformDTO = platformService
                .findByMatricule(updatePatchLigneAnnuaireBody.getMatriculePlateforme())
                .orElseThrow(() ->
                    new AnnuaireException("matriculePlatforme non trouvé", ENTITY_NAME, "MatriculePlateforme", Status.UNPROCESSABLE_ENTITY)
                );
        }
        LigneAnnuairePost201Response ligneAnnuairePost201Response = null;
        try {
            if (ppfEnabled) {
                ResponseEntity<LigneAnnuairePost201Response> UpdateResponse = ppfInterfaceLigneAnnuaireV2.updatePatchLigneAnnuaire(
                    idInstance,
                    updatePatchLigneAnnuaireBody,
                    requestId,
                    acceptLanguage,
                    ppFRattachements
                );

                if (!UpdateResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null response from PPF service when patching Annuaire Address Line",
                        ENTITY_NAME,
                        "nullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                ligneAnnuairePost201Response = UpdateResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);
                ligneAnnuairePost201Response = new LigneAnnuairePost201Response(
                    Integer.parseInt(String.valueOf(randomIdInstance)),
                    existingAddressLine.getAddressLineID(),
                    LocalDate.parse(existingAddressLine.getEffectBeginDate().toString())
                );
            }
            AddressLineDTO newAddressLineDTO = addressLineMapper.toDto(existingAddressLine);
            LocalDate endDate = updatePatchLigneAnnuaireBody.getDateFinEffet().isPresent()
                ? LocalDate.parse(updatePatchLigneAnnuaireBody.getDateFinEffet().get().toString(), formatter)
                : null;
            newAddressLineDTO.setEffectEndDate(endDate);
            if (platformDTO != null) {
                newAddressLineDTO.setFkAddressLinePlatform(platformDTO);
            }
            newAddressLineDTO.setInstanceID((long) ligneAnnuairePost201Response.getIdInstance());
            save(newAddressLineDTO);
            addressLineRepository.delete(existingAddressLine);
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while patching Annuaire Address Line: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Unable to patch Annuaire Address Line due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }

        return ligneAnnuairePost201Response;
    }

    @Override
    public LigneAnnuairePost201Response CreateligneAnnuaire(
        CreateLigneAnnuaireBody createLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        this.log.debug("Request to create AddressLine : {}", createLigneAnnuaireBody);
        try {
            LigneAnnuairePost201Response ligneAnnuairePost201Response = null;
            if (ppfEnabled) {
                ResponseEntity<LigneAnnuairePost201Response> ppfResponse = ppfInterfaceLigneAnnuaireV2.createLigneAnnuaire(
                    createLigneAnnuaireBody,
                    requestId,
                    acceptLanguage,
                    ppFRattachements
                );
                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null response from PPF service when creating Annuaire Address Line",
                        ENTITY_NAME,
                        "nullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                ligneAnnuairePost201Response = ppfResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);

                ligneAnnuairePost201Response = new LigneAnnuairePost201Response(
                    (int) randomIdInstance,
                    UtilsService.getIdentifiantAdressageForAddressLine(
                        createLigneAnnuaireBody.getInformationAdressage().getSiren(),
                        createLigneAnnuaireBody.getInformationAdressage().getSuffixeAdressage(),
                        createLigneAnnuaireBody.getInformationAdressage().getSiret(),
                        createLigneAnnuaireBody.getInformationAdressage().getIdentifiantRoutage()
                    ),
                    createLigneAnnuaireBody.getPeriodeEffet().getDateDebutEffet()
                );
            }

            AddressLineDTO addressLineDTO = annuaireAddressLineMapperV2.createAdresseLineDtoFromPPF(
                ligneAnnuairePost201Response,
                createLigneAnnuaireBody
            );
            save(addressLineDTO);
            return ligneAnnuairePost201Response;
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            throw new AnnuaireException(
                "Unable to create Annuaire Address Line due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
    }

    @Override
    public LigneAnnuairePost201Response PutligneAnnuaireByIdInstanceid(
        Integer idInstance,
        UpdatePutLigneAnnuaireBody updatePutLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        this.log.debug("Request to update AddressLine: {}", updatePutLigneAnnuaireBody);
        // 2. check address line exist in DB
        AddressLine existingAddressLine = addressLineRepository
            .findByInstanceID(Long.valueOf(idInstance))
            .orElseThrow(() -> new AnnuaireException("Address line not found", ENTITY_NAME, "AddressLinenotFound", Status.NOT_FOUND));
        // 3. cannot update address line dateFin when is already exist
        if (existingAddressLine.getEffectEndDate() != null) {
            throw new AnnuaireException(
                "La date de fin est déjà définie et ne peut pas être modifiée.",
                ENTITY_NAME,
                "endDateCanNotBeModified",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (updatePutLigneAnnuaireBody.getDateFinEffet().isPresent()) {
            if (
                !checkEndDate(
                    existingAddressLine.getEffectBeginDate(),
                    LocalDate.parse(updatePutLigneAnnuaireBody.getDateFinEffet().get().toString(), formatter)
                )
            ) {
                throw new AnnuaireException(
                    "La date de fin doit être supérieure à la date de début.",
                    ENTITY_NAME,
                    "endDateCanNotBeModified",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }

        if (
            existingAddressLine.getEffectBeginDate().isBefore(LocalDate.now()) &&
            !existingAddressLine
                .getFkAddressLinePlatform()
                .getPlatformMatricule()
                .equals(updatePutLigneAnnuaireBody.getMatriculePlateforme())
        ) {
            throw new AnnuaireException(
                "Le matricule ne correspond pas à la plateforme enregistrée.",
                ENTITY_NAME,
                "wrongmatricule",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        PlatformDTO platformDTO = platformService
            .findByMatricule(updatePutLigneAnnuaireBody.getMatriculePlateforme())
            .orElseThrow(() ->
                new AnnuaireException("matriculePlatforme non trouvé", ENTITY_NAME, "MatriculePlateforme", Status.UNPROCESSABLE_ENTITY)
            );

        LigneAnnuairePost201Response ligneAnnuairePost201Response = null;
        try {
            if (ppfEnabled) {
                ResponseEntity<LigneAnnuairePost201Response> UpdateResponse = ppfInterfaceLigneAnnuaireV2.updatePutLigneAnnuaire(
                    idInstance,
                    updatePutLigneAnnuaireBody,
                    requestId,
                    acceptLanguage,
                    ppFRattachements
                );

                if (!UpdateResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null response from PPF service when patching Annuaire Address Line",
                        ENTITY_NAME,
                        "nullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                ligneAnnuairePost201Response = UpdateResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);
                ligneAnnuairePost201Response = new LigneAnnuairePost201Response(
                    Integer.parseInt(String.valueOf(randomIdInstance)),
                    existingAddressLine.getAddressLineID(),
                    LocalDate.parse(existingAddressLine.getEffectBeginDate().toString())
                );
            }
            AddressLineDTO newAddressLineDTO = addressLineMapper.toDto(existingAddressLine);
            LocalDate endDate = updatePutLigneAnnuaireBody.getDateFinEffet().isPresent()
                ? LocalDate.parse(updatePutLigneAnnuaireBody.getDateFinEffet().get().toString(), formatter)
                : null;
            newAddressLineDTO.setEffectEndDate(endDate);
            newAddressLineDTO.setFkAddressLinePlatform(platformDTO);
            newAddressLineDTO.setInstanceID((long) ligneAnnuairePost201Response.getIdInstance());
            save(newAddressLineDTO);
            addressLineRepository.delete(existingAddressLine);
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while patching Annuaire Address Line: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Unable to patch Annuaire Address Line due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
        return ligneAnnuairePost201Response;
    }

    @Override
    public LigneAnnuaireRecherchePost200Response searchLigneAnnuaire(String acceptLanguage, SearchLigneAnnuaire request) {
        if (request == null) {
            throw new AnnuaireException("Search request cannot be null", ENTITY_NAME, "REQUEST_CANNOT_BE_NULL", Status.BAD_REQUEST);
        }
        return LigneAnnuaireRepositoryCustomImplV2.searchLigneAnnuaire(request);
    }

    public void validateRequestForAdresseLine(
        String sirenValue,
        String siretValue,
        String routingCodeValue,
        String matriculePlateforme,
        String suffixe,
        String dateDebutEffet,
        String dateFinEffet,
        Boolean requestToAdd,
        Boolean flux14Request
    ) {
        // 1. check siren is null
        if (sirenValue == null || sirenValue.isEmpty()) {
            throw new AnnuaireException("Le siren est obligatoire.", ENTITY_NAME, "sirenIsMandatory", Status.BAD_REQUEST);
        }

        // 2. check matricule platform  is null
        if (matriculePlateforme == null || matriculePlateforme.isEmpty()) {
            throw new AnnuaireException(
                "Le matriculePlatforme est obligatoire.",
                ENTITY_NAME,
                "matriculePlateformeIsMandatory",
                Status.BAD_REQUEST
            );
        }

        // 3. Le suffixe et le SIRET sont mutuellement exclusifs
        if (suffixe != null && !suffixe.isEmpty() && siretValue != null && !siretValue.isEmpty()) {
            throw new AnnuaireException(
                "Le suffixe et le SIRET sont mutuellement exclusifs",
                ENTITY_NAME,
                "suffixeSiretExclusivity",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // 4. Le SIRET doit commencer avec Siren
        if (siretValue != null && !siretValue.isEmpty() && !siretValue.startsWith(sirenValue)) {
            throw new AnnuaireException(
                "Le SIRET doit commencer par une SIREN",
                ENTITY_NAME,
                "siretStartsWithSiren",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // 5. Le code de routage ne peut pas être présent sans SIRET
        if (routingCodeValue != null && !routingCodeValue.isEmpty() && (siretValue == null || siretValue.isEmpty())) {
            throw new AnnuaireException(
                "Le code de routage ne peut pas être présent sans SIRET",
                ENTITY_NAME,
                "routingCodeWithoutSiret",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // 6. Final double check combinations
        validateCombinationConstraints(sirenValue, suffixe, siretValue, routingCodeValue);

        // 7. check check begin/end date validity
        if (!flux14Request) {
            if (!isDateRangeValid(dateDebutEffet, dateFinEffet, null)) {
                throw new AnnuaireException(
                    "la période d'effet doit vérifier cette condition : Aujourd'hui <= dateDebutEffet < dateFinEffet.",
                    ENTITY_NAME,
                    "dateDebutGreaterorEqualsThenToday",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
        // 8. check siren and actif  in DB
        SirenDTO siren = sirenService
            .findLatestActiveSiren(sirenValue)
            .orElseThrow(() -> new AnnuaireException("siren non trouvé", ENTITY_NAME, "sirenNotFound", Status.BAD_REQUEST));

        // 9. check matricule platform  in DB
        platformService
            .findByMatricule(matriculePlateforme)
            .orElseThrow(() ->
                new AnnuaireException(
                    "matriculePlatforme non trouvé",
                    ENTITY_NAME,
                    "MatriculePlateformeNotFound",
                    Status.UNPROCESSABLE_ENTITY
                )
            );

        // 10. check siret in DB
        if (siretValue != null && !siretValue.isEmpty()) {
            // 10.1. check siret exist and actif in DB
            SiretDTO siretDTO = siretService
                .findLatestActiveSiret(siretValue)
                .orElseThrow(() -> new AnnuaireException("SIRET non trouvé", ENTITY_NAME, "siretNotFound", Status.UNPROCESSABLE_ENTITY));

            // 10.2. check siret well related to siren in DB
            if (!siren.getInstanceID().equals(siretDTO.getFkSiretSiren().getInstanceID())) {
                throw new AnnuaireException("Le SIRET n'est pas lié au SIREN", ENTITY_NAME, "sirenRelation", Status.UNPROCESSABLE_ENTITY);
            }

            // 10.3. check routingCode if exist and well related to siret in DB
            if (routingCodeValue != null && !routingCodeValue.isEmpty()) {
                Long fkRoutingCodeSiret = routingCodeService
                    .findByRoutingCodeIDAndSiret(routingCodeValue, siretValue)
                    .orElseThrow(() ->
                        new AnnuaireException("Code de routage non trouvé", ENTITY_NAME, "routingCodeNotFound", Status.UNPROCESSABLE_ENTITY)
                    )
                    .getFkRoutingCodeSiret()
                    .getInstanceID();

                if (!siretDTO.getInstanceID().equals(fkRoutingCodeSiret)) {
                    throw new AnnuaireException(
                        "Le code de routage n'est pas lié au SIRET",
                        ENTITY_NAME,
                        "routingCodeRelation",
                        Status.UNPROCESSABLE_ENTITY
                    );
                }
            }
        }

        // 11. check addressLine does not exist before in DB
        if (requestToAdd) {
            if (
                !isAddressLineUnique(sirenValue, suffixe, siretValue, routingCodeValue, dateDebutEffet, dateFinEffet, matriculePlateforme)
            ) {
                throw new AnnuaireException(
                    "La ligne d'adresse doit être unique pour la période et la combinaison données",
                    ENTITY_NAME,
                    "notUniqueAddressLine",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
    }

    private boolean isDateRangeValid(String dateDebutEffetStr, String dateFinEffetStr, String dateFinEffetiveStr) {
        if (dateDebutEffetStr != null && !dateDebutEffetStr.isEmpty() && dateFinEffetStr != null && !dateFinEffetStr.isEmpty()) {
            LocalDate today = LocalDate.now();
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            LocalDate dateFinEffet = LocalDate.parse(dateFinEffetStr);

            // Check if dateFinEffetive is within range
            if (dateFinEffetiveStr != null && !dateFinEffetiveStr.isEmpty()) {
                LocalDate dateFinEffetive = LocalDate.parse(dateFinEffetiveStr);
                if (dateFinEffetive.isBefore(dateDebutEffet) || dateFinEffetive.isAfter(dateFinEffet)) {
                    return false;
                }
            }

            return !dateDebutEffet.isBefore(today) && dateDebutEffet.isBefore(dateFinEffet);
        }

        if (dateDebutEffetStr != null && !dateDebutEffetStr.isEmpty()) {
            LocalDate today = LocalDate.now();
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            return !dateDebutEffet.isBefore(today);
        }

        return false;
    }

    private void validateCombinationConstraints(String sirenValue, String suffixe, String siretValue, String routingCodeValue) {
        boolean isSirenOnly = sirenValue != null && suffixe == null && siretValue == null && routingCodeValue == null;
        boolean isSirenAndSuffixe = sirenValue != null && suffixe != null && siretValue == null && routingCodeValue == null;
        boolean isSirenAndSiret = sirenValue != null && suffixe == null && siretValue != null && routingCodeValue == null;
        boolean isSirenSiretAndRoutingCode = sirenValue != null && suffixe == null && siretValue != null && routingCodeValue != null;

        if (!(isSirenOnly || isSirenAndSuffixe || isSirenAndSiret || isSirenSiretAndRoutingCode)) {
            throw new AnnuaireException(
                "Combinaison invalide de SIREN, SIRET, suffixe et code de routage",
                ENTITY_NAME,
                "invalidCombination",
                Status.UNPROCESSABLE_ENTITY
            );
        }
    }

    private boolean isAddressLineUnique(
        String siren,
        String suffixe,
        String siret,
        String routingCode,
        String startDate,
        String endDate,
        String matriculePlateforme
    ) {
        return isUniqueForPeriod(
            Objects.isNull(siret) ? siren : null,
            suffixe,
            Objects.isNull(routingCode) ? siret : null,
            routingCode,
            LocalDate.parse(startDate, formatter),
            Objects.isNull(endDate) ? LocalDate.of(9999, 12, 31) : LocalDate.parse(endDate, formatter),
            matriculePlateforme
        );
    }

    @Override
    public boolean isUniqueForPeriod(
        String siren,
        String addressSuffix,
        String siret,
        String routingCodeID,
        LocalDate startDate,
        LocalDate endDate,
        String platformMatricule
    ) {
        List<Long> instanceIds = addressLineRepository.findMatchingInstanceIds(
            siren,
            addressSuffix,
            siret,
            routingCodeID,
            startDate,
            endDate,
            platformMatricule
        );
        return instanceIds.isEmpty();
    }

    public boolean checkEndDate(LocalDate startDate, LocalDate endDate) {
        LocalDate today = LocalDate.now();
        if (startDate.isAfter(today) && endDate.isAfter(today) && endDate.isBefore(startDate)) {
            return false;
        }
        return endDate.isAfter(startDate);
    }
}
