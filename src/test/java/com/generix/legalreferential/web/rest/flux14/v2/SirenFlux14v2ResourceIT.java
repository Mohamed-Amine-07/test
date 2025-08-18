package com.generix.legalreferential.web.rest.flux14.v2;

import static org.assertj.core.api.Assertions.assertThat;

import com.generix.legalreferential.dtov2.enumeration.Statut;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.web.rest.TestUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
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
 * Integration tests for the {@link SirenFlux14v2Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_SYNCHRONIZER" })
class SirenFlux14v2ResourceIT {

    private static final String ENTITY_API_URL = "/ppf/service-synchro/v2/siren";
    private static final Integer DEFAULT_ID_INSTANCE = 120;
    private static final String DEFAULT_SIREN = "702042755";
    private static final String DEFAULT_RAISON_SOCIALE = "Boulangerie Pascale";
    private static final String DEFAULT_MOTIF = "C";
    private static final String DEFAULT_STATUT = "A";
    private static final String DEFAULT_TYPE_ENTITE = "P";
    private static final String DEFAULT_DIFFUSIBLE = "O";

    @Autowired
    private MockMvc restMockMvc;

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private ObjectMapper objectMapper;

    private SirenPutRequest sirenPutRequest;

    private static MockedStatic<SecurityUtils> mockedStatic;

    @BeforeAll
    public static void setUp() {
        mockedStatic = Mockito.mockStatic(SecurityUtils.class);
        mockedStatic.when(SecurityUtils::getCurrentUserLogin).thenReturn(java.util.Optional.of("legalref_admin"));
        mockedStatic.when(SecurityUtils::getIssuerCurrentUser).thenReturn("https://auth.staging.apps.generix.biz/auth/realms/legalreferential2");
        mockedStatic.when(SecurityUtils::getClientIDCurrentUser).thenReturn("legalref_client");
        mockedStatic.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("legalref_admin");
    }

    @BeforeEach
    void initTest() {
        sirenPutRequest = createSirenPutRequest();
    }

    @Test
    @Transactional
    void putSiren_CreateNew_Success() throws Exception {
        int databaseSizeBeforeCreate = sirenRepository.findAll().size();

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isOk());

        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeCreate + 1);

        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getInstanceID()).isEqualTo(DEFAULT_ID_INSTANCE.longValue());
        assertThat(testSiren.getSiren()).isEqualTo(DEFAULT_SIREN);
        assertThat(testSiren.getCompanyName()).isEqualTo(DEFAULT_RAISON_SOCIALE);
        assertThat(testSiren.getStatus()).isEqualTo(Statut.A);
        assertThat(testSiren.getEntityType()).isEqualTo(TypeEntiteDestinataire.PUBLIQUE);
    }

    @Test
    @Transactional
    void putSiren_UpdateExisting_Success() throws Exception {
        // Initialize the database with existing siren
        Siren existingSiren = createExistingSiren();
        sirenRepository.saveAndFlush(existingSiren);

        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();

        // Update the siren
        sirenPutRequest.setRaisonSociale("Updated Company Name");
        sirenPutRequest.setStatut("I");

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isOk());

        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);

        Siren updatedSiren = sirenRepository.findById(DEFAULT_ID_INSTANCE.longValue()).orElseThrow();
        assertThat(updatedSiren.getCompanyName()).isEqualTo("Updated Company Name");
        assertThat(updatedSiren.getStatus()).isEqualTo(Statut.I);
    }

    @Test
    @Transactional
    void putSiren_WithTypeEntiteA_Success() throws Exception {
        sirenPutRequest.setTypeEntite("A");

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isOk());

        Siren testSiren = sirenRepository.findById(DEFAULT_ID_INSTANCE.longValue()).orElseThrow();
        assertThat(testSiren.getEntityType()).isEqualTo(TypeEntiteDestinataire.ASSUJETTI);
    }

    @Test
    @Transactional
    void putSiren_WithNullValues_Success() throws Exception {
        sirenPutRequest.setStatut(null);
        sirenPutRequest.setTypeEntite(null);

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isOk());

        // Should still create/update successfully with null values using defaults
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).isNotEmpty();

        // Verify that default values were applied
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getStatus()).isEqualTo(Statut.A); // Default status
        assertThat(testSiren.getEntityType()).isEqualTo(TypeEntiteDestinataire.PUBLIQUE); // Default entity type
    }

    @Test
    @Transactional
    void putSiren_WithInvalidStatut_BadRequest() throws Exception {
        sirenPutRequest.setStatut("INVALID");

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void putSiren_WithInvalidTypeEntite_BadRequest() throws Exception {
        sirenPutRequest.setTypeEntite("INVALID");

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void putSiren_WithValidationErrors_BadRequest() throws Exception {
        // Test with invalid JSON structure
        String invalidJson = "{ \"invalid\": \"json\" }";

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(invalidJson)
            )
            .andExpect(status().isBadRequest());
    }

    private SirenPutRequest createSirenPutRequest() {
        SirenPutRequest request = new SirenPutRequest();
        request.setIdInstance(DEFAULT_ID_INSTANCE);
        request.setMotif(DEFAULT_MOTIF);
        request.setStatut(DEFAULT_STATUT);
        request.setSiren(DEFAULT_SIREN);
        request.setRaisonSociale(DEFAULT_RAISON_SOCIALE);
        request.setTypeEntite(DEFAULT_TYPE_ENTITE);
        request.setDiffusible(DEFAULT_DIFFUSIBLE);
        return request;
    }

    private Siren createExistingSiren() {
        Siren siren = new Siren();
        siren.setInstanceID(DEFAULT_ID_INSTANCE.longValue());
        siren.setSiren(DEFAULT_SIREN);
        siren.setCompanyName("Original Company Name");
        siren.setStatus(Statut.A);
        siren.setEntityType(TypeEntiteDestinataire.PUBLIQUE);
        siren.setIssuer("https://auth.staging.apps.generix.biz/auth/realms/legalreferential2");
        siren.setClientID("legalref_client");
        siren.setOwner("system");
        return siren;
    }

    @AfterAll
    public static void tearDown() {
        if (mockedStatic != null) {
            mockedStatic.close();
        }
    }
}
