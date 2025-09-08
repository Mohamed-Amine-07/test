package com.generix.legalreferential.web.rest.flux14.v2;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.dtov2.flux14v2.Flux14Type;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Request;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Result;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Status;
import com.generix.legalreferential.repository.TrackingFlux14Repository;
import com.generix.legalreferential.security.SecurityUtils;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link TrackingFlux14Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = "LEGALREF_SYNCHRONIZER")
class TrackingFlux14ResourceTest {

    private static final String ENTITY_API_URL = "/ppf/service-synchro/v2/tracking-flux14";
    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "legalref_admin";

    @Autowired
    private TrackingFlux14Repository trackingFlux14Repository;

    @Autowired
    private MockMvc restMockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private TrackingFlux14Request validRequest;
    private static MockedStatic<SecurityUtils> mockedStatic;

    @BeforeAll
    public static void initForAllTest() {
        initStaticSecurityUtils();
    }

    public static void initStaticSecurityUtils() {
        mockedStatic = Mockito.mockStatic(SecurityUtils.class);
        mockedStatic.when(SecurityUtils::getCurrentUserLogin).thenReturn(java.util.Optional.of("system"));
        mockedStatic.when(SecurityUtils::getIssuerCurrentUser).thenReturn(DEFAULT_ISSUER);
        mockedStatic.when(SecurityUtils::getClientIDCurrentUser).thenReturn(DEFAULT_CLIENTID);
        mockedStatic.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn(DEFAULT_OWNER);
    }

    @BeforeEach
    void setUp() {
        // Create valid request
        validRequest = new TrackingFlux14Request();
        validRequest.setHorodateProduction(LocalDate.parse("2024-01-15"));
        validRequest.setDateDebutIntegration(LocalDateTime.parse("2024-01-15T09:00:00"));
        validRequest.setDateFinIntegration(LocalDateTime.parse("2024-01-15T17:30:00"));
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
    }

    @AfterAll
    public static void tearDown() {
        if (mockedStatic != null) {
            mockedStatic.close();
        }
    }

    @Test
    @Transactional
    void createTrackingFlux14_ValidRequest_ReturnsOk() throws Exception {
        restMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(validRequest))
            )
            .andExpect(status().isOk());
    }

    @Test
    void createTrackingFlux14_InvalidRequest_ReturnsBadRequest() throws Exception {
        // Create invalid request (missing required fields)
        TrackingFlux14Request invalidRequest = new TrackingFlux14Request();
        // Don't set any fields

        restMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidRequest))
            )
            .andExpect(status().isBadRequest());
    }
}
