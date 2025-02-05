package com.generix.legalreferential.service.impl;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.testng.AssertJUnit.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.config.ApplicationProperties;
import com.generix.legalreferential.domain.enumeration.RequestStatus;
import com.generix.legalreferential.service.TrackingService;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.web.rest.TestUtil;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import javax.sql.rowset.serial.SerialBlob;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.zalando.problem.Status;

@ExtendWith(MockitoExtension.class)
class ExtentionFlux13ServiceImplTest {

    @Mock
    private TrackingService trackingService;

    @Mock
    private ApplicationProperties applicationProperties;

    @InjectMocks
    private ExtentionFlux13ServiceImpl extentionFlux13Service;

    private AnnuaireActualisationRequestDTO requestDTO;
    private TrackingDTO trackingDTO;

    ApplicationProperties.Data data;

    @BeforeEach
    void setUp() throws Exception {
        requestDTO = new AnnuaireActualisationRequestDTO(); // Mock request DTO
        String jsonPayload = new ObjectMapper().writeValueAsString(requestDTO);
        Blob requestContent = new SerialBlob(jsonPayload.getBytes(StandardCharsets.UTF_8));
        trackingDTO = new TrackingDTO(LocalDateTime.now(), "12345678901234", new SerialBlob(requestContent), RequestStatus.PENDING);

        // Mock Application Properties
        data = new ApplicationProperties.Data();
        data.setDir("test-dir");
        lenient().when(applicationProperties.getData()).thenReturn(data);
        lenient().when(applicationProperties.getCode()).thenReturn("testCode");

        // Mock Tracking Service Save
        lenient().when(trackingService.save(any(TrackingDTO.class))).thenReturn(trackingDTO);
    }

    @Test
    void testSuccess() throws Exception {
        // Act
        AnnuaireActualisationServiceResponseDTO result = extentionFlux13Service.actualisationAnnuaire(requestDTO, "12345678901234");

        // Assert
        assertNotNull(result);
        assertEquals(trackingDTO.getRequestDate(), result.getTrackingDTO().getRequestDate());
        verify(trackingService, times(1)).save(any(TrackingDTO.class));
    }

    @Test
    void testDirectoryCreation() throws Exception {
        // Given a directory that does not exist
        File testDir = new File("test-dir");
        if (testDir.exists()) {
            testDir.delete();
        }

        // Act
        extentionFlux13Service.actualisationAnnuaire(requestDTO, "12345678901234");

        // Assert
        assertTrue(testDir.exists());
    }

    @Test
    void testXmlFileGeneration() throws Exception {
        // Act
        AnnuaireActualisationServiceResponseDTO result = extentionFlux13Service.actualisationAnnuaire(requestDTO, "12345678901234");

        // Assert
        String expectedFilePath = String.format(
            "test-dir/flux13_RequestId_%s_testCode.xml",
            result.getTrackingDTO().getRequestDate().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
        );
        File xmlFile = new File(expectedFilePath);
        assertTrue(xmlFile.exists());
    }

    @Test
    void testTrackingSaveFailure() {
        // Mock failure case
        when(trackingService.save(any(TrackingDTO.class))).thenReturn(null);

        // Act & Assert
        AnnuaireException thrown = assertThrows(
            AnnuaireException.class,
            () -> extentionFlux13Service.actualisationAnnuaire(requestDTO, "12345678901234")
        );

        assertEquals(Status.INTERNAL_SERVER_ERROR, thrown.getStatus());
        verify(trackingService, times(1)).save(any(TrackingDTO.class));
    }

    @Test
    void testDirectoryCreationFailure() {
        // Mock directory creation failure
        when(applicationProperties.getData())
            .thenReturn(
                new ApplicationProperties.Data() {
                    @Override
                    public String getDir() {
                        return "/invalidPath?>";
                    }
                }
            );

        // Act & Assert
        IOException thrown = assertThrows(
            IOException.class,
            () -> extentionFlux13Service.actualisationAnnuaire(requestDTO, "12345678901234")
        );

        assertTrue(thrown.getMessage().contains("Failed to create directory"));
    }
}
