package com.generix.legalreferential.web.rest.annuairepublic.v2;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.*;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.repository.*;
import jakarta.transaction.Transactional;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.IntStream;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.*;

@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN", "LEGALREF_CUSTOMER", "LEGALREF_READ_GRANTED" })
class SiretApiIntegrationIT {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private SirenRepository sirenRepository;
  @Autowired private SiretRepository siretRepository;
  @Autowired private AddressLineRepository addressLineRepository;

  private Siren siren;
  private Siret siret;
  private static MockedStatic<com.generix.legalreferential.security.SecurityUtils> mockedStatic;

  @BeforeAll
  static void setupAll() {
    mockedStatic = Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class);
    mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getIssuerCurrentUser()).thenReturn("TEST_ISSUER");
    mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getClientIDCurrentUser()).thenReturn("TEST_CLIENT");
    mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getPreferredUsernameCurrentUser()).thenReturn("TEST_USER");
  }

  @AfterAll
  static void tearDownAll() {
    mockedStatic.close();
  }

  @BeforeEach
  void initTest() {
    siren = new Siren()
        .instanceID(1L)
        .siren("123456789")
        .companyName("Entreprise 123456789")
        .status(Statut.A)
        .entityType(TypeEntiteDestinataire.ASSUJETTI)
        .diffusible(StatutDiffusion.O);
    siren.setOriginInsert("test");
    siren.setIssuer("TEST_ISSUER");
    siren.setClientID("TEST_CLIENT");
    siren.setOwner("TEST_USER");
    siren.setCreatedDate(Instant.now());
    siren.setLastModifiedDate(Instant.now());
    sirenRepository.saveAndFlush(siren);

    siret = new Siret()
        .instanceID(2L)
        .siret("12345678901234")
        .diffusible(StatutDiffusion.O)
        .status(Statut.A)
        .establishmentType(EstablishmentType.P)
        .denomination("Établissement 12345678901234");
    siret.setOriginInsert("test");
    siret.setIssuer("TEST_ISSUER");
    siret.setClientID("TEST_CLIENT");
    siret.setOwner("TEST_USER");
    siret.setCreatedDate(Instant.now());
    siret.setLastModifiedDate(Instant.now());
    siret.setFkSiretSiren(siren);
    siretRepository.saveAndFlush(siret);

    AddressLine line = new AddressLine()
        .instanceID(3L)
        .addressLineID("ADDR-001")
        .effectBeginDate(LocalDate.of(2020, 1, 1))
        .creationDate(LocalDate.now())
        .creationBy("test")
        .lastModificationDate(Instant.now())
        .modifiedBy("test")
        .nature(Nature.D)
        .fkAddressLineSiret(siret);
    addressLineRepository.saveAndFlush(line);
  }

  @Test
  @Transactional
  void siretIdInstanceidInstanceGet_OK() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siret/id-instance:{id}", siret.getInstanceID()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.siret").value("12345678901234"))
        .andExpect(jsonPath("$.siren").value("123456789"))
        .andExpect(jsonPath("$.denomination").value("Établissement 12345678901234"));
  }

  @Test
  @Transactional
  void siretIdInstanceidInstanceGet_NotFound() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siret/id-instance:{id}", 999999L))
        .andExpect(status().isNotFound());
  }

  @Test
  @Transactional
  void siretCodeInseesiretGet_OK() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siret/code-insee:{siret}", siret.getSiret())
            .param("dateObservation", DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneId.systemDefault()).format(siret.getCreatedDate()))
            .param("champs", "SIRET", "SIREN")
            .param("inclure", "siren"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.siret").value("12345678901234"))
        .andExpect(jsonPath("$.uniteLegale.siren").value("123456789"));
  }

  @Test
  @Transactional
  void siretCodeInseesiretGet_NotFound() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siret/code-insee:{siret}", "00000000000000")
            .param("dateObservation", "2025-07-25")
            .param("champs", "SIRET"))
        .andExpect(status().isNotFound());
  }

  @Test
  @Transactional
  void siretRecherchePost_OK_200() throws Exception {
    String json = """
        {
          "filtres": {
            "siret": { "op": "contient", "valeur": "123" }
          },
          "champs": ["siret"],
          "limite": 10,
          "ignorer": 0
        }
        """;

    mockMvc.perform(post("/ppf/annuaire-public/v2/siret/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nombre_total_resultats").value(1))
        .andExpect(jsonPath("$.resultats[0].siret").value("12345678901234"))
        .andExpect(jsonPath("$.resultats.length()").value(1));
  }

  @Test
  @Transactional
  void siretRecherchePost_Partial_206() throws Exception {
    IntStream.range(1, 23).forEach(i -> {
      Siret s = new Siret()
          .instanceID(100L + i)
          .siret("123000000000" + i)
          .diffusible(StatutDiffusion.O)
          .status(Statut.A)
          .denomination("Siret " + i)
          .establishmentType(EstablishmentType.P);
      s.setOriginInsert("test");
      s.setIssuer("TEST_ISSUER");
      s.setClientID("TEST_CLIENT");
      s.setOwner("TEST_USER");
      s.setCreatedDate(Instant.now());
      s.setLastModifiedDate(Instant.now());
      s.setFkSiretSiren(siren);
      siretRepository.saveAndFlush(s);

      AddressLine line = new AddressLine()
          .instanceID(200L + i)
          .addressLineID("ADDR-" + i)
          .effectBeginDate(LocalDate.of(2020, 1, 1))
          .creationDate(LocalDate.now())
          .creationBy("test")
          .lastModificationDate(Instant.now())
          .modifiedBy("test")
          .nature(Nature.D)
          .fkAddressLineSiret(s);
      addressLineRepository.saveAndFlush(line);
    });

    String json = """
        {
          "filtres": {
            "siret": { "op": "contient", "valeur": "123" }
          },
          "limite": 10,
          "ignorer": 0
        }
        """;

    mockMvc.perform(post("/ppf/annuaire-public/v2/siret/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isPartialContent())
        .andExpect(jsonPath("$.resultats.length()").value(10))
        .andExpect(jsonPath("$.nombre_total_resultats").value(23));
  }

  @Test
  @Transactional
  void siretRecherchePost_NotFound_EmptyList() throws Exception {
    String json = """
        {
          "filtres": {
            "siret": { "op": "contient", "valeur": "000" }
          },
          "limite": 10
        }
        """;

    mockMvc.perform(post("/ppf/annuaire-public/v2/siret/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isNoContent());
  }

  @Test
  @Transactional
  void siretRecherchePost_PaginationDeuxiemePage_OK() throws Exception {
    AtomicLong addressIdCounter = new AtomicLong(2000);

    IntStream.range(1, 24).forEach(i -> {
      Long instanceId = addressIdCounter.getAndIncrement();

      Siret s = new Siret();
      s.setInstanceID(instanceId);
      s.setSiret("123000000000" + i);
      s.setDenomination("Siret " + i);
      s.setStatus(Statut.A);
      s.setEstablishmentType(EstablishmentType.P);
      s.setDiffusible(StatutDiffusion.O);
      s.setFkSiretSiren(siren);
      s.setOriginInsert("test");
      s.setIssuer("TEST_ISSUER");
      s.setClientID("TEST_CLIENT");
      s.setOwner("TEST_USER");
      s.setCreatedDate(Instant.now());
      s.setLastModifiedDate(Instant.now());
      siretRepository.saveAndFlush(s);

      AddressLine addressLine = new AddressLine();
      addressLine.setInstanceID(addressIdCounter.getAndIncrement());
      addressLine.setAddressLineID("ADDR-" + i);
      addressLine.setEffectBeginDate(LocalDate.of(2020, 1, 1));
      addressLine.setCreationDate(LocalDate.now());
      addressLine.setCreationBy("test");
      addressLine.setLastModificationDate(Instant.now());
      addressLine.setModifiedBy("test");
      addressLine.setNature(Nature.D);
      addressLine.setFkAddressLineSiret(s);
      addressLineRepository.saveAndFlush(addressLine);
    });

    String json = """
        {
          "filtres": {
            "siret": { "op": "contient", "valeur": "123" }
          },
          "limite": 10,
          "ignorer": 10
        }
        """;

    mockMvc.perform(post("/ppf/annuaire-public/v2/siret/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isPartialContent())
        .andExpect(jsonPath("$.resultats").isArray())
        .andExpect(jsonPath("$.resultats.length()").value(10));
  }

  @Test
  @Transactional
  void siretRecherchePost_OK_200_StrictValidation() throws Exception {
    String json = """
        {
          "filtres": {
            "siret": { "op": "contient", "valeur": "123" }
          },
          "champs": ["idInstance","siret", "siren", "denomination", "typeEtablissement", "diffusible", "etatAdministratif", "adresse", "moa"],
          "inclure": ["siren"],
          "limite": 10,
          "ignorer": 0
        }
        """;

    MvcResult result = mockMvc.perform(post("/ppf/annuaire-public/v2/siret/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isOk())
        .andReturn();

    String responseBody = result.getResponse().getContentAsString();
    JsonNode root = objectMapper.readTree(responseBody);

    Set<String> expectedRootFields = Set.of("recherche", "nombre_total_resultats", "resultats");
    Set<String> actualRootFields = new HashSet<>();
    root.fieldNames().forEachRemaining(actualRootFields::add);
    Assertions.assertEquals(expectedRootFields.size(), actualRootFields.size());
    for (String field : expectedRootFields) {
      Assertions.assertTrue(actualRootFields.contains(field));
    }

    JsonNode resultats = root.get("resultats");
    Assertions.assertTrue(resultats.isArray());
    Assertions.assertTrue(resultats.size() > 0);

    JsonNode firstResult = resultats.get(0);
    Set<String> expectedFields = Set.of("siret", "siren", "denomination", "typeEtablissement", "diffusible", "etatAdministratif", "adresse", "historisation", "donneesB2gComplementaires", "uniteLegale");
    Set<String> actualFields = new HashSet<>();
    firstResult.fieldNames().forEachRemaining(actualFields::add);
    Assertions.assertEquals(expectedFields.size(), actualFields.size());
    for (String field : expectedFields) {
      Assertions.assertTrue(actualFields.contains(field));
    }
  }
}
