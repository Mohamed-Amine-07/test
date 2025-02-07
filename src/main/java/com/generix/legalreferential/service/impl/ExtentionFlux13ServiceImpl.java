package com.generix.legalreferential.service.impl;

import static java.lang.String.format;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.SftpServiceConfiguration;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.RequestStatus;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationXmlDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.flux13.AnnuaireActualisationDtoXmlMapper;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

    private final Logger log = LoggerFactory.getLogger(ExtentionFlux13ServiceImpl.class);

    private final TrackingService trackingService;

    private final SftpServiceConfiguration sftpServiceConfiguration;

    private static final String FILE_NAME_PATH = "flux13_%s_%s_%s.xml";

    ExtentionFlux13ServiceImpl(TrackingService trackingService, SftpServiceConfiguration sftpServiceConfiguration) {
        this.trackingService = trackingService;
        this.sftpServiceConfiguration = sftpServiceConfiguration;
    }

    @Override
    public AnnuaireActualisationServiceResponseDTO actualisationAnnuaire(
        AnnuaireActualisationRequestDTO annuaireActualisationRequestDTO,
        String sirenDemandeur
    ) throws Exception {
        // 1. save request
        LocalDateTime currentDate = LocalDateTime.now();
        String jsonPayload = new ObjectMapper().writeValueAsString(annuaireActualisationRequestDTO);
        Blob requestContent = new SerialBlob(jsonPayload.getBytes(StandardCharsets.UTF_8));
        TrackingDTO trackingDTO = new TrackingDTO(currentDate, sirenDemandeur, requestContent, RequestStatus.PENDING);
        trackingDTO = trackingService.save(trackingDTO);
        if (trackingDTO == null) {
            throw new AnnuaireException(Status.INTERNAL_SERVER_ERROR, "Unable to create Tracking Request due to an unexpected error", null);
        }

        // 2. create flux 13 xml file
        //        File directory = new File(applicationProperties.getData().getDir());
        //
        //        if (!directory.exists()) {
        //            boolean created = directory.mkdirs();
        //            if (!created) {
        //                throw new IOException("Failed to create directory: " + applicationProperties.getData().getDir());
        //            }
        //        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String fileName = String.format(FILE_NAME_PATH, trackingDTO.getRequestId(), currentDate.format(formatter), applicationCode);

        File xmlFile = convertJsonToXmlFile(annuaireActualisationRequestDTO, fileName);

        if (!xmlFile.exists()) {
            throw new IOException("Failed to generate XML File: " + fileName);
        }

        // 2. trasfert flux 13 xml file to depot
        String fileAbsolutePath = sftpServiceConfiguration.transferFile(xmlFile);

        return new AnnuaireActualisationServiceResponseDTO(trackingDTO, fileAbsolutePath);
    }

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
}
