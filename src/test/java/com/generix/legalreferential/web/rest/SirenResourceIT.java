package com.generix.legalreferential.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.generix.legalreferential.IntegrationTest;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.mapper.SirenMapper;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;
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
 * Integration tests for the {@link SirenResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN" })
public class SirenResourceIT {

    private static final String DEFAULT_SIREN_NUM = "AAAAAAAAA";
    private static final String UPDATED_SIREN_NUM = "BBBBBBBBB";

    private static final String DEFAULT_COMPANY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_COMPANY_NAME = "BBBBBBBBBB";
    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "legalref_admin";

    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final TypeEntiteDestinataire UPDATED_ENTITY_TYPE = TypeEntiteDestinataire.ASSUJETTI;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/sirens";
    private static final String ENTITY_API_URL_ID = SirenResourceIT.ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(SirenResourceIT.random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private SirenMapper sirenMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSirenMockMvc;

    private Siren siren;

    public static MockedStatic<SecurityUtils> mockedStatic;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siren createEntity(EntityManager em) {
        Siren siren = new Siren()
            .sirenNum(SirenResourceIT.DEFAULT_SIREN_NUM)
            .companyName(SirenResourceIT.DEFAULT_COMPANY_NAME)
            .entityType(SirenResourceIT.DEFAULT_ENTITY_TYPE);
        siren.setIssuer(SirenResourceIT.DEFAULT_ISSUER);
        siren.setClientID(SirenResourceIT.DEFAULT_CLIENTID);
        siren.setOwner(SirenResourceIT.DEFAULT_OWNER);
        return siren;
    }

    /**
     * Create an updated entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siren createUpdatedEntity(EntityManager em) {
        Siren siren = new Siren()
            .sirenNum(SirenResourceIT.UPDATED_SIREN_NUM)
            .companyName(SirenResourceIT.UPDATED_COMPANY_NAME)
            .entityType(SirenResourceIT.UPDATED_ENTITY_TYPE);
        siren.setIssuer(SirenResourceIT.DEFAULT_ISSUER);
        siren.setClientID(SirenResourceIT.DEFAULT_CLIENTID);
        siren.setOwner(SirenResourceIT.DEFAULT_OWNER);
        return siren;
    }

    @AfterAll
    public static void teardown() {
        SirenResourceIT.mockedStatic.close();
    }

    @BeforeAll
    public static void initForAllTest() {
        SirenResourceIT.initStaticSecurityUtils();
    }

    @BeforeEach
    public void initTest() {
        this.siren = SirenResourceIT.createEntity(this.em);
    }

    private static void initStaticSecurityUtils() {
        SirenResourceIT.mockedStatic = Mockito.mockStatic(SecurityUtils.class);

        SirenResourceIT.mockedStatic
            .when(() -> SecurityUtils.getIssuerCurrentUser())
            .thenReturn("https://auth.staging.apps.generix.biz/auth/realms/legalreferential2");
        SirenResourceIT.mockedStatic.when(() -> SecurityUtils.getClientIDCurrentUser()).thenReturn("client_app");
        SirenResourceIT.mockedStatic.when(() -> SecurityUtils.getPreferredUsernameCurrentUser()).thenReturn("admin");
    }

    @Test
    @Transactional
    void createSiren() throws Exception {
        int databaseSizeBeforeCreate = this.sirenRepository.findAll().size();
        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);
        this.restSirenMockMvc.perform(
                post(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isCreated());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeCreate + 1);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(SirenResourceIT.DEFAULT_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(SirenResourceIT.DEFAULT_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(SirenResourceIT.DEFAULT_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void createSirenWithExistingId() throws Exception {
        // Create the Siren with an existing ID
        this.siren.setId(1L);
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        int databaseSizeBeforeCreate = this.sirenRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        this.restSirenMockMvc.perform(
                post(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSirenNumIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.sirenRepository.findAll().size();
        // set the field null
        this.siren.setSirenNum(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        this.restSirenMockMvc.perform(
                post(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCompanyNameIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.sirenRepository.findAll().size();
        // set the field null
        this.siren.setCompanyName(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        this.restSirenMockMvc.perform(
                post(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntityTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.sirenRepository.findAll().size();
        // set the field null
        this.siren.setEntityType(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        this.restSirenMockMvc.perform(
                post(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSirens() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.siren.getId().intValue())))
            .andExpect(jsonPath("$.[*].sirenNum").value(hasItem(SirenResourceIT.DEFAULT_SIREN_NUM)))
            .andExpect(jsonPath("$.[*].companyName").value(hasItem(SirenResourceIT.DEFAULT_COMPANY_NAME)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(SirenResourceIT.DEFAULT_ENTITY_TYPE.toString())));
    }

    @Test
    @Transactional
    void getSiren() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get the siren
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL_ID, this.siren.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(this.siren.getId().intValue()))
            .andExpect(jsonPath("$.sirenNum").value(SirenResourceIT.DEFAULT_SIREN_NUM))
            .andExpect(jsonPath("$.companyName").value(SirenResourceIT.DEFAULT_COMPANY_NAME))
            .andExpect(jsonPath("$.entityType").value(SirenResourceIT.DEFAULT_ENTITY_TYPE.toString()));
    }

    @Test
    @Transactional
    void getSirensByIdFiltering() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        Long id = this.siren.getId();

        defaultSirenShouldBeFound("id.equals=" + id);
        defaultSirenShouldNotBeFound("id.notEquals=" + id);

        defaultSirenShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultSirenShouldNotBeFound("id.greaterThan=" + id);

        defaultSirenShouldBeFound("id.lessThanOrEqual=" + id);
        defaultSirenShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumIsEqualToSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where sirenNum equals to DEFAULT_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.equals=" + SirenResourceIT.DEFAULT_SIREN_NUM);

        // Get all the sirenList where sirenNum equals to UPDATED_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.equals=" + SirenResourceIT.UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumIsInShouldWork() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where sirenNum in DEFAULT_SIREN_NUM or UPDATED_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.in=" + SirenResourceIT.DEFAULT_SIREN_NUM + "," + SirenResourceIT.UPDATED_SIREN_NUM);

        // Get all the sirenList where sirenNum equals to UPDATED_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.in=" + SirenResourceIT.UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where sirenNum is not null
        defaultSirenShouldBeFound("sirenNum.specified=true");

        // Get all the sirenList where sirenNum is null
        defaultSirenShouldNotBeFound("sirenNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumContainsSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where sirenNum contains DEFAULT_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.contains=" + SirenResourceIT.DEFAULT_SIREN_NUM);

        // Get all the sirenList where sirenNum contains UPDATED_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.contains=" + SirenResourceIT.UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumNotContainsSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where sirenNum does not contain DEFAULT_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.doesNotContain=" + SirenResourceIT.DEFAULT_SIREN_NUM);

        // Get all the sirenList where sirenNum does not contain UPDATED_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.doesNotContain=" + SirenResourceIT.UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameIsEqualToSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where companyName equals to DEFAULT_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.equals=" + SirenResourceIT.DEFAULT_COMPANY_NAME);

        // Get all the sirenList where companyName equals to UPDATED_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.equals=" + SirenResourceIT.UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameIsInShouldWork() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where companyName in DEFAULT_COMPANY_NAME or UPDATED_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.in=" + SirenResourceIT.DEFAULT_COMPANY_NAME + "," + SirenResourceIT.UPDATED_COMPANY_NAME);

        // Get all the sirenList where companyName equals to UPDATED_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.in=" + SirenResourceIT.UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where companyName is not null
        defaultSirenShouldBeFound("companyName.specified=true");

        // Get all the sirenList where companyName is null
        defaultSirenShouldNotBeFound("companyName.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameContainsSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where companyName contains DEFAULT_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.contains=" + SirenResourceIT.DEFAULT_COMPANY_NAME);

        // Get all the sirenList where companyName contains UPDATED_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.contains=" + SirenResourceIT.UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameNotContainsSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where companyName does not contain DEFAULT_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.doesNotContain=" + SirenResourceIT.DEFAULT_COMPANY_NAME);

        // Get all the sirenList where companyName does not contain UPDATED_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.doesNotContain=" + SirenResourceIT.UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByEntityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where entityType equals to DEFAULT_ENTITY_TYPE
        defaultSirenShouldBeFound("entityType.equals=" + SirenResourceIT.DEFAULT_ENTITY_TYPE);

        // Get all the sirenList where entityType equals to UPDATED_ENTITY_TYPE
        defaultSirenShouldNotBeFound("entityType.equals=" + SirenResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllSirensByEntityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where entityType in DEFAULT_ENTITY_TYPE or UPDATED_ENTITY_TYPE
        defaultSirenShouldBeFound("entityType.in=" + SirenResourceIT.DEFAULT_ENTITY_TYPE + "," + SirenResourceIT.UPDATED_ENTITY_TYPE);

        // Get all the sirenList where entityType equals to UPDATED_ENTITY_TYPE
        defaultSirenShouldNotBeFound("entityType.in=" + SirenResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllSirensByEntityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        // Get all the sirenList where entityType is not null
        defaultSirenShouldBeFound("entityType.specified=true");

        // Get all the sirenList where entityType is null
        defaultSirenShouldNotBeFound("entityType.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensByPkSiretIsEqualToSomething() throws Exception {
        Siret pkSiret;
        if (TestUtil.findAll(this.em, Siret.class).isEmpty()) {
            Siren sirenTmp = this.sirenRepository.saveAndFlush(this.siren);
            pkSiret = SiretResourceIT.createEntity(this.em);
            pkSiret.setFkSiretSiren(sirenTmp);
        } else {
            pkSiret = TestUtil.findAll(this.em, Siret.class).get(0);
        }
        this.em.persist(pkSiret);
        this.em.flush();
        this.siren.addPkSiret(pkSiret);
        this.sirenRepository.saveAndFlush(this.siren);
        Long pkSiretId = pkSiret.getId();

        // Get all the sirenList where pkSiret equals to pkSiretId
        defaultSirenShouldBeFound("pkSiretId.equals=" + pkSiretId);

        // Get all the sirenList where pkSiret equals to (pkSiretId + 1)
        defaultSirenShouldNotBeFound("pkSiretId.equals=" + (pkSiretId + 1));
    }

    @Test
    @Transactional
    void getAllSirensByPkAddressLineIsEqualToSomething() throws Exception {
        AddressLine pkAddressLine;
        if (TestUtil.findAll(this.em, AddressLine.class).isEmpty()) {
            this.sirenRepository.saveAndFlush(this.siren);
            pkAddressLine = AddressLineResourceIT.createEntity(this.em);
            Siren siren = SirenResourceIT.createEntity(this.em);
            siren.setSirenNum("AAAAAAAA1");
            this.em.persist(siren);
            Siret siret = SiretResourceIT.createEntity(this.em);
            siret.setSiretNum("AAAAAAAA2");
            siret.setFkSiretSiren(siren);
            this.em.persist(siret);
            pkAddressLine.setFkAddressLineSiret(siret);
        } else {
            pkAddressLine = TestUtil.findAll(this.em, AddressLine.class).get(0);
        }
        this.em.persist(pkAddressLine);
        this.em.flush();
        this.siren.addPkAddressLine(pkAddressLine);
        this.sirenRepository.saveAndFlush(this.siren);
        Long pkAddressLineId = pkAddressLine.getId();

        // Get all the sirenList where pkAddressLine equals to pkAddressLineId
        defaultSirenShouldBeFound("pkAddressLineId.equals=" + pkAddressLineId);

        // Get all the sirenList where pkAddressLine equals to (pkAddressLineId + 1)
        defaultSirenShouldNotBeFound("pkAddressLineId.equals=" + (pkAddressLineId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSirenShouldBeFound(String filter) throws Exception {
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.siren.getId().intValue())))
            .andExpect(jsonPath("$.[*].sirenNum").value(hasItem(SirenResourceIT.DEFAULT_SIREN_NUM)))
            .andExpect(jsonPath("$.[*].companyName").value(hasItem(SirenResourceIT.DEFAULT_COMPANY_NAME)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(SirenResourceIT.DEFAULT_ENTITY_TYPE.toString())));

        // Check, that the count call also returns 1
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSirenShouldNotBeFound(String filter) throws Exception {
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSiren() throws Exception {
        // Get the siren
        this.restSirenMockMvc.perform(get(SirenResourceIT.ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSiren() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();

        // Update the siren
        Siren updatedSiren = this.sirenRepository.findById(this.siren.getId()).get();
        // Disconnect from session so that the updates on updatedSiren are not directly saved in db
        this.em.detach(updatedSiren);
        updatedSiren
            .sirenNum(SirenResourceIT.UPDATED_SIREN_NUM)
            .companyName(SirenResourceIT.UPDATED_COMPANY_NAME)
            .entityType(SirenResourceIT.UPDATED_ENTITY_TYPE);
        SirenDTO sirenDTO = this.sirenMapper.toDto(updatedSiren);

        this.restSirenMockMvc.perform(
                put(SirenResourceIT.ENTITY_API_URL_ID, sirenDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isOk());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(SirenResourceIT.UPDATED_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(SirenResourceIT.UPDATED_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(SirenResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void putNonExistingSiren() throws Exception {
        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();
        this.siren.setId(SirenResourceIT.count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restSirenMockMvc.perform(
                put(SirenResourceIT.ENTITY_API_URL_ID, sirenDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSiren() throws Exception {
        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();
        this.siren.setId(SirenResourceIT.count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSirenMockMvc.perform(
                put(SirenResourceIT.ENTITY_API_URL_ID, SirenResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSiren() throws Exception {
        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();
        this.siren.setId(SirenResourceIT.count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSirenMockMvc.perform(
                put(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSirenWithPatch() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();

        // Update the siren using partial update
        Siren partialUpdatedSiren = new Siren();
        partialUpdatedSiren.setId(this.siren.getId());

        partialUpdatedSiren
            .sirenNum(SirenResourceIT.UPDATED_SIREN_NUM)
            .companyName(SirenResourceIT.UPDATED_COMPANY_NAME)
            .entityType(SirenResourceIT.UPDATED_ENTITY_TYPE);

        this.restSirenMockMvc.perform(
                patch(SirenResourceIT.ENTITY_API_URL_ID, partialUpdatedSiren.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiren))
            )
            .andExpect(status().isOk());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(SirenResourceIT.UPDATED_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(SirenResourceIT.UPDATED_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(SirenResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void fullUpdateSirenWithPatch() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();

        // Update the siren using partial update
        Siren partialUpdatedSiren = new Siren();
        partialUpdatedSiren.setId(this.siren.getId());

        partialUpdatedSiren
            .sirenNum(SirenResourceIT.UPDATED_SIREN_NUM)
            .companyName(SirenResourceIT.UPDATED_COMPANY_NAME)
            .entityType(SirenResourceIT.UPDATED_ENTITY_TYPE);

        this.restSirenMockMvc.perform(
                patch(SirenResourceIT.ENTITY_API_URL_ID, partialUpdatedSiren.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiren))
            )
            .andExpect(status().isOk());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(SirenResourceIT.UPDATED_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(SirenResourceIT.UPDATED_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(SirenResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void patchNonExistingSiren() throws Exception {
        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();
        this.siren.setId(SirenResourceIT.count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restSirenMockMvc.perform(
                patch(SirenResourceIT.ENTITY_API_URL_ID, sirenDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSiren() throws Exception {
        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();
        this.siren.setId(SirenResourceIT.count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSirenMockMvc.perform(
                patch(SirenResourceIT.ENTITY_API_URL_ID, SirenResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSiren() throws Exception {
        int databaseSizeBeforeUpdate = this.sirenRepository.findAll().size();
        this.siren.setId(SirenResourceIT.count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = this.sirenMapper.toDto(this.siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSirenMockMvc.perform(
                patch(SirenResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siren in the database
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSiren() throws Exception {
        // Initialize the database
        this.sirenRepository.saveAndFlush(this.siren);

        int databaseSizeBeforeDelete = this.sirenRepository.findAll().size();

        // Delete the siren
        this.restSirenMockMvc.perform(
                delete(SirenResourceIT.ENTITY_API_URL_ID, this.siren.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Siren> sirenList = this.sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
