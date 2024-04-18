package com.generix.legalreferential.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.custom.BodyRequestAnnuaire;
import java.util.List;
import javax.persistence.EntityManager;
import org.junit.Ignore;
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
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectWriter;

/**
 * Integration tests for the {@link DirectoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
public class DirectoryResourceIT {

    private static final String ENTITY_API_URL = "/api/v1/ligne-annuaire/recherche";

    @Autowired
    private EntityManager em;

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private SiretRepository siretRepository;

    @Autowired
    private RoutingCodeRepository routingCodeRepository;

    @Autowired
    private AddressLineRepository addressLineRepository;

    @Autowired
    private MockMvc restDirectoryRessourceMockMvc;

    public static MockedStatic<SecurityUtils> mockedStatic;

    @AfterAll
    public static void teardown() {
        mockedStatic.close();
    }

    @BeforeAll
    public static void initForAllTest() {
        initStaticSecurityUtils();
    }

    private static void initStaticSecurityUtils() {
        mockedStatic = Mockito.mockStatic(SecurityUtils.class);

        mockedStatic
            .when(() -> SecurityUtils.getIssuerCurrentUser())
            .thenReturn("https://auth.staging.apps.generix.biz/auth/realms/legalreferential2");
        mockedStatic.when(() -> SecurityUtils.getClientIDCurrentUser()).thenReturn("client_app");
        mockedStatic.when(() -> SecurityUtils.getPreferredUsernameCurrentUser()).thenReturn("admin");
    }

    @BeforeEach
    public void initTest() {
        //super.initTest();
        for (int i = 1; i <= 9; i++) {
            if (i <= 3) {
                Siren siren = SirenResourceIT.createEntity(this.em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AA" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                AddressLine addressLine = AddressLineResourceIT.createEntity(this.em);
                addressLine.setAddressLineCode(addressLine.getAddressLineCode() + i);
                addressLine.setFkAddressLineSiren(sirenSaved);
                AddressLine addrSaved = this.addressLineRepository.save(addressLine);
            } else if (i <= 6) {
                Siren siren = SirenResourceIT.createEntity(this.em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AB" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 3; j++) {
                    Siret siret = SiretResourceIT.createEntity(this.em);
                    siret.siretNum(i + "s" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    Siret siretSaved = this.siretRepository.save(siret);
                    AddressLine addressLine = AddressLineResourceIT.createEntity(this.em);
                    addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j);
                    addressLine.setFkAddressLineSiret(siretSaved);
                    AddressLine addrSaved = this.addressLineRepository.save(addressLine);
                }
            } else if (i <= 9) {
                Siren siren = SirenResourceIT.createEntity(this.em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AC" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 3; j++) {
                    Siret siret = SiretResourceIT.createEntity(this.em);
                    siret.siretNum(i + "ss" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    Siret siretSaved = this.siretRepository.save(siret);
                    for (int k = 1; k <= 2; k++) {
                        RoutingCode routingCode = RoutingCodeResourceIT.createEntity(this.em);
                        routingCode.setRoutingCode("Z" + i + k + j);
                        routingCode.setFkRoutingCodeSiret(siretSaved);
                        RoutingCode routingSaved = this.routingCodeRepository.save(routingCode);
                        AddressLine addressLine = AddressLineResourceIT.createEntity(this.em);
                        addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j + "A" + k);
                        addressLine.setPkRoutingCode(routingSaved);
                        AddressLine addrSaved = this.addressLineRepository.save(addressLine);
                    }
                }
            }
        }
        this.em.flush();
    }

    @Test
    @Transactional
    void testCreationisOk() {
        List<Siren> lstSiren = this.sirenRepository.findAll();
        assertThat(lstSiren).hasSize(9);
        List<AddressLine> lstaddr = this.addressLineRepository.findAll();
        assertThat(lstaddr).hasSize(30);
    }

    @Test
    @Transactional
    @WithMockUser(authorities = { "LEGALREF_ADMIN", "LEGALREF_READ_GRANTED" })
    void searchAddressDetails_roleadmin() throws Exception {
        BodyRequestAnnuaire content = new BodyRequestAnnuaire();
        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String jsonContent = ow.writeValueAsString(content);
        List<Siren> lstSiren = this.sirenRepository.findAll();
        assertThat(lstSiren).hasSize(9);
        List<Siret> lstSiret = this.siretRepository.findAll();
        assertThat(lstSiret).hasSize(18);
        List<RoutingCode> lstRoutingCode = this.routingCodeRepository.findAll();
        assertThat(lstRoutingCode).hasSize(18);
        List<AddressLine> lstaddr = this.addressLineRepository.findAll();
        assertThat(lstaddr).hasSize(30);
        /**
         * Filter is mandatory
         */
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?")).andExpect(status().isBadRequest());
        /**
         * min one filter is ok
         */
        String filter = "siren-destinataire=1";
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter)).andExpect(status().isOk());
        /**
         * admin can see all data
         */
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(1));
        filter = "siren-destinataire=4";
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(3));
        filter = "siren-destinataire=7";
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(6));

        filter = "siren-destinataire=6";
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(3));

        filter = "code-routage-destinataire=a";
        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON).content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));

        this.routingCodeRepository.findAll();
        content.setLimit(100);
        jsonContent = ow.writeValueAsString(content);

        filter = "code-routage-destinataire=z&est-rech-code-routage-stricte=false";
        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON).content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(18));

        filter = "code-routage-destinataire=Z911&est-rech-code-routage-stricte=true";
        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?size=100&" + filter)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(1));

        /**
         * page max size default 10
         */
        content = new BodyRequestAnnuaire();
        jsonContent = ow.writeValueAsString(content);
        filter = "raison-sociale-destinataire=a";
        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON).content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(10));

        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON_VALUE).content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(10));
        filter = "raison-sociale-destinataire=z";

        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON_VALUE).content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));

        /**
         * page max size set to 100
         */
        filter = "raison-sociale-destinataire=a";
        content = new BodyRequestAnnuaire();
        content.setLimit(100);
        jsonContent = ow.writeValueAsString(content);
        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON_VALUE).content(jsonContent)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(30));
    }

    @Test
    @Transactional
    @WithMockUser(authorities = { "LEGALREF_USER", "LEGALREF_READ_GRANTED" })
    void searchAddressDetails_roleauser() throws Exception {
        /**
         * min one filter is ok
         */
        String filter = "siren-destinataire=1";
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter)).andExpect(status().isOk());

        /**
         * user has siren in Keycloak profile claims
         * siren can see = 1,2
         */
        filter = "siren-destinataire=1";

        // utilities.when(SecurityUtils::getListAuthorizedSirenForUserConnected).thenReturn(Arrays.asList("1", "2", "9"));
        // Assertions.assertEquals(3, SecurityUtils.getListAuthorizedSirenForUserConnected().size());
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(1));
        /**
         * all Adresse
         */
        filter = "raison-sociale-destinataire=a";
        this.restDirectoryRessourceMockMvc.perform(post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray());
    }

    //@Test
    @Transactional
    @WithMockUser(authorities = { "LEGALREF_ADMIN" })
    @Ignore
    //TODO when i add sort i active this test
    void searchAddressDetails_roleadmin_sorted() throws Exception {
        String filter = "raison-sociale-destinataire=a";
        String body =
            "{" +
            "  \"where\": \"A:100 AND B:200 OR C:150 (syntaxe à définir)\"," +
            "  \"sort\": \"[+A,-B]\"," +
            "  \"fields\": \"[numero, statut]\"," +
            "  \"limit\": 100," +
            "  \"offset\": 0" +
            "}";
        this.restDirectoryRessourceMockMvc.perform(
                post(DirectoryResourceIT.ENTITY_API_URL + "?" + filter).contentType(MediaType.APPLICATION_JSON_VALUE).content(body)
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(30))
            .andExpect(jsonPath("$.[0].raisonSocialeDestinataire").value("AA1"))
            .andExpect(jsonPath("$.[29].raisonSocialeDestinataire").value("AC9"));
    }
}
