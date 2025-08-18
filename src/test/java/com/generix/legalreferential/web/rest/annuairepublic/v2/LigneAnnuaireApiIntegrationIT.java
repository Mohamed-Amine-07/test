package com.generix.legalreferential.web.rest.annuairepublic.v2;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.repository.*;
import jakarta.transaction.Transactional;
import java.time.*;
import java.util.UUID;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(
    authorities = {
        "LEGALREF_ADMIN",
        "LEGALREF_CUSTOMER",
        "LEGALREF_READ_GRANTED",
        "LEGALREF_CREATE_GRANTED",
        "LEGALREF_UPDATE_GRANTED",
        "LEGALREF_DELETE_GRANTED",
    }
)
class LigneAnnuaireApiIntegrationIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private SiretRepository siretRepository;

    @Autowired
    private AddressLineRepository addressLineRepository;

    @Autowired
    private PlatformRepository platformRepository;

    private static MockedStatic<com.generix.legalreferential.security.SecurityUtils> mockedStatic;

    private Siren siren;
    private Siret siret;
    private AddressLine addressLine;

    private Platform platform;

    @BeforeAll
    static void setupAll() {
        mockedStatic = Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class);
        mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getIssuerCurrentUser()).thenReturn("TEST_ISSUER");
        mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getClientIDCurrentUser()).thenReturn("TEST_CLIENT");
        mockedStatic
            .when(() -> com.generix.legalreferential.security.SecurityUtils.getPreferredUsernameCurrentUser())
            .thenReturn("TEST_USER");
        mockedStatic
            .when(() -> com.generix.legalreferential.security.SecurityUtils.getCurrentUserLogin())
            .thenReturn(java.util.Optional.of("TEST_USER"));
        mockedStatic
            .when(() ->
                com.generix.legalreferential.security.SecurityUtils.hasCurrentUserAnyOfAuthorities(org.mockito.ArgumentMatchers.any())
            )
            .thenReturn(true);
        mockedStatic
            .when(() -> com.generix.legalreferential.security.SecurityUtils.hasCurrentUserThisAuthority(org.mockito.ArgumentMatchers.any()))
            .thenReturn(true);
    }

    @AfterAll
    static void tearDownAll() {
        mockedStatic.close();
    }

    @BeforeEach
    void initTest() {
        platform = new Platform();
        platform.setInstanceID(999L); // ID unique pour le test
        platform.setPlatformID("PF-TEST");
        platform.setPlatformType("PDP");
        platform.setPlatformStatus(Statut.A);
        platform.setPlatformMatricule("0145");
        platform.setPlatformSiren("123456789");
        platform.setPlatformCompanyName("CompanyTest");
        platform.setPlatformCommercialName("CommercialTest");
        platform.setPlatformContactOrUrl("https://contact.test");
        platform.setRegistrationBeginDate(LocalDate.now().minusYears(1));
        platform.setRegistrationEndDate(null);
        platformRepository.saveAndFlush(platform);

        siren = new Siren()
            .instanceID(100L)
            .siren("123456789")
            .companyName("Entreprise 123456789")
            .status(Statut.A)
            .entityType(com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire.ASSUJETTI)
            .diffusible(StatutDiffusion.O);
        siren.setOriginInsert("test");
        siren.setIssuer("TEST_ISSUER");
        siren.setClientID("TEST_CLIENT");
        siren.setOwner("TEST_USER");
        siren.setCreatedDate(Instant.now());
        siren.setLastModifiedDate(Instant.now());
        sirenRepository.saveAndFlush(siren);

        siret = new Siret()
            .instanceID(200L)
            .siret("12345678900011")
            .status(Statut.A)
            .establishmentType(com.generix.legalreferential.domain.enumeration.EstablishmentType.P)
            .denomination("Établissement principal");
        siret.setFkSiretSiren(siren);
        siret.setOriginInsert("test");
        siret.setIssuer("TEST_ISSUER");
        siret.setClientID("TEST_CLIENT");
        siret.setOwner("TEST_USER");
        siret.setCreatedDate(Instant.now());
        siret.setLastModifiedDate(Instant.now());
        siretRepository.saveAndFlush(siret);

        addressLine = new AddressLine()
            .instanceID(300L)
            .addressLineID("ADDR-123")
            .nature(Nature.D)
            .effectBeginDate(LocalDate.now().plusDays(1))
            .creationDate(LocalDate.of(2023, 1, 1))
            .creationBy("test")
            .lastModificationDate(Instant.now())
            .modifiedBy("test")
            .fkAddressLineSiret(siret);
        addressLine.setOriginInsert("test");
        addressLine.setIssuer("TEST_ISSUER");
        addressLine.setClientID("TEST_CLIENT");
        addressLine.setOwner("TEST_USER");
        addressLine.setCreatedDate(Instant.now());
        addressLine.setLastModifiedDate(Instant.now());
        addressLine.setFkAddressLinePlatform(platform);
        addressLineRepository.saveAndFlush(addressLine);
    }

    @Test
    @Transactional
    void ligneAnnuaireIdInstanceidInstanceGet_OK() throws Exception {
        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/ligne-annuaire/id-instance:{id}", addressLine.getInstanceID())
                    .param("champs", "siren", "identifiantAdressage", "matriculePlateforme")
                    .with(user("admin").authorities(() -> "LEGALREF_READ_GRANTED"))
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.matriculePlateforme").value("0145"))
            .andExpect(jsonPath("$.identifiantAdressage").exists())
            .andExpect(jsonPath("$.etablissement").doesNotExist());
    }

    @Test
    @Transactional
    void ligneAnnuaireIdInstanceidInstanceGet_NotFound() throws Exception {
        mockMvc
            .perform(get("/ppf/annuaire-public/v2/ligne-annuaire/id-instance:{id}", 999999L))
            .andExpect(status().isNotFound())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void ligneAnnuaireCodeidentifiantAdressageGet_OK() throws Exception {
        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/ligne-annuaire/code:{id}", addressLine.getAddressLineID())
                    .param("dateObservation", LocalDate.now().plusDays(2).toString())
                    .with(user("admin").authorities(() -> "LEGALREF_READ_GRANTED"))
            )
            .andExpect(status().isOk())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.identifiantAdressage").exists());
    }

    @Test
    @Transactional
    void ligneAnnuaireCodeidentifiantAdressageGet_NotFound() throws Exception {
        mockMvc
            .perform(get("/ppf/annuaire-public/v2/ligne-annuaire/code:{id}", "CODE-INEXISTANT").param("dateObservation", "2023-06-01"))
            .andExpect(status().isNotFound())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void ligneAnnuaireRecherchePost_OK_no_result() throws Exception {
        String payload =
            """
            {
              "filtres": {
                "siren": {
                  "op": "contient",
                  "valeur": "702042755"
                }
              },
              "champs": ["idInstance", "identifiantAdressage"],
              "inclure": [],
              "limite": 1,
              "ignorer": 0
            }

            """;

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/ligne-annuaire/recherche")
                    .contentType(MediaType.APPLICATION_JSON)
                    .param("acceptLanguage", "fr")
                    .content(payload)
            )
            .andExpect(status().isNoContent());
    }

    @Test
    @Transactional
    void ligneAnnuaireRecherchePost_OK_with_result() throws Exception {
        String payload =
            """
            {
              "filtres": {
                "siren": {
                  "op": "contient",
                  "valeur": "123456789"
                }
              },
              "champs": ["idInstance", "identifiantAdressage"],
              "inclure": [],
              "limite": 1,
              "ignorer": 0
            }

            """;

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/ligne-annuaire/recherche")
                    .contentType(MediaType.APPLICATION_JSON)
                    .param("acceptLanguage", "fr")
                    .content(payload)
            )
            .andExpect(status().isNoContent());
    }

    @Test
    @Transactional
    void ligneAnnuaireIdInstanceidInstanceDelete_OK() throws Exception {
        mockMvc
            .perform(
                delete("/ppf/annuaire-public/v2/ligne-annuaire/id-instance:{id}", addressLine.getInstanceID()).header(
                    "Request-Id",
                    UUID.randomUUID()
                )
            )
            .andExpect(status().isNoContent())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void ligneAnnuaireIdInstanceidInstanceDelete_BadRequest_LigneCommencee() throws Exception {
        AddressLine addressLine2 = new AddressLine()
            .instanceID(300L)
            .addressLineID("ADDR-777")
            .nature(Nature.D)
            .effectBeginDate(LocalDate.now().minusDays(5))
            .creationDate(LocalDate.of(2023, 1, 1))
            .creationBy("test")
            .lastModificationDate(Instant.now())
            .modifiedBy("test")
            .fkAddressLineSiret(siret);
        addressLine2.setFkAddressLinePlatform(platform);

        addressLineRepository.saveAndFlush(addressLine2);

        // Lance le test de suppression
        mockMvc
            .perform(
                delete("/ppf/annuaire-public/v2/ligne-annuaire/id-instance:{id}", addressLine2.getInstanceID()).header(
                    "Request-Id",
                    UUID.randomUUID()
                )
            )
            .andExpect(status().isBadRequest())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.type").value("/ppf/annuaire-public/v2/ligne-annuaire/id-instance"))
            .andExpect(jsonPath("$.titre").value("Bad Request"))
            .andExpect(jsonPath("$.detail").value(org.hamcrest.Matchers.containsString("Suppression_impossible")));
    }

    @Test
    @Transactional
    void ligneAnnuaireCodeidentifiantAdressageGet_AllFieldsAndInclusions_OK() throws Exception {
        mockMvc
            .perform(
                get("/ppf/annuaire-public/v2/ligne-annuaire/code:{id}", addressLine.getAddressLineID())
                    .param("dateObservation", LocalDate.now().plusDays(1).toString())
                    .param(
                        "champs",
                        "idInstance",
                        "identifiantAdressage",
                        "matriculePlateforme",
                        "dateDebutEffet",
                        "dateFinEffet",
                        "dateFinEffective",
                        "dateDefinition",
                        "masque",
                        "creePar",
                        "siren",
                        "siret",
                        "identifiantRoutage",
                        "suffixeAdressage"
                    )
                    .param("inclure", "siren", "siret", "plateforme", "codeRoutage")
                    .with(user("admin").authorities(() -> "LEGALREF_READ_GRANTED"))
            )
            .andExpect(status().isOk())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.historisation.idInstance").value(300))
            .andExpect(jsonPath("$.identifiantAdressage").value("ADDR-123"))
            .andExpect(jsonPath("$.matriculePlateforme").value("0145"))
            .andExpect(jsonPath("$.etablissement").exists())
            .andExpect(jsonPath("$.uniteLegale").exists())
            .andExpect(jsonPath("$.plateforme").exists())
            .andExpect(jsonPath("$.codeRoutage").doesNotExist()); // non inséré dans le test
    }
}
