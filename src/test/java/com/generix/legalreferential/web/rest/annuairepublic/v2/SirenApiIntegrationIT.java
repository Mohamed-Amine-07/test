
package com.generix.legalreferential.web.rest.annuairepublic.v2;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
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
import java.util.stream.IntStream;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.*;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.*;

@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN", "LEGALREF_CUSTOMER", "LEGALREF_READ_GRANTED" })
class SirenApiIntegrationIT {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;
  @Autowired
  private SirenRepository sirenRepository;
  @Autowired
  private AddressLineRepository addressLineRepository;

  private Siren siren;

  private static MockedStatic<com.generix.legalreferential.security.SecurityUtils> mockedStatic;

  @BeforeAll
  static void setupAll() {
    mockedStatic = Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class);
    mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getIssuerCurrentUser())
        .thenReturn("TEST_ISSUER");
    mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getClientIDCurrentUser())
        .thenReturn("TEST_CLIENT");
    mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getPreferredUsernameCurrentUser())
        .thenReturn("TEST_USER");
  }

  @AfterAll
  static void tearDownAll() {
    mockedStatic.close();
  }

  @BeforeEach
  void initTest() {
    siren = createSiren("123456789", 1001L);
    sirenRepository.saveAndFlush(siren);
    addressLineRepository.saveAndFlush(createAddressLine(siren, 2001L));
  }

  private Siren createSiren(String code, Long id) {
    Siren s = new Siren().instanceID(id)
        .siren(code)
        .companyName("Entreprise " + code)
        .entityType(TypeEntiteDestinataire.ASSUJETTI)
        .status(Statut.A)
        .diffusible(StatutDiffusion.O);
    s.setOriginInsert("test");
    s.setIssuer("TEST_ISSUER");
    s.setClientID("TEST_CLIENT");
    s.setOwner("TEST_USER");
    s.setCreatedDate(Instant.now());
    s.setLastModifiedDate(Instant.now());
    return s;
  }

  private AddressLine createAddressLine(Siren siren, Long id) {
    AddressLine line = new AddressLine();
    line.setInstanceID(id);
    line.setAddressLineID("ADDR-" + siren.getSiren());
    line.setEffectBeginDate(LocalDate.of(2020, 1, 1));
    line.setNature(Nature.D);
    line.setCreationDate(LocalDate.now());
    line.setCreationBy("test");
    line.setLastModificationDate(Instant.now());
    line.setModifiedBy("test");
    line.setFkAddressLineSiren(siren);
    return line;
  }

  @Test
  @Transactional
  void sirenCodeInseesirenGet_OK_ShouldReturnCorrectFields() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siren/code-insee:{siren}", siren.getSiren())
            .header("Accept-Language", "fr")
            .param("dateObservation", DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneId.systemDefault()).format(siren.getCreatedDate()))
            .param("champs", "siren", "raisonSociale", "typeEntite", "etatAdministratif", "diffusible"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.siren").value("123456789"))
        .andExpect(jsonPath("$.raisonSociale").value("Entreprise 123456789"))
        .andExpect(jsonPath("$.typeEntite").value(TypeEntiteDestinataire.ASSUJETTI.getText()))
        .andExpect(jsonPath("$.etatAdministratif").value("A"))
        .andExpect(jsonPath("$.diffusible").value("O"));
  }

  @Test
  @Transactional
  void sirenCodeInseesirenGet_NotFound_ShouldReturn404() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siren/code-insee:{siren}", "999999999")
            .param("dateObservation", "2025-07-25")
            .param("champs", "siren")
            .header(HttpHeaders.ACCEPT_LANGUAGE, "en"))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.statut").value(404))
        .andExpect(header().string(HttpHeaders.CONTENT_LANGUAGE, "en"));
  }

  @Test
  @Transactional
  void sirenCodeInseesirenGet_NotFound_ShouldReturn404_defaultlanguage() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siren/code-insee:{siren}", "999999999")
            .param("dateObservation", "2025-07-25")
            .param("champs", "siren"))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.statut").value(404))
        .andExpect(header().string(HttpHeaders.CONTENT_LANGUAGE, "fr"));
  }

  @Test
  @Transactional
  void sirenIdInstanceidInstanceGet_OK_ShouldReturnSiren() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siren/id-instance:{id}", siren.getInstanceID())
            .header("Accept-Language", "fr"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.siren").value(siren.getSiren()))
        .andExpect(jsonPath("$.raisonSociale").value(siren.getCompanyName()));
  }

  @Test
  @Transactional
  void sirenIdInstanceidInstanceGet_NotFound_ShouldReturn404() throws Exception {
    mockMvc.perform(get("/ppf/annuaire-public/v2/siren/id-instance:{id}", 999999L))
        .andExpect(status().isNotFound());
  }

  @Test
  @Transactional
  void sirenRecherchePost_OK_ShouldReturnMatchingSiren() throws Exception {
    String searchJson = "{\"filtres\":{\"siren\":{\"op\":\"contient\",\"valeur\":\"123\"}},\"champs\":[\"siren\",\"raisonSociale\",\"typeEntite\"],\"limite\":10}";

    mockMvc.perform(post("/ppf/annuaire-public/v2/siren/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(searchJson))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.resultats[0].siren").value("123456789"));
  }

  @Test
  @Transactional
  void sirenRecherchePost_NotFound_ShouldReturnEmptyResult() throws Exception {
    String searchJson = """
      {
        "filtres": {
          "siren": { "op": "contient", "valeur": "999999998" }
        },
        "limite": 10
      }
      """;

    mockMvc.perform(post("/ppf/annuaire-public/v2/siren/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .header(HttpHeaders.ACCEPT_LANGUAGE, "fr")
            .content(searchJson))
        .andExpect(status().isNoContent())
        .andExpect(header().string(HttpHeaders.CONTENT_LANGUAGE, "fr"));
  }


  @Test
  @Transactional
  void sirenRecherchePost_ManyResults_ShouldReturn200() throws Exception {
    //save 19 entity don't forget we have one saved in beforetest,
    //total should be 20
    IntStream.rangeClosed(1, 19)
        .forEach(i -> {
          String code = String.format("123%06d", i);
          Siren s = createSiren(code, 5000L + i);
          sirenRepository.saveAndFlush(s);
          addressLineRepository.saveAndFlush(createAddressLine(s, 8000L + i));
        });

    String searchJson = "{\"filtres\":{\"siren\":{\"op\":\"contient\",\"valeur\":\"123\"}},\"limite\":20}";

    mockMvc.perform(post("/ppf/annuaire-public/v2/siren/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(searchJson))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.resultats.length()").value(20));
  }

  @Test
  @Transactional
  void sirenRecherchePost_ManyResults_ShouldReturn206() throws Exception {
    //save 20 entity don't forget we have one saved in beforetest,
    //total should be 21
    IntStream.rangeClosed(1, 20)
        .forEach(i -> {
          String code = String.format("123%06d", i);
          Siren s = createSiren(code, 5000L + i);
          sirenRepository.saveAndFlush(s);
          addressLineRepository.saveAndFlush(createAddressLine(s, 8000L + i));
        });

    String searchJson = "{\"filtres\":{\"siren\":{\"op\":\"contient\",\"valeur\":\"123\"}},\"limite\":20}";

    mockMvc.perform(post("/ppf/annuaire-public/v2/siren/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(searchJson))
        .andExpect(status().isPartialContent())
        .andExpect(jsonPath("$.resultats.length()").value(20));
  }
  @Test
  @Transactional
  void sirenRecherchePost_PaginationDeuxiemePage_ShouldReturnPartialContent() throws Exception {
    IntStream.rangeClosed(1, 25)
        .forEach(i -> {
          String code = String.format("123%06d", i);
          Siren s = createSiren(code, 6000L + i);
          sirenRepository.saveAndFlush(s);
          addressLineRepository.saveAndFlush(createAddressLine(s, 9000L + i));
        });

    String json = """
        {
          "filtres": {
            "siren": { "op": "contient", "valeur": "123" }
          },
          "limite": 10,
          "ignorer": 10
        }
        """;

    mockMvc.perform(post("/ppf/annuaire-public/v2/siren/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isPartialContent())
        .andExpect(jsonPath("$.resultats").isArray())
        .andExpect(jsonPath("$.resultats.length()").value(10))
        .andExpect(jsonPath("$.nombre_total_resultats").value(26));
  }

  @Test
  @Transactional
  void sirenRecherchePost_OK_StrictFieldValidation() throws Exception {
    String json = """
        {
          "filtres": {
            "siren": { "op": "contient", "valeur": "123" }
          },
          "champs": ["siren"],
          "limite": 10,
          "ignorer": 0
        }
        """;

    MvcResult result = mockMvc.perform(post("/ppf/annuaire-public/v2/siren/recherche")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
        .andExpect(status().isOk())
        .andReturn();

    String responseBody = result.getResponse()
        .getContentAsString();
    JsonNode root = objectMapper.readTree(responseBody);

    Set<String> expectedRootFields = Set.of("recherche", "nombre_total_resultats", "resultats");
    Set<String> actualRootFields = new HashSet<>();
    root.fieldNames()
        .forEachRemaining(actualRootFields::add);
    Assertions.assertEquals(expectedRootFields, actualRootFields, "Champs racines incorrects");

    JsonNode firstResult = root.get("resultats")
        .get(0);
    Set<String> expectedFields = Set.of("siren");
    Set<String> actualFields = new HashSet<>();
    firstResult.fieldNames()
        .forEachRemaining(actualFields::add);

    Assertions.assertEquals(expectedFields, actualFields, "Champs du résultat incorrects");
  }

}
