package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.shared.Constants.ORIGIN_INSERT_APP;

import com.fasterxml.jackson.databind.*;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.domain.validation.SirenNumberConstraint;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.dto.custom.annuaire.common.AnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.dto.custom.request.v1.*;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireResponse;
import com.generix.legalreferential.service.dto.validation.v1.DateFormatConstraint;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.feignclient.PPFInterfaceLigneAnnuaire;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireAddressLineMapper;
import com.generix.legalreferential.service.cache.SimpleLookupCache;
import com.generix.legalreferential.service.version.*;
import feign.FeignException;
import jakarta.annotation.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing {@link AddressLine}.
 */
@Service
@Transactional
public class AddressLineServiceImpl implements AddressLineService {

    private final Logger log = LoggerFactory.getLogger(AddressLineServiceImpl.class);
    protected static final String DATE_PATTERN = "yyyy-MM-dd";
    protected static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
    protected static final String ENTITY_NAME = "addressLine";

    protected AddressLineRepository addressLineRepository;

    protected final LigneAnnuaireRepositoryCustomImpl ligneAnnuaireRepositoryCustom;

    protected final AddressLineMapper addressLineMapper;

    protected final AnnuaireAddressLineMapper annuaireAddressLineMapper;

    protected final PPFInterfaceLigneAnnuaire ppfInterfaceLigneAnnuaire;

    protected SirenService sirenService;

    protected SiretService siretService;

    protected RoutingCodeService routingCodeService;

    protected final ObjectMapper objectMapper;

    protected PlatformService platformService;

    protected SimpleLookupCache simpleLookupCache;

    @Value("${application.ppf.enabled}")
    protected boolean ppfEnabled;

    // Méthodes utilitaires pour les exceptions (conformité modernizer)
    private AnnuaireException createAddressLineNotFoundException(Long idInstance) {
        return new AnnuaireException(
            "La ligne d'adresse avec l'idInstance '" + idInstance + "' n'a pas été trouvée.",
            ENTITY_NAME,
            "ADDRESS_LINE_NOT_FOUND",
            Status.NOT_FOUND
        );
    }

    private AnnuaireException createPlatformNotFoundException(String matricule) {
        return new AnnuaireException(
            "Plateforme avec le matricule '" + matricule + "' non trouvée.",
            "platform",
            "PLATFORM_NOT_FOUND",
            Status.UNPROCESSABLE_ENTITY
        );
    }

    private AnnuaireException createSiretNotFoundException(String siret) {
        return new AnnuaireException(
            "Siret avec l'id '" + siret + "' non trouvé.",
            "siret",
            "SIRET_NOT_FOUND",
            Status.UNPROCESSABLE_ENTITY
        );
    }

    private AnnuaireException createRoutingCodeNotFoundException(String routingCode, String siret) {
        return new AnnuaireException(
            "Code de routage avec l'id '" + routingCode + "' et le siret '" + siret + "' non trouvé.",
            "routingCode",
            "ROUTING_CODE_NOT_FOUND",
            Status.UNPROCESSABLE_ENTITY
        );
    }

    private AnnuaireException createAddressLineByIdentifiantNotFoundException(String identifiant) {
        return new AnnuaireException(
            "Ligne d'adresse avec l'identifiantAdressage '" + identifiant + "' non trouvée.",
            ENTITY_NAME,
            "ADDRESS_LINE_NOT_FOUND",
            Status.NOT_FOUND
        );
    }

    public AddressLineServiceImpl(
        AddressLineRepository addressLineRepository,
        LigneAnnuaireRepositoryCustomImpl ligneAnnuaireRepositoryCustom,
        AddressLineMapper addressLineMapper,
        AnnuaireAddressLineMapper annuaireAddressLineMapper,
        PPFInterfaceLigneAnnuaire ppfInterfaceLigneAnnuaire,
        @Qualifier("sirenServiceImpl") SirenService sirenService,
        @Qualifier("siretServiceImpl") SiretService siretService,
        @Qualifier("routingCodeServiceImpl") RoutingCodeService routingCodeService,
        ObjectMapper objectMapper,
        PlatformService platformService,
        SimpleLookupCache simpleLookupCache
    ) {
        this.addressLineRepository = addressLineRepository;
        this.ligneAnnuaireRepositoryCustom = ligneAnnuaireRepositoryCustom;
        this.addressLineMapper = addressLineMapper;
        this.annuaireAddressLineMapper = annuaireAddressLineMapper;
        this.objectMapper = objectMapper;
        this.ppfInterfaceLigneAnnuaire = ppfInterfaceLigneAnnuaire;
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.routingCodeService = routingCodeService;
        this.platformService = platformService;
        this.simpleLookupCache = simpleLookupCache;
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
    @Transactional
    public void deleteAnnuaireAddresseLine(String language, Long idInstance) {
        this.log.debug("Request to delete AddressLine: {}", idInstance);

        // Find the line by idInstance
        AddressLine addressLine = addressLineRepository
            .findById(idInstance)
            .orElseThrow(() -> createAddressLineNotFoundException(idInstance));

        if (!addressLine.getEffectBeginDate().isAfter(LocalDate.now())) {
            throw new AnnuaireException(
                "Impossible de supprimer une ligne d'adresse dont l'effet a déjà commencé.",
                ENTITY_NAME,
                "DELETION_NOT_ALLOWED_ALREADY_EFFECTIVE",
                Status.BAD_REQUEST
            );
        }

        try {
            if (ppfEnabled) {
                ResponseEntity<Void> response = ppfInterfaceLigneAnnuaire.deleteAnnuaireAddresseLine(language, null, idInstance);
                if (!response.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Échec de la suppression de la ligne d'adresse de l'annuaire via le service PPF. Statut : " +
                        response.getStatusCode(),
                        ENTITY_NAME,
                        "PPF_DELETE_FAILED",
                        Status.valueOf(response.getStatusCode().value())
                    );
                }
            }
            addressLineRepository.delete(addressLine);
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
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

    @Transactional
    @Override
    public AnnuaireAddressLineRequestResponse createAnnuaireAddresseLine(
        AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody,
        List<String> rattachements,
        String language
    ) {
        this.log.debug("Request to create AddressLine : {}", annuaireAdressLineRequestBody);
        try {
            AnnuaireAddressLineRequestResponse annuaireAddressLineRequestResponse;
            if (ppfEnabled) {
                ResponseEntity<AnnuaireAddressLineRequestResponse> ppfResponse = ppfInterfaceLigneAnnuaire.createLigneAnnuaire(
                    language,
                    rattachements,
                    annuaireAdressLineRequestBody
                );
                if (!ppfResponse.getStatusCode().is2xxSuccessful() || ppfResponse.getBody() == null) {
                    throw new AnnuaireException(
                        "Réponse infructueuse ou nulle reçue du service PPF lors de la création de la ligne d'adresse de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_CREATE_FAILED",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireAddressLineRequestResponse = ppfResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);

                annuaireAddressLineRequestResponse = new AnnuaireAddressLineRequestResponse(
                    randomIdInstance,
                    UtilsService.getIdentifiantAdressageForAddressLine(
                        annuaireAdressLineRequestBody.getInformationAdressage().getSiren(),
                        annuaireAdressLineRequestBody.getInformationAdressage().getSuffixeAdressage(),
                        annuaireAdressLineRequestBody.getInformationAdressage().getSiret(),
                        annuaireAdressLineRequestBody.getInformationAdressage().getIdentifiantRoutage()
                    ),
                    annuaireAdressLineRequestBody.getPeriodeEffet().getDateDebutEffet()
                );
            }

            AddressLineDTO addressLineDTO = annuaireAddressLineMapper.createAdresseLineDtoFromPPF(
                annuaireAddressLineRequestResponse,
                annuaireAdressLineRequestBody
            );
            save(addressLineDTO);
            return annuaireAddressLineRequestResponse;
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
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

    public void checkExisitingAdressLineWithInstanceID(RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO) {
        Optional<AddressLineDTO> existingAddressLineDTO = this.findOne(requestFlux14AdresseLigneDTO.getIdInstance());

        existingAddressLineDTO.ifPresent(existing -> {
            boolean isDifferentAddressLineId = !existing
                .getAddressLineID()
                .equals(requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage());

            boolean isDifferentBeginDate = !existing
                .getEffectBeginDate()
                .equals(LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(), formatter));

            if (isDifferentAddressLineId && isDifferentBeginDate) {
                throw new AnnuaireException(
                    "L'instanceId '" + requestFlux14AdresseLigneDTO.getIdInstance() + "' est déjà lié à une autre ligne d'adresse.",
                    ENTITY_NAME,
                    "INSTANCE_ID_ALREADY_LINKED",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        });
    }

    @Override
    public AddressLineDTO updateAdressLigneFromFlux14(RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO) {
        validateRequestForAdresseLine(
            requestFlux14AdresseLigneDTO.getInformationsAdressage().getSirenDestinataire(),
            requestFlux14AdresseLigneDTO.getInformationsAdressage().getSiretDestinataire(),
            requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantRoutageDestinataire(),
            requestFlux14AdresseLigneDTO.getMatriculePlateforme(),
            requestFlux14AdresseLigneDTO.getInformationsAdressage().getSuffixe(),
            requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(),
            requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateFinEffet(),
            Boolean.FALSE,
            Boolean.TRUE
        );

        checkExisitingAdressLineWithInstanceID(requestFlux14AdresseLigneDTO);
        LocalDate adressLineBeginDate = LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(), formatter);
        AddressLineDTO exisitingAddressLineDTO =
            this.addressLineRepository.findByAddressLineIDAndEffectBeginDate(
                    requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage(),
                    adressLineBeginDate
                )
                .map(this.addressLineMapper::toDto)
                .orElse(null);

        AddressLineDTO addressLineDTO = annuaireAddressLineMapper.mapToAddressLineDTO(
            requestFlux14AdresseLigneDTO,
            exisitingAddressLineDTO
        );

        MotifEtendu motif = requestFlux14AdresseLigneDTO.getMotif();
        switch (motif) {
            case C:
            case P:
            case V:
            case N:
                if (Objects.nonNull(exisitingAddressLineDTO)) {
                    delete(exisitingAddressLineDTO.getInstanceID());
                }
                save(addressLineDTO);
                return addressLineDTO;
            case S:
                handleAddressLineDeletion(requestFlux14AdresseLigneDTO, exisitingAddressLineDTO);
                return null;
            default:
                throw new AnnuaireException(
                    "Motif invalide dans la requête : '" + motif + "'.",
                    ENTITY_NAME,
                    "INVALID_MOTIF",
                    Status.UNPROCESSABLE_ENTITY
                );
        }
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
            throw new AnnuaireException("Le champ 'siren' est obligatoire.", ENTITY_NAME, "SIREN_IS_MANDATORY", Status.BAD_REQUEST);
        }

        if (matriculePlateforme == null || matriculePlateforme.isEmpty()) {
            throw new AnnuaireException(
                "Le champ 'matriculePlateforme' est obligatoire.",
                ENTITY_NAME,
                "PLATFORM_MATRICULE_IS_MANDATORY",
                Status.BAD_REQUEST
            );
        }

        if (suffixe != null && !suffixe.isEmpty() && siretValue != null && !siretValue.isEmpty()) {
            throw new AnnuaireException(
                "Les champs 'suffixe' et 'siret' s'excluent mutuellement.",
                ENTITY_NAME,
                "SUFFIXE_SIRET_MUTUALLY_EXCLUSIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (siretValue != null && !siretValue.isEmpty() && !siretValue.startsWith(sirenValue)) {
            throw new AnnuaireException(
                "Le 'siret' doit commencer par le 'siren' fourni.",
                ENTITY_NAME,
                "SIRET_MUST_START_WITH_SIREN",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (routingCodeValue != null && !routingCodeValue.isEmpty() && (siretValue == null || siretValue.isEmpty())) {
            throw new AnnuaireException(
                "Un 'routingCode' ne peut pas être fourni sans 'siret'.",
                ENTITY_NAME,
                "ROUTING_CODE_WITHOUT_SIRET",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        validateCombinationConstraints(sirenValue, suffixe, siretValue, routingCodeValue);

        if (!flux14Request) {
            if (!isDateRangeValid(dateDebutEffet, dateFinEffet, null)) {
                throw new AnnuaireException(
                    "La période d'effet est invalide. Elle doit satisfaire : Aujourd'hui <= dateDebutEffet < dateFinEffet.",
                    ENTITY_NAME,
                    "INVALID_EFFECT_PERIOD",
                    Status.UNPROCESSABLE_ENTITY
                );
            }
        }

        // Cache intelligent : seulement si SIREN répété
        Optional<Boolean> cachedSirenValid = simpleLookupCache.getSirenValid(sirenValue);
        SirenDTO siren;

        // Utilisation moderne d'Optional sans .get()
        if (cachedSirenValid.filter(Boolean.TRUE::equals).isPresent()) {
            // SIREN valide en cache, requête directe optimisée
            siren = sirenService.findLatestActiveSiren(sirenValue)
                .orElseThrow(() -> new AnnuaireException("Siren avec l'id '" + sirenValue + "' non trouvé.", "siren", "SIREN_NOT_FOUND", Status.BAD_REQUEST));
        } else if (cachedSirenValid.filter(Boolean.FALSE::equals).isPresent()) {
            // SIREN invalide en cache
            throw new AnnuaireException("Siren avec l'id '" + sirenValue + "' non trouvé.", "siren", "SIREN_NOT_FOUND", Status.BAD_REQUEST);
        } else {
            // Pas en cache, requête normale et mise en cache intelligente
            siren = sirenService.findLatestActiveSiren(sirenValue)
                .map(s -> {
                    simpleLookupCache.putSirenValid(sirenValue, true);
                    return s;
                })
                .orElseThrow(() -> {
                    simpleLookupCache.putSirenValid(sirenValue, false);
                    return new AnnuaireException("Siren avec l'id '" + sirenValue + "' non trouvé.", "siren", "SIREN_NOT_FOUND", Status.BAD_REQUEST);
                });
        }

        platformService
            .findByMatricule(matriculePlateforme)
            .orElseThrow(() -> createPlatformNotFoundException(matriculePlateforme));

        if (siretValue != null && !siretValue.isEmpty()) {
            SiretDTO siretDTO = siretService
                .findLatestActiveSiret(siretValue)
                .orElseThrow(() -> createSiretNotFoundException(siretValue));

            if (!siren.getInstanceID().equals(siretDTO.getFkSiretSiren().getInstanceID())) {
                throw new AnnuaireException(
                    "Le siret fourni n'est pas lié au siren fourni.",
                    ENTITY_NAME,
                    "SIRET_NOT_LINKED_TO_SIREN",
                    Status.UNPROCESSABLE_ENTITY
                );
            }

            if (routingCodeValue != null && !routingCodeValue.isEmpty()) {
                Long fkRoutingCodeSiret = routingCodeService
                    .findByRoutingCodeIDAndSiret(routingCodeValue, siretValue)
                    .orElseThrow(() -> createRoutingCodeNotFoundException(routingCodeValue, siretValue))
                    .getFkRoutingCodeSiret()
                    .getInstanceID();

                if (!siretDTO.getInstanceID().equals(fkRoutingCodeSiret)) {
                    throw new AnnuaireException(
                        "Le code de routage fourni n'est pas lié au siret fourni.",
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
                    "Une ligne d'adresse existe déjà pour la combinaison et la période données.",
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
                "Combinaison invalide de siren, siret, suffixe et code de routage.",
                ENTITY_NAME,
                "INVALID_PARAMETER_COMBINATION",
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

    @Override
    public AddressLineDTO update(AddressLineDTO addressLineDTO) {
        this.log.debug("Request to update AddressLine : {}", addressLineDTO);
        AddressLine addressLine = this.addressLineMapper.toEntity(addressLineDTO);
        addressLine = this.addressLineRepository.save(addressLine);
        return this.addressLineMapper.toDto(addressLine);
    }

    @Override
    public Optional<AddressLineDTO> partialUpdate(AddressLineDTO addressLineDTO) {
        this.log.debug("Request to partially update AddressLine : {}", addressLineDTO);

        return this.addressLineRepository.findById(addressLineDTO.getInstanceID())
            .map(existingAddressLine -> {
                this.addressLineMapper.partialUpdate(existingAddressLine, addressLineDTO);

                return existingAddressLine;
            })
            .map(this.addressLineRepository::save)
            .map(this.addressLineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AddressLineDTO> findAll(Pageable pageable) {
        this.log.debug("Request to get all AddressLines");
        return this.addressLineRepository.findAll(pageable).map(this.addressLineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AddressLineDTO> findOne(Long id) {
        this.log.debug("Request to get AddressLine : {}", id);
        return this.addressLineRepository.findById(id).map(this.addressLineMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        this.log.debug("Request to delete AddressLine : {}", id);
        this.addressLineRepository.deleteById(id);
    }

    @Override
    public Optional<AnnuaireDTO> findByIdentifiantAdressage(
        String identifiantAdressage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        return Optional.ofNullable(
            this.addressLineRepository.findByIdentifiantAdressage(identifiantAdressage, dateObservation)
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .orElseThrow(() -> createAddressLineByIdentifiantNotFoundException(identifiantAdressage))
        );
    }

    @Override
    public AnnuaireDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs) {
        if (champs != null && !champs.isEmpty()) {
            return this.addressLineRepository.findByInstanceID(idInstance)
                .map(el -> this.annuaireAddressLineMapper.addressLineToAnnuaireAddressLineDTOWithFields(el, champs))
                .orElseThrow(() -> createAddressLineNotFoundException(idInstance));
        } else {
            return this.addressLineRepository.findByInstanceID(idInstance)
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .orElseThrow(() -> createAddressLineNotFoundException(idInstance));
        }
    }

    public boolean checkEndDate(LocalDate startDate, LocalDate endDate) {
        LocalDate today = LocalDate.now();
        if (startDate.isAfter(today) && endDate.isAfter(today) && endDate.isBefore(startDate)) {
            return false;
        }
        return endDate.isAfter(startDate);
    }

    @Override
    @Transactional
    public AnnuaireAddressLineRequestResponse patchAnnuaireAdresseLine(
        Long idInstance,
        AnnuaireAdressLinePutRequestBody updateBody,
        List<String> rattachements,
        String language
    ) {
        if (updateBody.getDateFinEffet() == null || updateBody.getMatriculePlateforme() == null) {
            throw new AnnuaireException(
                "Les champs 'dateFinEffet' et 'matriculePlateforme' sont obligatoires pour cette opération.",
                ENTITY_NAME,
                "MISSING_MANDATORY_FIELDS_FOR_PATCH",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        this.log.debug("Request to update AddressLine: {}", updateBody);

        AddressLine existingAddressLine = addressLineRepository
            .findByInstanceID(idInstance)
            .orElseThrow(() -> createAddressLineNotFoundException(idInstance));

        if (existingAddressLine.getEffectEndDate() != null) {
            throw new AnnuaireException(
                "La date de fin d'effet est déjà définie et ne peut pas être modifiée.",
                ENTITY_NAME,
                "END_DATE_ALREADY_SET",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (!checkEndDate(existingAddressLine.getEffectBeginDate(), LocalDate.parse(updateBody.getDateFinEffet(), formatter))) {
            throw new AnnuaireException(
                "La nouvelle date de fin d'effet doit être postérieure à la date de début d'effet.",
                ENTITY_NAME,
                "INVALID_END_DATE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (
            existingAddressLine.getEffectBeginDate().isBefore(LocalDate.now()) &&
            !existingAddressLine.getFkAddressLinePlatform().getPlatformMatricule().equals(updateBody.getMatriculePlateforme())
        ) {
            throw new AnnuaireException(
                "Le matricule fourni ne correspond pas à la plateforme enregistrée pour cette ligne d'adresse effective.",
                ENTITY_NAME,
                "INVALID_PLATFORM_MATRICULE",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        PlatformDTO platformDTO = platformService
            .findByMatricule(updateBody.getMatriculePlateforme())
            .orElseThrow(() -> createPlatformNotFoundException(updateBody.getMatriculePlateforme()));
        AnnuaireAddressLineRequestResponse annuaireAddressLineUpdateResponse;
        try {
            if (ppfEnabled) {
                ResponseEntity<AnnuaireAddressLineRequestResponse> updateResponse = ppfInterfaceLigneAnnuaire.updatePatchLigneAnnuaire(
                    language,
                    rattachements,
                    idInstance,
                    updateBody
                );

                if (!updateResponse.getStatusCode().is2xxSuccessful() || updateResponse.getBody() == null) {
                    throw new AnnuaireException(
                        "Réponse infructueuse ou nulle reçue du service PPF lors de la mise à jour de la ligne d'adresse de l'annuaire.",
                        ENTITY_NAME,
                        "PPF_PATCH_FAILED",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireAddressLineUpdateResponse = updateResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);
                annuaireAddressLineUpdateResponse = new AnnuaireAddressLineRequestResponse(
                    randomIdInstance,
                    existingAddressLine.getAddressLineID(),
                    existingAddressLine.getEffectBeginDate().toString()
                );
            }
            AddressLineDTO newAddressLineDTO = addressLineMapper.toDto(existingAddressLine);
            newAddressLineDTO.setEffectEndDate(LocalDate.parse(updateBody.getDateFinEffet(), formatter));
            newAddressLineDTO.setFkAddressLinePlatform(platformDTO);
            newAddressLineDTO.setInstanceID(annuaireAddressLineUpdateResponse.getIdInstance());
            save(newAddressLineDTO);
            addressLineRepository.delete(existingAddressLine);
        } catch (FeignException e) {
            log.error("Feign error while calling PPF API: {}", e.getMessage(), e);
            throw extractDetailsFromFeignException(e);
        } catch (Exception e) {
            log.error("Unexpected error while patching Annuaire Address Line: {}", e.getMessage(), e);
            throw new AnnuaireException(
                "Impossible de mettre à jour la ligne d'adresse de l'annuaire en raison d'une erreur inattendue : " + e.getMessage(),
                ENTITY_NAME,
                "UNEXPECTED_PATCH_ERROR",
                Status.BAD_GATEWAY
            );
        }

        return annuaireAddressLineUpdateResponse;
    }

    @Override
    @Transactional
    public AnnuaireAddressLineRequestResponse putAnnuaireAdresseLine(
        Long idInstance,
        AnnuaireAdressLinePutRequestBody updateBody,
        List<String> rattachements,
        String language
    ) {
        return patchAnnuaireAdresseLine(idInstance, updateBody, rattachements, language);
    }

    @Override
    public Optional<AddressLineDTO> findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
        @Nonnull @SirenNumberConstraint String siren,
        @Nonnull @DateFormatConstraint String dateDebutEffetStr,
        @Nullable String siret,
        @Nullable String identifiantRoutage,
        @Nullable String suffix
    ) {
        validateCombinationConstraints(siren, suffix, siret, identifiantRoutage);

        LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr, formatter);

        return addressLineRepository
            .findBySirenDateDebutEffetSiretIdentiRoutageSuffix(siren, dateDebutEffet, siret, identifiantRoutage, suffix)
            .map(this.addressLineMapper::toDto);
    }

    @Override
    public List<String> getUserRoles() {
        return SecurityContextHolder.getContext()
            .getAuthentication()
            .getAuthorities()
            .stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.toList());
    }

    public AnnuaireException extractDetailsFromFeignException(FeignException e) {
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

    public IAnnuaireResponse searchLigneAnnuaire(SearchLigneAnnuaireRequest request) {
        return ligneAnnuaireRepositoryCustom.searchLigneAnnuaire(request);
    }

    /**
     * Handle Address Line deletion by idInstance AND identifiantAdressage (both deletions are always attempted)
     */
    private void handleAddressLineDeletion(RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO, AddressLineDTO existingAddressLineDTO) {
        final boolean[] deletedByExisting = {false};
        final boolean[] deletedById = {false};
        final boolean[] deletedByIdentifiant = {false};

        // Always try deletion by existing found entity first
        if (existingAddressLineDTO != null) {
            delete(existingAddressLineDTO.getInstanceID());
            log.debug("Deleted Address Line with existing entity ID: {}", existingAddressLineDTO.getInstanceID());
            deletedByExisting[0] = true;
        }

        // Always try deletion by idInstance (independent of existing entity result)
        if (requestFlux14AdresseLigneDTO.getIdInstance() != null) {
            this.addressLineRepository.findById(requestFlux14AdresseLigneDTO.getIdInstance()).ifPresentOrElse(
                existing -> {
                    delete(existing.getInstanceID());
                    log.debug("Deleted Address Line with instance ID: {}", requestFlux14AdresseLigneDTO.getIdInstance());
                    deletedById[0] = true;
                },
                () -> log.debug("Address Line with ID {} not found", requestFlux14AdresseLigneDTO.getIdInstance())
            );
        }

        // Always try deletion by identifiantAdressage (independent of previous results)
        if (requestFlux14AdresseLigneDTO.getInformationsAdressage() != null &&
            requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage() != null) {

            String identifiantAdressage = requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage();
            LocalDate dateDebutEffet = LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(), formatter);

            this.addressLineRepository.findByAddressLineIDAndEffectBeginDate(identifiantAdressage, dateDebutEffet).ifPresentOrElse(
                existing -> {
                    delete(existing.getInstanceID());
                    log.debug("Deleted Address Line with identifiant adressage: {}", identifiantAdressage);
                    deletedByIdentifiant[0] = true;
                },
                () -> log.debug("Address Line with identifiant adressage {} not found", identifiantAdressage)
            );
        }

        if (!deletedByExisting[0] && !deletedById[0] && !deletedByIdentifiant[0]) {
            log.warn("No Address Line found to delete with ID: {} and identifiant adressage: {}",
                requestFlux14AdresseLigneDTO.getIdInstance(),
                requestFlux14AdresseLigneDTO.getInformationsAdressage() != null ?
                    requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage() : null);
        } else {
            log.info("Address Line deletion completed - By existing: {}, By ID: {}, By identifiant: {}",
                deletedByExisting[0], deletedById[0], deletedByIdentifiant[0]);
        }
    }
}
