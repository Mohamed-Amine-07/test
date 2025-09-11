package com.generix.legalreferential.web.rest.annuairepublic.v2;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.repository.*;
import jakarta.transaction.Transactional;
import java.time.*;
import java.time.format.DateTimeFormatter;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN", "LEGALREF_CUSTOMER", "LEGALREF_READ_GRANTED" })
class CodeRoutageApiIntegrationIT {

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
    private RoutingCodeRepository routingCodeRepository;

    private static MockedStatic<com.generix.legalreferential.security.SecurityUtils> mockedStatic;

    private Siren siren;
    private Siret siret;
    private AddressLine addressLine;
    private RoutingCode routingCode;

    @BeforeAll
    static void setupAll() {
        mockedStatic = Mockito.mockStatic(com.generix.legalreferential.security.SecurityUtils.class);
        mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getIssuerCurrentUser()).thenReturn("TEST_ISSUER");
        mockedStatic.when(() -> com.generix.legalreferential.security.SecurityUtils.getClientIDCurrentUser()).thenReturn("TEST_CLIENT");
        mockedStatic
            .when(() -> com.generix.legalreferential.security.SecurityUtils.getPreferredUsernameCurrentUser())
            .thenReturn("TEST_USER");
    }

    @AfterAll
    static void tearDownAll() {
        mockedStatic.close();
    }

    @BeforeEach
    void initTest() {
        siren = new Siren()
            .instanceID(100L)
            .siren("987654321")
            .companyName("Entreprise 987654321")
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
            .instanceID(200L)
            .siret("98765432100001")
            .diffusible(StatutDiffusion.O)
            .status(Statut.A)
            .establishmentType(EstablishmentType.P)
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
            .addressLineID("ADDR-001")
            .effectBeginDate(LocalDate.of(2022, 1, 1))
            .creationDate(LocalDate.now())
            .creationBy("test")
            .lastModificationDate(Instant.now())
            .modifiedBy("test")
            .nature(Nature.D)
            .fkAddressLineSiret(siret);
        addressLineRepository.saveAndFlush(addressLine);

        routingCode = new RoutingCode()
            .instanceID(400L)
            .routingCodeID("ROUT-001")
            .routingCodeLabel("Libellé Routage 001")
            .routingCodeType("CODE")
            .administrativeStatus("A")
            .legalEngagementManagement(true)
            .status(Statut.A)
            .addressLine1("1 rue des Lilas")
            .addressLine2("Bâtiment B")
            .addressLine3("Escalier 2")
            .addressPostalCode("75000")
            .addressCity("Paris")
            .addressCountrySubdivision("IDF")
            .addressCountryCode("FR")
            .addressCountryLabel("FR")
            .fkRoutingCodeSiret(siret);

        routingCodeRepository.saveAndFlush(routingCode);
    }

    @Test
    @Transactional
    void codeRoutageIdInstanceidInstanceGet_OK() throws Exception {
        mockMvc
            .perform(get("/ppf/annuaire-public/v2/code-routage/id-instance:{id}", routingCode.getInstanceID()))
            .andExpect(status().isOk())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.identifiantRoutage").value("ROUT-001"))
            .andExpect(jsonPath("$.siret").value("98765432100001"));
    }

    @Test
    @Transactional
    void codeRoutageIdInstanceidInstanceGet_NotFound() throws Exception {
        mockMvc
            .perform(get("/ppf/annuaire-public/v2/code-routage/id-instance:{id}", 999999L))
            .andExpect(status().isNotFound())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void codeRoutageSiretsiretCodeidentifiantRoutageGet_OK() throws Exception {
        mockMvc
            .perform(
                get(
                    "/ppf/annuaire-public/v2/code-routage/siret:{siret}/code:{identifiant-routage}",
                    siret.getSiret(),
                    routingCode.getRoutingCodeID()
                )
                    .param(
                        "dateObservation",
                        DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneId.systemDefault()).format(siret.getCreatedDate())
                    )
                    .param("champs", "identifiantRoutage", "etatAdministratif")
                    .param("inclure", "adresse")
            )
            .andExpect(status().isOk())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.identifiantRoutage").value("ROUT-001"))
            .andExpect(jsonPath("$.siret").doesNotExist());
    }

    @Test
    @Transactional
    void codeRoutageSiretsiretCodeidentifiantRoutageGet_NotFound() throws Exception {
        mockMvc
            .perform(
                get(
                    "/ppf/annuaire-public/v2/code-routage/siret:{siret}/code:{identifiant-routage}",
                    "00000000000000",
                    "CODE_INEXISTANT"
                ).param("dateObservation", "2025-07-29")
            ) // Ajout du paramètre
            .andExpect(status().isNotFound())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldReturnPartialContent_WithExpectedFieldsOnly() throws Exception {
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                              {
                        "filtres": {
                          "identifiantRoutage": {
                            "valeur": "RC123"
                          }
                        },
                                "champs": ["identifiantRoutage", "etatAdministratif"],
                                "inclure": ["siret"],
                                "limite": 1,
                                "ignorer": 0
                              }
                            """
                    )
            )
            .andExpect(status().isOk())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.resultats").isArray())
            .andExpect(jsonPath("$.resultats[0].identifiantRoutage").exists())
            .andExpect(jsonPath("$.resultats[0].etatAdministratif").exists())
            .andExpect(jsonPath("$.resultats[0].siret").doesNotExist())
            .andExpect(jsonPath("$.resultats[0].adresse").doesNotExist())
            .andExpect(jsonPath("$.resultats[0].libelleCodeRoutage").doesNotExist());
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldSupportPaginationAndReturnExpectedElements() throws Exception {
        // Insert 2 extra routing codes for pagination
        for (int i = 2; i <= 3; i++) {
            RoutingCode extra = new RoutingCode()
                .instanceID(400L + i)
                .routingCodeID("ROUT-00" + i)
                .routingCodeLabel("Libellé Routage " + i)
                .routingCodeType("CODE")
                .administrativeStatus("A")
                .legalEngagementManagement(true)
                .status(Statut.A)
                .addressLine1("1 rue numéro " + i)
                .addressPostalCode("7500" + i)
                .addressCity("Paris")
                .addressCountryCode("FR")
                .addressCountryLabel("FR")
                .fkRoutingCodeSiret(siret);

            routingCodeRepository.saveAndFlush(extra);
        }

        // Page 1 (offset 0)
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                              {
                        "filtres": {
                          "identifiantRoutage": {
                            "valeur": "ROUT"
                          }
                        },
                                "champs": ["identifiantRoutage", "etatAdministratif"],
                                "inclure": [],
                                "limite": 1,
                                "ignorer": 0
                              }
                          """
                    )
            )
            .andExpect(status().isPartialContent())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.nombre_total_resultats").value(3))
            .andExpect(jsonPath("$.resultats.length()").value(1))
            .andExpect(jsonPath("$.resultats[0].identifiantRoutage").value("ROUT-001"))
            .andExpect(jsonPath("$.resultats[0].etatAdministratif").exists())
            .andExpect(jsonPath("$.resultats[0].siret").doesNotExist())
            .andExpect(jsonPath("$.resultats[0].adresse").doesNotExist())
            .andExpect(jsonPath("$.resultats[0].libelleCodeRoutage").doesNotExist());

        // Page 2 (offset 1)
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                              {
                        "filtres": {
                          "identifiantRoutage": {
                            "valeur": "ROUT"
                          }
                        },
                                "champs": ["identifiantRoutage", "etatAdministratif"],
                                "inclure": [],
                                "limite": 1,
                                "ignorer": 1
                              }
                          """
                    )
            )
            .andExpect(status().isPartialContent())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.nombre_total_resultats").value(3))
            .andExpect(jsonPath("$.resultats.length()").value(1))
            .andExpect(jsonPath("$.resultats[0].identifiantRoutage").value("ROUT-002"))
            .andExpect(jsonPath("$.resultats[0].etatAdministratif").exists())
            .andExpect(jsonPath("$.resultats[0].siret").doesNotExist())
            .andExpect(jsonPath("$.resultats[0].adresse").doesNotExist())
            .andExpect(jsonPath("$.resultats[0].libelleCodeRoutage").doesNotExist());
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldReturnNoContent_WhenNoMatch() throws Exception {
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                          {
                            "filtres": {
                              "identifiantRoutage": {
                                "op": "contient",
                                "valeur": "CODE_INEXISTANT"
                              }
                            },
                            "champs": ["identifiantRoutage"],
                            "limite": 10,
                            "ignorer": 0
                          }
                        """
                    )
            )
            .andExpect(status().isNoContent())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldReturnBadRequest_WhenMissingRequiredFields() throws Exception {
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                          {
                            "champs": null,
                            "limite": 1,
                            "ignorer": 0
                          }
                        """
                    )
            )
            .andExpect(status().isBadRequest())
            .andExpect(header().exists("Content-Language"));
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldReturn200_WithAllInclusions() throws Exception {
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                        {
                          "filtres": {
                            "identifiantRoutage": {
                              "op": "contient",
                              "valeur": "ROUT-001"
                            },
                            "historisation": {
                              "dateObservation": {
                                "op": "strict",
                                "valeur": "2025-07-29"
                              }
                            }
                          },
                          "champs": ["identifiantRoutage"],
                          "inclure": ["siret", "siren"],
                          "limite": 10,
                          "ignorer": 0
                        }
                        """
                    )
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.resultats[0].identifiantRoutage").value("ROUT-001"))
            .andExpect(jsonPath("$.resultats[0].etablissement.siret").value("98765432100001"));
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldReturn200_WithAllInclusions2() throws Exception {
        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2025-07-29")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                        {
                          "filtres": {
                            "identifiantRoutage": {
                              "op": "contient",
                              "valeur": "ROUT-001"
                            },
                            "historisation": {
                              "dateObservation": {
                                "op": "strict",
                                "valeur": "2025-07-29"
                              }
                            }
                          },
                          "champs": [
                            "siret",
                            "typeIdentifiantRoutage",
                            "libelleCodeRoutage",
                            "identifiantRoutage",
                            "gestionEngagementJuridique",
                            "etatAdministratif",
                            "adresse",
                            "creePar",
                            "masque",
                            "idInstance"
                          ],
                          "inclure": ["siret", "siren"],
                          "limite": 10,
                          "ignorer": 0
                        }
                        """
                    )
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.resultats[0].identifiantRoutage").value("ROUT-001"))
            .andExpect(jsonPath("$.resultats[0].etablissement.siret").value("98765432100001"))
            .andExpect(jsonPath("$.resultats[0].uniteLegale.siren").value("987654321"))
            .andExpect(jsonPath("$.resultats[0].adresse.ligneAdresse1").value("1 rue des Lilas"))
            .andExpect(jsonPath("$.resultats[0].adresse.codePostal").value("75000"))
            .andExpect(jsonPath("$.resultats[0].adresse.localite").value("Paris"));
    }

    @Test
    @Transactional
    void codeRoutageRecherchePost_ShouldReturnOK_WithExpectedDataFromFiltres() throws Exception {
        // --- Setup de données de test nécessaires ---
        Siren siren = new Siren()
            .instanceID(1L)
            .siren("702042755")
            .companyName("TEST SA")
            .entityType(TypeEntiteDestinataire.ASSUJETTI)
            .status(Statut.A)
            .diffusible(StatutDiffusion.O);
        sirenRepository.saveAndFlush(siren);

        Siret siret = new Siret()
            .instanceID(1L)
            .siret("70204275500000")
            .denomination("TEST SA") // <-- obligatoire
            .establishmentType(EstablishmentType.P) // <-- obligatoire, valeur exemple
            .status(Statut.A) // <-- obligatoire
            .fkSiretSiren(siren);
        siretRepository.saveAndFlush(siret);

        RoutingCode rc = new RoutingCode()
            .instanceID(1L)
            .routingCodeID("dcsc456sdcsdcs556")
            .routingCodeLabel("Libelle Code routage")
            .administrativeStatus("A")
            .legalEngagementManagement(true)
            .addressLine1("16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso")
            .addressPostalCode("38100")
            .addressCity("Grenoble")
            .routingCodeType("CODE")
            .status(Statut.A)
            .fkRoutingCodeSiret(siret);
        routingCodeRepository.saveAndFlush(rc);

        String payload =
            """
            {
              "filtres": {
                "identifiantRoutage": { "op": "contient", "valeur": "dcsc456sdcsdcs556" },
                "siret": { "op": "contient", "valeur": "70204275500000" },
                "libelleCodeRoutage": { "op": "contient", "valeur": "Libelle Code routage" },
                "etatAdministratif": { "op": "strict", "valeur": "A" },
                "lignesAdresse": { "op": "contient", "valeur": "16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso" },
                "codePostal": { "op": "contient", "valeur": "38100" },
                "localite": { "op": "contient", "valeur": "Grenoble" },
                "historisation": {
                  "dateObservation": { "op": "strict", "valeur": "2024-01-01" },
                  "dateDebutRecherche": { "op": "strict", "valeur": "2024-01-01" },
                  "dateFinRecherche": { "op": "strict", "valeur": "2024-02-01" },
                  "creePar": { "op": "contient", "valeur": "duponta" },
                  "modeAudit": { "op": "strict", "valeur": true }
                }
              },
              "tris": [
                { "champ": "siret", "ordre": "ascendant" },
                { "champ": "identifiantRoutage", "ordre": "ascendant" }
              ],
              "champs": [
                "siret", "typeIdentifiantRoutage", "libelleCodeRoutage", "identifiantRoutage",
                "gestionEngagementJuridique", "etatAdministratif", "adresse", "creePar", "masque", "idInstance"
              ],
              "inclure": ["siren", "siret"],
              "limite": 50,
              "ignorer": 0
            }
            """;

        mockMvc
            .perform(
                post("/ppf/annuaire-public/v2/code-routage/recherche")
                    .param("dateObservation", "2024-01-01")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(payload)
            )
            .andExpect(status().isOk())
            .andExpect(header().exists("Content-Language"))
            .andExpect(jsonPath("$.resultats[0].identifiantRoutage").value("dcsc456sdcsdcs556"))
            .andExpect(jsonPath("$.resultats[0].libelleCodeRoutage").value("Libelle Code routage"))
            .andExpect(jsonPath("$.resultats[0].etatAdministratif").value("A"))
            .andExpect(jsonPath("$.resultats[0].adresse.ligneAdresse1").value("16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso"))
            .andExpect(jsonPath("$.resultats[0].adresse.codePostal").value("38100"))
            .andExpect(jsonPath("$.resultats[0].adresse.localite").value("Grenoble"))
            .andExpect(jsonPath("$.resultats[0].siret").value("70204275500000"))
            .andExpect(jsonPath("$.resultats[0].etablissement.siren").value("702042755"))
            .andExpect(jsonPath("$.resultats[0].uniteLegale.siren").value("702042755"));
    }
}
