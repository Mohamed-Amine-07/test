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

    private static final String ENTITY_NAME = "addressLine";
    private final Logger log = LoggerFactory.getLogger(AddressLineServiceImplV2.class);
    private final PPFInterfaceLigneAnnuaireV2 ppfInterfaceLigneAnnuaireV2;
    private final AddressLineRepository addressLineRepository;
    private final ObjectMapper objectMapper;
    private final AddressLineMapper addressLineMapper;
    private final AnnuaireAddressLineMapperV2 annuaireAddressLineMapperV2;
    private final ILigneAnnuaireRepositoryCustomV2 ligneAnnuaireRepositoryCustomV2;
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
        ILigneAnnuaireRepositoryCustomV2 ligneAnnuaireRepositoryCustomV2,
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
        this.ligneAnnuaireRepositoryCustomV2 = ligneAnnuaireRepositoryCustomV2;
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
        AddressLine addressLine = addressLineRepository
            .findByIdentifiantAdressage(identifiantAdressage, dateObservation)
            .orElseThrow(() ->
                new AnnuaireException(
                    "Ligne d'adresse avec l'identifiantAdressage '" +
                    identifiantAdressage +
                    "' non trouvée pour la date d'observation '" +
                    dateObservation +
                    "'.",
                    ENTITY_NAME,
                    "ADDRESS_LINE_NOT_FOUND",
                    Status.NOT_FOUND
                )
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
        AddressLine addressLine = addressLineRepository
            .findByInstanceID(Long.valueOf(idInstance))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Ligne d'adresse avec l'id-instance '" + idInstance + "' non trouvée.",
                    ENTITY_NAME,
                    "ADDRESS_LINE_NOT_FOUND",
                    Status.NOT_FOUND
                )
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

        AddressLine addressLine = addressLineRepository
            .findById(Long.valueOf(idInstance))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Ligne d'adresse avec l'id-instance '" + idInstance + "' non trouvée.",
                    ENTITY_NAME,
                    "ADDRESS_LINE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );

        if (!addressLine.getEffectBeginDate().isAfter(LocalDate.now())) {
            throw new AnnuaireException(
                "Impossible de supprimer une ligne d'adresse dont l'effet a déjà commencé.",
                ENTITY_NAME,
                "DELETION_IMPOSSIBLE",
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
                        "Échec de la suppression de la ligne d'adresse de l'annuaire via le service PPF.",
                        ENTITY_NAME,
                        "PPF_DELETE_FAILED",
                        Status.valueOf(response.getStatusCode().value())
                    );
                }
                addressLineRepository.delete(addressLine);
            } else {
                addressLineRepository.delete(addressLine);
            }
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            throw new AnnuaireException(
                "Impossible de supprimer la ligne d'adresse de l'annuaire en raison d'une erreur inattendue : " + e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_DELETE_ERROR",
                Status.BAD_GATEWAY
            );
        }
    }

    public AnnuaireException extractDetailsFromFeignException(FeignException e) {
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

    @Override
    public LigneAnnuairePost201Response patchAnnuaireAdresseLine(
        Integer idInstance,
        UpdatePatchLigneAnnuaireBody updatePatchLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        this.log.debug("Request to update AddressLine: {}", updatePatchLigneAnnuaireBody);
        AddressLine existingAddressLine = addressLineRepository
            .findByInstanceIDWithRelations(Long.valueOf(idInstance))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Ligne d'adresse avec l'id-instance '" + idInstance + "' non trouvée.",
                    ENTITY_NAME,
                    "ADDRESS_LINE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );

        if (existingAddressLine.getEffectEndDate() != null) {
            throw new AnnuaireException(
                "La date de fin est déjà définie et ne peut pas être modifiée.",
                ENTITY_NAME,
                "END_DATE_ALREADY_SET",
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
                    "La date de fin doit être postérieure à la date de début.",
                    ENTITY_NAME,
                    "END_DATE_INVALID",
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
                    "INVALID_PLATFORM_MATRICULE",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
            platformDTO = platformService
                .findByMatricule(updatePatchLigneAnnuaireBody.getMatriculePlateforme())
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Plateforme avec le matricule '" + updatePatchLigneAnnuaireBody.getMatriculePlateforme() + "' non trouvée.",
                        ENTITY_NAME,
                        "PLATFORM_NOT_FOUND",
                        Status.UNPROCESSABLE_ENTITY
                    )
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

                if (UpdateResponse == null || !UpdateResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Réponse nulle ou infructueuse reçue du service PPF lors de la mise à jour (patch) de la ligne d'adresse de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_NULL_RESPONSE",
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
            // Optimisation : Update direct au lieu de delete + save
            LocalDate endDate = updatePatchLigneAnnuaireBody.getDateFinEffet().isPresent()
                ? LocalDate.parse(updatePatchLigneAnnuaireBody.getDateFinEffet().get().toString(), formatter)
                : null;

            // Si l'instance ID ne change pas, on fait juste un update
            if (existingAddressLine.getInstanceID().equals((long) ligneAnnuairePost201Response.getIdInstance())) {
                if (endDate != null) {
                    addressLineRepository.updateEffectEndDate(existingAddressLine.getInstanceID(), endDate);
                }
            } else {
                // Sinon, on fait le save/delete traditionnel
                AddressLineDTO newAddressLineDTO = addressLineMapper.toDto(existingAddressLine);
                newAddressLineDTO.setEffectEndDate(endDate);
                if (platformDTO != null) {
                    newAddressLineDTO.setFkAddressLinePlatform(platformDTO);
                }
                newAddressLineDTO.setInstanceID((long) ligneAnnuairePost201Response.getIdInstance());
                save(newAddressLineDTO);
                addressLineRepository.delete(existingAddressLine);
            }
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while patching Annuaire Address Line: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Impossible de mettre à jour (patch) la ligne d'adresse de l'annuaire en raison d'une erreur inattendue : " +
                e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_PATCH_ERROR",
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
                if (ppfResponse == null || !ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Réponse nulle ou infructueuse reçue du service PPF lors de la création de la ligne d'adresse de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_NULL_RESPONSE",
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
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            throw new AnnuaireException(
                "Impossible de créer la ligne d'adresse de l'annuaire en raison d'une erreur inattendue : " + e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_CREATE_ERROR",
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
        AddressLine existingAddressLine = addressLineRepository
            .findByInstanceIDWithRelations(Long.valueOf(idInstance))
            .orElseThrow(() ->
                new AnnuaireException(
                    "Ligne d'adresse avec l'id-instance '" + idInstance + "' non trouvée.",
                    ENTITY_NAME,
                    "ADDRESS_LINE_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );

        if (existingAddressLine.getEffectEndDate() != null) {
            throw new AnnuaireException(
                "La date de fin est déjà définie et ne peut pas être modifiée.",
                ENTITY_NAME,
                "END_DATE_ALREADY_SET",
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
                    "La date de fin doit être postérieure à la date de début.",
                    ENTITY_NAME,
                    "END_DATE_INVALID",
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
                "INVALID_PLATFORM_MATRICULE",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        PlatformDTO platformDTO = platformService
            .findByMatricule(updatePutLigneAnnuaireBody.getMatriculePlateforme())
            .orElseThrow(() ->
                new AnnuaireException(
                    "Plateforme avec le matricule '" + updatePutLigneAnnuaireBody.getMatriculePlateforme() + "' non trouvée.",
                    ENTITY_NAME,
                    "PLATFORM_NOT_FOUND",
                    Status.UNPROCESSABLE_ENTITY
                )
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

                if (UpdateResponse == null || !UpdateResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Réponse nulle ou infructueuse reçue du service PPF lors de la mise à jour de la ligne d'adresse de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_NULL_RESPONSE",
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
            // Optimisation : Update direct au lieu de delete + save
            LocalDate endDate = updatePutLigneAnnuaireBody.getDateFinEffet().isPresent()
                ? LocalDate.parse(updatePutLigneAnnuaireBody.getDateFinEffet().get().toString(), formatter)
                : null;

            // Si l'instance ID ne change pas, on fait juste un update
            if (existingAddressLine.getInstanceID().equals((long) ligneAnnuairePost201Response.getIdInstance())) {
                if (endDate != null) {
                    addressLineRepository.updateEffectEndDate(existingAddressLine.getInstanceID(), endDate);
                }
            } else {
                // Sinon, on fait le save/delete traditionnel
                AddressLineDTO newAddressLineDTO = addressLineMapper.toDto(existingAddressLine);
                newAddressLineDTO.setEffectEndDate(endDate);
                newAddressLineDTO.setFkAddressLinePlatform(platformDTO);
                newAddressLineDTO.setInstanceID((long) ligneAnnuairePost201Response.getIdInstance());
                save(newAddressLineDTO);
                addressLineRepository.delete(existingAddressLine);
            }
        } catch (FeignException e) {
            log.error("Erreur Feign lors de l'appel à l'API PPF : {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while updating Annuaire Address Line: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Impossible de mettre à jour la ligne d'adresse de l'annuaire en raison d'une erreur inattendue : " + e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_UPDATE_ERROR",
                Status.BAD_GATEWAY
            );
        }
        return ligneAnnuairePost201Response;
    }

    @Override
    public LigneAnnuaireRecherchePost200Response searchLigneAnnuaire(String acceptLanguage, SearchLigneAnnuaire request) {
        log.debug("Request to searchLigneAnnuaire : {}", request);
        if (request == null) {
            throw new AnnuaireException(
                "Le corps de la requête de recherche ne peut pas être nul.",
                ENTITY_NAME,
                "INVALID_SEARCH_REQUEST",
                Status.BAD_REQUEST
            );
        }
        return this.ligneAnnuaireRepositoryCustomV2.searchLigneAnnuaire(request);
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
        if (sirenValue == null || sirenValue.isEmpty()) {
            throw new AnnuaireException("Le siren est obligatoire.", ENTITY_NAME, "SIREN_IS_MANDATORY", Status.BAD_REQUEST);
        }

        if (matriculePlateforme == null || matriculePlateforme.isEmpty()) {
            throw new AnnuaireException(
                "Le matricule de la plateforme est obligatoire.",
                ENTITY_NAME,
                "PLATFORM_MATRICULE_IS_MANDATORY",
                Status.BAD_REQUEST
            );
        }

        // This pattern ensures the value is 4 digits and not '0000' or '9999'.
        String matriculePattern = "^(?!0000|9999)\\d{4}$";
        if (!matriculePlateforme.matches(matriculePattern)) {
            throw new AnnuaireException(
                "matriculePlateforme doit être composé exactement de 4 chiffres et ne peut pas avoir la valeur 9999 ou 0000.",
                ENTITY_NAME,
                "INVALID_MATRICULE_PLATEFORME",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (suffixe != null && !suffixe.isEmpty() && siretValue != null && !siretValue.isEmpty()) {
            throw new AnnuaireException(
                "Le suffixe et le SIRET s'excluent mutuellement.",
                ENTITY_NAME,
                "SUFFIX_SIRET_EXCLUSIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (siretValue != null && !siretValue.isEmpty() && !siretValue.startsWith(sirenValue)) {
            throw new AnnuaireException(
                "Le SIRET doit commencer par le SIREN.",
                ENTITY_NAME,
                "SIRET_MUST_START_WITH_SIREN",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (routingCodeValue != null && !routingCodeValue.isEmpty() && (siretValue == null || siretValue.isEmpty())) {
            throw new AnnuaireException(
                "Le code de routage ne peut pas être présent sans SIRET.",
                ENTITY_NAME,
                "ROUTING_CODE_NEEDS_SIRET",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        validateCombinationConstraints(sirenValue, suffixe, siretValue, routingCodeValue);

        if (!flux14Request) {
            if (!isDateRangeValid(dateDebutEffet, dateFinEffet, null)) {
                throw new AnnuaireException(
                    "La période d'effet doit satisfaire la condition : Aujourd'hui <= date de début < date de fin.",
                    ENTITY_NAME,
                    "INVALID_EFFECTIVE_PERIOD",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }
        SirenDTO siren = sirenService
            .findLatestActiveSiren(sirenValue)
            .orElseThrow(() ->
                new AnnuaireException(
                    "Siren '" + sirenValue + "' non trouvé ou inactif.",
                    ENTITY_NAME,
                    "SIREN_NOT_FOUND",
                    Status.BAD_REQUEST
                )
            );

        platformService
            .findByMatricule(matriculePlateforme)
            .orElseThrow(() ->
                new AnnuaireException(
                    "Plateforme avec le matricule '" + matriculePlateforme + "' non trouvée.",
                    ENTITY_NAME,
                    "PLATFORM_NOT_FOUND",
                    Status.UNPROCESSABLE_ENTITY
                )
            );

        if (siretValue != null && !siretValue.isEmpty()) {
            SiretDTO siretDTO = siretService
                .findLatestActiveSiret(siretValue)
                .orElseThrow(() ->
                    new AnnuaireException(
                        "SIRET '" + siretValue + "' non trouvé ou inactif.",
                        ENTITY_NAME,
                        "SIRET_NOT_FOUND",
                        Status.UNPROCESSABLE_ENTITY
                    )
                );

            if (!siren.getInstanceID().equals(siretDTO.getFkSiretSiren().getInstanceID())) {
                throw new AnnuaireException(
                    "Le SIRET '" + siretValue + "' n'est pas lié au SIREN '" + sirenValue + "'.",
                    ENTITY_NAME,
                    "SIRET_NOT_LINKED_TO_SIREN",
                    Status.UNPROCESSABLE_ENTITY
                );
            }

            if (routingCodeValue != null && !routingCodeValue.isEmpty()) {
                Long fkRoutingCodeSiret = routingCodeService
                    .findLatestActiveRoutingCodeAndSiret(routingCodeValue, siretValue)
                    .orElseThrow(() ->
                        new AnnuaireException(
                            "Code de routage '" + routingCodeValue + "' non trouvé pour le SIRET '" + siretValue + "'.",
                            ENTITY_NAME,
                            "ROUTING_CODE_NOT_FOUND",
                            Status.UNPROCESSABLE_ENTITY
                        )
                    )
                    .getFkRoutingCodeSiret()
                    .getInstanceID();

                if (!siretDTO.getInstanceID().equals(fkRoutingCodeSiret)) {
                    throw new AnnuaireException(
                        "Le code de routage '" + routingCodeValue + "' n'est pas lié au SIRET '" + siretValue + "'.",
                        ENTITY_NAME,
                        "ROUTING_CODE_NOT_LINKED_TO_SIRET",
                        Status.UNPROCESSABLE_ENTITY
                    );
                }
            }
        }

        if (requestToAdd) {
            if (
                !isAddressLineUnique(sirenValue, suffixe, siretValue, routingCodeValue, dateDebutEffet, dateFinEffet, matriculePlateforme)
            ) {
                throw new AnnuaireException(
                    "La ligne d'adresse doit être unique pour la période et la combinaison données.",
                    ENTITY_NAME,
                    "ADDRESS_LINE_NOT_UNIQUE",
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
                "Combinaison invalide de SIREN, SIRET, suffixe et code de routage.",
                ENTITY_NAME,
                "INVALID_COMBINATION",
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
