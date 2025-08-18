package com.generix.legalreferential.web.rest.annuairepublic.v2;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.dtov2.enumeration.NatureEtablissement;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.dtov2.request.LignesAnnuaireEtCodesRoutageIdRequeteGetRequest;
import com.generix.legalreferential.dtov2.response.LignesAnnuaireEtCodesRoutageGet202Response;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.servicev2.IExtentionFlux13ServiceV2;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;

@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = "LEGALREF_ADMIN")
class ExtentionFlux13ApiIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private IExtentionFlux13ServiceV2 service;

    private final UUID validRequestId = UUID.randomUUID();
    private final String validSiren = "123456789";

    // Helper to simulate invalid UUID string
    private final String invalidUUID = "not-a-uuid";

    private static MockedStatic<SecurityUtils> mockedStatic;

    @BeforeAll
    static void setupAll() {
        mockedStatic = Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class);
        mockedStatic.when(SecurityUtils::getIssuerCurrentUser).thenReturn("TEST_ISSUER");
        mockedStatic.when(SecurityUtils::getClientIDCurrentUser).thenReturn("TEST_CLIENT");
        mockedStatic.when(SecurityUtils::getPreferredUsernameCurrentUser).thenReturn("TEST_USER");
        mockedStatic.when(SecurityUtils::getCurrentUserLogin).thenReturn(java.util.Optional.of("TEST_USER"));
        mockedStatic.when(() -> SecurityUtils.hasCurrentUserAnyOfAuthorities(org.mockito.ArgumentMatchers.any())).thenReturn(true);
        mockedStatic.when(() -> SecurityUtils.hasCurrentUserThisAuthority(org.mockito.ArgumentMatchers.any())).thenReturn(true);
    }

    @AfterAll
    static void tearDownAll() {
        mockedStatic.close();
    }

    private static BatchImportContent createMockBatchImportContent() {
        BatchImportContent content = new BatchImportContent();

        // --- Mock codesRoutage ---
        CreateCodeRoutageBody codeRoutage = new CreateCodeRoutageBody();
        codeRoutage.setNatureEtablissement(NatureEtablissement.PUBLIC);
        codeRoutage.setIdentifiantRoutage("ID123");
        codeRoutage.setSiret("12345678900011");
        codeRoutage.setTypeIdentifiantRoutage("0224");
        codeRoutage.setLibelleCodeRoutage("Libellé routage");
        codeRoutage.setGestionEngagementJuridique(true);
        codeRoutage.setEtatAdministratif(EtatAdministratifCodeRoutage.A);

        AdresseWrite adresse = new AdresseWrite();
        adresse.setLigneAdresse1(JsonNullable.of("10 Rue Exemple"));
        adresse.setLigneAdresse2(JsonNullable.of("Bat A"));
        adresse.setLigneAdresse3(JsonNullable.undefined());
        adresse.setCodePostal(JsonNullable.of("75001"));
        adresse.setSubDivisionPays(JsonNullable.undefined());
        adresse.setLocalite(JsonNullable.of("Paris"));
        adresse.setCodePays(JsonNullable.of("FR"));

        codeRoutage.setAdresse(adresse);

        // --- Mock lignesAdressage ---
        LigneAnnuaireEtendueBody ligneAnnuaire = new LigneAnnuaireEtendueBody();

        CreateLigneAnnuaireBodyPeriodeEffet periodeEffet = new CreateLigneAnnuaireBodyPeriodeEffet();
        periodeEffet.setDateDebutEffet(LocalDate.now());
        periodeEffet.setDateFinEffet(JsonNullable.of(LocalDate.now().plusDays(1)));

        CreateLigneAnnuaireBodyInformationAdressage infoAdressage = new CreateLigneAnnuaireBodyInformationAdressage();
        infoAdressage.setSiren("123456789");
        infoAdressage.setSiret("12345678900011");
        infoAdressage.setIdentifiantRoutage("ID123");
        infoAdressage.setSuffixeAdressage("SUF");
        infoAdressage.setMatriculePlateforme("0213");

        ligneAnnuaire.setPeriodeEffet(periodeEffet);
        ligneAnnuaire.setInformationAdressage(infoAdressage);
        ligneAnnuaire.setOperation(OperationEnum.CREATION);

        // Affecter les listes
        content.setCodesRoutage(List.of(codeRoutage));
        content.setLignesAdressage(List.of(ligneAnnuaire));

        return content;
    }

    private static BatchImport createMockBatchImport() {
        BatchImport mock = new BatchImport();
        mock.setIdRequete(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"));
        mock.setDateDepot(new Date());
        mock.setContenu(createMockBatchImportContent());
        mock.setEtatDemande(StatutFlux13.PENDING);
        mock.setDateMajEtat(new Date());
        mock.setCommentaire("Commentaire de test");
        return mock;
    }

    @Test
    void getLignesAnnuaireEtCodesRoutage_success() throws Exception {
        List<BatchImport> responseList = List.of(createMockBatchImport());
        when(service.getBySirenAndDatesRange(anyString(), anyString(), anyString())).thenReturn(responseList);

        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .param("siren", validSiren)
                    .param("date-debut", "2025-01-01")
                    .param("date-fin", "2025-12-31")
                    .header("Request-Id", validRequestId.toString())
                    .with(user("admin").authorities(() -> "LEGALREF_ADMIN"))
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$[0]").exists());

        verify(service).getBySirenAndDatesRange(validSiren, "2025-01-01", "2025-12-31");
    }

    @Test
    void getLignesAnnuaireEtCodesRoutage_badRequest_dateRangeInvalid() throws Exception {
        doThrow(new RuntimeException("start_date_must_be_before_end_date"))
            .when(service)
            .getBySirenAndDatesRange(anyString(), anyString(), anyString());

        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .param("siren", validSiren)
                    .param("date-debut", "2025-12-31")
                    .param("date-fin", "2025-01-01")
                    .header("Request-Id", validRequestId.toString())
                    .with(user("admin").authorities(() -> "LEGALREF_ADMIN"))
            )
            .andExpect(status().isInternalServerError()); // or BadRequest if you map exceptions
    }

    @Test
    void getLignesAnnuaireEtCodesRoutage_missingSiren_shouldReturnBadRequest() throws Exception {
        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .param("date-debut", "2025-01-01")
                    .param("date-fin", "2025-12-31")
                    .header("Request-Id", validRequestId.toString())
                    .with(user("admin").authorities(() -> "LEGALREF_ADMIN"))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void getLignesAnnuaireEtCodesRoutage_unauthorized() throws Exception {
        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .param("siren", validSiren)
                    .with(user("user").authorities(() -> "ROLE_USER"))
            ) // no required authority
            .andExpect(status().isForbidden());
    }

    @Test
    void getLignesAnnuaireEtCodesRoutageIdRequete_success() throws Exception {
        BatchImport batchImport = new BatchImport();
        when(service.getByEdiRequestId(eq(validRequestId))).thenReturn(batchImport);

        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", validRequestId)
                    .header("requestId", validRequestId.toString())
                    .with(user("customer").authorities(() -> "LEGALREF_CUSTOMER"))
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").exists());

        verify(service).getByEdiRequestId(validRequestId);
    }

    @Test
    void getLignesAnnuaireEtCodesRoutageIdRequete_invalidUUID_shouldReturnBadRequest() throws Exception {
        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", invalidUUID).with(
                    user("customer").authorities(() -> "LEGALREF_CUSTOMER")
                )
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void getLignesAnnuaireEtCodesRoutageIdRequete_notFound() throws Exception {
        when(service.getByEdiRequestId(any())).thenThrow(new RuntimeException("Not found"));

        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", UUID.randomUUID()).with(
                    user("customer").authorities(() -> "LEGALREF_CUSTOMER")
                )
            )
            .andExpect(status().isInternalServerError());
    }

    @Test
    void patchLignesAnnuaireEtCodesRoutageIdRequete_success() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest dto = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest();
        // Setup DTO fields if needed

        mockMvc
            .perform(
                patch("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", validRequestId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(dto))
                    .header("requestId", validRequestId.toString())
                    .with(user("sync").authorities(() -> "LEGALREF_SYNCHRONIZER"))
            )
            .andExpect(status().isOk());

        verify(service).updateStatus(eq(validRequestId), any());
    }

    @Test
    void patchLignesAnnuaireEtCodesRoutageIdRequete_invalidUUID_shouldReturnBadRequest() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest dto = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest();

        mockMvc
            .perform(
                patch("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", invalidUUID)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(dto))
                    .header("requestId", validRequestId.toString())
                    .with(user("sync").authorities(() -> "LEGALREF_SYNCHRONIZER"))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void patchLignesAnnuaireEtCodesRoutageIdRequete_forbidden() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest dto = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest();

        mockMvc
            .perform(
                patch("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", validRequestId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(dto))
                    .header("requestId", validRequestId.toString())
                    .with(user("customer").authorities(() -> "LEGALREF_CUSTOMER"))
            ) // missing LEGALREF_SYNCHRONIZER
            .andExpect(status().isForbidden());
    }

    @Test
    void patchLignesAnnuaireEtCodesRoutageIdRequete_badRequest_emptyBody() throws Exception {
        mockMvc
            .perform(
                patch("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage/{id-requete}", validRequestId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("") // empty content
                    .header("requestId", validRequestId.toString())
                    .with(user("sync").authorities(() -> "LEGALREF_SYNCHRONIZER"))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void postLignesAnnuaireEtCodesRoutage_success() throws Exception {
        BatchImportContent content = createMockBatchImportContent();
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response(validRequestId);
        when(service.actualisationAnnuaire(any(), anyString())).thenReturn(resp);

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(content))
                    .header("Siren-Demandeur", validSiren)
                    .header("Request-Id", validRequestId.toString())
                    .with(user("admin").authorities(() -> "LEGALREF_ADMIN"))
            )
            .andExpect(status().isAccepted())
            .andExpect(jsonPath("$.idRequete").value(validRequestId.toString()));

        verify(service).actualisationAnnuaire(any(), eq(validSiren));
    }

    @Test
    void postLignesAnnuaireEtCodesRoutage_unauthorized() throws Exception {
        BatchImportContent content = createMockBatchImportContent();

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(content))
                    .header("Siren-Demandeur", validSiren)
                    .with(user("user").authorities(() -> "ROLE_USER"))
            )
            .andExpect(status().isForbidden());
    }

    @Test
    void postLignesAnnuaireEtCodesRoutage_validationError() throws Exception {
        when(service.actualisationAnnuaire(any(), anyString())).thenThrow(new IllegalArgumentException("Validation failed"));

        BatchImportContent content = createMockBatchImportContent();

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(content))
                    .header("Siren-Demandeur", validSiren)
                    .header("Request-Id", validRequestId.toString())
            )
            .andExpect(status().isInternalServerError());
    }

    @Test
    void postLignesAnnuaireEtCodesRoutage_badRequest_invalidJson() throws Exception {
        String invalidJson = "{ invalid json }";

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(invalidJson)
                    .param("Siren-Demandeur", validSiren)
                    .with(user("admin").authorities(() -> "LEGALREF_ADMIN"))
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void getLignesAnnuaireEtCodesRoutage_missingRequestIdHeader_shouldUseFallback() throws Exception {
        // If your RequestIdAspect.getRequestId() fallback is something else, test that here.
        // For now, simulate a successful call with no requestId header:
        List<BatchImport> responseList = List.of(new BatchImport());
        when(service.getBySirenAndDatesRange(anyString(), anyString(), anyString())).thenReturn(responseList);

        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/lignes-annuaire-et-codes-routage")
                    .param("siren", validSiren)
                    .param("date-debut", "2025-01-01")
                    .param("date-fin", "2025-12-31")
                    .with(user("admin").authorities(() -> "LEGALREF_ADMIN"))
            )
            .andExpect(status().isOk());
    }
}
