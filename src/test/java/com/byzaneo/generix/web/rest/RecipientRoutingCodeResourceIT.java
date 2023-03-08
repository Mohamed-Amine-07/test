package com.byzaneo.generix.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.byzaneo.generix.IntegrationTest;
import com.byzaneo.generix.domain.RecipientRoutingCode;
import com.byzaneo.generix.domain.RecipientSiret;
import com.byzaneo.generix.repository.RecipientRoutingCodeRepository;
import com.byzaneo.generix.service.criteria.RecipientRoutingCodeCriteria;
import com.byzaneo.generix.service.dto.RecipientRoutingCodeDTO;
import com.byzaneo.generix.service.mapper.RecipientRoutingCodeMapper;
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
 * Integration tests for the {@link RecipientRoutingCodeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class RecipientRoutingCodeResourceIT {

    private static final String DEFAULT_CODE_ROUTAGE_DESTINATAIRE = "AAAAAAAAAA";
    private static final String UPDATED_CODE_ROUTAGE_DESTINATAIRE = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE = "BBBBBBBBBB";

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/recipient-routing-codes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private RecipientRoutingCodeRepository recipientRoutingCodeRepository;

    @Autowired
    private RecipientRoutingCodeMapper recipientRoutingCodeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRecipientRoutingCodeMockMvc;

    private RecipientRoutingCode recipientRoutingCode;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecipientRoutingCode createEntity(EntityManager em) {
        RecipientRoutingCode recipientRoutingCode = new RecipientRoutingCode()
            .codeRoutageDestinataire(DEFAULT_CODE_ROUTAGE_DESTINATAIRE)
            .libelleCodeRoutageDestinataire(DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE)
            .typeCodeRoutageDestinataire(DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return recipientRoutingCode;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecipientRoutingCode createUpdatedEntity(EntityManager em) {
        RecipientRoutingCode recipientRoutingCode = new RecipientRoutingCode()
            .codeRoutageDestinataire(UPDATED_CODE_ROUTAGE_DESTINATAIRE)
            .libelleCodeRoutageDestinataire(UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE)
            .typeCodeRoutageDestinataire(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        return recipientRoutingCode;
    }

    @BeforeEach
    public void initTest() {
        recipientRoutingCode = createEntity(em);
    }

    @Test
    @Transactional
    void createRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeCreate = recipientRoutingCodeRepository.findAll().size();
        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);
        restRecipientRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isCreated());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeCreate + 1);
        RecipientRoutingCode testRecipientRoutingCode = recipientRoutingCodeList.get(recipientRoutingCodeList.size() - 1);
        assertThat(testRecipientRoutingCode.getCodeRoutageDestinataire()).isEqualTo(DEFAULT_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getLibelleCodeRoutageDestinataire()).isEqualTo(DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getTypeCodeRoutageDestinataire()).isEqualTo(DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void createRecipientRoutingCodeWithExistingId() throws Exception {
        // Create the RecipientRoutingCode with an existing ID
        recipientRoutingCode.setId(1L);
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        int databaseSizeBeforeCreate = recipientRoutingCodeRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRecipientRoutingCodeMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodes() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList
        restRecipientRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recipientRoutingCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].codeRoutageDestinataire").value(hasItem(DEFAULT_CODE_ROUTAGE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].libelleCodeRoutageDestinataire").value(hasItem(DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].typeCodeRoutageDestinataire").value(hasItem(DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));
    }

    @Test
    @Transactional
    void getRecipientRoutingCode() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get the recipientRoutingCode
        restRecipientRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL_ID, recipientRoutingCode.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(recipientRoutingCode.getId().intValue()))
            .andExpect(jsonPath("$.codeRoutageDestinataire").value(DEFAULT_CODE_ROUTAGE_DESTINATAIRE))
            .andExpect(jsonPath("$.libelleCodeRoutageDestinataire").value(DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE))
            .andExpect(jsonPath("$.typeCodeRoutageDestinataire").value(DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()));
    }

    @Test
    @Transactional
    void getRecipientRoutingCodesByIdFiltering() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        Long id = recipientRoutingCode.getId();

        defaultRecipientRoutingCodeShouldBeFound("id.equals=" + id);
        defaultRecipientRoutingCodeShouldNotBeFound("id.notEquals=" + id);

        defaultRecipientRoutingCodeShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultRecipientRoutingCodeShouldNotBeFound("id.greaterThan=" + id);

        defaultRecipientRoutingCodeShouldBeFound("id.lessThanOrEqual=" + id);
        defaultRecipientRoutingCodeShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByCodeRoutageDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire equals to DEFAULT_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("codeRoutageDestinataire.equals=" + DEFAULT_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire equals to UPDATED_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("codeRoutageDestinataire.equals=" + UPDATED_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByCodeRoutageDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire in DEFAULT_CODE_ROUTAGE_DESTINATAIRE or UPDATED_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound(
            "codeRoutageDestinataire.in=" + DEFAULT_CODE_ROUTAGE_DESTINATAIRE + "," + UPDATED_CODE_ROUTAGE_DESTINATAIRE
        );

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire equals to UPDATED_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("codeRoutageDestinataire.in=" + UPDATED_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByCodeRoutageDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire is not null
        defaultRecipientRoutingCodeShouldBeFound("codeRoutageDestinataire.specified=true");

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire is null
        defaultRecipientRoutingCodeShouldNotBeFound("codeRoutageDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByCodeRoutageDestinataireContainsSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire contains DEFAULT_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("codeRoutageDestinataire.contains=" + DEFAULT_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire contains UPDATED_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("codeRoutageDestinataire.contains=" + UPDATED_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByCodeRoutageDestinataireNotContainsSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire does not contain DEFAULT_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("codeRoutageDestinataire.doesNotContain=" + DEFAULT_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where codeRoutageDestinataire does not contain UPDATED_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("codeRoutageDestinataire.doesNotContain=" + UPDATED_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByLibelleCodeRoutageDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire equals to DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("libelleCodeRoutageDestinataire.equals=" + DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire equals to UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("libelleCodeRoutageDestinataire.equals=" + UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByLibelleCodeRoutageDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire in DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE or UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound(
            "libelleCodeRoutageDestinataire.in=" +
            DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE +
            "," +
            UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        );

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire equals to UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("libelleCodeRoutageDestinataire.in=" + UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByLibelleCodeRoutageDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire is not null
        defaultRecipientRoutingCodeShouldBeFound("libelleCodeRoutageDestinataire.specified=true");

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire is null
        defaultRecipientRoutingCodeShouldNotBeFound("libelleCodeRoutageDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByLibelleCodeRoutageDestinataireContainsSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire contains DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("libelleCodeRoutageDestinataire.contains=" + DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire contains UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("libelleCodeRoutageDestinataire.contains=" + UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByLibelleCodeRoutageDestinataireNotContainsSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire does not contain DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound(
            "libelleCodeRoutageDestinataire.doesNotContain=" + DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        );

        // Get all the recipientRoutingCodeList where libelleCodeRoutageDestinataire does not contain UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound(
            "libelleCodeRoutageDestinataire.doesNotContain=" + UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE
        );
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByTypeCodeRoutageDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire equals to DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("typeCodeRoutageDestinataire.equals=" + DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire equals to UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("typeCodeRoutageDestinataire.equals=" + UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByTypeCodeRoutageDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire in DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE or UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound(
            "typeCodeRoutageDestinataire.in=" + DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE + "," + UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE
        );

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire equals to UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("typeCodeRoutageDestinataire.in=" + UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByTypeCodeRoutageDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire is not null
        defaultRecipientRoutingCodeShouldBeFound("typeCodeRoutageDestinataire.specified=true");

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire is null
        defaultRecipientRoutingCodeShouldNotBeFound("typeCodeRoutageDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByTypeCodeRoutageDestinataireContainsSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire contains DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("typeCodeRoutageDestinataire.contains=" + DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire contains UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("typeCodeRoutageDestinataire.contains=" + UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByTypeCodeRoutageDestinataireNotContainsSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire does not contain DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldNotBeFound("typeCodeRoutageDestinataire.doesNotContain=" + DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE);

        // Get all the recipientRoutingCodeList where typeCodeRoutageDestinataire does not contain UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE
        defaultRecipientRoutingCodeShouldBeFound("typeCodeRoutageDestinataire.doesNotContain=" + UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where modificationDate equals to DEFAULT_MODIFICATION_DATE
        defaultRecipientRoutingCodeShouldBeFound("modificationDate.equals=" + DEFAULT_MODIFICATION_DATE);

        // Get all the recipientRoutingCodeList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultRecipientRoutingCodeShouldNotBeFound("modificationDate.equals=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where modificationDate in DEFAULT_MODIFICATION_DATE or UPDATED_MODIFICATION_DATE
        defaultRecipientRoutingCodeShouldBeFound("modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE);

        // Get all the recipientRoutingCodeList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultRecipientRoutingCodeShouldNotBeFound("modificationDate.in=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        // Get all the recipientRoutingCodeList where modificationDate is not null
        defaultRecipientRoutingCodeShouldBeFound("modificationDate.specified=true");

        // Get all the recipientRoutingCodeList where modificationDate is null
        defaultRecipientRoutingCodeShouldNotBeFound("modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientRoutingCodesByRecipientSiretIsEqualToSomething() throws Exception {
        RecipientSiret recipientSiret;
        if (TestUtil.findAll(em, RecipientSiret.class).isEmpty()) {
            recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);
            recipientSiret = RecipientSiretResourceIT.createEntity(em);
        } else {
            recipientSiret = TestUtil.findAll(em, RecipientSiret.class).get(0);
        }
        em.persist(recipientSiret);
        em.flush();
        recipientRoutingCode.setRecipientSiret(recipientSiret);
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);
        Long recipientSiretId = recipientSiret.getId();

        // Get all the recipientRoutingCodeList where recipientSiret equals to recipientSiretId
        defaultRecipientRoutingCodeShouldBeFound("recipientSiretId.equals=" + recipientSiretId);

        // Get all the recipientRoutingCodeList where recipientSiret equals to (recipientSiretId + 1)
        defaultRecipientRoutingCodeShouldNotBeFound("recipientSiretId.equals=" + (recipientSiretId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRecipientRoutingCodeShouldBeFound(String filter) throws Exception {
        restRecipientRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recipientRoutingCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].codeRoutageDestinataire").value(hasItem(DEFAULT_CODE_ROUTAGE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].libelleCodeRoutageDestinataire").value(hasItem(DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].typeCodeRoutageDestinataire").value(hasItem(DEFAULT_TYPE_CODE_ROUTAGE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));

        // Check, that the count call also returns 1
        restRecipientRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRecipientRoutingCodeShouldNotBeFound(String filter) throws Exception {
        restRecipientRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRecipientRoutingCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRecipientRoutingCode() throws Exception {
        // Get the recipientRoutingCode
        restRecipientRoutingCodeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRecipientRoutingCode() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();

        // Update the recipientRoutingCode
        RecipientRoutingCode updatedRecipientRoutingCode = recipientRoutingCodeRepository.findById(recipientRoutingCode.getId()).get();
        // Disconnect from session so that the updates on updatedRecipientRoutingCode are not directly saved in db
        em.detach(updatedRecipientRoutingCode);
        updatedRecipientRoutingCode
            .codeRoutageDestinataire(UPDATED_CODE_ROUTAGE_DESTINATAIRE)
            .libelleCodeRoutageDestinataire(UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE)
            .typeCodeRoutageDestinataire(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(updatedRecipientRoutingCode);

        restRecipientRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recipientRoutingCodeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isOk());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
        RecipientRoutingCode testRecipientRoutingCode = recipientRoutingCodeList.get(recipientRoutingCodeList.size() - 1);
        assertThat(testRecipientRoutingCode.getCodeRoutageDestinataire()).isEqualTo(UPDATED_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getLibelleCodeRoutageDestinataire()).isEqualTo(UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getTypeCodeRoutageDestinataire()).isEqualTo(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void putNonExistingRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();
        recipientRoutingCode.setId(count.incrementAndGet());

        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecipientRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recipientRoutingCodeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();
        recipientRoutingCode.setId(count.incrementAndGet());

        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();
        recipientRoutingCode.setId(count.incrementAndGet());

        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientRoutingCodeMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRecipientRoutingCodeWithPatch() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();

        // Update the recipientRoutingCode using partial update
        RecipientRoutingCode partialUpdatedRecipientRoutingCode = new RecipientRoutingCode();
        partialUpdatedRecipientRoutingCode.setId(recipientRoutingCode.getId());

        partialUpdatedRecipientRoutingCode
            .typeCodeRoutageDestinataire(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restRecipientRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecipientRoutingCode.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRecipientRoutingCode))
            )
            .andExpect(status().isOk());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
        RecipientRoutingCode testRecipientRoutingCode = recipientRoutingCodeList.get(recipientRoutingCodeList.size() - 1);
        assertThat(testRecipientRoutingCode.getCodeRoutageDestinataire()).isEqualTo(DEFAULT_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getLibelleCodeRoutageDestinataire()).isEqualTo(DEFAULT_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getTypeCodeRoutageDestinataire()).isEqualTo(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void fullUpdateRecipientRoutingCodeWithPatch() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();

        // Update the recipientRoutingCode using partial update
        RecipientRoutingCode partialUpdatedRecipientRoutingCode = new RecipientRoutingCode();
        partialUpdatedRecipientRoutingCode.setId(recipientRoutingCode.getId());

        partialUpdatedRecipientRoutingCode
            .codeRoutageDestinataire(UPDATED_CODE_ROUTAGE_DESTINATAIRE)
            .libelleCodeRoutageDestinataire(UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE)
            .typeCodeRoutageDestinataire(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restRecipientRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecipientRoutingCode.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRecipientRoutingCode))
            )
            .andExpect(status().isOk());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
        RecipientRoutingCode testRecipientRoutingCode = recipientRoutingCodeList.get(recipientRoutingCodeList.size() - 1);
        assertThat(testRecipientRoutingCode.getCodeRoutageDestinataire()).isEqualTo(UPDATED_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getLibelleCodeRoutageDestinataire()).isEqualTo(UPDATED_LIBELLE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getTypeCodeRoutageDestinataire()).isEqualTo(UPDATED_TYPE_CODE_ROUTAGE_DESTINATAIRE);
        assertThat(testRecipientRoutingCode.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void patchNonExistingRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();
        recipientRoutingCode.setId(count.incrementAndGet());

        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecipientRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, recipientRoutingCodeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();
        recipientRoutingCode.setId(count.incrementAndGet());

        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRecipientRoutingCode() throws Exception {
        int databaseSizeBeforeUpdate = recipientRoutingCodeRepository.findAll().size();
        recipientRoutingCode.setId(count.incrementAndGet());

        // Create the RecipientRoutingCode
        RecipientRoutingCodeDTO recipientRoutingCodeDTO = recipientRoutingCodeMapper.toDto(recipientRoutingCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientRoutingCodeMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientRoutingCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecipientRoutingCode in the database
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRecipientRoutingCode() throws Exception {
        // Initialize the database
        recipientRoutingCodeRepository.saveAndFlush(recipientRoutingCode);

        int databaseSizeBeforeDelete = recipientRoutingCodeRepository.findAll().size();

        // Delete the recipientRoutingCode
        restRecipientRoutingCodeMockMvc
            .perform(delete(ENTITY_API_URL_ID, recipientRoutingCode.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<RecipientRoutingCode> recipientRoutingCodeList = recipientRoutingCodeRepository.findAll();
        assertThat(recipientRoutingCodeList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
