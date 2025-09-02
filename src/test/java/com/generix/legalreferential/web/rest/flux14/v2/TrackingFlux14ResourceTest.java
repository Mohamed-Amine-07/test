package com.generix.legalreferential.web.rest.flux14.v2;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.dtov2.flux14v2.Flux14Type;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Request;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Response;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Result;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Status;
import com.generix.legalreferential.servicev2.flux14v2.TrackingFlux14Service;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TrackingFlux14Resource.class)
class TrackingFlux14ResourceTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TrackingFlux14Service trackingFlux14Service;

    @Autowired
    private ObjectMapper objectMapper;

    private TrackingFlux14Request validRequest;
    private TrackingFlux14Response validResponse;

    @BeforeEach
    void setUp() {
        // Create valid request
        validRequest = new TrackingFlux14Request();
        validRequest.setHorodateProduction(LocalDate.parse("2024-01-15"));
        validRequest.setDateDebutIntegration(LocalDate.parse("2024-01-15"));
        validRequest.setDateFinIntegration(LocalDate.parse("2024-01-15"));
        validRequest.setTypeFlux(Flux14Type.FULL);

        TrackingFlux14Result result = new TrackingFlux14Result();
        result.setStatut(TrackingFlux14Status.TOTAL);
        result.setSiren(150);
        result.setSiret(300);
        result.setCodeRoutage(50);
        result.setLigneAdressage(200);
        result.setPdp(25);
        result.setTotal(725);
        result.setErrors(0);
        validRequest.setResult(result);

        // Create valid response
        validResponse = new TrackingFlux14Response(1L, "Intégration enregistrée avec succès");
    }

    @Test
    void createTrackingFlux14_ValidRequest_ReturnsCreated() throws Exception {
        when(trackingFlux14Service.save(any(TrackingFlux14Request.class))).thenReturn(validResponse);

        mockMvc
            .perform(
                post("/ppf/service-synchro/v2")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(validRequest))
            )
            .andExpect(status().isCreated())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.message").value("Intégration enregistrée avec succès"));
    }

    @Test
    void createTrackingFlux14_InvalidRequest_ReturnsBadRequest() throws Exception {
        // Create invalid request (missing required fields)
        TrackingFlux14Request invalidRequest = new TrackingFlux14Request();
        // Don't set any fields

        mockMvc
            .perform(
                post("/ppf/service-synchro/v2")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidRequest))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void createTrackingFlux14_ServiceThrowsException_ReturnsInternalServerError() throws Exception {
        when(trackingFlux14Service.save(any(TrackingFlux14Request.class))).thenThrow(new RuntimeException("Database error"));

        mockMvc
            .perform(
                post("/ppf/service-synchro/v2")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(validRequest))
            )
            .andExpect(status().isInternalServerError());
    }
}
