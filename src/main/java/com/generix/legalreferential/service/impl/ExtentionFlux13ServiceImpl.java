package com.generix.legalreferential.service.impl;

import static java.lang.String.format;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.config.SftpServiceConfiguration;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.RequestStatus;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.flux13.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import com.generix.legalreferential.service.mapper.flux13.AnnuaireActualisationDtoXmlMapper;
import com.generix.legalreferential.service.mapper.flux13.DemandeResponseDtoMapper;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.sql.rowset.serial.SerialBlob;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing {@link AddressLine}.
 */
@Service
@Transactional
public class ExtentionFlux13ServiceImpl implements ExtentionFlux13Service {

    @Value("${application.code}")
    private String applicationCode;

    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    private final Logger log = LoggerFactory.getLogger(ExtentionFlux13ServiceImpl.class);

    private final TrackingService trackingService;

    private final SftpServiceConfiguration sftpServiceConfiguration;

    private final ValidatorService validatorService;

    private final AddressLineService addressLineService;

    private final SirenService sirenService;

    private final SiretService siretService;

    private final RoutingCodeService routingCodeService;

    private final DemandeResponseDtoMapper demandeResponseDtoMapper;

    private static final String FILE_NAME_PATH = "flux13_%s_%s_%s.xml";

    ExtentionFlux13ServiceImpl(
        TrackingService trackingService,
        SftpServiceConfiguration sftpServiceConfiguration,
        ValidatorService validatorService,
        AddressLineService addressLineService,
        SirenService sirenService,
        SiretService siretService,
        RoutingCodeService routingCodeService,
        DemandeResponseDtoMapper demandeResponseDtoMapper
    ) {
        this.trackingService = trackingService;
        this.sftpServiceConfiguration = sftpServiceConfiguration;
        this.validatorService = validatorService;
        this.addressLineService = addressLineService;
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.routingCodeService = routingCodeService;
        this.demandeResponseDtoMapper = demandeResponseDtoMapper;
    }

    /**
     * Processes the actualization request for the list of RoutingCode and LigneAnnuaire.
     * <p>
     * This method performs the following steps:
     * <ol>
     *   <li>Validates the provided {@link AnnuaireActualisationRequestDTO}.</li>
     *   <li>Saves the request payload into the tracking system with a PENDING status.</li>
     *   <li>Generates an XML file (Flux 13 format) from the request JSON.</li>
     *   <li>Transfers the generated XML file to the designated SFTP repository.</li>
     * </ol>
     * If any step fails, appropriate exceptions are thrown to indicate the error.
     * </p>
     *
     * @param annuaireActualisationRequestDTO the request DTO containing the directory update details.
     * @param sirenDemandeur                  the SIREN of the requesting entity.
     * @return {@link AnnuaireActualisationServiceResponseDTO} containing tracking details and file path.
     * @throws Exception if validation, file generation, or file transfer fails.
     */
    @Override
    public AnnuaireActualisationServiceResponseDTO actualisationAnnuaire(
        AnnuaireActualisationRequestDTO annuaireActualisationRequestDTO,
        String sirenDemandeur
    ) throws Exception {
        validateAnnuaireActualisationRequestDTO(annuaireActualisationRequestDTO);

        // 1. save request
        LocalDateTime currentDate = LocalDateTime.now();
        String jsonPayload = new ObjectMapper().writeValueAsString(annuaireActualisationRequestDTO);
        Blob requestContent = new SerialBlob(jsonPayload.getBytes(StandardCharsets.UTF_8));
        TrackingDTO trackingDTO = new TrackingDTO(currentDate, sirenDemandeur, requestContent, RequestStatus.PENDING);
        trackingDTO = trackingService.save(trackingDTO);
        if (trackingDTO == null) {
            throw new AnnuaireException(Status.INTERNAL_SERVER_ERROR, "Unable to create Tracking Request due to an unexpected error");
        }

        // 2. create flux 13 xml file
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String fileName = format(FILE_NAME_PATH, trackingDTO.getRequestId(), currentDate.format(formatter), applicationCode);

        File xmlFile = convertJsonToXmlFile(annuaireActualisationRequestDTO, fileName);

        if (!xmlFile.exists()) {
            throw new IOException("Failed to generate XML File: " + fileName);
        }

        // 2. trasfert flux 13 xml file to depot
        String fileAbsolutePath = sftpServiceConfiguration.transferFile(xmlFile);

        return new AnnuaireActualisationServiceResponseDTO(trackingDTO, fileAbsolutePath);
    }

    /**
     * Updates the status of a tracking request based on the provided request ID and status update data.
     *
     * @param trackingRequestId              the unique identifier of the tracking request (UUID as a String)
     * @param updateStatusRequestDTO the data transfer object containing the new status and optional comment
     * @throws AnnuaireException if no request exists with the given {@code idRequete}
     */
    @Override
    public void updateStatus(UUID trackingRequestId, UpdateStatusRequestDTO updateStatusRequestDTO) {
        Optional<TrackingDTO> trackingDTOOptional = trackingService.findOne(trackingRequestId);
        if (trackingDTOOptional.isEmpty()) {
            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                "In n'existe pas de requête avec cette idRequete: " + trackingRequestId,
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        TrackingDTO trackingDTO = trackingDTOOptional.get();

        trackingDTO.setRequestStatus(updateStatusRequestDTO.getStatus());
        trackingDTO.setComment(updateStatusRequestDTO.getRaison());

        trackingDTO = trackingService.save(trackingDTO);
        if (trackingDTO == null) {
            throw new AnnuaireException(
                Status.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                Status.INTERNAL_SERVER_ERROR,
                "Il y'a un problème lors de la maj de la requête avec idRequete: " + trackingRequestId,
                ErrorConstants.DEFAULT_TYPE
            );
        }
    }

    /**
     * Retrieves a list of DemandeResponseDTO objects based on the given SIREN number
     * and a date range. It first validates if the provided SIREN exists, then fetches
     * tracking records within the specified date range, and finally maps them to DemandeResponseDTO.
     *
     * @param siren The SIREN number of the requester.
     * @param dateDebutStr      The start date of the search range format (yyyy-MM-dd).
     * @param dateFinStr        The end date of the search range in format (yyyy-MM-dd).
     * @return A list of DemandeResponseDTO objects that match the given SIREN and date range.
     * @throws AnnuaireException If the provided SIREN does not exist.
     */
    @Override
    public List<DemandeResponseDTO> getBySirenAndDatesRange(String siren, String dateDebutStr, String dateFinStr) {
        Optional<SirenDTO> sirenDTOOptional = sirenService.findBySiren(siren);
        if (sirenDTOOptional.isEmpty()) {
            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                "In n'existe pas de siren avec le numéro de Siren indiqué: " + siren,
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        LocalDateTime startDate = LocalDate.parse(dateDebutStr, dateTimeFormatter).atTime(LocalTime.MIN);
        LocalDateTime endDate = LocalDate.parse(dateFinStr, dateTimeFormatter).atTime(LocalTime.MAX);

        List<TrackingDTO> trackingDTOList = trackingService.findBySirenAndRequestDateBetween(siren, startDate, endDate);

        return demandeResponseDtoMapper.toDemandeResponseDTOList(trackingDTOList);
    }

    //    /**
    //     * Retrieves a list of DemandeResponseDTO objects based on the given SIREN number
    //     * and a date range. It first validates if the provided SIREN exists, then fetches
    //     * tracking records within the specified date range, and finally maps them to DemandeResponseDTO.
    //     *
    //     * @param siren The SIREN number of the requester.
    //     * @param dateDebut      The start date of the search range in ISO-8601 format (yyyy-MM-dd'T'HH:mm:ss).
    //     * @param dateFin        The end date of the search range in ISO-8601 format (yyyy-MM-dd'T'HH:mm:ss).
    //     * @return A list of DemandeResponseDTO objects that match the given SIREN and date range.
    //     * @throws AnnuaireException If the provided SIREN does not exist.
    //     */
    //    @Override
    //    public DemandeResponseDTO getBySirenAndDatesRange(String siren, String dateDebut, String dateFin) {
    //        Optional<SirenDTO> sirenDTOOptional = sirenService.findBySiren(siren);
    //        if (sirenDTOOptional.isEmpty()) {
    //            throw new AnnuaireException(
    //                "Method argument not valid",
    //                Status.BAD_REQUEST,
    //                "In n'existe pas de siren avec le numéro de Siren indiqué: " + siren,
    //                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
    //            );
    //        }
    //
    //        List<TrackingDTO> trackingDTOList = trackingService.findBySirenAndRequestDateBetween(siren, dateDebut, dateFin);
    //
    //
    //        return demandeResponseDtoMapper.toDemandeResponseDTOList(trackingDTOList);
    //    }

    /**
     * Converts a JSON string to an XML file using MapStruct and JAXB.
     *
     * @param requestDTO The input json contains the liste of routing codes and address lines.
     * @param filePath   The path where the XML file will be saved.
     * @return The generated XML file.
     * @throws Exception If any error occurs during conversion.
     */
    private static File convertJsonToXmlFile(AnnuaireActualisationRequestDTO requestDTO, String filePath) throws Exception {
        // Use MapStruct to map DTO to JAXB-annotated classes
        AnnuaireActualisationXmlDTO annuaireActualisation = AnnuaireActualisationDtoXmlMapper.INSTANCE.mapToAnnuaireActualisationXmlDTO(
            requestDTO
        );

        // Generate XML using JAXB
        JAXBContext jaxbContext = JAXBContext.newInstance(AnnuaireActualisationXmlDTO.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.setProperty("com.sun.xml.bind.xmlHeaders", "<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

        // Create the output file
        File xmlFile = new File(filePath);

        // Write the XML content to the file
        marshaller.marshal(annuaireActualisation, xmlFile);

        return xmlFile;
    }

    /**
     * Validates the given {@link AnnuaireActualisationRequestDTO} request DTO.
     *
     * <ul>
     *     <li>
     *     Ensures that each address line adheres to business rules such as:</li>
     *     <ol>
     *              <li>Validation of SIRET and suffixe coexistence</li>
     *              <li>Ensuring SIRET starts with the given SIREN</li>
     *              <li>Routing code should not exist without a SIRET</li>
     *              <li>Date range validation based on today's date</li>
     *              <li>Checking the existence of platform, SIREN and siret if given records</li>
     *              <li>Ensuring uniqueness of address lines based on given criteria</li>
     *              <li>Validating modification and deletion constraints</li>
     *     </ol>
     *     </li>
     * </ul>
     *
     * @param dto the request DTO containing address lines to validate
     * @throws AnnuaireException if any validation rule is violated
     */
    private void validateAnnuaireActualisationRequestDTO(AnnuaireActualisationRequestDTO dto) {
        if (dto != null) {
            if (dto.getLignesAdressage() != null && !dto.getLignesAdressage().isEmpty()) {
                IntStream
                    .range(0, dto.getLignesAdressage().size())
                    .forEach(i -> validateLignesAdressage(dto.getLignesAdressage().get(i), i, dto.getCodesRoutage()));
            }
        }
    }

    private static String getErrorMessage(String field, String detail) {
        return format("%s : %s", field, detail);
    }

    /**
     * Validates a single {@link LigneAnnuaireRequestDTO} address line.
     * Performs several business rule validations such as:
     * <ul>
     *   <li>SIRET and suffixe coexistence validation</li>
     *   <li>SIRET must start with the provided SIREN</li>
     *   <li>Routing code must not exist without a SIRET</li>
     *   <li>Date range validation based on the operation type</li>
     *   <li>Platform and SIREN record existence validation</li>
     *   <li>Ensuring SIRET belongs to the specified SIREN</li>
     *   <li>Address line uniqueness check during creation</li>
     *   <li>Modification constraints for existing address lines</li>
     *   <li>Deletion constraints based on start date</li>
     * </ul>
     *
     * @param obj           the address line DTO to validate
     * @param index         the index of the address line in the list (used for error messages)
     * @param codesRoutage  the providedList of codes routage
     * @throws AnnuaireException if any validation rule is violated
     */
    private void validateLignesAdressage(LigneAnnuaireRequestDTO obj, int index, List<CodeRoutageRequestDTO> codesRoutage) {
        String field = "";
        String detail = "";

        // 2. Checks if both SIRET and suffixe values coexist.
        if (
            validatorService.isSiretAndSuffixeCoexist(
                obj.getInformationAdressage().getSiret(),
                obj.getInformationAdressage().getSuffixeAdressage()
            )
        ) {
            field = format("lignesAdressage[%s].informationAdressage", index);
            detail = "Un Suffixe d'addressage ne peut être indiqué dans une maille d'adressage lorsque le champ Siret est renseigné";
            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                getErrorMessage(field, detail),
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        // 3. Checks if the given SIRET number starts with the specified SIREN.
        if (
            obj.getInformationAdressage().getSiret() != null &&
            !validatorService.isSiretStartsWithSiren(obj.getInformationAdressage().getSiren(), obj.getInformationAdressage().getSiret())
        ) {
            field = format("lignesAdressage[%s].informationAdressage.siret", index);
            detail = "Le numéro Siret doit commencer par le Siren spécifié.";

            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                getErrorMessage(field, detail),
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        // 4. Checks if the routingCode is invalid because it exists without a SIRET.
        if (
            validatorService.isRoutingCodeExistWithoutSiret(
                obj.getInformationAdressage().getSiret(),
                obj.getInformationAdressage().getIdentifiantRoutage()
            )
        ) {
            field = format("lignesAdressage[%s].informationAdressage", index);
            detail = "Le Code Routage ne doit pas exister sans un Siret.";

            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                getErrorMessage(field, detail),
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        // 5. Checks whether the given date range is valid based on today's date
        switch (obj.getOperation()) {
            case Creation:
                {
                    // 5.1.On Creation Aujourd'hui <= dateDebutEffet < dateFinEffet
                    if (
                        !validatorService.isDateRangeValid(
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        field = format("lignesAdressage[%s].periodeEffet", index);
                        detail =
                            "On cas de création la période d'effet doit vérifier cette condition : Aujourd'hui <= dateDebutEffet < dateFinEffet.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }
                    break;
                }
            case Annulation:
                {
                    // 5.2. On Creation Aujourd'hui < dateDebutEffet < dateFinEffet
                    if (
                        !validatorService.isDateRangeValidStrict(
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        field = format("lignesAdressage[%s].periodeEffet", index);
                        detail =
                            "On cas d'annulation la période d'effet doit vérifier cette condition : Aujourd'hui < dateDebutEffet < dateFinEffet.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }
                }
        }

        // 6.Checks if the platform record is present for the given matricule.
        if (!validatorService.isPlatformPresent(obj.getInformationAdressage().getMatriculePlateforme())) {
            field = format("lignesAdressage[%s].informationAdressage.matriculePlateforme", index);
            detail = "Il n'existe pas de plateforme avec la valeur matriculePlateforme donnée.";

            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                getErrorMessage(field, detail),
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        // 7.Checks if the SIREN record is present and active for the given SIREN value.
        Optional<SirenDTO> sirenDTOOptional = sirenService.findLatestActiveSiren(obj.getInformationAdressage().getSiren());
        if (sirenDTOOptional.isEmpty()) {
            field = format("lignesAdressage[%s].informationAdressage.siren", index);
            detail = "Il n'existe pas de Siren actif avec la valeur siren donnée.";

            throw new AnnuaireException(
                "Method argument not valid",
                Status.BAD_REQUEST,
                getErrorMessage(field, detail),
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }
        SirenDTO sirenDTO = sirenDTOOptional.get();

        // 8. Validate the siret in DB
        if (obj.getInformationAdressage().getSiret() != null) {
            // 7.1. Checks if the SIRET record is present and active for the given SIRET value.
            Optional<SiretDTO> siretDTOOptional = siretService.findLatestActiveSiret(obj.getInformationAdressage().getSiret());
            if (siretDTOOptional.isEmpty()) {
                field = format("lignesAdressage[%s].informationAdressage.siret", index);
                detail = "Il n'existe pas de Siret actif avec la valeur siret donnée.";

                throw new AnnuaireException(
                    "Method argument not valid",
                    Status.BAD_REQUEST,
                    getErrorMessage(field, detail),
                    ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                );
            }
            SiretDTO siretDTO = siretDTOOptional.get();

            // 7.1. Checks if the given SIRET is really related to an existing SIREN
            if (siretDTO.getFkSiretSiren() != null && !siretDTO.getFkSiretSiren().getInstanceID().equals(sirenDTO.getInstanceID())) {
                field = format("lignesAdressage[%s].informationAdressage.siret", index);
                detail = "Le SIRET fourni ne correspond pas au SIREN indiqué.";

                throw new AnnuaireException(
                    "Method argument not valid",
                    Status.BAD_REQUEST,
                    getErrorMessage(field, detail),
                    ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                );
            }
        }

        // 9. Validate the given RoutingCode in DB
        if (obj.getInformationAdressage().getIdentifiantRoutage() != null) {
            // 7.1. Checks if the RoutingCode record is present and active for the given identifiantRoutage value in DB or in the given codesRoutage list.
            Optional<RoutingCodeDTO> routingCodeDTOOptional = routingCodeService.findByRoutingCodeIDAndSiret(
                obj.getInformationAdressage().getIdentifiantRoutage(),
                obj.getInformationAdressage().getSiret()
            );
            List<CodeRoutageRequestDTO> listCodesRoutagesOptional = new ArrayList<>();
            if (routingCodeDTOOptional.isEmpty()) {
                listCodesRoutagesOptional =
                    Optional
                        .ofNullable(codesRoutage)
                        .map(list ->
                            list
                                .parallelStream()
                                .filter(code ->
                                    code.getSiret().equals(obj.getInformationAdressage().getSiret()) &&
                                    code.getIdentifiantRoutage().equals(obj.getInformationAdressage().getIdentifiantRoutage()) &&
                                    code.getEtatAdministratif().equals(Statut.A)
                                )
                                .collect(Collectors.toList())
                        )
                        .orElseGet(ArrayList::new);

                if (listCodesRoutagesOptional.isEmpty()) {
                    field = format("lignesAdressage[%s].informationAdressage.identifiantRoutage", index);
                    detail =
                        "Il n'existe pas de RoutingCode actif ni dans la base de donnée ni dans la liste codesRoutage fournie avec la valeur identifiantRoutage donnée.";

                    throw new AnnuaireException(
                        "Method argument not valid",
                        Status.BAD_REQUEST,
                        getErrorMessage(field, detail),
                        ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                    );
                }
            }

            // 7.2. Checks if the RoutingCode record is related to the given siret
            boolean routingCodeMismatch = routingCodeDTOOptional.isEmpty()
                ? listCodesRoutagesOptional.stream().anyMatch(code -> code.getSiret().equals(obj.getInformationAdressage().getSiret()))
                : routingCodeDTOOptional.get().getFkRoutingCodeSiret().getSiret().equals(obj.getInformationAdressage().getSiret());

            if (!routingCodeMismatch) {
                field = format("lignesAdressage[%s].informationAdressage.identifiantRoutage", index);
                detail = "Le identifiantRoutage fourni ne correspond pas au Siret indiqué.";
                throw new AnnuaireException(
                    "Method argument not valid",
                    Status.BAD_REQUEST,
                    getErrorMessage(field, detail),
                    ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                );
            }
        }

        // 9. check payload with DB data switch Operation case
        switch (obj.getOperation()) {
            case Creation:
                {
                    // 9.1.1 check if addressLine to update with given info exists
                    if (
                        validatorService.isAddressLineExists(
                            obj.getInformationAdressage().getSiren(),
                            obj.getInformationAdressage().getSuffixeAdressage(),
                            obj.getInformationAdressage().getSiret(),
                            obj.getInformationAdressage().getIdentifiantRoutage(),
                            obj.getInformationAdressage().getMatriculePlateforme(),
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        field = format("lignesAdressage[%s].informationAdressage.identifiantRoutage", index);
                        detail = "La ligne d'adresse doit être unique pour la période et la combinaison données.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }
                    break;
                }
            case Modification:
                {
                    Optional<AddressLineDTO> addressLineDTOOptional =
                        this.addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                                obj.getInformationAdressage().getSiren(),
                                obj.getPeriodeEffet().getDateDebutEffet(),
                                obj.getInformationAdressage().getSiret(),
                                obj.getInformationAdressage().getIdentifiantRoutage(),
                                obj.getInformationAdressage().getSuffixeAdressage()
                            );
                    // 9.2.1 check if addressLine to update with given info exists
                    if (addressLineDTOOptional.isEmpty()) {
                        field = "lignesAdressage[%s]"; // Utilisez l'index si la ligne d'adresse est dans une liste
                        detail = "On ne peut pas modifier une ligne d'adresse qui n'existe pas.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }

                    AddressLineDTO addressLineDTO = addressLineDTOOptional.get();

                    // 9.2.2 Checks whether an address line has a non-null `dateFinEffet` when updating `dateFin`.
                    if (!validatorService.hasOldDateFinWhenUpdatingDateFin(addressLineDTO, obj.getPeriodeEffet().getDateFinEffet())) {
                        field = format("lignesAdressage[%s].periodeEffet.dateFinEffet", index);
                        detail =
                            "Il n'est pas possible de modifier la date de fin d'une ligne d'adressage qui possède déjà une date de fin.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }

                    // 9.2.3. Checks whether the `dateFin` is valid when updating an address line. It's after dateDebutEffet and today.
                    if (!validatorService.isNewDateFinValidWhenUpdating(addressLineDTO, obj.getPeriodeEffet().getDateFinEffet())) {
                        field = format("lignesAdressage[%s].periodeEffet.dateFinEffet", index);
                        detail = "La nouvelle dateFinEffet doit être supérieure à dateDebutEffet et à la date du jour.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }

                    // 9.2.4. Checks whether the platform can be updated based on the `dateDebutEffet`.
                    if (!validatorService.isAbleToUpdatePlatform(addressLineDTO, obj.getInformationAdressage().getMatriculePlateforme())) {
                        field = format("lignesAdressage[%s].informationAdressage.matriculePlateforme", index);
                        detail =
                            "Il n'est pas possible de modifier la plateforme d'une ligne d'adressage dont la date de début est déjà passée.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }

                    break;
                }
            case Annulation:
                {
                    Optional<AddressLineDTO> addressLineDTOOptional =
                        this.addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                                obj.getInformationAdressage().getSiren(),
                                obj.getPeriodeEffet().getDateDebutEffet(),
                                obj.getInformationAdressage().getSiret(),
                                obj.getInformationAdressage().getIdentifiantRoutage(),
                                obj.getInformationAdressage().getSuffixeAdressage()
                            );
                    // 9.3.1 check if addressLine to delete with given info exists
                    if (addressLineDTOOptional.isEmpty()) {
                        field = format("lignesAdressage[%s]", index); // Utilisez l'index si la ligne d'adresse est dans une liste
                        detail = "On ne peut pas supprimer une ligne d'adresse qui n'existe pas.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }

                    AddressLineDTO addressLineDTO = addressLineDTOOptional.get();

                    // 9.3.2. Checks whether an address line is able to be deleted based on the `dateDebutEffet`.
                    if (!validatorService.isAbleToDelete(addressLineDTO)) {
                        field = format("lignesAdressage[%s].periodeEffet.dateDebutEffet", index); // Utilisez l'index si la ligne d'adresse est dans une liste
                        detail = "Il n'est pas possible de supprimer une ligne d'adressage dont la DateDebut est antérieure à aujourd'hui.";

                        throw new AnnuaireException(
                            "Method argument not valid",
                            Status.BAD_REQUEST,
                            getErrorMessage(field, detail),
                            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                        );
                    }
                    break;
                }
        }
    }
}
