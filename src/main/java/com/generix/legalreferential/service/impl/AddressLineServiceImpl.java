package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.config.Constants.ORIGIN_INSERT_APP;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.PlatformDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.*;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14PlatformDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.feignClient.Interfaces.PPFInterfaceLigneAnnuaire;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireAddressLineMapper;
import feign.FeignException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.persistence.EntityNotFoundException;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort.Order;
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
    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
    private static final String ENTITY_NAME = "AnnuaireAddressLine";

    private final AddressLineRepository addressLineRepository;

    private final AddressLineMapper addressLineMapper;

    private final AnnuaireAddressLineMapper annuaireAddressLineMapper;

    private PPFService ppfService;

    private final PPFInterfaceLigneAnnuaire ppfInterfaceLigneAnnuaire;

    private SirenService sirenService;

    private SiretService siretService;

    private RoutingCodeService routingCodeService;

    private final ObjectMapper objectMapper;

    private PlatformService platformService;

    @Value("${application.ppf.enabled}")
    private boolean ppfEnabled;

    public AddressLineServiceImpl(
        AddressLineRepository addressLineRepository,
        AddressLineMapper addressLineMapper,
        AnnuaireAddressLineMapper annuaireAddressLineMapper,
        PPFService ppfService,
        PPFInterfaceLigneAnnuaire ppfInterfaceLigneAnnuaire,
        SirenService sirenService,
        SiretService siretService,
        RoutingCodeService routingCodeService,
        ObjectMapper objectMapper,
        PlatformService platformService
    ) {
        this.addressLineRepository = addressLineRepository;
        this.addressLineMapper = addressLineMapper;
        this.annuaireAddressLineMapper = annuaireAddressLineMapper;
        this.ppfService = ppfService;
        this.ppfInterfaceLigneAnnuaire = ppfInterfaceLigneAnnuaire;
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.routingCodeService = routingCodeService;
        this.objectMapper = objectMapper;
        this.platformService = platformService;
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
        Optional<AddressLine> annuaireAddressLine = addressLineRepository.findById(idInstance);
        if (!annuaireAddressLine.isPresent()) {
            throw new EntityNotFoundException("Annuaire Adresse Line not found for id-instance: " + idInstance);
        }
        if (
            annuaireAddressLine.get().getEffectBeginDate().isBefore(LocalDate.now()) ||
            annuaireAddressLine.get().getEffectBeginDate().isEqual(LocalDate.now())
        ) {
            throw new AnnuaireException(
                "Impossible de supprimer une ligne d'adresse déjà commencée",
                ENTITY_NAME,
                "Suppression_impossible",
                Status.BAD_REQUEST
            );
        }
        try {
            if (ppfEnabled) {
                ResponseEntity<Void> response = ppfInterfaceLigneAnnuaire.deleteAnnuaireAddresseLine(language, null, idInstance);
                if (!response.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Failed to delete Annuaire Address Line via PPF service",
                        ENTITY_NAME,
                        "errorDelete",
                        Status.valueOf(response.getStatusCode().value())
                    );
                }
                addressLineRepository.delete(annuaireAddressLine.get());
            } else {
                addressLineRepository.delete(annuaireAddressLine.get());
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

    @Transactional
    @Override
    public AnnuaireAddressLineRequestResponse createAnnuaireAddresseLine(
        AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody,
        List<String> rattachements,
        String language
    ) {
        this.log.debug("Request to create AddressLine : {}", annuaireAdressLineRequestBody);
        try {
            AnnuaireAddressLineRequestResponse annuaireAddressLineRequestResponse = null;
            if (ppfEnabled) {
                ResponseEntity<AnnuaireAddressLineRequestResponse> ppfResponse = ppfInterfaceLigneAnnuaire.createLigneAnnuaire(
                    language,
                    rattachements,
                    annuaireAdressLineRequestBody
                );
                if (!ppfResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null response from PPF service when creating Annuaire Address Line",
                        ENTITY_NAME,
                        "nullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireAddressLineRequestResponse = ppfResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);

                annuaireAddressLineRequestResponse =
                    new AnnuaireAddressLineRequestResponse(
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
                "Unable to create Annuaire Address Line due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }
    }
    public void checkExisitingAdressLineWithInstanceID(RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO){
        Optional<AddressLineDTO> existingAddressLineDTO = this.findOne(requestFlux14AdresseLigneDTO.getIdInstance());
        if(existingAddressLineDTO.isPresent() &&
            !existingAddressLineDTO.get().getAddressLineID().equals(requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage())
        &&!existingAddressLineDTO.get().getEffectBeginDate().equals(
            LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(), formatter))
        ){
            throw new AnnuaireException("Instance id est déja lié a une autre ligne adressage",
                ENTITY_NAME,
                "AdressLigneAlreadyExists",
                Status.UNPROCESSABLE_ENTITY);

        }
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
            Boolean.FALSE
        );
        //check if effective end date is in range

        if (!isDateRangeValid(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(),
            requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateFinEffet(),
            requestFlux14AdresseLigneDTO.getPeriodeEffet().getDatefinEffective())) {
            throw new AnnuaireException(
                "La date de fin effective doit être comprise entre la date de début et la date de fin d'effet.",
                ENTITY_NAME,
                "dateFinEffetiveOutOfRange",
                Status.UNPROCESSABLE_ENTITY
            );
        }


        checkExisitingAdressLineWithInstanceID(requestFlux14AdresseLigneDTO);
        LocalDate adressLineBeginDate = LocalDate.parse(requestFlux14AdresseLigneDTO.getPeriodeEffet().getDateDebutEffet(), formatter);
        Optional<AddressLineDTO> exisitingAddressLineDTO =
            this.addressLineRepository.findByAddressLineIDAndEffectBeginDate(
                    requestFlux14AdresseLigneDTO.getInformationsAdressage().getIdentifiantAdressage(),
                    adressLineBeginDate
                )
                .map(this.addressLineMapper::toDto);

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
                if (exisitingAddressLineDTO.isPresent()) {
                    delete(exisitingAddressLineDTO.get().getInstanceID());
                }
                save(addressLineDTO);
                return addressLineDTO;
            case S:
                if (exisitingAddressLineDTO.isPresent()) {
                    delete(exisitingAddressLineDTO.get().getInstanceID());
                    return null;
                } else {
                    Optional<AddressLine> adresseLineWithID =
                        this.addressLineRepository.findById(requestFlux14AdresseLigneDTO.getIdInstance());
                    if (adresseLineWithID.isPresent()) {
                        delete(addressLineDTO.getInstanceID());
                    }
                    throw new AnnuaireException("NOT FOUND", ENTITY_NAME, "notfound", Status.NOT_FOUND);
                }
            default:
                throw new AnnuaireException("Invalid Motif", ENTITY_NAME, "invalidmotif", Status.UNPROCESSABLE_ENTITY);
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
        Boolean requestToAdd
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
        if (!isDateRangeValid(dateDebutEffet, dateFinEffet , null)) {
            throw new AnnuaireException(
                "la période d'effet doit vérifier cette condition : Aujourd'hui <= dateDebutEffet < dateFinEffet.",
                ENTITY_NAME,
                "dateDebutGreaterorEqualsThenToday",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // 8. check siren and actif  in DB
        SirenDTO siren = sirenService
            .findLatestActiveSiren(sirenValue)
            .orElseThrow(() -> new AnnuaireException("siren non trouvé", ENTITY_NAME, "sirenNotFound", Status.BAD_REQUEST));

        // 9. check matricule platform  in DB
        platformService
            .findByMatricule(matriculePlateforme)
            .orElseThrow(() ->
                new AnnuaireException("matriculePlatforme non trouvé", ENTITY_NAME, "MatriculePlateforme", Status.UNPROCESSABLE_ENTITY)
            );

        // 10. check siret in DB
        if (siretValue != null && !siretValue.isEmpty()) {
            // 10.1. check siret exist and actif in DB
            SiretDTO siretDTO = siretService
                .findLatestActiveSiret(siretValue)
                .orElseThrow(() -> new AnnuaireException("SIRET non trouvé", ENTITY_NAME, "siret", Status.UNPROCESSABLE_ENTITY));

            // 10.2. check siret well related to siren in DB
            if (!siren.getInstanceID().equals(siretDTO.getFkSiretSiren().getInstanceID())) {
                throw new AnnuaireException("Le SIRET n'est pas lié au SIREN", ENTITY_NAME, "sirenRelation", Status.UNPROCESSABLE_ENTITY);
            }

            // 10.3. check routingCode if exist and well related to siret in DB
            if (routingCodeValue != null && !routingCodeValue.isEmpty()) {
                Long fkRoutingCodeSiret = routingCodeService
                    .findByRoutingCodeID(routingCodeValue)
                    .orElseThrow(() ->
                        new AnnuaireException("Code de routage non trouvé", ENTITY_NAME, "routingCode", Status.UNPROCESSABLE_ENTITY)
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
        if (dateDebutEffetStr != null && !dateDebutEffetStr.isEmpty() &&
            dateFinEffetStr != null && !dateFinEffetStr.isEmpty()) {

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
            Objects.isNull(endDate) ? null : LocalDate.parse(endDate, formatter),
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

    /**
     * Search by Criteria
     *
     * @param addressLineRequest
     * @return
     */
    @Override
    public AnnuaireAddressLineResponse searchByCriteria(AnnuaireAddressLineRequest addressLineRequest) {
        boolean searchInTableSiren = searchInTableSiren(addressLineRequest);
        boolean searchInTableSiret = searchInTableSiret(addressLineRequest);
        boolean searchInTableRoutingCode = searchInTableRoutingCode(addressLineRequest);
        boolean searchInTablePlatform = searchInTablePlatform(addressLineRequest);
        AnnuaireAddressLineResponse result = new AnnuaireAddressLineResponse();
        if (!searchInTableSiren && !searchInTableSiret && !searchInTableRoutingCode && !searchInTablePlatform) {
            result = getListByOnlyAddressLineFields(result, addressLineRequest);
        } else {
            result = getListByAllFilters(result, addressLineRequest);
        }

        return result;
    }

    @Override
    public Optional<AnnuaireAddressLineDTO> findByIdentifiantAdressage(
        String identifiantAdressage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        return this.addressLineRepository.findByIdentifiantAdressage(identifiantAdressage, dateObservation)
            .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO);
    }

    @Override
    public AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs) {
        if (champs != null && !champs.isEmpty()) {
            return this.addressLineRepository.findByInstanceID(idInstance)
                .map(el -> this.annuaireAddressLineMapper.addressLineToAnnuaireAddressLineDTOWithFields(el, champs))
                .orElseThrow(() -> new EntityNotFoundException("Address line not found"));
        } else {
            return this.addressLineRepository.findByInstanceID(idInstance)
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .orElseThrow(() -> new EntityNotFoundException("Address line not found"));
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
        // 1. check date fin and matricule platforme are not null in dto
        if (updateBody.getDateFinEffet() == null || updateBody.getMatriculePlateforme() == null) {
            throw new AnnuaireException(
                "Date fin d'effect et matricule Platforme sont obligatoire",
                ENTITY_NAME,
                "missingDateInformationAnnuaire",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        this.log.debug("Request to update AddressLine: {}", updateBody);
        // 2. check address line exist in DB
        AddressLine existingAddressLine = addressLineRepository
            .findByInstanceID(idInstance)
            .orElseThrow(() -> new EntityNotFoundException("Address line not found"));
        // 3. cannot update address line dateFin when is already exist
        if (existingAddressLine.getEffectEndDate() != null) {
            throw new AnnuaireException(
                "La date de fin est déjà définie et ne peut pas être modifiée.",
                ENTITY_NAME,
                "endDateCanNotBeModified",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        if (!checkEndDate(existingAddressLine.getEffectBeginDate(), LocalDate.parse(updateBody.getDateFinEffet(), formatter))) {
            throw new AnnuaireException(
                "La date de fin doit être supérieure à la date de début.",
                ENTITY_NAME,
                "endDateCanNotBeModified",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (
            existingAddressLine.getEffectBeginDate().isBefore(LocalDate.now()) &&
            !existingAddressLine.getFkAddressLinePlatform().getPlatformMatricule().equals(updateBody.getMatriculePlateforme())
        ) {
            throw new AnnuaireException(
                "Le matricule ne correspond pas à la plateforme enregistrée.",
                ENTITY_NAME,
                "wrongmatricule",
                Status.UNPROCESSABLE_ENTITY
            );
        }
        PlatformDTO platformDTO = platformService
            .findByMatricule(updateBody.getMatriculePlateforme())
            .orElseThrow(() ->
                new AnnuaireException("matriculePlatforme non trouvé", ENTITY_NAME, "MatriculePlateforme", Status.UNPROCESSABLE_ENTITY)
            );
        AnnuaireAddressLineRequestResponse annuaireAddressLineUpdateResponse;
        try {
            if (ppfEnabled) {
                ResponseEntity<AnnuaireAddressLineRequestResponse> UpdateResponse = ppfInterfaceLigneAnnuaire.updatePatchLigneAnnuaire(
                    language,
                    rattachements,
                    idInstance,
                    updateBody
                );

                if (!UpdateResponse.getStatusCode().is2xxSuccessful()) {
                    throw new AnnuaireException(
                        "Received a null response from PPF service when patching Annuaire Address Line",
                        ENTITY_NAME,
                        "nullResponse",
                        Status.BAD_GATEWAY
                    );
                }
                annuaireAddressLineUpdateResponse = UpdateResponse.getBody();
            } else {
                long randomIdInstance = ThreadLocalRandom.current().nextLong(1000, 10000000);
                annuaireAddressLineUpdateResponse =
                    new AnnuaireAddressLineRequestResponse(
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
                "Unable to patch Annuaire Address Line due to an unexpected error",
                ENTITY_NAME,
                "serviceError",
                Status.BAD_GATEWAY
            );
        }

        return annuaireAddressLineUpdateResponse;
    }

    /**
     * Finds an {@link AddressLineDTO} by the provided criteria including Siren, effect begin date, Siret, routing identifier,
     * and address suffix. The method delegates the search to the repository and then maps the result to a DTO.
     *
     * @param siren The Siren number associated with the address line. This value must not be null and should be a valid Siren number.
     * @param dateDebutEffetStr The effect begin date of the address line. This value must not be null and should follow the required date format.
     * @param siret The Siret number associated with the address line (optional).
     * @param identifiantRoutage The routing code identifier associated with the address line (optional).
     * @param suffix The suffix of the address line (optional).
     * @return The corresponding {@link Optional<AddressLineDTO>} if a matching address line is found, or null if no matching address line is found.
     */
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
        return  SecurityContextHolder.getContext().getAuthentication()
            .getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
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

    private AnnuaireAddressLineResponse getListByAllFilters(
        AnnuaireAddressLineResponse result,
        AnnuaireAddressLineRequest addressLineRequest
    ) {
        AnnuaireAddressLineRequestFiltresDTO addressLineRequestFiltresDTO = addressLineRequest.getFiltres();

        Pageable pageable = null;
        int pageNumber = addressLineRequest.getIgnorer().intValue() / addressLineRequest.getLimite().intValue();
        int elementsToRetrieve =
            addressLineRequest.getLimite().intValue() +
            (addressLineRequest.getIgnorer().intValue() % addressLineRequest.getLimite().intValue());
        int elementIndexInPage = addressLineRequest.getIgnorer().intValue() % addressLineRequest.getLimite().intValue();
        if (ObjectUtils.isEmpty(addressLineRequest.getTris())) {
            pageable = PageRequest.of(pageNumber, elementsToRetrieve, Sort.Direction.DESC, getFiledColumnName(RequestTrisChamp.idInstance));
        } else {
            List<Order> orders = elaborateListOrder(addressLineRequest.getTris());
            Sort sort = Sort.by(orders);
            pageable = PageRequest.of(pageNumber, elementsToRetrieve, sort);
        }

        List<Long> idsList =
            this.addressLineRepository.findAllIdsByAllFilters(
                    addressSuffixeEmptyFilter(addressLineRequestFiltresDTO),
                    addressSuffixeOperatorFilter(addressLineRequestFiltresDTO),
                    addressSuffixeValueFilter(addressLineRequestFiltresDTO),
                    platformTypeEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformTypeOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformTypeValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformIdEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformIdOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformIdValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCompanyNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCompanyNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCompanyNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCommercialNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCommercialNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCommercialNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    codeRoutageLibelleEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLibelleOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLibelleValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageIdentEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageIdentOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageIdentValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageAdrEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageAdrOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageAdrValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutagePostCodeEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutagePostCodeOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutagePostCodeValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLocaliteEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLocaliteOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLocaliteValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageCodePaysEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageCodePaysOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageCodePaysValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    etablissementSiretEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementSiretOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementSiretValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementDenomEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementDenomOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementDenomValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementAdrEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementAdrOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementAdrValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementPostCodeEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementPostCodeOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementPostCodeValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementLocaliteEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementLocaliteOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementLocaliteValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementCodePaysEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementeCodePaysOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementCodePaysValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    uniteLegaleSirenEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleSirenOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleSirenValueFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleTypeEntiteEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleTypeEntiteOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleTypeEntiteValueFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    pageable
                );
        result.setResultats(
            this.addressLineRepository.findAllById(idsList.subList(elementIndexInPage, idsList.size()))
                .stream()
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .collect(Collectors.toList())
        );

        result.setNombre_total_resultats(getTotalSize(addressLineRequestFiltresDTO));
        return result;
    }

    private String addressSuffixeValueFilter(AnnuaireAddressLineRequestFiltresDTO annuaireAddressLineRequestFiltresDTO) {
        return (
                !addressSuffixeEmptyFilter(annuaireAddressLineRequestFiltresDTO) &&
                FilterRequestOperator.strict.equals(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
            )
            ? annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()
            : !addressSuffixeEmptyFilter(annuaireAddressLineRequestFiltresDTO)
                ? addPercentForLike(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getValeur())
                : "";
    }

    private boolean addressSuffixeOperatorFilter(AnnuaireAddressLineRequestFiltresDTO annuaireAddressLineRequestFiltresDTO) {
        return (
            !addressSuffixeEmptyFilter(annuaireAddressLineRequestFiltresDTO) &&
            FilterRequestOperator.strict.equals(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
        );
    }

    private boolean addressSuffixeEmptyFilter(AnnuaireAddressLineRequestFiltresDTO annuaireAddressLineRequestFiltresDTO) {
        return ObjectUtils.isEmpty(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage());
    }

    private Long getTotalSize(AnnuaireAddressLineRequestFiltresDTO addressLineRequestFiltresDTO) {
        return this.addressLineRepository.findAllIdsByAllFiltersCount(
                addressSuffixeEmptyFilter(addressLineRequestFiltresDTO),
                addressSuffixeOperatorFilter(addressLineRequestFiltresDTO),
                addressSuffixeValueFilter(addressLineRequestFiltresDTO),
                platformTypeEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformTypeOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformTypeValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformIdEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformIdOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformIdValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCompanyNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCompanyNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCompanyNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCommercialNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCommercialNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCommercialNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                codeRoutageLibelleEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLibelleOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLibelleValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageIdentEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageIdentOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageIdentValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageAdrEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageAdrOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageAdrValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutagePostCodeEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutagePostCodeOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutagePostCodeValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLocaliteEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLocaliteOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLocaliteValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageCodePaysEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageCodePaysOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageCodePaysValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                etablissementSiretEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementSiretOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementSiretValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementDenomEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementDenomOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementDenomValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementAdrEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementAdrOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementAdrValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementPostCodeEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementPostCodeOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementPostCodeValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementLocaliteEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementLocaliteOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementLocaliteValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementCodePaysEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementeCodePaysOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementCodePaysValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                uniteLegaleSirenEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleSirenOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleSirenValueFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleTypeEntiteEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleTypeEntiteOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleTypeEntiteValueFilter(addressLineRequestFiltresDTO.getUniteLegale())
            );
    }

    private List<Order> elaborateListOrder(List<RequestTrisDTO> tris) {
        return tris
            .stream()
            .map(el -> new Order(getDirection(el.getOrdre()), getFiledColumnName(el.getChamp())))
            .collect(Collectors.toList());
    }

    private String getFiledColumnName(RequestTrisChamp requestTrisChamp) {
        if (RequestTrisChamp.idInstance.equals(requestTrisChamp)) {
            return "instance_id";
        } else if (RequestTrisChamp.dateDebutEffet.equals(requestTrisChamp)) {
            return "effect_begin_date";
        } else if (RequestTrisChamp.dateFinEffet.equals(requestTrisChamp)) {
            return "effect_end_date";
        } else if (RequestTrisChamp.suffixeAdressage.equals(requestTrisChamp)) {
            return "address_suffix";
        } else if (RequestTrisChamp.identifiantAdressage.equals(requestTrisChamp)) {
            return "address_line_id";
        } else {
            return "instance_id";
        }
    }

    private Direction getDirection(RequestTrisOrdre requestTrisOrdre) {
        return RequestTrisOrdre.ascendant.equals(requestTrisOrdre) ? Direction.ASC : Direction.DESC;
    }

    private String uniteLegaleTypeEntiteValueFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return (
                uniteLegaleTypeEntiteEmptyFilter(filterUniteLegaleRequestDTO) ||
                ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getTypeEntiteSiren())
            )
            ? ""
            : uniteLegaleTypeEntiteOperatorFilter(filterUniteLegaleRequestDTO)
                ? filterUniteLegaleRequestDTO.getTypeEntiteSiren().getValeur()
                : addPercentForLike(filterUniteLegaleRequestDTO.getTypeEntiteSiren().getValeur());
    }

    private boolean uniteLegaleTypeEntiteOperatorFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return (
            !uniteLegaleTypeEntiteEmptyFilter(filterUniteLegaleRequestDTO) &&
            !ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getTypeEntiteSiren()) &&
            FilterRequestOperator.strict.equals(filterUniteLegaleRequestDTO.getTypeEntiteSiren().getOp())
        );
    }

    private boolean uniteLegaleTypeEntiteEmptyFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return ObjectUtils.isEmpty(filterUniteLegaleRequestDTO) || ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getTypeEntiteSiren());
    }

    private String uniteLegaleSirenValueFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return uniteLegaleSirenEmptyFilter(filterUniteLegaleRequestDTO) || ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getSiren())
            ? ""
            : uniteLegaleSirenOperatorFilter(filterUniteLegaleRequestDTO)
                ? filterUniteLegaleRequestDTO.getSiren().getValeur()
                : addPercentForLike(filterUniteLegaleRequestDTO.getSiren().getValeur());
    }

    private boolean uniteLegaleSirenOperatorFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return (
            !uniteLegaleSirenEmptyFilter(filterUniteLegaleRequestDTO) &&
            !ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getSiren()) &&
            FilterRequestOperator.strict.equals(filterUniteLegaleRequestDTO.getSiren().getOp())
        );
    }

    private boolean uniteLegaleSirenEmptyFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return ObjectUtils.isEmpty(filterUniteLegaleRequestDTO) || ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getSiren());
    }

    private String etablissementCodePaysValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementCodePaysEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret())
            )
            ? ""
            : etablissementeCodePaysOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret().getValeur());
    }

    private boolean etablissementeCodePaysOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementCodePaysEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret().getOp())
        );
    }

    private boolean etablissementCodePaysEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret())
        );
    }

    private String etablissementLocaliteValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementLocaliteEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret())
            )
            ? ""
            : etablissementLocaliteOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret().getValeur());
    }

    private boolean etablissementLocaliteOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementLocaliteEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret().getOp())
        );
    }

    private boolean etablissementLocaliteEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret())
        );
    }

    private String etablissementPostCodeValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementPostCodeEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret())
            )
            ? ""
            : etablissementPostCodeOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret().getValeur());
    }

    private boolean etablissementPostCodeOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementPostCodeEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret().getOp())
        );
    }

    private boolean etablissementPostCodeEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret())
        );
    }

    private String etablissementAdrValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementAdrEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret())
            )
            ? ""
            : etablissementAdrOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret().getValeur());
    }

    private boolean etablissementAdrOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementAdrEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret().getOp())
        );
    }

    private boolean etablissementAdrEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret())
        );
    }

    private String etablissementDenomValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementDenomEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getDenominationSiret())
            )
            ? ""
            : etablissementDenomOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getDenominationSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getDenominationSiret().getValeur());
    }

    private boolean etablissementDenomOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementDenomEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getDenominationSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getDenominationSiret().getOp())
        );
    }

    private boolean etablissementDenomEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) || ObjectUtils.isEmpty(filterEtablissementRequestDTO.getDenominationSiret())
        );
    }

    private String etablissementSiretValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return etablissementSiretEmptyFilter(filterEtablissementRequestDTO) || ObjectUtils.isEmpty(filterEtablissementRequestDTO.getSiret())
            ? ""
            : etablissementSiretOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getSiret().getValeur());
    }

    private boolean etablissementSiretOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementSiretEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getSiret().getOp())
        );
    }

    private boolean etablissementSiretEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return ObjectUtils.isEmpty(filterEtablissementRequestDTO) || ObjectUtils.isEmpty(filterEtablissementRequestDTO.getSiret());
    }

    private String codeRoutageCodePaysValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageCodePaysEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage())
            )
            ? ""
            : codeRoutageCodePaysOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage().getValeur());
    }

    private boolean codeRoutageCodePaysOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageCodePaysEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageCodePaysEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage())
        );
    }

    private String codeRoutageLocaliteValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageLocaliteEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage())
            )
            ? ""
            : codeRoutageLocaliteOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage().getValeur());
    }

    private boolean codeRoutageLocaliteOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageLocaliteEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageLocaliteEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage())
        );
    }

    private String codeRoutagePostCodeValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutagePostCodeEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage())
            )
            ? ""
            : codeRoutagePostCodeOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage().getValeur());
    }

    private boolean codeRoutagePostCodeOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutagePostCodeEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage().getOp())
        );
    }

    private boolean codeRoutagePostCodeEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage())
        );
    }

    private String codeRoutageAdrValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageAdrEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage())
            )
            ? ""
            : codeRoutageAdrOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage().getValeur());
    }

    private boolean codeRoutageAdrOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageAdrEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageAdrEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage())
        );
    }

    private String codeRoutageIdentValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageIdentEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getIdentifiantRoutage())
            )
            ? ""
            : codeRoutageIdentOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getIdentifiantRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getIdentifiantRoutage().getValeur());
    }

    private boolean codeRoutageIdentOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageIdentEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getIdentifiantRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getIdentifiantRoutage().getOp())
        );
    }

    private boolean codeRoutageIdentEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) || ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getIdentifiantRoutage());
    }

    private String codeRoutageLibelleValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageLibelleEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getLibelleCodeRoutage())
            )
            ? ""
            : codeRoutageLibelleOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getLibelleCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getLibelleCodeRoutage().getValeur());
    }

    private boolean codeRoutageLibelleOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageLibelleEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getLibelleCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getLibelleCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageLibelleEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) || ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getLibelleCodeRoutage());
    }

    private String platformCommercialNameValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
                platformTypeEmptyFilter(filterPlateformeRequestDTO) ||
                ObjectUtils.isEmpty(filterPlateformeRequestDTO.getNomCommercialPlateforme())
            )
            ? ""
            : platformCommercialNameOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getNomCommercialPlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getNomCommercialPlateforme().getValeur());
    }

    private boolean platformCommercialNameOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getNomCommercialPlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getNomCommercialPlateforme().getOp())
        );
    }

    private boolean platformCommercialNameEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getNomCommercialPlateforme())
        );
    }

    private String platformCompanyNameValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
                platformTypeEmptyFilter(filterPlateformeRequestDTO) ||
                ObjectUtils.isEmpty(filterPlateformeRequestDTO.getRaisonSocialePlateforme())
            )
            ? ""
            : platformCompanyNameOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getRaisonSocialePlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getRaisonSocialePlateforme().getValeur());
    }

    private boolean platformCompanyNameOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getRaisonSocialePlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getRaisonSocialePlateforme().getOp())
        );
    }

    private boolean platformCompanyNameEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getRaisonSocialePlateforme())
        );
    }

    private String platformIdValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
                platformTypeEmptyFilter(filterPlateformeRequestDTO) ||
                ObjectUtils.isEmpty(filterPlateformeRequestDTO.getMatriculePlateforme())
            )
            ? ""
            : platformIdOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getMatriculePlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getMatriculePlateforme().getValeur());
    }

    private boolean platformIdOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getMatriculePlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getMatriculePlateforme().getOp())
        );
    }

    private boolean platformIdEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getMatriculePlateforme());
    }

    private String platformTypeValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return platformTypeEmptyFilter(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getTypePlateforme())
            ? ""
            : platformTypeOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getTypePlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getTypePlateforme().getValeur());
    }

    private boolean platformTypeOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getTypePlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getTypePlateforme().getOp())
        );
    }

    private boolean platformTypeEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getTypePlateforme());
    }

    private AnnuaireAddressLineResponse getListByOnlyAddressLineFields(
        AnnuaireAddressLineResponse result,
        AnnuaireAddressLineRequest addressLineRequest
    ) {
        AnnuaireAddressLineRequestFiltresDTO addressLineRequestFiltresDTO = addressLineRequest.getFiltres();

        result.setResultats(
            this.addressLineRepository.findAllById(
                    this.addressLineRepository.findAllIdByJustFields(
                            ObjectUtils.isEmpty(addressLineRequestFiltresDTO.getSuffixeAdressage()),
                            FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp()),
                            FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
                                ? addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()
                                : addPercentForLike(addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()),
                            addressLineRequest.getLimite(),
                            addressLineRequest.getIgnorer()
                        )
                )
                .stream()
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .collect(Collectors.toList())
        );
        Long total =
            this.addressLineRepository.findAllIdByJustFieldsCount(
                    ObjectUtils.isEmpty(addressLineRequestFiltresDTO.getSuffixeAdressage()),
                    FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp()),
                    FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
                        ? addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()
                        : addPercentForLike(addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur())
                );
        result.setNombre_total_resultats(total != null ? total : 0);
        return result;
    }

    private boolean searchInTablePlatform(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getTypePlateforme()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getMatriculePlateforme()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getRaisonSocialePlateforme()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getNomCommercialPlateforme())
            )
        );
    }

    private boolean searchInTableRoutingCode(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getLibelleCodeRoutage()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getIdentifiantRoutage()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage()) &&
                (
                    !ObjectUtils.isEmpty(
                        addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getLignesAdresseCodeRoutage()
                    ) ||
                    !ObjectUtils.isEmpty(
                        addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getCodePostalCodeRoutage()
                    ) ||
                    !ObjectUtils.isEmpty(
                        addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getLocaliteCodeRoutage()
                    ) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getCodePaysCodeRoutage())
                )
            )
        );
    }

    private boolean searchInTableSiret(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getSiret()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getDenominationSiret()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret()) &&
                (
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getLignesAdresseSiret()) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getCodePaysSiret()) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getLocaliteSiret()) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getCodePaysSiret())
                )
            )
        );
    }

    private boolean searchInTableSiren(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getUniteLegale()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getUniteLegale().getSiren()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getUniteLegale().getTypeEntiteSiren())
            )
        );
    }

    private String addPercentForLike(String value) {
        if (ObjectUtils.isEmpty(value)) {
            return value;
        } else {
            return "%" + value + "%";
        }
    }


    public SearchAnnuaireAddressLineResponse searchLigneAnnuaire(SearchLigneAnnuaireRequest request) {
        return addressLineRepository.searchLigneAnnuaire(request);
    }


}
