package com.generix.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.generix.IntegrationTest;
import com.generix.domain.RecipientRoutingCode;
import com.generix.domain.RecipientSiren;
import com.generix.domain.RecipientSiret;
import com.generix.domain.ReferenceDetails;
import com.generix.domain.enumeration.Type;
import com.generix.repository.RecipientSiretRepository;
import com.generix.service.criteria.RecipientSiretCriteria;
import com.generix.service.dto.RecipientSiretDTO;
import com.generix.service.mapper.RecipientSiretMapper;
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
 * Integration tests for the {@link RecipientSiretResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class RecipientSiretResourceIT {

    private static final String DEFAULT_SIRET_DESTINATAIRE = "AAAAAAAAAA";
    private static final String UPDATED_SIRET_DESTINATAIRE = "BBBBBBBBBB";

    private static final Type DEFAULT_TYPE = Type.P;
    private static final Type UPDATED_TYPE = Type.S;

    private static final String ENTITY_API_URL = "/api/recipient-sirets";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private RecipientSiretRepository recipientSiretRepository;

    @Autowired
    private RecipientSiretMapper recipientSiretMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRecipientSiretMockMvc;

    private RecipientSiret recipientSiret;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecipientSiret createEntity(EntityManager em) {
        RecipientSiret recipientSiret = new RecipientSiret().siretDestinataire(DEFAULT_SIRET_DESTINATAIRE).type(DEFAULT_TYPE);
        return recipientSiret;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecipientSiret createUpdatedEntity(EntityManager em) {
        RecipientSiret recipientSiret = new RecipientSiret().siretDestinataire(UPDATED_SIRET_DESTINATAIRE).type(UPDATED_TYPE);
        return recipientSiret;
    }

    @BeforeEach
    public void initTest() {
        recipientSiret = createEntity(em);
    }

    @Test
    @Transactional
    void createRecipientSiret() throws Exception {
        int databaseSizeBeforeCreate = recipientSiretRepository.findAll().size();
        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);
        restRecipientSiretMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isCreated());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeCreate + 1);
        RecipientSiret testRecipientSiret = recipientSiretList.get(recipientSiretList.size() - 1);
        assertThat(testRecipientSiret.getSiretDestinataire()).isEqualTo(DEFAULT_SIRET_DESTINATAIRE);
        assertThat(testRecipientSiret.getType()).isEqualTo(DEFAULT_TYPE);
    }

    @Test
    @Transactional
    void createRecipientSiretWithExistingId() throws Exception {
        // Create the RecipientSiret with an existing ID
        recipientSiret.setId(1L);
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        int databaseSizeBeforeCreate = recipientSiretRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRecipientSiretMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSiretDestinataireIsRequired() throws Exception {
        int databaseSizeBeforeTest = recipientSiretRepository.findAll().size();
        // set the field null
        recipientSiret.setSiretDestinataire(null);

        // Create the RecipientSiret, which fails.
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        restRecipientSiretMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isBadRequest());

        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRecipientSirets() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList
        restRecipientSiretMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recipientSiret.getId().intValue())))
            .andExpect(jsonPath("$.[*].siretDestinataire").value(hasItem(DEFAULT_SIRET_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())));
    }

    @Test
    @Transactional
    void getRecipientSiret() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get the recipientSiret
        restRecipientSiretMockMvc
            .perform(get(ENTITY_API_URL_ID, recipientSiret.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(recipientSiret.getId().intValue()))
            .andExpect(jsonPath("$.siretDestinataire").value(DEFAULT_SIRET_DESTINATAIRE))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE.toString()));
    }

    @Test
    @Transactional
    void getRecipientSiretsByIdFiltering() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        Long id = recipientSiret.getId();

        defaultRecipientSiretShouldBeFound("id.equals=" + id);
        defaultRecipientSiretShouldNotBeFound("id.notEquals=" + id);

        defaultRecipientSiretShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultRecipientSiretShouldNotBeFound("id.greaterThan=" + id);

        defaultRecipientSiretShouldBeFound("id.lessThanOrEqual=" + id);
        defaultRecipientSiretShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsBySiretDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where siretDestinataire equals to DEFAULT_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldBeFound("siretDestinataire.equals=" + DEFAULT_SIRET_DESTINATAIRE);

        // Get all the recipientSiretList where siretDestinataire equals to UPDATED_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldNotBeFound("siretDestinataire.equals=" + UPDATED_SIRET_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsBySiretDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where siretDestinataire in DEFAULT_SIRET_DESTINATAIRE or UPDATED_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldBeFound("siretDestinataire.in=" + DEFAULT_SIRET_DESTINATAIRE + "," + UPDATED_SIRET_DESTINATAIRE);

        // Get all the recipientSiretList where siretDestinataire equals to UPDATED_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldNotBeFound("siretDestinataire.in=" + UPDATED_SIRET_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsBySiretDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where siretDestinataire is not null
        defaultRecipientSiretShouldBeFound("siretDestinataire.specified=true");

        // Get all the recipientSiretList where siretDestinataire is null
        defaultRecipientSiretShouldNotBeFound("siretDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientSiretsBySiretDestinataireContainsSomething() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where siretDestinataire contains DEFAULT_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldBeFound("siretDestinataire.contains=" + DEFAULT_SIRET_DESTINATAIRE);

        // Get all the recipientSiretList where siretDestinataire contains UPDATED_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldNotBeFound("siretDestinataire.contains=" + UPDATED_SIRET_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsBySiretDestinataireNotContainsSomething() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where siretDestinataire does not contain DEFAULT_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldNotBeFound("siretDestinataire.doesNotContain=" + DEFAULT_SIRET_DESTINATAIRE);

        // Get all the recipientSiretList where siretDestinataire does not contain UPDATED_SIRET_DESTINATAIRE
        defaultRecipientSiretShouldBeFound("siretDestinataire.doesNotContain=" + UPDATED_SIRET_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where type equals to DEFAULT_TYPE
        defaultRecipientSiretShouldBeFound("type.equals=" + DEFAULT_TYPE);

        // Get all the recipientSiretList where type equals to UPDATED_TYPE
        defaultRecipientSiretShouldNotBeFound("type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where type in DEFAULT_TYPE or UPDATED_TYPE
        defaultRecipientSiretShouldBeFound("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE);

        // Get all the recipientSiretList where type equals to UPDATED_TYPE
        defaultRecipientSiretShouldNotBeFound("type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllRecipientSiretsByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        // Get all the recipientSiretList where type is not null
        defaultRecipientSiretShouldBeFound("type.specified=true");

        // Get all the recipientSiretList where type is null
        defaultRecipientSiretShouldNotBeFound("type.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientSiretsByRecipientRoutingCodeIsEqualToSomething() throws Exception {
        RecipientRoutingCode recipientRoutingCode;
        if (TestUtil.findAll(em, RecipientRoutingCode.class).isEmpty()) {
            recipientSiretRepository.saveAndFlush(recipientSiret);
            recipientRoutingCode = RecipientRoutingCodeResourceIT.createEntity(em);
        } else {
            recipientRoutingCode = TestUtil.findAll(em, RecipientRoutingCode.class).get(0);
        }
        em.persist(recipientRoutingCode);
        em.flush();
        recipientSiret.addRecipientRoutingCode(recipientRoutingCode);
        recipientSiretRepository.saveAndFlush(recipientSiret);
        Long recipientRoutingCodeId = recipientRoutingCode.getId();

        // Get all the recipientSiretList where recipientRoutingCode equals to recipientRoutingCodeId
        defaultRecipientSiretShouldBeFound("recipientRoutingCodeId.equals=" + recipientRoutingCodeId);

        // Get all the recipientSiretList where recipientRoutingCode equals to (recipientRoutingCodeId + 1)
        defaultRecipientSiretShouldNotBeFound("recipientRoutingCodeId.equals=" + (recipientRoutingCodeId + 1));
    }

    @Test
    @Transactional
    void getAllRecipientSiretsByReferenceDetailsIsEqualToSomething() throws Exception {
        ReferenceDetails referenceDetails;
        if (TestUtil.findAll(em, ReferenceDetails.class).isEmpty()) {
            recipientSiretRepository.saveAndFlush(recipientSiret);
            referenceDetails = ReferenceDetailsResourceIT.createEntity(em);
        } else {
            referenceDetails = TestUtil.findAll(em, ReferenceDetails.class).get(0);
        }
        em.persist(referenceDetails);
        em.flush();
        recipientSiret.addReferenceDetails(referenceDetails);
        recipientSiretRepository.saveAndFlush(recipientSiret);
        Long referenceDetailsId = referenceDetails.getId();

        // Get all the recipientSiretList where referenceDetails equals to referenceDetailsId
        defaultRecipientSiretShouldBeFound("referenceDetailsId.equals=" + referenceDetailsId);

        // Get all the recipientSiretList where referenceDetails equals to (referenceDetailsId + 1)
        defaultRecipientSiretShouldNotBeFound("referenceDetailsId.equals=" + (referenceDetailsId + 1));
    }

    @Test
    @Transactional
    void getAllRecipientSiretsByRecipientSirenIsEqualToSomething() throws Exception {
        RecipientSiren recipientSiren;
        if (TestUtil.findAll(em, RecipientSiren.class).isEmpty()) {
            recipientSiretRepository.saveAndFlush(recipientSiret);
            recipientSiren = RecipientSirenResourceIT.createEntity(em);
        } else {
            recipientSiren = TestUtil.findAll(em, RecipientSiren.class).get(0);
        }
        em.persist(recipientSiren);
        em.flush();
        recipientSiret.setRecipientSiren(recipientSiren);
        recipientSiretRepository.saveAndFlush(recipientSiret);
        Long recipientSirenId = recipientSiren.getId();

        // Get all the recipientSiretList where recipientSiren equals to recipientSirenId
        defaultRecipientSiretShouldBeFound("recipientSirenId.equals=" + recipientSirenId);

        // Get all the recipientSiretList where recipientSiren equals to (recipientSirenId + 1)
        defaultRecipientSiretShouldNotBeFound("recipientSirenId.equals=" + (recipientSirenId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRecipientSiretShouldBeFound(String filter) throws Exception {
        restRecipientSiretMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recipientSiret.getId().intValue())))
            .andExpect(jsonPath("$.[*].siretDestinataire").value(hasItem(DEFAULT_SIRET_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())));

        // Check, that the count call also returns 1
        restRecipientSiretMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRecipientSiretShouldNotBeFound(String filter) throws Exception {
        restRecipientSiretMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRecipientSiretMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRecipientSiret() throws Exception {
        // Get the recipientSiret
        restRecipientSiretMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRecipientSiret() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();

        // Update the recipientSiret
        RecipientSiret updatedRecipientSiret = recipientSiretRepository.findById(recipientSiret.getId()).get();
        // Disconnect from session so that the updates on updatedRecipientSiret are not directly saved in db
        em.detach(updatedRecipientSiret);
        updatedRecipientSiret.siretDestinataire(UPDATED_SIRET_DESTINATAIRE).type(UPDATED_TYPE);
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(updatedRecipientSiret);

        restRecipientSiretMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recipientSiretDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isOk());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
        RecipientSiret testRecipientSiret = recipientSiretList.get(recipientSiretList.size() - 1);
        assertThat(testRecipientSiret.getSiretDestinataire()).isEqualTo(UPDATED_SIRET_DESTINATAIRE);
        assertThat(testRecipientSiret.getType()).isEqualTo(UPDATED_TYPE);
    }

    @Test
    @Transactional
    void putNonExistingRecipientSiret() throws Exception {
        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();
        recipientSiret.setId(count.incrementAndGet());

        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecipientSiretMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recipientSiretDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRecipientSiret() throws Exception {
        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();
        recipientSiret.setId(count.incrementAndGet());

        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSiretMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRecipientSiret() throws Exception {
        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();
        recipientSiret.setId(count.incrementAndGet());

        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSiretMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRecipientSiretWithPatch() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();

        // Update the recipientSiret using partial update
        RecipientSiret partialUpdatedRecipientSiret = new RecipientSiret();
        partialUpdatedRecipientSiret.setId(recipientSiret.getId());

        partialUpdatedRecipientSiret.siretDestinataire(UPDATED_SIRET_DESTINATAIRE).type(UPDATED_TYPE);

        restRecipientSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecipientSiret.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRecipientSiret))
            )
            .andExpect(status().isOk());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
        RecipientSiret testRecipientSiret = recipientSiretList.get(recipientSiretList.size() - 1);
        assertThat(testRecipientSiret.getSiretDestinataire()).isEqualTo(UPDATED_SIRET_DESTINATAIRE);
        assertThat(testRecipientSiret.getType()).isEqualTo(UPDATED_TYPE);
    }

    @Test
    @Transactional
    void fullUpdateRecipientSiretWithPatch() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();

        // Update the recipientSiret using partial update
        RecipientSiret partialUpdatedRecipientSiret = new RecipientSiret();
        partialUpdatedRecipientSiret.setId(recipientSiret.getId());

        partialUpdatedRecipientSiret.siretDestinataire(UPDATED_SIRET_DESTINATAIRE).type(UPDATED_TYPE);

        restRecipientSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecipientSiret.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRecipientSiret))
            )
            .andExpect(status().isOk());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
        RecipientSiret testRecipientSiret = recipientSiretList.get(recipientSiretList.size() - 1);
        assertThat(testRecipientSiret.getSiretDestinataire()).isEqualTo(UPDATED_SIRET_DESTINATAIRE);
        assertThat(testRecipientSiret.getType()).isEqualTo(UPDATED_TYPE);
    }

    @Test
    @Transactional
    void patchNonExistingRecipientSiret() throws Exception {
        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();
        recipientSiret.setId(count.incrementAndGet());

        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecipientSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, recipientSiretDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRecipientSiret() throws Exception {
        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();
        recipientSiret.setId(count.incrementAndGet());

        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRecipientSiret() throws Exception {
        int databaseSizeBeforeUpdate = recipientSiretRepository.findAll().size();
        recipientSiret.setId(count.incrementAndGet());

        // Create the RecipientSiret
        RecipientSiretDTO recipientSiretDTO = recipientSiretMapper.toDto(recipientSiret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSiretMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientSiretDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecipientSiret in the database
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRecipientSiret() throws Exception {
        // Initialize the database
        recipientSiretRepository.saveAndFlush(recipientSiret);

        int databaseSizeBeforeDelete = recipientSiretRepository.findAll().size();

        // Delete the recipientSiret
        restRecipientSiretMockMvc
            .perform(delete(ENTITY_API_URL_ID, recipientSiret.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<RecipientSiret> recipientSiretList = recipientSiretRepository.findAll();
        assertThat(recipientSiretList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
