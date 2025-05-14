package com.generix.legalreferential.service.impl;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;
import static org.testng.AssertJUnit.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import com.generix.legalreferential.service.ExtentionFlux13ValidatorService;
import com.generix.legalreferential.service.SftpService;
import com.generix.legalreferential.service.TrackingService;
import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.junit.Ignore;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.zalando.problem.Status;

@ExtendWith(MockitoExtension.class)
@Disabled
class ExtentionFlux13ServiceImplTest {

    @Value("${application.code}")
    private String applicationCode;

    @Mock
    private TrackingService trackingService;

    @InjectMocks
    private ExtentionFlux13ServiceImpl extentionFlux13Service;

    @Mock
    private SftpService sftpServiceConfiguration;

    @Mock
    private ExtentionFlux13ValidatorService extentionFlux13ValidatorService;
    private AnnuaireActualisationRequestDTO requestDTO;
    private TrackingDTO trackingDTO;

    @BeforeEach
    void setUp() throws Exception {
        requestDTO = new AnnuaireActualisationRequestDTO(); // Mock request DTO
        String jsonPayload = new ObjectMapper().writeValueAsString(requestDTO);
        trackingDTO = new TrackingDTO(LocalDateTime.now(), "12345678901234", jsonPayload.getBytes(StandardCharsets.UTF_8), Flux13RequestStatus.Pending);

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
    @Ignore
    void testDirectoryCreation() throws Exception {
        // Given a directory that does not exist
        File testDir = new File("test-dir");
        if (testDir.exists()) {
            testDir.delete();
        }

        try {
            // Act
            extentionFlux13Service.actualisationAnnuaire(requestDTO, "12345678901234");
        } catch (Exception ex) {
            Assertions.fail();
        }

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
}
