package com.generix.legalreferential.web.rest.flux14.v2;

import static org.assertj.core.api.Assertions.assertThat;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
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
 * Integration tests for the {@link SiretFlux14v2Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = "LEGALREF_SYNCHRONIZER")
class SiretFlux14v2ResourceIT {

    private static final String ENTITY_API_URL = "/ppf/service-synchro/v2/siret";

    private static final Integer DEFAULT_ID_INSTANCE = 120;
    private static final String DEFAULT_SIRET = "70204275500240";
    private static final String DEFAULT_DENOMINATION = "Boulangerie Pascale";
    private static final String DEFAULT_DIFFUSIBLE = "O";
    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "system";

    @Autowired
    private SiretRepository siretRepository;

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private SiretPutRequest siretPutRequest;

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

    public static MockedStatic<SecurityUtils> mockedStatic;

    @BeforeEach
    void setUp() {
        siretPutRequest = createSiretPutRequest();
    }

    @Test
    @Transactional
    void putSiret_CreateNew_Success() throws Exception {
        // Initialize the database with a valid Siren
        Siren validSiren = createValidSiren();
        sirenRepository.saveAndFlush(validSiren);

        int databaseSizeBeforeCreate = siretRepository.findAll().size();

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretPutRequest))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeCreate + 1);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getInstanceID()).isEqualTo(DEFAULT_ID_INSTANCE.longValue());
        assertThat(testSiret.getSiret()).isEqualTo(DEFAULT_SIRET);
        assertThat(testSiret.getDenomination()).isEqualTo(DEFAULT_DENOMINATION);
        assertThat(testSiret.getStatus()).isEqualTo(Statut.A);
        assertThat(testSiret.getEstablishmentType()).isEqualTo(EstablishmentType.P);
    }

    @Test
    @Transactional
    void putSiret_UpdateExisting_Success() throws Exception {
        // Initialize the database with existing siret and siren
        Siren validSiren = createValidSiren();
        sirenRepository.saveAndFlush(validSiren);

        Siret existingSiret = createExistingSiret();
        existingSiret.setFkSiretSiren(validSiren);
        siretRepository.saveAndFlush(existingSiret);

        int databaseSizeBeforeUpdate = siretRepository.findAll().size();

        // Update the siret
        siretPutRequest.getDenomination().setValue("Updated Company Name");
        siretPutRequest.setStatut(Statut.I);

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretPutRequest))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.stream()
            .filter(s -> s.getInstanceID().equals(DEFAULT_ID_INSTANCE.longValue()))
            .findFirst()
            .orElse(null);
        assertThat(testSiret).isNotNull();
        assertThat(testSiret.getDenomination()).isEqualTo("Updated Company Name");
        assertThat(testSiret.getStatus()).isEqualTo(Statut.I);
    }

    @Test
    @Transactional
    void putSiret_WithValidValues_Success() throws Exception {
        // Initialize the database with a valid Siren
        Siren validSiren = createValidSiren();
        sirenRepository.saveAndFlush(validSiren);

        // Create request with all required fields
        SiretPutRequest requestWithValidValues = new SiretPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(121);
        requestWithValidValues.setIdInstance(idInstance);

        requestWithValidValues.setMotif(Motif.C);
        requestWithValidValues.setStatut(Statut.A);
        requestWithValidValues.setTypeEtablissement(TypeEtablissement.P);

        com.generix.legalreferential.dtov2.flux14v2.Siret siret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siret.setValue("70204275500241");
        requestWithValidValues.setSiret(siret);

        Denomination denomination = new Denomination();
        denomination.setValue("Test Company");
        requestWithValidValues.setDenomination(denomination);

        requestWithValidValues.setDiffusible(Diffusible.O);

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(requestWithValidValues))
            )
            .andExpect(status().isOk());

        // Should create successfully
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).isNotEmpty();

        // Verify that values were applied correctly
        Siret testSiret = siretList.stream()
            .filter(s -> s.getInstanceID().equals(121L))
            .findFirst()
            .orElse(null);
        assertThat(testSiret).isNotNull();
        assertThat(testSiret.getStatus()).isEqualTo(Statut.A);
        assertThat(testSiret.getEstablishmentType()).isEqualTo(EstablishmentType.P);
        assertThat(testSiret.getDenomination()).isEqualTo("Test Company");
    }

    @Test
    @Transactional
    void putSiret_WithInvalidIdInstance_BadRequest() throws Exception {
        siretPutRequest.setIdInstance(null);

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretPutRequest))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void putSiret_WithMissingSiren_NotFound() throws Exception {
        // Don't create the Siren in the database - should fail

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretPutRequest))
            )
            .andExpect(status().isNotFound()); // Should fail due to missing Siren
    }

    @Test
    @Transactional
    void putSiret_DeletionMotif_Success() throws Exception {
        // Initialize the database with existing siret and siren
        Siren validSiren = createValidSiren();
        sirenRepository.saveAndFlush(validSiren);

        Siret existingSiret = createExistingSiret();
        existingSiret.setFkSiretSiren(validSiren);
        siretRepository.saveAndFlush(existingSiret);

        // Set motif to S (deletion)
        siretPutRequest.setMotif(Motif.S);

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretPutRequest))
            )
            .andExpect(status().isOk());

        // Verify the siret was deleted
        List<Siret> siretList = siretRepository.findAll();
        boolean siretExists = siretList.stream()
            .anyMatch(s -> s.getInstanceID().equals(DEFAULT_ID_INSTANCE.longValue()));
        assertThat(siretExists).isFalse();
    }

    private SiretPutRequest createSiretPutRequest() {
        SiretPutRequest request = new SiretPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(DEFAULT_ID_INSTANCE);
        request.setIdInstance(idInstance);

        request.setMotif(Motif.C);
        request.setStatut(Statut.A);

        com.generix.legalreferential.dtov2.flux14v2.Siret siret = new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siret.setValue(DEFAULT_SIRET);
        request.setSiret(siret);

        request.setTypeEtablissement(TypeEtablissement.P);

        Denomination denomination = new Denomination();
        denomination.setValue(DEFAULT_DENOMINATION);
        request.setDenomination(denomination);

        request.setDiffusible(Diffusible.O);

        return request;
    }

    private Siren createValidSiren() {
        Siren siren = new Siren();
        siren.setInstanceID(DEFAULT_ID_INSTANCE.longValue());
        siren.setSiren("702042755"); // First 9 digits of SIRET
        siren.setCompanyName("Test Company");
        siren.setStatus(Statut.A);
        siren.setEntityType(TypeEntiteDestinataire.PUBLIQUE);
        siren.setDiffusible(StatutDiffusion.O);
        siren.setIssuer(DEFAULT_ISSUER);
        siren.setClientID(DEFAULT_CLIENTID);
        siren.setOwner(DEFAULT_OWNER);
        return siren;
    }

    private Siret createExistingSiret() {
        Siret siret = new Siret();
        siret.setInstanceID(DEFAULT_ID_INSTANCE.longValue());
        siret.setSiret(DEFAULT_SIRET);
        siret.setDenomination("Original Company Name");
        siret.setStatus(Statut.A);
        siret.setEstablishmentType(EstablishmentType.P);
        siret.setDiffusible(StatutDiffusion.O);
        siret.setIssuer(DEFAULT_ISSUER);
        siret.setClientID(DEFAULT_CLIENTID);
        siret.setOwner(DEFAULT_OWNER);
        return siret;
    }

    @AfterAll
    public static void tearDown() {
        if (mockedStatic != null) {
            mockedStatic.close();
            mockedStatic = null;
        }
    }
}
