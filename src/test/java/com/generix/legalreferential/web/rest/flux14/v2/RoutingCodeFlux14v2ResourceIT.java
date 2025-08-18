package com.generix.legalreferential.web.rest.flux14.v2;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.repository.SiretRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import com.generix.legalreferential.security.SecurityUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for the {@link RoutingCodeFlux14v2Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_SYNCHRONIZER" })
class RoutingCodeFlux14v2ResourceIT {

    private static final String ENTITY_API_URL = "/ppf/service-synchro/v2/code-routage";
    private static final Integer DEFAULT_ID_INSTANCE = 120;
    private static final String DEFAULT_SIRET = "70204275500240";
    private static final String DEFAULT_IDENTIFIANT_ROUTAGE = "dcsc456sdcsdcs556";
    private static final String DEFAULT_LIBELLE_CODE_ROUTAGE = "Libellé Code routage";

    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "system";

    public static MockedStatic<SecurityUtils> mockedStatic;

    @Autowired
    private MockMvc restMockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RoutingCodeRepository routingCodeRepository;

    @Autowired
    private SiretRepository siretRepository;

    private RoutingCodePutRequest routingCodePutRequest;
    private Siret siret;

    @BeforeAll
    static void initForAllTest() {
        initStaticSecurityUtils();
    }

    @AfterAll
    static void tearDown() {
        if (mockedStatic != null) {
            mockedStatic.close();
        }
    }

    private static void initStaticSecurityUtils() {
        mockedStatic = Mockito.mockStatic(SecurityUtils.class);
        mockedStatic.when(() -> SecurityUtils.getIssuerCurrentUser()).thenReturn(DEFAULT_ISSUER);
        mockedStatic.when(() -> SecurityUtils.getClientIDCurrentUser()).thenReturn(DEFAULT_CLIENTID);
        mockedStatic.when(() -> SecurityUtils.getPreferredUsernameCurrentUser()).thenReturn(DEFAULT_OWNER);
    }

    @BeforeEach
    void initTest() {
        // Create a test siret first
        siret = new Siret();
        siret.setSiret(DEFAULT_SIRET);
        siret.setInstanceID(1L);
        siret.setStatus(Statut.A);
        siret.setEstablishmentType(com.generix.legalreferential.domain.enumeration.EstablishmentType.P);
        siret.setDenomination("Test Establishment");
        siret.setIssuer(DEFAULT_ISSUER);
        siret.setClientID(DEFAULT_CLIENTID);
        siret.setOwner(DEFAULT_OWNER);
        siret = siretRepository.saveAndFlush(siret);

        // Create the routing code put request
        routingCodePutRequest = new RoutingCodePutRequest();

        IdInstance idInstance = new IdInstance();
        idInstance.setValue(DEFAULT_ID_INSTANCE);
        routingCodePutRequest.setIdInstance(idInstance);

        Motif motif = Motif.C;
        routingCodePutRequest.setMotif(motif);

        Statut statut = Statut.A;
        routingCodePutRequest.setStatut(statut);

        com.generix.legalreferential.dtov2.flux14v2.Siret siretDto =
            new com.generix.legalreferential.dtov2.flux14v2.Siret();
        siretDto.setValue(DEFAULT_SIRET);
        routingCodePutRequest.setSiret(siretDto);

        IdentifiantRoutage identifiantRoutage = new IdentifiantRoutage();
        identifiantRoutage.setValue(DEFAULT_IDENTIFIANT_ROUTAGE);
        routingCodePutRequest.setIdentifiantRoutage(identifiantRoutage);

        LibelleCodeRoutage libelleCodeRoutage = new LibelleCodeRoutage();
        libelleCodeRoutage.setValue(DEFAULT_LIBELLE_CODE_ROUTAGE);
        routingCodePutRequest.setLibelleCodeRoutage(libelleCodeRoutage);

        routingCodePutRequest.setGestionEngagementJuridique(false);
    }

    @Test
    @Transactional
    void putCodeRoutage_Create_ShouldReturn200() throws Exception {
        restMockMvc.perform(put(ENTITY_API_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(routingCodePutRequest)))
                .andExpect(status().isOk());
    }

    @Test
    @Transactional
    void putCodeRoutage_Update_ShouldReturn200() throws Exception {
        // First create a routing code
        RoutingCode existingRoutingCode = new RoutingCode();
        existingRoutingCode.setInstanceID(DEFAULT_ID_INSTANCE.longValue());
        existingRoutingCode.setRoutingCodeID(DEFAULT_IDENTIFIANT_ROUTAGE);
        existingRoutingCode.setRoutingCodeLabel(DEFAULT_LIBELLE_CODE_ROUTAGE);
        existingRoutingCode.setStatus(Statut.A);
        existingRoutingCode.setAdministrativeStatus("A"); // Set the required administrativeStatus field
        existingRoutingCode.setFkRoutingCodeSiret(siret);
        existingRoutingCode.setLegalEngagementManagement(false);
        routingCodeRepository.saveAndFlush(existingRoutingCode);

        // Update the routing code
        LibelleCodeRoutage updatedLibelle = new LibelleCodeRoutage();
        updatedLibelle.setValue("Updated Libellé");
        routingCodePutRequest.setLibelleCodeRoutage(updatedLibelle);

        restMockMvc.perform(put(ENTITY_API_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(routingCodePutRequest)))
                .andExpect(status().isOk());
    }

    @Test
    @Transactional
    void putCodeRoutage_Delete_ShouldReturn200() throws Exception {
        // First create a routing code
        RoutingCode existingRoutingCode = new RoutingCode();
        existingRoutingCode.setInstanceID(DEFAULT_ID_INSTANCE.longValue());
        existingRoutingCode.setRoutingCodeID(DEFAULT_IDENTIFIANT_ROUTAGE);
        existingRoutingCode.setRoutingCodeLabel(DEFAULT_LIBELLE_CODE_ROUTAGE);
        existingRoutingCode.setStatus(Statut.A);
        existingRoutingCode.setAdministrativeStatus("A"); // Set the required administrativeStatus field
        existingRoutingCode.setFkRoutingCodeSiret(siret);
        existingRoutingCode.setLegalEngagementManagement(false);
        routingCodeRepository.saveAndFlush(existingRoutingCode);

        // Delete the routing code (motif S)
        Motif deleteMotif = Motif.S;
        routingCodePutRequest.setMotif(deleteMotif);

        restMockMvc.perform(put(ENTITY_API_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(routingCodePutRequest)))
                .andExpect(status().isOk());
    }

    @Test
    @Transactional
    void putCodeRoutage_InvalidIdInstance_ShouldReturn400() throws Exception {
        routingCodePutRequest.setIdInstance(null);

        restMockMvc.perform(put(ENTITY_API_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(routingCodePutRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void putCodeRoutage_WithAddress_ShouldReturn200() throws Exception {
        Adresse adresse = new Adresse();
        adresse.setLigneAdresse1("123 Test Street");
        adresse.setLigneAdresse2("Apt 4B");
        adresse.setLocalite("Test City");
        adresse.setCodePostal("12345");
        adresse.setCodePays("FR");
        routingCodePutRequest.setAdresse(adresse);

        restMockMvc.perform(put(ENTITY_API_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(routingCodePutRequest)))
                .andExpect(status().isOk());
    }
}
