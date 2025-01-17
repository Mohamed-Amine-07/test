package com.generix.legalreferential.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.Tracking;
import com.generix.legalreferential.domain.enumeration.RequestStatus;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AddressLineRoutingCodeResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationXmlDTO;
import com.generix.legalreferential.service.mapper.AddressLineRoutingCodeDtoXmlMapper;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.sql.rowset.serial.SerialBlob;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AddressLine}.
 */
@Service
@Transactional
public class Flux13AddressLineRoutingCodeServiceImpl implements Flux13AddressLineRoutingCodeService {

    private final Logger log = LoggerFactory.getLogger(Flux13AddressLineRoutingCodeServiceImpl.class);

    private TrackingService trackingService;

    Flux13AddressLineRoutingCodeServiceImpl(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @Override
    public AddressLineRoutingCodeResponseDTO creaeMultipleRoutingCodesAddressLine(
        AddressLineRoutingCodeRequestDTO addressLineRoutingCodeRequestDTO,
        List<String> rattachements
    ) throws Exception {
        // 1. create flux 13 xml file
        File xmlFile = convertJsonToXmlFile(addressLineRoutingCodeRequestDTO, "output.xml");
        log.debug("Flux13 xml file generated successfully at: " + xmlFile.getAbsolutePath());

        // 2. save request
        TrackingDTO trackingDTO = new TrackingDTO();
        trackingDTO.setRequesterSiren(addressLineRoutingCodeRequestDTO.getSirenDemandeur());
        trackingDTO.setRequestStatus(RequestStatus.PENDING);
        trackingDTO.setRequestDate(LocalDateTime.now());
        String jsonPayload = new ObjectMapper().writeValueAsString(addressLineRoutingCodeRequestDTO);
        trackingDTO.setRequestContent(new SerialBlob(jsonPayload.getBytes(StandardCharsets.UTF_8)));
        trackingDTO = trackingService.save(trackingDTO);

        // 3. create response DTO
        AddressLineRoutingCodeResponseDTO addressLineRoutingCodeResponseDTO = new AddressLineRoutingCodeResponseDTO();
        addressLineRoutingCodeResponseDTO.setIdDemandeDepot(trackingDTO.getRequestId());

        return addressLineRoutingCodeResponseDTO;
    }

    /**
     * Converts a JSON string to an XML file using MapStruct and JAXB.
     *
     * @param requestDTO The input json contains the liste of routing codes and address lines.
     * @param filePath The path where the XML file will be saved.
     * @return The generated XML file.
     * @throws Exception If any error occurs during conversion.
     */
    private static File convertJsonToXmlFile(AddressLineRoutingCodeRequestDTO requestDTO, String filePath) throws Exception {
        // Use MapStruct to map DTO to JAXB-annotated classes
        AnnuaireActualisationXmlDTO annuaireActualisation = AddressLineRoutingCodeDtoXmlMapper.INSTANCE.mapToAnnuaireActualisation(
            requestDTO
        );

        // Generate XML using JAXB
        JAXBContext jaxbContext = JAXBContext.newInstance(AnnuaireActualisationXmlDTO.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

        // Create the output file
        File xmlFile = new File(filePath);

        // Write the XML content to the file
        marshaller.marshal(annuaireActualisation, xmlFile);

        return xmlFile;
    }
}
