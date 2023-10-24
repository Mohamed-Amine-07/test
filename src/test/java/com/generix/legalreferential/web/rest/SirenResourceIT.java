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
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.mapper.SirenMapper;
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
 * Integration tests for the {@link SirenResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
public class SirenResourceIT {

    private static final String DEFAULT_SIREN_NUM = "AAAAAAAAA";
    private static final String UPDATED_SIREN_NUM = "BBBBBBBBB";

    private static final String DEFAULT_COMPANY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_COMPANY_NAME = "BBBBBBBBBB";

    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final TypeEntiteDestinataire UPDATED_ENTITY_TYPE = TypeEntiteDestinataire.ASSUJETTI;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/sirens";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private SirenMapper sirenMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSirenMockMvc;

    private Siren siren;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Siren createEntity(EntityManager em) {
        Siren siren = new Siren()
            .sirenNum(DEFAULT_SIREN_NUM)
            .companyName(DEFAULT_COMPANY_NAME)
            .entityType(DEFAULT_ENTITY_TYPE)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return siren;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Siren createUpdatedEntity(EntityManager em) {
        Siren siren = new Siren()
            .sirenNum(UPDATED_SIREN_NUM)
            .companyName(UPDATED_COMPANY_NAME)
            .entityType(UPDATED_ENTITY_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        return siren;
    }

    @BeforeEach
    public void initTest() {
        siren = createEntity(em);
    }

    @Test
    @Transactional
    void createSiren() throws Exception {
        int databaseSizeBeforeCreate = sirenRepository.findAll().size();
        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);
        restSirenMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isCreated());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeCreate + 1);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(DEFAULT_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(DEFAULT_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(DEFAULT_ENTITY_TYPE);
        assertThat(testSiren.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void createSirenWithExistingId() throws Exception {
        // Create the Siren with an existing ID
        siren.setId(1L);
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        int databaseSizeBeforeCreate = sirenRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSirenMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSirenNumIsRequired() throws Exception {
        int databaseSizeBeforeTest = sirenRepository.findAll().size();
        // set the field null
        siren.setSirenNum(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        restSirenMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCompanyNameIsRequired() throws Exception {
        int databaseSizeBeforeTest = sirenRepository.findAll().size();
        // set the field null
        siren.setCompanyName(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        restSirenMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntityTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = sirenRepository.findAll().size();
        // set the field null
        siren.setEntityType(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        restSirenMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModificationDateIsRequired() throws Exception {
        int databaseSizeBeforeTest = sirenRepository.findAll().size();
        // set the field null
        siren.setModificationDate(null);

        // Create the Siren, which fails.
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        restSirenMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSirens() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList
        restSirenMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(siren.getId().intValue())))
            .andExpect(jsonPath("$.[*].sirenNum").value(hasItem(DEFAULT_SIREN_NUM)))
            .andExpect(jsonPath("$.[*].companyName").value(hasItem(DEFAULT_COMPANY_NAME)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(DEFAULT_ENTITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));
    }

    @Test
    @Transactional
    void getSiren() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get the siren
        restSirenMockMvc
            .perform(get(ENTITY_API_URL_ID, siren.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(siren.getId().intValue()))
            .andExpect(jsonPath("$.sirenNum").value(DEFAULT_SIREN_NUM))
            .andExpect(jsonPath("$.companyName").value(DEFAULT_COMPANY_NAME))
            .andExpect(jsonPath("$.entityType").value(DEFAULT_ENTITY_TYPE.toString()))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()));
    }

    @Test
    @Transactional
    void getSirensByIdFiltering() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        Long id = siren.getId();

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
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where sirenNum equals to DEFAULT_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.equals=" + DEFAULT_SIREN_NUM);

        // Get all the sirenList where sirenNum equals to UPDATED_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.equals=" + UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumIsInShouldWork() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where sirenNum in DEFAULT_SIREN_NUM or UPDATED_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.in=" + DEFAULT_SIREN_NUM + "," + UPDATED_SIREN_NUM);

        // Get all the sirenList where sirenNum equals to UPDATED_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.in=" + UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where sirenNum is not null
        defaultSirenShouldBeFound("sirenNum.specified=true");

        // Get all the sirenList where sirenNum is null
        defaultSirenShouldNotBeFound("sirenNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumContainsSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where sirenNum contains DEFAULT_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.contains=" + DEFAULT_SIREN_NUM);

        // Get all the sirenList where sirenNum contains UPDATED_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.contains=" + UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensBySirenNumNotContainsSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where sirenNum does not contain DEFAULT_SIREN_NUM
        defaultSirenShouldNotBeFound("sirenNum.doesNotContain=" + DEFAULT_SIREN_NUM);

        // Get all the sirenList where sirenNum does not contain UPDATED_SIREN_NUM
        defaultSirenShouldBeFound("sirenNum.doesNotContain=" + UPDATED_SIREN_NUM);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameIsEqualToSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where companyName equals to DEFAULT_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.equals=" + DEFAULT_COMPANY_NAME);

        // Get all the sirenList where companyName equals to UPDATED_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.equals=" + UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameIsInShouldWork() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where companyName in DEFAULT_COMPANY_NAME or UPDATED_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.in=" + DEFAULT_COMPANY_NAME + "," + UPDATED_COMPANY_NAME);

        // Get all the sirenList where companyName equals to UPDATED_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.in=" + UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where companyName is not null
        defaultSirenShouldBeFound("companyName.specified=true");

        // Get all the sirenList where companyName is null
        defaultSirenShouldNotBeFound("companyName.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameContainsSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where companyName contains DEFAULT_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.contains=" + DEFAULT_COMPANY_NAME);

        // Get all the sirenList where companyName contains UPDATED_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.contains=" + UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByCompanyNameNotContainsSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where companyName does not contain DEFAULT_COMPANY_NAME
        defaultSirenShouldNotBeFound("companyName.doesNotContain=" + DEFAULT_COMPANY_NAME);

        // Get all the sirenList where companyName does not contain UPDATED_COMPANY_NAME
        defaultSirenShouldBeFound("companyName.doesNotContain=" + UPDATED_COMPANY_NAME);
    }

    @Test
    @Transactional
    void getAllSirensByEntityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where entityType equals to DEFAULT_ENTITY_TYPE
        defaultSirenShouldBeFound("entityType.equals=" + DEFAULT_ENTITY_TYPE);

        // Get all the sirenList where entityType equals to UPDATED_ENTITY_TYPE
        defaultSirenShouldNotBeFound("entityType.equals=" + UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllSirensByEntityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where entityType in DEFAULT_ENTITY_TYPE or UPDATED_ENTITY_TYPE
        defaultSirenShouldBeFound("entityType.in=" + DEFAULT_ENTITY_TYPE + "," + UPDATED_ENTITY_TYPE);

        // Get all the sirenList where entityType equals to UPDATED_ENTITY_TYPE
        defaultSirenShouldNotBeFound("entityType.in=" + UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllSirensByEntityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where entityType is not null
        defaultSirenShouldBeFound("entityType.specified=true");

        // Get all the sirenList where entityType is null
        defaultSirenShouldNotBeFound("entityType.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where modificationDate equals to DEFAULT_MODIFICATION_DATE
        defaultSirenShouldBeFound("modificationDate.equals=" + DEFAULT_MODIFICATION_DATE);

        // Get all the sirenList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultSirenShouldNotBeFound("modificationDate.equals=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllSirensByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where modificationDate in DEFAULT_MODIFICATION_DATE or UPDATED_MODIFICATION_DATE
        defaultSirenShouldBeFound("modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE);

        // Get all the sirenList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultSirenShouldNotBeFound("modificationDate.in=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllSirensByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        // Get all the sirenList where modificationDate is not null
        defaultSirenShouldBeFound("modificationDate.specified=true");

        // Get all the sirenList where modificationDate is null
        defaultSirenShouldNotBeFound("modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSirensByPkSiretIsEqualToSomething() throws Exception {
        Siret pkSiret;
        if (TestUtil.findAll(em, Siret.class).isEmpty()) {
            sirenRepository.saveAndFlush(siren);
            pkSiret = SiretResourceIT.createEntity(em);
        } else {
            pkSiret = TestUtil.findAll(em, Siret.class).get(0);
        }
        em.persist(pkSiret);
        em.flush();
        siren.addPkSiret(pkSiret);
        sirenRepository.saveAndFlush(siren);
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
        if (TestUtil.findAll(em, AddressLine.class).isEmpty()) {
            sirenRepository.saveAndFlush(siren);
            pkAddressLine = AddressLineResourceIT.createEntity(em);
        } else {
            pkAddressLine = TestUtil.findAll(em, AddressLine.class).get(0);
        }
        em.persist(pkAddressLine);
        em.flush();
        siren.addPkAddressLine(pkAddressLine);
        sirenRepository.saveAndFlush(siren);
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
        restSirenMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(siren.getId().intValue())))
            .andExpect(jsonPath("$.[*].sirenNum").value(hasItem(DEFAULT_SIREN_NUM)))
            .andExpect(jsonPath("$.[*].companyName").value(hasItem(DEFAULT_COMPANY_NAME)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(DEFAULT_ENTITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));

        // Check, that the count call also returns 1
        restSirenMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSirenShouldNotBeFound(String filter) throws Exception {
        restSirenMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSirenMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSiren() throws Exception {
        // Get the siren
        restSirenMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSiren() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();

        // Update the siren
        Siren updatedSiren = sirenRepository.findById(siren.getId()).get();
        // Disconnect from session so that the updates on updatedSiren are not directly saved in db
        em.detach(updatedSiren);
        updatedSiren
            .sirenNum(UPDATED_SIREN_NUM)
            .companyName(UPDATED_COMPANY_NAME)
            .entityType(UPDATED_ENTITY_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        SirenDTO sirenDTO = sirenMapper.toDto(updatedSiren);

        restSirenMockMvc
            .perform(
                put(ENTITY_API_URL_ID, sirenDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isOk());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(UPDATED_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(UPDATED_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(UPDATED_ENTITY_TYPE);
        assertThat(testSiren.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void putNonExistingSiren() throws Exception {
        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();
        siren.setId(count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSirenMockMvc
            .perform(
                put(ENTITY_API_URL_ID, sirenDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSiren() throws Exception {
        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();
        siren.setId(count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSirenMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSiren() throws Exception {
        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();
        siren.setId(count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSirenMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSirenWithPatch() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();

        // Update the siren using partial update
        Siren partialUpdatedSiren = new Siren();
        partialUpdatedSiren.setId(siren.getId());

        partialUpdatedSiren
            .sirenNum(UPDATED_SIREN_NUM)
            .companyName(UPDATED_COMPANY_NAME)
            .entityType(UPDATED_ENTITY_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSiren.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiren))
            )
            .andExpect(status().isOk());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(UPDATED_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(UPDATED_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(UPDATED_ENTITY_TYPE);
        assertThat(testSiren.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void fullUpdateSirenWithPatch() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();

        // Update the siren using partial update
        Siren partialUpdatedSiren = new Siren();
        partialUpdatedSiren.setId(siren.getId());

        partialUpdatedSiren
            .sirenNum(UPDATED_SIREN_NUM)
            .companyName(UPDATED_COMPANY_NAME)
            .entityType(UPDATED_ENTITY_TYPE)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSiren.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiren))
            )
            .andExpect(status().isOk());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
        Siren testSiren = sirenList.get(sirenList.size() - 1);
        assertThat(testSiren.getSirenNum()).isEqualTo(UPDATED_SIREN_NUM);
        assertThat(testSiren.getCompanyName()).isEqualTo(UPDATED_COMPANY_NAME);
        assertThat(testSiren.getEntityType()).isEqualTo(UPDATED_ENTITY_TYPE);
        assertThat(testSiren.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void patchNonExistingSiren() throws Exception {
        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();
        siren.setId(count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, sirenDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSiren() throws Exception {
        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();
        siren.setId(count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSiren() throws Exception {
        int databaseSizeBeforeUpdate = sirenRepository.findAll().size();
        siren.setId(count.incrementAndGet());

        // Create the Siren
        SirenDTO sirenDTO = sirenMapper.toDto(siren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSirenMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(sirenDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siren in the database
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSiren() throws Exception {
        // Initialize the database
        sirenRepository.saveAndFlush(siren);

        int databaseSizeBeforeDelete = sirenRepository.findAll().size();

        // Delete the siren
        restSirenMockMvc
            .perform(delete(ENTITY_API_URL_ID, siren.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Siren> sirenList = sirenRepository.findAll();
        assertThat(sirenList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
