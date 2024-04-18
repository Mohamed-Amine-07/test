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
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.Type;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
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
 * Integration tests for the {@link RoutingCodeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN" })
public class RoutingCodeResourceIT {

    private static final String DEFAULT_ROUTING_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ROUTING_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL = "BBBBBBBBBB";
    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "legalref_admin";
    private static final Type DEFAULT_TYPE = Type.DUNS;
    private static final Type UPDATED_TYPE = Type.GLN;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/routing-codes";
    private static final String ENTITY_API_URL_ID = RoutingCodeResourceIT.ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(RoutingCodeResourceIT.random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private RoutingCodeRepository routingCodeRepository;

    @Autowired
    private RoutingCodeMapper routingCodeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRoutingCodeMockMvc;

    private RoutingCode routingCode;

    public static MockedStatic<SecurityUtils> mockedStatic;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static RoutingCode createEntity(EntityManager em) {
        RoutingCode routingCode = new RoutingCode()
            .routingCode(RoutingCodeResourceIT.DEFAULT_ROUTING_CODE)
            .label(RoutingCodeResourceIT.DEFAULT_LABEL)
            .type(RoutingCodeResourceIT.DEFAULT_TYPE);
        routingCode.setIssuer(RoutingCodeResourceIT.DEFAULT_ISSUER);
        routingCode.setClientID(RoutingCodeResourceIT.DEFAULT_CLIENTID);
        routingCode.setOwner(RoutingCodeResourceIT.DEFAULT_OWNER);
        return routingCode;
    }

    /**
     * Create an updated entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static RoutingCode createUpdatedEntity(EntityManager em) {
        RoutingCode routingCode = new RoutingCode()
            .routingCode(RoutingCodeResourceIT.UPDATED_ROUTING_CODE)
            .label(RoutingCodeResourceIT.UPDATED_LABEL)
            .type(RoutingCodeResourceIT.UPDATED_TYPE);
        routingCode.setIssuer(RoutingCodeResourceIT.DEFAULT_ISSUER);
        routingCode.setClientID(RoutingCodeResourceIT.DEFAULT_CLIENTID);
        routingCode.setOwner(RoutingCodeResourceIT.DEFAULT_OWNER);
        return routingCode;
    }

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
        this.routingCode = RoutingCodeResourceIT.createEntity(this.em);
        Siren siren = SirenResourceIT.createEntity(this.em);
        this.em.persist(siren);
        Siret siret = SiretResourceIT.createEntity(this.em);
        siret.setFkSiretSiren(siren);
        this.em.persist(siret);
        this.routingCode.setFkRoutingCodeSiret(siret);
    }

    @Test
    @Transactional
    void createRoutingCode() throws Exception {
        int databaseSizeBeforeCreate = this.routingCodeRepository.findAll().size();
        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);
        this.restRoutingCodeMockMvc.perform(
                post(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isCreated());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeCreate + 1);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(RoutingCodeResourceIT.DEFAULT_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(RoutingCodeResourceIT.DEFAULT_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(RoutingCodeResourceIT.DEFAULT_TYPE);
    }

    @Test
    @Transactional
    void createRoutingCodeWithExistingId() throws Exception {
        // Create the RoutingCode with an existing ID
        this.routingCode.setId(1L);
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        int databaseSizeBeforeCreate = this.routingCodeRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        this.restRoutingCodeMockMvc.perform(
                post(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRoutingCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.routingCodeRepository.findAll().size();
        // set the field null
        this.routingCode.setRoutingCode(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        this.restRoutingCodeMockMvc.perform(
                post(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLabelIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.routingCodeRepository.findAll().size();
        // set the field null
        this.routingCode.setLabel(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        this.restRoutingCodeMockMvc.perform(
                post(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.routingCodeRepository.findAll().size();
        // set the field null
        this.routingCode.setType(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        this.restRoutingCodeMockMvc.perform(
                post(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRoutingCodes() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.routingCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].routingCode").value(hasItem(RoutingCodeResourceIT.DEFAULT_ROUTING_CODE)))
            .andExpect(jsonPath("$.[*].label").value(hasItem(RoutingCodeResourceIT.DEFAULT_LABEL)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(RoutingCodeResourceIT.DEFAULT_TYPE.toString())));
    }

    @Test
    @Transactional
    void getRoutingCode() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get the routingCode
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL_ID, this.routingCode.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(this.routingCode.getId().intValue()))
            .andExpect(jsonPath("$.routingCode").value(RoutingCodeResourceIT.DEFAULT_ROUTING_CODE))
            .andExpect(jsonPath("$.label").value(RoutingCodeResourceIT.DEFAULT_LABEL))
            .andExpect(jsonPath("$.type").value(RoutingCodeResourceIT.DEFAULT_TYPE.toString()));
    }

    @Test
    @Transactional
    void getRoutingCodesByIdFiltering() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        Long id = this.routingCode.getId();

        defaultRoutingCodeShouldBeFound("id.equals=" + id);
        defaultRoutingCodeShouldNotBeFound("id.notEquals=" + id);

        defaultRoutingCodeShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultRoutingCodeShouldNotBeFound("id.greaterThan=" + id);

        defaultRoutingCodeShouldBeFound("id.lessThanOrEqual=" + id);
        defaultRoutingCodeShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where routingCode equals to DEFAULT_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.equals=" + RoutingCodeResourceIT.DEFAULT_ROUTING_CODE);

        // Get all the routingCodeList where routingCode equals to UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.equals=" + RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeIsInShouldWork() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where routingCode in DEFAULT_ROUTING_CODE or UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldBeFound(
            "routingCode.in=" + RoutingCodeResourceIT.DEFAULT_ROUTING_CODE + "," + RoutingCodeResourceIT.UPDATED_ROUTING_CODE
        );

        // Get all the routingCodeList where routingCode equals to UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.in=" + RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where routingCode is not null
        defaultRoutingCodeShouldBeFound("routingCode.specified=true");

        // Get all the routingCodeList where routingCode is null
        defaultRoutingCodeShouldNotBeFound("routingCode.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeContainsSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where routingCode contains DEFAULT_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.contains=" + RoutingCodeResourceIT.DEFAULT_ROUTING_CODE);

        // Get all the routingCodeList where routingCode contains UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.contains=" + RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeNotContainsSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where routingCode does not contain DEFAULT_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.doesNotContain=" + RoutingCodeResourceIT.DEFAULT_ROUTING_CODE);

        // Get all the routingCodeList where routingCode does not contain UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.doesNotContain=" + RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelIsEqualToSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where label equals to DEFAULT_LABEL
        defaultRoutingCodeShouldBeFound("label.equals=" + RoutingCodeResourceIT.DEFAULT_LABEL);

        // Get all the routingCodeList where label equals to UPDATED_LABEL
        defaultRoutingCodeShouldNotBeFound("label.equals=" + RoutingCodeResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelIsInShouldWork() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where label in DEFAULT_LABEL or UPDATED_LABEL
        defaultRoutingCodeShouldBeFound("label.in=" + RoutingCodeResourceIT.DEFAULT_LABEL + "," + RoutingCodeResourceIT.UPDATED_LABEL);

        // Get all the routingCodeList where label equals to UPDATED_LABEL
        defaultRoutingCodeShouldNotBeFound("label.in=" + RoutingCodeResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where label is not null
        defaultRoutingCodeShouldBeFound("label.specified=true");

        // Get all the routingCodeList where label is null
        defaultRoutingCodeShouldNotBeFound("label.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelContainsSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where label contains DEFAULT_LABEL
        defaultRoutingCodeShouldBeFound("label.contains=" + RoutingCodeResourceIT.DEFAULT_LABEL);

        // Get all the routingCodeList where label contains UPDATED_LABEL
        defaultRoutingCodeShouldNotBeFound("label.contains=" + RoutingCodeResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelNotContainsSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where label does not contain DEFAULT_LABEL
        defaultRoutingCodeShouldNotBeFound("label.doesNotContain=" + RoutingCodeResourceIT.DEFAULT_LABEL);

        // Get all the routingCodeList where label does not contain UPDATED_LABEL
        defaultRoutingCodeShouldBeFound("label.doesNotContain=" + RoutingCodeResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where type equals to DEFAULT_TYPE
        defaultRoutingCodeShouldBeFound("type.equals=" + RoutingCodeResourceIT.DEFAULT_TYPE);

        // Get all the routingCodeList where type equals to UPDATED_TYPE
        defaultRoutingCodeShouldNotBeFound("type.equals=" + RoutingCodeResourceIT.UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where type in DEFAULT_TYPE or UPDATED_TYPE
        defaultRoutingCodeShouldBeFound("type.in=" + RoutingCodeResourceIT.DEFAULT_TYPE + "," + RoutingCodeResourceIT.UPDATED_TYPE);

        // Get all the routingCodeList where type equals to UPDATED_TYPE
        defaultRoutingCodeShouldNotBeFound("type.in=" + RoutingCodeResourceIT.UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        // Get all the routingCodeList where type is not null
        defaultRoutingCodeShouldBeFound("type.specified=true");

        // Get all the routingCodeList where type is null
        defaultRoutingCodeShouldNotBeFound("type.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByFkRoutingCodeAddressLineIsEqualToSomething() throws Exception {
        AddressLine fkRoutingCodeAddressLine;
        if (TestUtil.findAll(this.em, AddressLine.class).isEmpty()) {
            this.routingCodeRepository.saveAndFlush(this.routingCode);
            fkRoutingCodeAddressLine = AddressLineResourceIT.createEntity(this.em);
            Siren siren = SirenResourceIT.createEntity(this.em);
            siren.setSirenNum("AAAAAAAA1");
            this.em.persist(siren);
            Siret siret = SiretResourceIT.createEntity(this.em);
            siret.setSiretNum("AAAAAAAA2");
            siret.setFkSiretSiren(siren);
            this.em.persist(siret);
            fkRoutingCodeAddressLine.setFkAddressLineSiret(siret);
        } else {
            fkRoutingCodeAddressLine = TestUtil.findAll(this.em, AddressLine.class).get(0);
        }
        this.em.persist(fkRoutingCodeAddressLine);
        this.em.flush();
        this.routingCode.setFkRoutingCodeAddressLine(fkRoutingCodeAddressLine);
        fkRoutingCodeAddressLine.setPkRoutingCode(this.routingCode);
        this.routingCodeRepository.saveAndFlush(this.routingCode);
        Long fkRoutingCodeAddressLineId = fkRoutingCodeAddressLine.getId();

        // Get all the routingCodeList where fkRoutingCodeAddressLine equals to fkRoutingCodeAddressLineId
        defaultRoutingCodeShouldBeFound("fkRoutingCodeAddressLineId.equals=" + fkRoutingCodeAddressLineId);

        // Get all the routingCodeList where fkRoutingCodeAddressLine equals to (fkRoutingCodeAddressLineId + 1)
        defaultRoutingCodeShouldNotBeFound("fkRoutingCodeAddressLineId.equals=" + (fkRoutingCodeAddressLineId + 1));
    }

    @Test
    @Transactional
    void getAllRoutingCodesByFkRoutingCodeSiretIsEqualToSomething() throws Exception {
        Siret fkRoutingCodeSiret;
        if (TestUtil.findAll(this.em, Siret.class).isEmpty()) {
            this.routingCodeRepository.saveAndFlush(this.routingCode);
            fkRoutingCodeSiret = SiretResourceIT.createEntity(this.em);
        } else {
            fkRoutingCodeSiret = TestUtil.findAll(this.em, Siret.class).get(0);
        }
        this.em.persist(fkRoutingCodeSiret);
        this.em.flush();
        this.routingCode.setFkRoutingCodeSiret(fkRoutingCodeSiret);
        this.routingCodeRepository.saveAndFlush(this.routingCode);
        Long fkRoutingCodeSiretId = fkRoutingCodeSiret.getId();

        // Get all the routingCodeList where fkRoutingCodeSiret equals to fkRoutingCodeSiretId
        defaultRoutingCodeShouldBeFound("fkRoutingCodeSiretId.equals=" + fkRoutingCodeSiretId);

        // Get all the routingCodeList where fkRoutingCodeSiret equals to (fkRoutingCodeSiretId + 1)
        defaultRoutingCodeShouldNotBeFound("fkRoutingCodeSiretId.equals=" + (fkRoutingCodeSiretId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRoutingCodeShouldBeFound(String filter) throws Exception {
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.routingCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].routingCode").value(hasItem(RoutingCodeResourceIT.DEFAULT_ROUTING_CODE)))
            .andExpect(jsonPath("$.[*].label").value(hasItem(RoutingCodeResourceIT.DEFAULT_LABEL)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(RoutingCodeResourceIT.DEFAULT_TYPE.toString())));

        // Check, that the count call also returns 1
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRoutingCodeShouldNotBeFound(String filter) throws Exception {
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRoutingCode() throws Exception {
        // Get the routingCode
        this.restRoutingCodeMockMvc.perform(get(RoutingCodeResourceIT.ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRoutingCode() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();

        // Update the routingCode
        RoutingCode updatedRoutingCode = this.routingCodeRepository.findById(this.routingCode.getId()).get();
        // Disconnect from session so that the updates on updatedRoutingCode are not directly saved in db
        this.em.detach(updatedRoutingCode);
        updatedRoutingCode
            .routingCode(RoutingCodeResourceIT.UPDATED_ROUTING_CODE)
            .label(RoutingCodeResourceIT.UPDATED_LABEL)
            .type(RoutingCodeResourceIT.UPDATED_TYPE);
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(updatedRoutingCode);

        this.restRoutingCodeMockMvc.perform(
                put(RoutingCodeResourceIT.ENTITY_API_URL_ID, routingCodeDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isOk());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(RoutingCodeResourceIT.UPDATED_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(RoutingCodeResourceIT.UPDATED_TYPE);
    }

    @Test
    @Transactional
    void putNonExistingRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();
        this.routingCode.setId(RoutingCodeResourceIT.count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restRoutingCodeMockMvc.perform(
                put(RoutingCodeResourceIT.ENTITY_API_URL_ID, routingCodeDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();
        this.routingCode.setId(RoutingCodeResourceIT.count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restRoutingCodeMockMvc.perform(
                put(RoutingCodeResourceIT.ENTITY_API_URL_ID, RoutingCodeResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();
        this.routingCode.setId(RoutingCodeResourceIT.count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restRoutingCodeMockMvc.perform(
                put(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRoutingCodeWithPatch() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();

        // Update the routingCode using partial update
        RoutingCode partialUpdatedRoutingCode = new RoutingCode();
        partialUpdatedRoutingCode.setId(this.routingCode.getId());

        partialUpdatedRoutingCode.routingCode(RoutingCodeResourceIT.UPDATED_ROUTING_CODE);

        this.restRoutingCodeMockMvc.perform(
                patch(RoutingCodeResourceIT.ENTITY_API_URL_ID, partialUpdatedRoutingCode.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRoutingCode))
            )
            .andExpect(status().isOk());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(RoutingCodeResourceIT.DEFAULT_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(RoutingCodeResourceIT.DEFAULT_TYPE);
    }

    @Test
    @Transactional
    void fullUpdateRoutingCodeWithPatch() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();

        // Update the routingCode using partial update
        RoutingCode partialUpdatedRoutingCode = new RoutingCode();
        partialUpdatedRoutingCode.setId(this.routingCode.getId());

        partialUpdatedRoutingCode
            .routingCode(RoutingCodeResourceIT.UPDATED_ROUTING_CODE)
            .label(RoutingCodeResourceIT.UPDATED_LABEL)
            .type(RoutingCodeResourceIT.UPDATED_TYPE);

        this.restRoutingCodeMockMvc.perform(
                patch(RoutingCodeResourceIT.ENTITY_API_URL_ID, partialUpdatedRoutingCode.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRoutingCode))
            )
            .andExpect(status().isOk());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(RoutingCodeResourceIT.UPDATED_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(RoutingCodeResourceIT.UPDATED_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(RoutingCodeResourceIT.UPDATED_TYPE);
    }

    @Test
    @Transactional
    void patchNonExistingRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();
        this.routingCode.setId(RoutingCodeResourceIT.count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restRoutingCodeMockMvc.perform(
                patch(RoutingCodeResourceIT.ENTITY_API_URL_ID, routingCodeDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();
        this.routingCode.setId(RoutingCodeResourceIT.count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restRoutingCodeMockMvc.perform(
                patch(RoutingCodeResourceIT.ENTITY_API_URL_ID, RoutingCodeResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = this.routingCodeRepository.findAll().size();
        this.routingCode.setId(RoutingCodeResourceIT.count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = this.routingCodeMapper.toDto(this.routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restRoutingCodeMockMvc.perform(
                patch(RoutingCodeResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRoutingCode() throws Exception {
        // Initialize the database
        this.routingCodeRepository.saveAndFlush(this.routingCode);

        int databaseSizeBeforeDelete = this.routingCodeRepository.findAll().size();

        // Delete the routingCode
        this.restRoutingCodeMockMvc.perform(
                delete(RoutingCodeResourceIT.ENTITY_API_URL_ID, this.routingCode.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<RoutingCode> routingCodeList = this.routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
