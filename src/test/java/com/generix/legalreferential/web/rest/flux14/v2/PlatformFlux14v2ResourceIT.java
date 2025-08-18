package com.generix.legalreferential.web.rest.flux14.v2;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.repository.PlatformRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.security.SecurityUtils;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for the {@link PlatformFlux14v2Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = "LEGALREF_SYNCHRONIZER")
class PlatformFlux14v2ResourceIT {

    private static final String ENTITY_API_URL = "/ppf/service-synchro/v2/plateforme";

    @Autowired
    private PlatformRepository platformRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc restPlatformMockMvc;

    @Autowired
    private SirenRepository sirenRepository;

    private PlatformPutRequest platformPutRequest;

    @BeforeEach
    void initTest() {
        // Mock SecurityUtils for entity creation
        try (var mockedSecurityUtils = org.mockito.Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class)) {
            mockedSecurityUtils.when(() -> com.generix.legalreferential.security.SecurityUtils.getIssuerCurrentUser()).thenReturn("TEST_ISSUER");
            mockedSecurityUtils.when(() -> com.generix.legalreferential.security.SecurityUtils.getClientIDCurrentUser()).thenReturn("TEST_CLIENT");
            mockedSecurityUtils.when(() -> com.generix.legalreferential.security.SecurityUtils.getPreferredUsernameCurrentUser()).thenReturn("TEST_USER");

            // Create test SIREN entity in database
            createTestSiren();
        }
        // Create platform request
        platformPutRequest = createPlatformPutRequest();
    }

    private void createTestSiren() {
        Siren siren = new Siren()
            .instanceID(120L)
            .siren("702042755")
            .companyName("Test Company")
            .status(Statut.A)
            .entityType(TypeEntiteDestinataire.PUBLIQUE)
            .diffusible(StatutDiffusion.O);
        siren.setOriginInsert("test");
        // Note: issuer, clientID, and owner will be set automatically by @PrePersist method
        // using the mocked SecurityUtils values
        sirenRepository.saveAndFlush(siren);
    }

    private PlatformPutRequest createPlatformPutRequest() {
        PlatformPutRequest request = new PlatformPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(120);
        request.setIdInstance(idInstance);

        request.setMotif(Motif.C);
        request.setStatut(Statut.A);

        TypePlateforme typePlateforme = TypePlateforme.PPF;
        request.setTypePlateforme(typePlateforme);

        MatriculePlateforme matricule = new MatriculePlateforme();
        matricule.setValue("0145");
        request.setMatriculePlateforme(matricule);

        com.generix.legalreferential.dtov2.flux14v2.Siren siren = new com.generix.legalreferential.dtov2.flux14v2.Siren();
        siren.setValue("702042755"); // Use the same SIREN that we create in the database
        request.setSirenPlateforme(siren);

        RaisonSocialePlateforme raisonSociale = new RaisonSocialePlateforme();
        raisonSociale.setValue("Test Platform Company");
        request.setRaisonSociale(raisonSociale);

        request.setAppellationCommerciale("Test Commercial Name");
        request.setContactPlateforme("test@example.com");

        FormatDate dateDebut = new FormatDate();
        dateDebut.setValue(LocalDate.of(2024, 1, 1));
        request.setDateDebutImmatriculation(dateDebut);

        FormatDate dateFin = new FormatDate();
        dateFin.setValue(LocalDate.of(2024, 12, 31));
        request.setDateFinImmatriculation(dateFin);

        return request;
    }

    @Test
    @Transactional
    void createPlatform() throws Exception {
        try (MockedStatic<SecurityUtils> mockedSecurityUtils = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurityUtils.when(SecurityUtils::getCurrentUserLogin).thenReturn(Optional.of("testuser"));
            mockedSecurityUtils.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("testuser");
            mockedSecurityUtils.when(SecurityUtils::getIssuerCurrentUser).thenReturn("TEST_ISSUER");
            mockedSecurityUtils.when(SecurityUtils::getClientIDCurrentUser).thenReturn("TEST_CLIENT");
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserAnyOfAuthorities(org.mockito.ArgumentMatchers.any())).thenReturn(true);
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserThisAuthority(org.mockito.ArgumentMatchers.any())).thenReturn(true);

            int databaseSizeBeforeCreate = platformRepository.findAll().size();

            // Create the Platform
            restPlatformMockMvc
                .perform(
                    put(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(platformPutRequest))
                )
                .andExpect(status().isOk());

            // Validate the Platform in the database
            var platformList = platformRepository.findAll();
            assertThat(platformList).hasSize(databaseSizeBeforeCreate + 1);
            Platform testPlatform = platformList.get(platformList.size() - 1);
            assertThat(testPlatform.getInstanceID()).isEqualTo(120L);
            assertThat(testPlatform.getPlatformMatricule()).isEqualTo("0145");
            assertThat(testPlatform.getPlatformSiren()).isEqualTo("702042755");
            assertThat(testPlatform.getPlatformCompanyName()).isEqualTo("Test Platform Company");
            assertThat(testPlatform.getPlatformType()).isEqualTo("PPF");
            assertThat(testPlatform.getPlatformStatus()).isEqualTo(Statut.A);
        }
    }

    @Test
    @Transactional
    void createPlatformWithInvalidIdInstance() throws Exception {
        platformPutRequest.setIdInstance(null);

        restPlatformMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(platformPutRequest))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void deletePlatform() throws Exception {
        try (MockedStatic<SecurityUtils> mockedSecurityUtils = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurityUtils.when(SecurityUtils::getCurrentUserLogin).thenReturn(Optional.of("testuser"));
            mockedSecurityUtils.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("testuser");
            mockedSecurityUtils.when(SecurityUtils::getIssuerCurrentUser).thenReturn("TEST_ISSUER");
            mockedSecurityUtils.when(SecurityUtils::getClientIDCurrentUser).thenReturn("TEST_CLIENT");
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserAnyOfAuthorities(org.mockito.ArgumentMatchers.any())).thenReturn(true);
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserThisAuthority(org.mockito.ArgumentMatchers.any())).thenReturn(true);

            // First create a platform
            restPlatformMockMvc
                .perform(
                    put(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(platformPutRequest))
                )
                .andExpect(status().isOk());

            int databaseSizeAfterCreate = platformRepository.findAll().size();

            // Now delete it
            platformPutRequest.setMotif(Motif.S);

            restPlatformMockMvc
                .perform(
                    put(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(platformPutRequest))
                )
                .andExpect(status().isOk());

            // Validate the Platform is deleted from the database
            var platformList = platformRepository.findAll();
            assertThat(platformList).hasSize(databaseSizeAfterCreate - 1);
        }
    }

    @Test
    @Transactional
    void updatePlatform() throws Exception {
        try (MockedStatic<SecurityUtils> mockedSecurityUtils = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurityUtils.when(SecurityUtils::getCurrentUserLogin).thenReturn(Optional.of("testuser"));
            mockedSecurityUtils.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("testuser");
            mockedSecurityUtils.when(SecurityUtils::getIssuerCurrentUser).thenReturn("TEST_ISSUER");
            mockedSecurityUtils.when(SecurityUtils::getClientIDCurrentUser).thenReturn("TEST_CLIENT");
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserAnyOfAuthorities(org.mockito.ArgumentMatchers.any())).thenReturn(true);
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserThisAuthority(org.mockito.ArgumentMatchers.any())).thenReturn(true);

            // First create a platform
            restPlatformMockMvc
                .perform(
                    put(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(platformPutRequest))
                )
                .andExpect(status().isOk());

            // Update the platform
            platformPutRequest.setMotif(Motif.P);
            RaisonSocialePlateforme updatedRaisonSociale = new RaisonSocialePlateforme();
            updatedRaisonSociale.setValue("Updated Platform Company");
            platformPutRequest.setRaisonSociale(updatedRaisonSociale);

            restPlatformMockMvc
                .perform(
                    put(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(platformPutRequest))
                )
                .andExpect(status().isOk());

            // Validate the Platform is updated in the database
            var platformList = platformRepository.findAll();
            Platform testPlatform = platformList.stream()
                .filter(p -> p.getInstanceID().equals(120L))
                .findFirst()
                .orElse(null);
            assertThat(testPlatform).isNotNull();
            assertThat(testPlatform.getPlatformCompanyName()).isEqualTo("Updated Platform Company");
        }
    }

    @Test
    @Transactional
    void createPlatformWithInvalidSiren() throws Exception {
        try (MockedStatic<SecurityUtils> mockedSecurityUtils = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurityUtils.when(SecurityUtils::getCurrentUserLogin).thenReturn(Optional.of("testuser"));
            mockedSecurityUtils.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("testuser");
            mockedSecurityUtils.when(SecurityUtils::getIssuerCurrentUser).thenReturn("TEST_ISSUER");
            mockedSecurityUtils.when(SecurityUtils::getClientIDCurrentUser).thenReturn("TEST_CLIENT");
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserAnyOfAuthorities(org.mockito.ArgumentMatchers.any())).thenReturn(true);
            mockedSecurityUtils.when(() -> SecurityUtils.hasCurrentUserThisAuthority(org.mockito.ArgumentMatchers.any())).thenReturn(true);

            // Set invalid SIREN
            com.generix.legalreferential.dtov2.flux14v2.Siren invalidSiren = new com.generix.legalreferential.dtov2.flux14v2.Siren();
            invalidSiren.setValue("999999999");
            platformPutRequest.setSirenPlateforme(invalidSiren);

            restPlatformMockMvc
                .perform(
                    put(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(platformPutRequest))
                )
                .andExpect(status().isNotFound()); // 404 because SIREN doesn't exist in database
        }
    }
}
