package com.generix.legalreferential.servicev2.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.dtov2.annuaire.BatchImport;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import com.generix.legalreferential.dtov2.request.LignesAnnuaireEtCodesRoutageIdRequeteGetRequest;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.SftpService;
import com.generix.legalreferential.service.version.TrackingService;
import com.generix.legalreferential.servicev2.mapper.ExtentionFlux13MapperV2;
import com.generix.legalreferential.servicev2.validation.IExtentionFlux13Validator;
import com.generix.legalreferential.servicev2.validation.IGenericValidator;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.zalando.problem.Status;

@ExtendWith(MockitoExtension.class)
class ExtentionFlux13ServiceImplV2Test {

    @Mock
    private TrackingService trackingService;

    @Mock
    private IGenericValidator validatorService;

    @Mock
    private ExtentionFlux13MapperV2 extentionFlux13MapperV2;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private IExtentionFlux13Validator extentionFlux13ValidatorService;

    @Mock
    private SftpService sftpServiceConfiguration;

    @InjectMocks
    private ExtentionFlux13ServiceImplV2 service;

    @BeforeEach
    void clearFlux13Alerts() {
        Flux13AlertException.getAlerts().clear();
    }

    @Test
    void getBySirenAndDatesRange_shouldThrowException_whenDateRangeInvalid() {
        when(validatorService.isDateRangeValid("2025-08-05", "2025-08-01")).thenReturn(false);

        AnnuaireException ex = assertThrows(AnnuaireException.class, () ->
            service.getBySirenAndDatesRange("123456789", "2025-08-05", "2025-08-01")
        );

        assertEquals("START_DATE_MUST_BE_BEFORE_END_DATE", ex.getTitle());
        assertEquals(HttpStatus.BAD_REQUEST.value(), Objects.requireNonNull(ex.getStatus()).getStatusCode());
    }

    @Test
    void getBySirenAndDatesRange_shouldReturnList_whenValidDates() {
        when(validatorService.isDateRangeValid("2025-08-01", "2025-08-05")).thenReturn(true);

        List<TrackingDTO> trackingDTOList = List.of(new TrackingDTO());
        when(
            trackingService.findBySirenAndRequestDateBetween(eq("123456789"), any(LocalDateTime.class), any(LocalDateTime.class))
        ).thenReturn(trackingDTOList);

        List<BatchImport> batchImports = List.of(new BatchImport());
        when(extentionFlux13MapperV2.toBatchImportList(trackingDTOList, objectMapper)).thenReturn(batchImports);

        List<BatchImport> result = service.getBySirenAndDatesRange("123456789", "2025-08-01", "2025-08-05");

        assertSame(batchImports, result);
    }

    // --- getByEdiRequestId ---

    @Test
    void getByEdiRequestId_shouldReturnBatchImport_whenRequestExists() {
        UUID id = UUID.randomUUID();
        TrackingDTO trackingDTO = new TrackingDTO();
        when(trackingService.findOne(id)).thenReturn(Optional.of(trackingDTO));
        BatchImport batchImport = new BatchImport();
        when(extentionFlux13MapperV2.toBatchImport(trackingDTO, objectMapper)).thenReturn(batchImport);

        BatchImport result = service.getByEdiRequestId(id);

        assertSame(batchImport, result);
    }

    @Test
    void getByEdiRequestId_shouldThrowException_whenRequestNotFound() {
        UUID id = UUID.randomUUID();
        when(trackingService.findOne(id)).thenReturn(Optional.empty());

        AnnuaireException ex = assertThrows(AnnuaireException.class, () -> service.getByEdiRequestId(id));

        assertTrue(ex.getMessage().contains(id.toString()));
    }

    // --- updateStatus ---

    @Test
    void updateStatus_shouldUpdateTrackingFieldsAndSave() {
        UUID id = UUID.randomUUID();
        TrackingDTO trackingDTO = new TrackingDTO();
        when(trackingService.findOne(id)).thenReturn(Optional.of(trackingDTO));
        when(trackingService.save(trackingDTO)).thenReturn(trackingDTO);

        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest dto = mock(LignesAnnuaireEtCodesRoutageIdRequeteGetRequest.class);
        when(dto.getStatut()).thenReturn(StatutFlux13.PENDING);
        when(dto.getRaison()).thenReturn("Reason");

        service.updateStatus(id, dto);

        assertEquals(Flux13RequestStatus.Pending, trackingDTO.getRequestStatus());
        assertNotNull(trackingDTO.getUpdatedDate());
        assertEquals("Reason", trackingDTO.getComment());

        verify(trackingService).save(trackingDTO);
    }

    @Test
    void updateStatus_shouldThrowException_whenSaveReturnsNull() {
        UUID id = UUID.randomUUID();
        TrackingDTO trackingDTO = new TrackingDTO();
        when(trackingService.findOne(id)).thenReturn(Optional.of(trackingDTO));
        when(trackingService.save(trackingDTO)).thenReturn(null);

        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest dto = mock(LignesAnnuaireEtCodesRoutageIdRequeteGetRequest.class);
        when(dto.getStatut()).thenReturn(StatutFlux13.PENDING);

        AnnuaireException ex = assertThrows(AnnuaireException.class, () -> service.updateStatus(id, dto));
        assertEquals(Status.INTERNAL_SERVER_ERROR, ex.getStatus());
        assertEquals("PROBLEM_PROCESSING_REQUEST", ex.getTitle());
    }

    // --- actualisationAnnuaire ---

    @Test
    void actualisationAnnuaire_shouldProcessAndReturnResponse() throws Exception {
        BatchImportContent batchImportContent = new BatchImportContent();
        String siren = "123456789";

        // Setup mocks
        doNothing().when(extentionFlux13ValidatorService).validateAnnuaireActualisationRequestDTO(batchImportContent);

        TrackingDTO savedTracking = new TrackingDTO();
        savedTracking.setRequestId(UUID.randomUUID());
        when(trackingService.save(any())).thenReturn(savedTracking);

        // Mock objectMapper.writeValueAsString
        when(objectMapper.writeValueAsString(batchImportContent)).thenReturn("{\"some\":\"json\"}");

        // Spy static method convertBatchImportContentToXml by overriding with a real file or mock.
        File dummyFile = File.createTempFile("flux13_test", ".xml");
        dummyFile.deleteOnExit();

        try (MockedStatic<ExtentionFlux13XmlGenerator> mockedStatic = Mockito.mockStatic(ExtentionFlux13XmlGenerator.class)) {
            mockedStatic
                .when(() -> ExtentionFlux13XmlGenerator.convertBatchImportContentToXml(eq(batchImportContent), anyString()))
                .thenReturn(dummyFile);

            when(sftpServiceConfiguration.transferFile(dummyFile)).thenReturn(null);

            var response = service.actualisationAnnuaire(batchImportContent, siren);

            assertEquals(savedTracking.getRequestId(), response.getIdRequete());
        }
    }

    @Test
    void actualisationAnnuaire_shouldThrowException_whenJsonProcessingFails() throws Exception {
        BatchImportContent batchImportContent = new BatchImportContent();
        String siren = "123456789";

        doThrow(new JsonProcessingException("Fail") {}).when(objectMapper).writeValueAsString(batchImportContent);

        AnnuaireException ex = assertThrows(AnnuaireException.class, () -> service.actualisationAnnuaire(batchImportContent, siren));

        assertEquals(Status.INTERNAL_SERVER_ERROR, ex.getStatus());
        assertEquals("PROBLEM_PROCESSING_REQUEST", ex.getTitle());
    }

    @Test
    void actualisationAnnuaire_shouldThrowException_whenXmlGenerationFails() throws Exception {
        BatchImportContent batchImportContent = new BatchImportContent();
        String siren = "123456789";

        when(objectMapper.writeValueAsString(batchImportContent)).thenReturn("{}");

        try (MockedStatic<ExtentionFlux13XmlGenerator> mockedStatic = Mockito.mockStatic(ExtentionFlux13XmlGenerator.class)) {
            mockedStatic
                .when(() -> ExtentionFlux13XmlGenerator.convertBatchImportContentToXml(eq(batchImportContent), anyString()))
                .thenThrow(new RuntimeException("XML generation error"));

            AnnuaireException ex = assertThrows(AnnuaireException.class, () -> service.actualisationAnnuaire(batchImportContent, siren));

            assertEquals(Status.INTERNAL_SERVER_ERROR, ex.getStatus());
            assertEquals("PROBLEM_PROCESSING_REQUEST", ex.getTitle());
        }
    }

    @Test
    void actualisationAnnuaire_shouldThrowException_whenXmlFileDoesNotExist() throws Exception {
        BatchImportContent batchImportContent = new BatchImportContent();
        String siren = "123456789";

        when(objectMapper.writeValueAsString(batchImportContent)).thenReturn("{}");

        TrackingDTO savedTracking = new TrackingDTO();
        savedTracking.setRequestId(UUID.randomUUID());
        when(trackingService.save(any())).thenReturn(savedTracking); // << Add this line!

        File nonExistingFile = new File("nonexistent.xml");
        try (MockedStatic<ExtentionFlux13XmlGenerator> mockedStatic = Mockito.mockStatic(ExtentionFlux13XmlGenerator.class)) {
            mockedStatic
                .when(() -> ExtentionFlux13XmlGenerator.convertBatchImportContentToXml(eq(batchImportContent), anyString()))
                .thenReturn(nonExistingFile);

            AnnuaireException ex = assertThrows(AnnuaireException.class, () -> service.actualisationAnnuaire(batchImportContent, siren));

            assertEquals(Status.INTERNAL_SERVER_ERROR, ex.getStatus());
            assertEquals("PROBLEM_PROCESSING_REQUEST", ex.getTitle());
        }
    }
}
