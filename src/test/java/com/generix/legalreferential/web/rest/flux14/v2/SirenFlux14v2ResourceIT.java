package com.generix.legalreferential.web.rest.flux14.v2;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;

import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.web.rest.TestUtil;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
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
@WithMockUser(authorities = "LEGALREF_SYNCHRONIZER")
class SirenFlux14v2ResourceIT {

    private static final String ENTITY_API_URL = "/ppf/service-synchro/v2/siren";

    private static MockedStatic<com.generix.legalreferential.security.SecurityUtils> mockedStatic;

    private static final Integer DEFAULT_ID_INSTANCE = 120;
    private static final String DEFAULT_SIREN = "702042755";
    private static final String DEFAULT_RAISON_SOCIALE = "Boulangerie Pascale";
    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "system";

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private SirenPutRequest sirenPutRequest;

    @BeforeEach
    void initTest() {
        // Initialize SecurityUtils mock if not already done
        if (mockedStatic == null) {
            mockedStatic = org.mockito.Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class);
            mockedStatic
                .when(com.generix.legalreferential.security.SecurityUtils::getIssuerCurrentUser)
                .thenReturn("https://auth.staging.apps.generix.biz/auth/realms/legalreferential2");
            mockedStatic.when(com.generix.legalreferential.security.SecurityUtils::getClientIDCurrentUser).thenReturn("client_app");
            mockedStatic.when(com.generix.legalreferential.security.SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("admin");
        }

        // Create the siren put request
        sirenPutRequest = new SirenPutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(DEFAULT_ID_INSTANCE);
        sirenPutRequest.setIdInstance(idInstance);

        sirenPutRequest.setMotif(Motif.C);
        sirenPutRequest.setStatut(Statut.A);

        com.generix.legalreferential.dtov2.flux14v2.Siren siren = new com.generix.legalreferential.dtov2.flux14v2.Siren();
        siren.setValue(DEFAULT_SIREN);
        sirenPutRequest.setSiren(siren);

        RaisonSocialeDestinataire raisonSociale = new RaisonSocialeDestinataire();
        raisonSociale.setValue(DEFAULT_RAISON_SOCIALE);
        sirenPutRequest.setRaisonSociale(raisonSociale);

        sirenPutRequest.setTypeEntite(com.generix.legalreferential.dtov2.flux14v2.TypeEntite.P);
        sirenPutRequest.setDiffusible(StatutDiffusion.O);
    }

    @AfterEach
    void tearDown() {
        // Close SecurityUtils mock
        if (mockedStatic != null) {
            mockedStatic.close();
            mockedStatic = null;
        }
    }

    @Test
    @Transactional
    void putSiren_WithValidValues_Success() throws Exception {
        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenPutRequest))
            )
            .andExpect(status().isOk());
    }

    @Test
    @Transactional
    void putSiren_WithNullIdInstance_BadRequest() throws Exception {
        // Set idInstance to null to trigger validation error
        sirenPutRequest.setIdInstance(null);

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
    void putSiren_WithNullIdInstanceValue_BadRequest() throws Exception {
        // Set idInstance value to null to trigger validation error
        IdInstance idInstance = new IdInstance();
        idInstance.setValue(null);
        sirenPutRequest.setIdInstance(idInstance);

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
    void putSiren_DeleteMotif_Success() throws Exception {
        // First create a Siren to delete
        Siren existingSiren = new Siren()
            .instanceID(DEFAULT_ID_INSTANCE.longValue())
            .siren(DEFAULT_SIREN)
            .companyName(DEFAULT_RAISON_SOCIALE)
            .status(Statut.A)
            .entityType(TypeEntiteDestinataire.PUBLIQUE)
            .diffusible(StatutDiffusion.O);
        existingSiren.setOriginInsert("test");
        existingSiren.setIssuer(DEFAULT_ISSUER);
        existingSiren.setClientID(DEFAULT_CLIENTID);
        existingSiren.setOwner(DEFAULT_OWNER);
        sirenRepository.saveAndFlush(existingSiren);

        // Create a delete request with all required fields (as per schema requirements)
        SirenPutRequest deleteRequest = new SirenPutRequest();
        IdInstance idInstance = new IdInstance();
        idInstance.setValue(DEFAULT_ID_INSTANCE);
        deleteRequest.setIdInstance(idInstance);
        deleteRequest.setMotif(Motif.S);

        // All fields are mandatory even for deletion as per schema
        com.generix.legalreferential.dtov2.flux14v2.Siren siren = new com.generix.legalreferential.dtov2.flux14v2.Siren();
        siren.setValue(DEFAULT_SIREN);
        deleteRequest.setSiren(siren);

        RaisonSocialeDestinataire raisonSociale = new RaisonSocialeDestinataire();
        raisonSociale.setValue(DEFAULT_RAISON_SOCIALE);
        deleteRequest.setRaisonSociale(raisonSociale);

        deleteRequest.setStatut(Statut.A);
        deleteRequest.setTypeEntite(com.generix.legalreferential.dtov2.flux14v2.TypeEntite.P);
        deleteRequest.setDiffusible(StatutDiffusion.O);

        restMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(deleteRequest))
            )
            .andExpect(status().isOk());
    }


}
