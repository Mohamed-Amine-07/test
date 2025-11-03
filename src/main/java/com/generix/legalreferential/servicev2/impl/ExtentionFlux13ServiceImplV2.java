package com.generix.legalreferential.servicev2.impl;

import static java.lang.String.format;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.dtov2.annuaire.BatchImport;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.request.LignesAnnuaireEtCodesRoutageIdRequeteGetRequest;
import com.generix.legalreferential.dtov2.response.LignesAnnuaireEtCodesRoutageGet202Response;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import com.generix.legalreferential.service.version.SftpService;
import com.generix.legalreferential.service.version.TrackingService;
import com.generix.legalreferential.servicev2.IExtentionFlux13ServiceV2;
import com.generix.legalreferential.servicev2.mapper.ExtentionFlux13MapperV2;
import com.generix.legalreferential.servicev2.validation.IExtentionFlux13Validator;
import com.generix.legalreferential.servicev2.validation.IGenericValidator;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import jakarta.validation.Valid;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.zalando.problem.Status;

@Service
@Transactional
public class ExtentionFlux13ServiceImplV2 implements IExtentionFlux13ServiceV2 {

    @Value("${application.code}")
    private String applicationCode;

    private static final String FILE_NAME_PATH = "flux13_%s_%s_%s.xml";
    private static final Logger logger = LoggerFactory.getLogger(ExtentionFlux13ServiceImplV2.class);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    private final ObjectMapper objectMapper;
    private final TrackingService trackingService;
    private final ExtentionFlux13MapperV2 extentionFlux13MapperV2;
    private final IGenericValidator validatorService;
    private final IExtentionFlux13Validator extentionFlux13ValidatorService;
    private final SftpService sftpServiceConfiguration;

    public ExtentionFlux13ServiceImplV2(
        IGenericValidator validatorService,
        TrackingService trackingService,
        ExtentionFlux13MapperV2 extentionFlux13MapperV2,
        ObjectMapper objectMapper,
        IExtentionFlux13Validator extentionFlux13ValidatorService,
        SftpService sftpServiceConfiguration
    ) {
        this.validatorService = validatorService;
        this.trackingService = trackingService;
        this.extentionFlux13MapperV2 = extentionFlux13MapperV2;
        this.objectMapper = objectMapper;
        this.extentionFlux13ValidatorService = extentionFlux13ValidatorService;
        this.sftpServiceConfiguration = sftpServiceConfiguration;
    }

    /**
     * Retrieves a list of BatchImport objects based on the given SIREN number and a date range. It first validates if the provided SIREN
     * exists, then fetches tracking records within the specified date range, and finally maps them to BatchImport.
     *
     * @param siren        The SIREN number of the requester.
     * @param dateDebutStr The start date of the search range format (yyyy-MM-dd).
     * @param dateFinStr   The end date of the search range in format (yyyy-MM-dd).
     * @return A list of BatchImport objects that match the given SIREN and date range.
     * @throws AnnuaireException If the provided SIREN does not exist.
     */
    @Override
    public List<BatchImport> getBySirenAndDatesRange(String siren, String dateDebutStr, String dateFinStr) {
        if (!validatorService.isDateRangeValid(dateDebutStr, dateFinStr)) {
            throw new AnnuaireException(
                "START_DATE_MUST_BE_BEFORE_END_DATE",
                Status.BAD_REQUEST,
                "La date de début doit être antérieure à la date de fin.",
                ErrorConstants.CONSTRAINT_VIOLATION_TYPE
            );
        }

        LocalDateTime startDate = dateDebutStr != null ? LocalDate.parse(dateDebutStr, dateTimeFormatter).atTime(LocalTime.MIN) : null;
        LocalDateTime endDate = dateFinStr != null ? LocalDate.parse(dateFinStr, dateTimeFormatter).atTime(LocalTime.MAX) : null;

        List<TrackingDTO> trackingDTOList = trackingService.findBySirenAndRequestDateBetween(siren, startDate, endDate);

        return extentionFlux13MapperV2.toBatchImportList(trackingDTOList, objectMapper);
    }

    /**
     * Retrieves a {@link BatchImport} by the given request ID.
     *
     * @param idRequete the unique identifier of the request
     * @return the corresponding {@link BatchImport}
     * @throws AnnuaireException if no request is found with the given ID
     */
    @Override
    public BatchImport getByEdiRequestId(UUID idRequete) {
        TrackingDTO trackingDTO = getTrackingByRequestId(idRequete);

        return extentionFlux13MapperV2.toBatchImport(trackingDTO, objectMapper);
    }

    /**
     * Updates the status of a tracking request based on the provided unique request ID and status update data.
     *
     * @param idRequete              The unique identifier of the request to update. The request must exist in the database.
     * @param updateStatusRequestDTO A DTO containing the new status and an optional reason for the update.
     */
    @Override
    public void updateStatus(UUID idRequete, @Valid LignesAnnuaireEtCodesRoutageIdRequeteGetRequest updateStatusRequestDTO) {
        TrackingDTO trackingDTO = getTrackingByRequestId(idRequete);
        updateTrackingFields(trackingDTO, updateStatusRequestDTO);
        saveTracking(idRequete, trackingDTO);
    }

    private TrackingDTO getTrackingByRequestId(UUID idRequete) {
        return trackingService
            .findOne(idRequete)
            .orElseThrow(() ->
                new AnnuaireException(
                    "NO_REQUEST_FOUND_WITH_ID_REQUETE",
                    Status.BAD_REQUEST,
                    "Il n'existe pas de requête avec cet idRequete: " + idRequete,
                    ErrorConstants.CONSTRAINT_VIOLATION_TYPE
                )
            );
    }

    private void updateTrackingFields(TrackingDTO trackingDTO, LignesAnnuaireEtCodesRoutageIdRequeteGetRequest updateStatusRequestDTO) {
        trackingDTO.setRequestStatus(Flux13RequestStatus.valueOf(updateStatusRequestDTO.getStatut().getValue()));
        trackingDTO.setUpdatedDate(LocalDateTime.now());
        trackingDTO.setComment(updateStatusRequestDTO.getRaison());
    }

    private void saveTracking(UUID idRequete, TrackingDTO trackingDTO) {
        TrackingDTO savedDTO = trackingService.save(trackingDTO);
        if (savedDTO == null) {
            throw new AnnuaireException(
                "PROBLEM_PROCESSING_REQUEST",
                Status.INTERNAL_SERVER_ERROR,
                "Impossible de traiter la demande en raison d'une erreur inattendue.",
                ErrorConstants.DEFAULT_TYPE
            );
        }
    }

    /**
     * Processes the actualization request for the list of RoutingCode and LigneAnnuaire.
     * <p>
     * This method performs the following steps:
     * <ol>
     *   <li>Validates the provided {@link BatchImportContent}.</li>
     *   <li>Saves the request payload into the tracking system with a PENDING status.</li>
     *   <li>Generates an XML file (Flux 13 format) from the request JSON.</li>
     *   <li>Transfers the generated XML file to the designated SFTP repository.</li>
     * </ol>
     * If any step fails, appropriate exceptions are thrown to indicate the error.
     * </p>
     *
     * @param batchImportContent the request DTO containing the directory update details.
     * @param sirenDemandeur     the SIREN of the requesting entity.
     * @return {@link LignesAnnuaireEtCodesRoutageGet202Response} containing tracking details and file path.
     */
    @Override
    public LignesAnnuaireEtCodesRoutageGet202Response actualisationAnnuaire(BatchImportContent batchImportContent, String sirenDemandeur) {
        if (!CollectionUtils.isEmpty(Flux13AlertException.getAlerts())) {
            throw new Flux13AlertException();
        }

        extentionFlux13ValidatorService.validateAnnuaireActualisationRequestDTO(batchImportContent);

        if (!CollectionUtils.isEmpty(Flux13AlertException.getAlerts())) {
            throw new Flux13AlertException();
        }

        LocalDateTime currentDate = LocalDateTime.now();
        TrackingDTO trackingDTO = createTracking(batchImportContent, sirenDemandeur, currentDate);

        if (trackingDTO == null) {
            logger.error("Probleme lors de la sauvegarde du tracking, trackingDTO est null");
            throw new AnnuaireException(
                "PROBLEM_PROCESSING_REQUEST",
                Status.INTERNAL_SERVER_ERROR,
                "Impossible de traiter la demande en raison d'une erreur inattendue.",
                ErrorConstants.DEFAULT_TYPE
            );
        }

        File xmlFile = generateXmlFile(batchImportContent, trackingDTO, currentDate);

        sftpServiceConfiguration.transferFile(xmlFile);

        return new LignesAnnuaireEtCodesRoutageGet202Response(trackingDTO.getRequestId());
    }

    public TrackingDTO createTracking(BatchImportContent content, String sirenDemandeur, LocalDateTime currentDate) {
        try {
            String jsonPayload = objectMapper.writeValueAsString(content);
            byte[] requestContent = jsonPayload.getBytes(StandardCharsets.UTF_8);
            TrackingDTO trackingDTO = new TrackingDTO(currentDate, sirenDemandeur, requestContent, Flux13RequestStatus.Pending);

            return trackingService.save(trackingDTO);
        } catch (Exception e) {
            logger.error("Failed to save tracking record", e);
            throw new AnnuaireException(
                "PROBLEM_PROCESSING_REQUEST",
                Status.INTERNAL_SERVER_ERROR,
                "Impossible de traiter la demande en raison d'une erreur inattendue.",
                ErrorConstants.DEFAULT_TYPE
            );
        }
    }

    private File generateXmlFile(BatchImportContent content, TrackingDTO trackingDTO, LocalDateTime currentDate) {
        String fileName = format(
            FILE_NAME_PATH,
            trackingDTO.getRequestId(),
            currentDate.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")),
            applicationCode
        );

        File xmlFile;
        try {
            xmlFile = ExtentionFlux13XmlGenerator.convertBatchImportContentToXml(content, fileName);
        } catch (Exception e) {
            logger.error("Failed to convert BatchImportContent to XML", e);
            throw new AnnuaireException(
                "PROBLEM_PROCESSING_REQUEST",
                Status.INTERNAL_SERVER_ERROR,
                "Impossible de traiter la demande en raison d'une erreur inattendue.",
                ErrorConstants.DEFAULT_TYPE
            );
        }

        if (!xmlFile.exists()) {
            logger.error("Failed to generate XML file : " + fileName);
            throw new AnnuaireException(
                "PROBLEM_PROCESSING_REQUEST",
                Status.INTERNAL_SERVER_ERROR,
                "Impossible de traiter la demande en raison d'une erreur inattendue.",
                ErrorConstants.DEFAULT_TYPE
            );
        }
        return xmlFile;
    }
}
