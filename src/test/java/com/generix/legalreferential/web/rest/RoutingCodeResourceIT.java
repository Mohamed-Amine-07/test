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
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.Type;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
@WithMockUser
public class RoutingCodeResourceIT {

    private static final String DEFAULT_ROUTING_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ROUTING_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL = "BBBBBBBBBB";

    private static final Type DEFAULT_TYPE = Type.DUNS;
    private static final Type UPDATED_TYPE = Type.GLN;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/routing-codes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private RoutingCodeRepository routingCodeRepository;

    @Autowired
    private RoutingCodeMapper routingCodeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRoutingCodeMockMvc;

    private RoutingCode routingCode;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RoutingCode createEntity(EntityManager em) {
        RoutingCode routingCode = new RoutingCode()
            .routingCode(DEFAULT_ROUTING_CODE)
            .label(DEFAULT_LABEL)
            .type(DEFAULT_TYPE)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return routingCode;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RoutingCode createUpdatedEntity(EntityManager em) {
        RoutingCode routingCode = new RoutingCode()
            .routingCode(UPDATED_ROUTING_CODE)
            .label(UPDATED_LABEL)
            .type(UPDATED_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        return routingCode;
    }

    @BeforeEach
    public void initTest() {
        routingCode = createEntity(em);
    }

    @Test
    @Transactional
    void createRoutingCode() throws Exception {
        int databaseSizeBeforeCreate = routingCodeRepository.findAll().size();
        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);
        restRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isCreated());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeCreate + 1);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(DEFAULT_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(DEFAULT_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(DEFAULT_TYPE);
        assertThat(testRoutingCode.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void createRoutingCodeWithExistingId() throws Exception {
        // Create the RoutingCode with an existing ID
        routingCode.setId(1L);
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        int databaseSizeBeforeCreate = routingCodeRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRoutingCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = routingCodeRepository.findAll().size();
        // set the field null
        routingCode.setRoutingCode(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        restRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLabelIsRequired() throws Exception {
        int databaseSizeBeforeTest = routingCodeRepository.findAll().size();
        // set the field null
        routingCode.setLabel(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        restRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = routingCodeRepository.findAll().size();
        // set the field null
        routingCode.setType(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        restRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModificationDateIsRequired() throws Exception {
        int databaseSizeBeforeTest = routingCodeRepository.findAll().size();
        // set the field null
        routingCode.setModificationDate(null);

        // Create the RoutingCode, which fails.
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        restRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRoutingCodes() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList
        restRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(routingCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].routingCode").value(hasItem(DEFAULT_ROUTING_CODE)))
            .andExpect(jsonPath("$.[*].label").value(hasItem(DEFAULT_LABEL)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));
    }

    @Test
    @Transactional
    void getRoutingCode() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get the routingCode
        restRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL_ID, routingCode.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(routingCode.getId().intValue()))
            .andExpect(jsonPath("$.routingCode").value(DEFAULT_ROUTING_CODE))
            .andExpect(jsonPath("$.label").value(DEFAULT_LABEL))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE.toString()))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()));
    }

    @Test
    @Transactional
    void getRoutingCodesByIdFiltering() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        Long id = routingCode.getId();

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
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where routingCode equals to DEFAULT_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.equals=" + DEFAULT_ROUTING_CODE);

        // Get all the routingCodeList where routingCode equals to UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.equals=" + UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeIsInShouldWork() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where routingCode in DEFAULT_ROUTING_CODE or UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.in=" + DEFAULT_ROUTING_CODE + "," + UPDATED_ROUTING_CODE);

        // Get all the routingCodeList where routingCode equals to UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.in=" + UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where routingCode is not null
        defaultRoutingCodeShouldBeFound("routingCode.specified=true");

        // Get all the routingCodeList where routingCode is null
        defaultRoutingCodeShouldNotBeFound("routingCode.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeContainsSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where routingCode contains DEFAULT_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.contains=" + DEFAULT_ROUTING_CODE);

        // Get all the routingCodeList where routingCode contains UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.contains=" + UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByRoutingCodeNotContainsSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where routingCode does not contain DEFAULT_ROUTING_CODE
        defaultRoutingCodeShouldNotBeFound("routingCode.doesNotContain=" + DEFAULT_ROUTING_CODE);

        // Get all the routingCodeList where routingCode does not contain UPDATED_ROUTING_CODE
        defaultRoutingCodeShouldBeFound("routingCode.doesNotContain=" + UPDATED_ROUTING_CODE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelIsEqualToSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where label equals to DEFAULT_LABEL
        defaultRoutingCodeShouldBeFound("label.equals=" + DEFAULT_LABEL);

        // Get all the routingCodeList where label equals to UPDATED_LABEL
        defaultRoutingCodeShouldNotBeFound("label.equals=" + UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelIsInShouldWork() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where label in DEFAULT_LABEL or UPDATED_LABEL
        defaultRoutingCodeShouldBeFound("label.in=" + DEFAULT_LABEL + "," + UPDATED_LABEL);

        // Get all the routingCodeList where label equals to UPDATED_LABEL
        defaultRoutingCodeShouldNotBeFound("label.in=" + UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelIsNullOrNotNull() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where label is not null
        defaultRoutingCodeShouldBeFound("label.specified=true");

        // Get all the routingCodeList where label is null
        defaultRoutingCodeShouldNotBeFound("label.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelContainsSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where label contains DEFAULT_LABEL
        defaultRoutingCodeShouldBeFound("label.contains=" + DEFAULT_LABEL);

        // Get all the routingCodeList where label contains UPDATED_LABEL
        defaultRoutingCodeShouldNotBeFound("label.contains=" + UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByLabelNotContainsSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where label does not contain DEFAULT_LABEL
        defaultRoutingCodeShouldNotBeFound("label.doesNotContain=" + DEFAULT_LABEL);

        // Get all the routingCodeList where label does not contain UPDATED_LABEL
        defaultRoutingCodeShouldBeFound("label.doesNotContain=" + UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where type equals to DEFAULT_TYPE
        defaultRoutingCodeShouldBeFound("type.equals=" + DEFAULT_TYPE);

        // Get all the routingCodeList where type equals to UPDATED_TYPE
        defaultRoutingCodeShouldNotBeFound("type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where type in DEFAULT_TYPE or UPDATED_TYPE
        defaultRoutingCodeShouldBeFound("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE);

        // Get all the routingCodeList where type equals to UPDATED_TYPE
        defaultRoutingCodeShouldNotBeFound("type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where type is not null
        defaultRoutingCodeShouldBeFound("type.specified=true");

        // Get all the routingCodeList where type is null
        defaultRoutingCodeShouldNotBeFound("type.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where modificationDate equals to DEFAULT_MODIFICATION_DATE
        defaultRoutingCodeShouldBeFound("modificationDate.equals=" + DEFAULT_MODIFICATION_DATE);

        // Get all the routingCodeList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultRoutingCodeShouldNotBeFound("modificationDate.equals=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where modificationDate in DEFAULT_MODIFICATION_DATE or UPDATED_MODIFICATION_DATE
        defaultRoutingCodeShouldBeFound("modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE);

        // Get all the routingCodeList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultRoutingCodeShouldNotBeFound("modificationDate.in=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllRoutingCodesByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        // Get all the routingCodeList where modificationDate is not null
        defaultRoutingCodeShouldBeFound("modificationDate.specified=true");

        // Get all the routingCodeList where modificationDate is null
        defaultRoutingCodeShouldNotBeFound("modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRoutingCodesByFkRoutingCodeAddressLineIsEqualToSomething() throws Exception {
        AddressLine fkRoutingCodeAddressLine;
        if (TestUtil.findAll(em, AddressLine.class).isEmpty()) {
            routingCodeRepository.saveAndFlush(routingCode);
            fkRoutingCodeAddressLine = AddressLineResourceIT.createEntity(em);
        } else {
            fkRoutingCodeAddressLine = TestUtil.findAll(em, AddressLine.class).get(0);
        }
        em.persist(fkRoutingCodeAddressLine);
        em.flush();
        routingCode.setFkRoutingCodeAddressLine(fkRoutingCodeAddressLine);
        fkRoutingCodeAddressLine.setPkRoutingCode(routingCode);
        routingCodeRepository.saveAndFlush(routingCode);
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
        if (TestUtil.findAll(em, Siret.class).isEmpty()) {
            routingCodeRepository.saveAndFlush(routingCode);
            fkRoutingCodeSiret = SiretResourceIT.createEntity(em);
        } else {
            fkRoutingCodeSiret = TestUtil.findAll(em, Siret.class).get(0);
        }
        em.persist(fkRoutingCodeSiret);
        em.flush();
        routingCode.setFkRoutingCodeSiret(fkRoutingCodeSiret);
        routingCodeRepository.saveAndFlush(routingCode);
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
        restRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(routingCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].routingCode").value(hasItem(DEFAULT_ROUTING_CODE)))
            .andExpect(jsonPath("$.[*].label").value(hasItem(DEFAULT_LABEL)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));

        // Check, that the count call also returns 1
        restRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRoutingCodeShouldNotBeFound(String filter) throws Exception {
        restRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRoutingCode() throws Exception {
        // Get the routingCode
        restRoutingCodeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRoutingCode() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();

        // Update the routingCode
        RoutingCode updatedRoutingCode = routingCodeRepository.findById(routingCode.getId()).get();
        // Disconnect from session so that the updates on updatedRoutingCode are not directly saved in db
        em.detach(updatedRoutingCode);
        updatedRoutingCode
            .routingCode(UPDATED_ROUTING_CODE)
            .label(UPDATED_LABEL)
            .type(UPDATED_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(updatedRoutingCode);

        restRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, routingCodeDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isOk());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(UPDATED_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(UPDATED_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(UPDATED_TYPE);
        assertThat(testRoutingCode.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void putNonExistingRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();
        routingCode.setId(count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, routingCodeDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();
        routingCode.setId(count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();
        routingCode.setId(count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRoutingCodeWithPatch() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();

        // Update the routingCode using partial update
        RoutingCode partialUpdatedRoutingCode = new RoutingCode();
        partialUpdatedRoutingCode.setId(routingCode.getId());

        partialUpdatedRoutingCode.routingCode(UPDATED_ROUTING_CODE).modificationDate(UPDATED_MODIFICATION_DATE);

        restRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRoutingCode.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRoutingCode))
            )
            .andExpect(status().isOk());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(UPDATED_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(DEFAULT_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(DEFAULT_TYPE);
        assertThat(testRoutingCode.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void fullUpdateRoutingCodeWithPatch() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();

        // Update the routingCode using partial update
        RoutingCode partialUpdatedRoutingCode = new RoutingCode();
        partialUpdatedRoutingCode.setId(routingCode.getId());

        partialUpdatedRoutingCode
            .routingCode(UPDATED_ROUTING_CODE)
            .label(UPDATED_LABEL)
            .type(UPDATED_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRoutingCode.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRoutingCode))
            )
            .andExpect(status().isOk());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
        RoutingCode testRoutingCode = routingCodeList.get(routingCodeList.size() - 1);
        assertThat(testRoutingCode.getRoutingCode()).isEqualTo(UPDATED_ROUTING_CODE);
        assertThat(testRoutingCode.getLabel()).isEqualTo(UPDATED_LABEL);
        assertThat(testRoutingCode.getType()).isEqualTo(UPDATED_TYPE);
        assertThat(testRoutingCode.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void patchNonExistingRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();
        routingCode.setId(count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, routingCodeDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();
        routingCode.setId(count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = routingCodeRepository.findAll().size();
        routingCode.setId(count.incrementAndGet());

        // Create the RoutingCode
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(routingCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RoutingCode in the database
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRoutingCode() throws Exception {
        // Initialize the database
        routingCodeRepository.saveAndFlush(routingCode);

        int databaseSizeBeforeDelete = routingCodeRepository.findAll().size();

        // Delete the routingCode
        restRoutingCodeMockMvc
            .perform(delete(ENTITY_API_URL_ID, routingCode.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<RoutingCode> routingCodeList = routingCodeRepository.findAll();
        assertThat(routingCodeList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
