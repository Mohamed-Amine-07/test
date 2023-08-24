package com.generix.legalreferential.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
import java.util.Arrays;
import java.util.List;
import javax.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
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

    @BeforeEach
    public void initTest() throws Exception {
        for (int i = 1; i <= 9; i++) {
            if (i <= 3) {
                Siren siren = SirenResourceIT.createEntity(em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AA" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                AddressLine addressLine = AddressLineResourceIT.createEntity(em);
                addressLine.setAddressLineCode(addressLine.getAddressLineCode() + i);
                addressLine.setFkAddressLineSiren(sirenSaved);
                AddressLine addrSaved = this.addressLineRepository.save(addressLine);
            } else if (i <= 6) {
                Siren siren = SirenResourceIT.createEntity(em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AB" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 3; j++) {
                    Siret siret = SiretResourceIT.createEntity(em);
                    siret.siretNum(i + "s" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    Siret siretSaved = this.siretRepository.save(siret);
                    AddressLine addressLine = AddressLineResourceIT.createEntity(em);
                    addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j);
                    addressLine.setFkAddressLineSiret(siretSaved);
                    AddressLine addrSaved = this.addressLineRepository.save(addressLine);
                }
            } else if (i <= 9) {
                Siren siren = SirenResourceIT.createEntity(em);
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AC" + i);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 3; j++) {
                    Siret siret = SiretResourceIT.createEntity(em);
                    siret.siretNum(i + "ss" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    Siret siretSaved = this.siretRepository.save(siret);
                    for (int k = 1; k <= 2; k++) {
                        RoutingCode routingCode = RoutingCodeResourceIT.createEntity(em);
                        routingCode.setRoutingCode("Z" + i + k + j);
                        routingCode.setFkRoutingCodeSiret(siretSaved);
                        RoutingCode routingSaved = this.routingCodeRepository.save(routingCode);
                        AddressLine addressLine = AddressLineResourceIT.createEntity(em);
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
        List<Siren> lstSiren = sirenRepository.findAll();
        assertThat(lstSiren).hasSize(9);
        List<AddressLine> lstaddr = addressLineRepository.findAll();
        assertThat(lstaddr).hasSize(30);
    }

    @Test
    @Transactional
    @WithMockUser(authorities = { "ROLE_ADMIN" })
    void searchAddressDetails_roleadmin() throws Exception {
        List<Siren> lstSiren = sirenRepository.findAll();
        assertThat(lstSiren).hasSize(9);
        List<Siret> lstSiret = siretRepository.findAll();
        assertThat(lstSiret).hasSize(18);
        List<RoutingCode> lstRoutingCode = routingCodeRepository.findAll();
        assertThat(lstRoutingCode).hasSize(18);
        List<AddressLine> lstaddr = addressLineRepository.findAll();
        assertThat(lstaddr).hasSize(30);
        /**
         * Filter is mandatory
         */
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc")).andExpect(status().isBadRequest());
        /**
         * min one filter is ok
         */
        String filter = "sirenNum.equals=1";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter)).andExpect(status().isOk());
        /**
         * admin can see all data
         */
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(1));
        filter = "sirenNum.equals=4";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(3));
        filter = "sirenNum.equals=7";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(6));

        filter = "sirenNum.equals=6";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(3));

        filter = "routingCode.contains=a";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&size=100&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));

        filter = "routingCode.contains=z";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&size=100&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(18));

        filter = "routingCode.equals=Z911";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&size=100&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(1));

        /**
         * page max size default 20
         */
        filter = "companyName.contains=a";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(20));
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&page=1&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(10));
        filter = "companyName.contains=z";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));

        /**
         * page max size set to 100
         */
        filter = "companyName.contains=a";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&size=100&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(30));
    }

    @Test
    @Transactional
    @WithMockUser(authorities = { "ROLE_USER" })
    void searchAddressDetails_roleauser() throws Exception {
        /**
         * min one filter is ok
         */
        String filter = "sirenNum.equals=1";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter)).andExpect(status().isOk());
        /**
         * user don't have siren in Keycloak claims
         */
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));

        /**
         * user has siren in Keycloak profile claims
         * siren can see = 1,2
         */
        filter = "sirenNum.equals=1";
        try (MockedStatic<SecurityUtils> utilities = Mockito.mockStatic(SecurityUtils.class)) {
            utilities.when(SecurityUtils::getListAuthorizedSirenForUserConnected).thenReturn(Arrays.asList("1", "2", "9"));
            Assertions.assertEquals(3, SecurityUtils.getListAuthorizedSirenForUserConnected().size());
            this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));
            /**
             * all Adresse
             */
            filter = "companyName.contains=a";
            this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(8));
        }
    }

    @Test
    @Transactional
    @WithMockUser(authorities = { "ROLE_ADMIN" })
    void searchAddressDetails_roleadmin_sorted() throws Exception {
        String filter = "addressLineCode.contains=a";
        this.restDirectoryRessourceMockMvc.perform(get(ENTITY_API_URL + "?sort=companyName,asc&size=100&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(30))
            .andExpect(jsonPath("$.[0].raisonSocialeDestinataire").value("AA1"))
            .andExpect(jsonPath("$.[29].raisonSocialeDestinataire").value("AC9"));
    }
}
