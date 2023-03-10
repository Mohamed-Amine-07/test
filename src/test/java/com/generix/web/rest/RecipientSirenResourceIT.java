package com.generix.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.generix.IntegrationTest;
import com.generix.domain.RecipientSiren;
import com.generix.domain.RecipientSiret;
import com.generix.domain.ReferenceDetails;
import com.generix.domain.enumeration.TypeEntiteDestinataire;
import com.generix.repository.RecipientSirenRepository;
import com.generix.service.criteria.RecipientSirenCriteria;
import com.generix.service.dto.RecipientSirenDTO;
import com.generix.service.mapper.RecipientSirenMapper;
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
 * Integration tests for the {@link RecipientSirenResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class RecipientSirenResourceIT {

    private static final String DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_SIREN_DESTINATAIRE = "AAAAAAAAA";
    private static final String UPDATED_SIREN_DESTINATAIRE = "BBBBBBBBB";

    private static final String DEFAULT_RAISON_SOCIALE_DESTINATAIRE = "AAAAAAAAAA";
    private static final String UPDATED_RAISON_SOCIALE_DESTINATAIRE = "BBBBBBBBBB";

    private static final TypeEntiteDestinataire DEFAULT_TYPE_ENTITE_DESTINATAIRE = TypeEntiteDestinataire.PUBLIQUE;
    private static final TypeEntiteDestinataire UPDATED_TYPE_ENTITE_DESTINATAIRE = TypeEntiteDestinataire.ASSUJETTI;

    private static final String ENTITY_API_URL = "/api/recipient-sirens";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private RecipientSirenRepository recipientSirenRepository;

    @Autowired
    private RecipientSirenMapper recipientSirenMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRecipientSirenMockMvc;

    private RecipientSiren recipientSiren;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecipientSiren createEntity(EntityManager em) {
        RecipientSiren recipientSiren = new RecipientSiren()
            .identifiantLigneAdressage(DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE)
            .sirenDestinataire(DEFAULT_SIREN_DESTINATAIRE)
            .raisonSocialeDestinataire(DEFAULT_RAISON_SOCIALE_DESTINATAIRE)
            .typeEntiteDestinataire(DEFAULT_TYPE_ENTITE_DESTINATAIRE);
        return recipientSiren;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecipientSiren createUpdatedEntity(EntityManager em) {
        RecipientSiren recipientSiren = new RecipientSiren()
            .identifiantLigneAdressage(UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE)
            .sirenDestinataire(UPDATED_SIREN_DESTINATAIRE)
            .raisonSocialeDestinataire(UPDATED_RAISON_SOCIALE_DESTINATAIRE)
            .typeEntiteDestinataire(UPDATED_TYPE_ENTITE_DESTINATAIRE);
        return recipientSiren;
    }

    @BeforeEach
    public void initTest() {
        recipientSiren = createEntity(em);
    }

    @Test
    @Transactional
    void createRecipientSiren() throws Exception {
        int databaseSizeBeforeCreate = recipientSirenRepository.findAll().size();
        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);
        restRecipientSirenMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isCreated());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeCreate + 1);
        RecipientSiren testRecipientSiren = recipientSirenList.get(recipientSirenList.size() - 1);
        assertThat(testRecipientSiren.getIdentifiantLigneAdressage()).isEqualTo(DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE);
        assertThat(testRecipientSiren.getSirenDestinataire()).isEqualTo(DEFAULT_SIREN_DESTINATAIRE);
        assertThat(testRecipientSiren.getRaisonSocialeDestinataire()).isEqualTo(DEFAULT_RAISON_SOCIALE_DESTINATAIRE);
        assertThat(testRecipientSiren.getTypeEntiteDestinataire()).isEqualTo(DEFAULT_TYPE_ENTITE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void createRecipientSirenWithExistingId() throws Exception {
        // Create the RecipientSiren with an existing ID
        recipientSiren.setId(1L);
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        int databaseSizeBeforeCreate = recipientSirenRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRecipientSirenMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkIdentifiantLigneAdressageIsRequired() throws Exception {
        int databaseSizeBeforeTest = recipientSirenRepository.findAll().size();
        // set the field null
        recipientSiren.setIdentifiantLigneAdressage(null);

        // Create the RecipientSiren, which fails.
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        restRecipientSirenMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSirenDestinataireIsRequired() throws Exception {
        int databaseSizeBeforeTest = recipientSirenRepository.findAll().size();
        // set the field null
        recipientSiren.setSirenDestinataire(null);

        // Create the RecipientSiren, which fails.
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        restRecipientSirenMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRaisonSocialeDestinataireIsRequired() throws Exception {
        int databaseSizeBeforeTest = recipientSirenRepository.findAll().size();
        // set the field null
        recipientSiren.setRaisonSocialeDestinataire(null);

        // Create the RecipientSiren, which fails.
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        restRecipientSirenMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeEntiteDestinataireIsRequired() throws Exception {
        int databaseSizeBeforeTest = recipientSirenRepository.findAll().size();
        // set the field null
        recipientSiren.setTypeEntiteDestinataire(null);

        // Create the RecipientSiren, which fails.
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        restRecipientSirenMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRecipientSirens() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList
        restRecipientSirenMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recipientSiren.getId().intValue())))
            .andExpect(jsonPath("$.[*].identifiantLigneAdressage").value(hasItem(DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE)))
            .andExpect(jsonPath("$.[*].sirenDestinataire").value(hasItem(DEFAULT_SIREN_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].raisonSocialeDestinataire").value(hasItem(DEFAULT_RAISON_SOCIALE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].typeEntiteDestinataire").value(hasItem(DEFAULT_TYPE_ENTITE_DESTINATAIRE.toString())));
    }

    @Test
    @Transactional
    void getRecipientSiren() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get the recipientSiren
        restRecipientSirenMockMvc
            .perform(get(ENTITY_API_URL_ID, recipientSiren.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(recipientSiren.getId().intValue()))
            .andExpect(jsonPath("$.identifiantLigneAdressage").value(DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE))
            .andExpect(jsonPath("$.sirenDestinataire").value(DEFAULT_SIREN_DESTINATAIRE))
            .andExpect(jsonPath("$.raisonSocialeDestinataire").value(DEFAULT_RAISON_SOCIALE_DESTINATAIRE))
            .andExpect(jsonPath("$.typeEntiteDestinataire").value(DEFAULT_TYPE_ENTITE_DESTINATAIRE.toString()));
    }

    @Test
    @Transactional
    void getRecipientSirensByIdFiltering() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        Long id = recipientSiren.getId();

        defaultRecipientSirenShouldBeFound("id.equals=" + id);
        defaultRecipientSirenShouldNotBeFound("id.notEquals=" + id);

        defaultRecipientSirenShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultRecipientSirenShouldNotBeFound("id.greaterThan=" + id);

        defaultRecipientSirenShouldBeFound("id.lessThanOrEqual=" + id);
        defaultRecipientSirenShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByIdentifiantLigneAdressageIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where identifiantLigneAdressage equals to DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldBeFound("identifiantLigneAdressage.equals=" + DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE);

        // Get all the recipientSirenList where identifiantLigneAdressage equals to UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldNotBeFound("identifiantLigneAdressage.equals=" + UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByIdentifiantLigneAdressageIsInShouldWork() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where identifiantLigneAdressage in DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE or UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldBeFound(
            "identifiantLigneAdressage.in=" + DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE + "," + UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE
        );

        // Get all the recipientSirenList where identifiantLigneAdressage equals to UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldNotBeFound("identifiantLigneAdressage.in=" + UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByIdentifiantLigneAdressageIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where identifiantLigneAdressage is not null
        defaultRecipientSirenShouldBeFound("identifiantLigneAdressage.specified=true");

        // Get all the recipientSirenList where identifiantLigneAdressage is null
        defaultRecipientSirenShouldNotBeFound("identifiantLigneAdressage.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientSirensByIdentifiantLigneAdressageContainsSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where identifiantLigneAdressage contains DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldBeFound("identifiantLigneAdressage.contains=" + DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE);

        // Get all the recipientSirenList where identifiantLigneAdressage contains UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldNotBeFound("identifiantLigneAdressage.contains=" + UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByIdentifiantLigneAdressageNotContainsSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where identifiantLigneAdressage does not contain DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldNotBeFound("identifiantLigneAdressage.doesNotContain=" + DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE);

        // Get all the recipientSirenList where identifiantLigneAdressage does not contain UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE
        defaultRecipientSirenShouldBeFound("identifiantLigneAdressage.doesNotContain=" + UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensBySirenDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where sirenDestinataire equals to DEFAULT_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("sirenDestinataire.equals=" + DEFAULT_SIREN_DESTINATAIRE);

        // Get all the recipientSirenList where sirenDestinataire equals to UPDATED_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("sirenDestinataire.equals=" + UPDATED_SIREN_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensBySirenDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where sirenDestinataire in DEFAULT_SIREN_DESTINATAIRE or UPDATED_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("sirenDestinataire.in=" + DEFAULT_SIREN_DESTINATAIRE + "," + UPDATED_SIREN_DESTINATAIRE);

        // Get all the recipientSirenList where sirenDestinataire equals to UPDATED_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("sirenDestinataire.in=" + UPDATED_SIREN_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensBySirenDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where sirenDestinataire is not null
        defaultRecipientSirenShouldBeFound("sirenDestinataire.specified=true");

        // Get all the recipientSirenList where sirenDestinataire is null
        defaultRecipientSirenShouldNotBeFound("sirenDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientSirensBySirenDestinataireContainsSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where sirenDestinataire contains DEFAULT_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("sirenDestinataire.contains=" + DEFAULT_SIREN_DESTINATAIRE);

        // Get all the recipientSirenList where sirenDestinataire contains UPDATED_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("sirenDestinataire.contains=" + UPDATED_SIREN_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensBySirenDestinataireNotContainsSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where sirenDestinataire does not contain DEFAULT_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("sirenDestinataire.doesNotContain=" + DEFAULT_SIREN_DESTINATAIRE);

        // Get all the recipientSirenList where sirenDestinataire does not contain UPDATED_SIREN_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("sirenDestinataire.doesNotContain=" + UPDATED_SIREN_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByRaisonSocialeDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where raisonSocialeDestinataire equals to DEFAULT_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("raisonSocialeDestinataire.equals=" + DEFAULT_RAISON_SOCIALE_DESTINATAIRE);

        // Get all the recipientSirenList where raisonSocialeDestinataire equals to UPDATED_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("raisonSocialeDestinataire.equals=" + UPDATED_RAISON_SOCIALE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByRaisonSocialeDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where raisonSocialeDestinataire in DEFAULT_RAISON_SOCIALE_DESTINATAIRE or UPDATED_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldBeFound(
            "raisonSocialeDestinataire.in=" + DEFAULT_RAISON_SOCIALE_DESTINATAIRE + "," + UPDATED_RAISON_SOCIALE_DESTINATAIRE
        );

        // Get all the recipientSirenList where raisonSocialeDestinataire equals to UPDATED_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("raisonSocialeDestinataire.in=" + UPDATED_RAISON_SOCIALE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByRaisonSocialeDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where raisonSocialeDestinataire is not null
        defaultRecipientSirenShouldBeFound("raisonSocialeDestinataire.specified=true");

        // Get all the recipientSirenList where raisonSocialeDestinataire is null
        defaultRecipientSirenShouldNotBeFound("raisonSocialeDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientSirensByRaisonSocialeDestinataireContainsSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where raisonSocialeDestinataire contains DEFAULT_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("raisonSocialeDestinataire.contains=" + DEFAULT_RAISON_SOCIALE_DESTINATAIRE);

        // Get all the recipientSirenList where raisonSocialeDestinataire contains UPDATED_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("raisonSocialeDestinataire.contains=" + UPDATED_RAISON_SOCIALE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByRaisonSocialeDestinataireNotContainsSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where raisonSocialeDestinataire does not contain DEFAULT_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("raisonSocialeDestinataire.doesNotContain=" + DEFAULT_RAISON_SOCIALE_DESTINATAIRE);

        // Get all the recipientSirenList where raisonSocialeDestinataire does not contain UPDATED_RAISON_SOCIALE_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("raisonSocialeDestinataire.doesNotContain=" + UPDATED_RAISON_SOCIALE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByTypeEntiteDestinataireIsEqualToSomething() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where typeEntiteDestinataire equals to DEFAULT_TYPE_ENTITE_DESTINATAIRE
        defaultRecipientSirenShouldBeFound("typeEntiteDestinataire.equals=" + DEFAULT_TYPE_ENTITE_DESTINATAIRE);

        // Get all the recipientSirenList where typeEntiteDestinataire equals to UPDATED_TYPE_ENTITE_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("typeEntiteDestinataire.equals=" + UPDATED_TYPE_ENTITE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByTypeEntiteDestinataireIsInShouldWork() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where typeEntiteDestinataire in DEFAULT_TYPE_ENTITE_DESTINATAIRE or UPDATED_TYPE_ENTITE_DESTINATAIRE
        defaultRecipientSirenShouldBeFound(
            "typeEntiteDestinataire.in=" + DEFAULT_TYPE_ENTITE_DESTINATAIRE + "," + UPDATED_TYPE_ENTITE_DESTINATAIRE
        );

        // Get all the recipientSirenList where typeEntiteDestinataire equals to UPDATED_TYPE_ENTITE_DESTINATAIRE
        defaultRecipientSirenShouldNotBeFound("typeEntiteDestinataire.in=" + UPDATED_TYPE_ENTITE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void getAllRecipientSirensByTypeEntiteDestinataireIsNullOrNotNull() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        // Get all the recipientSirenList where typeEntiteDestinataire is not null
        defaultRecipientSirenShouldBeFound("typeEntiteDestinataire.specified=true");

        // Get all the recipientSirenList where typeEntiteDestinataire is null
        defaultRecipientSirenShouldNotBeFound("typeEntiteDestinataire.specified=false");
    }

    @Test
    @Transactional
    void getAllRecipientSirensByRecipientSiretIsEqualToSomething() throws Exception {
        RecipientSiret recipientSiret;
        if (TestUtil.findAll(em, RecipientSiret.class).isEmpty()) {
            recipientSirenRepository.saveAndFlush(recipientSiren);
            recipientSiret = RecipientSiretResourceIT.createEntity(em);
        } else {
            recipientSiret = TestUtil.findAll(em, RecipientSiret.class).get(0);
        }
        em.persist(recipientSiret);
        em.flush();
        recipientSiren.addRecipientSiret(recipientSiret);
        recipientSirenRepository.saveAndFlush(recipientSiren);
        Long recipientSiretId = recipientSiret.getId();

        // Get all the recipientSirenList where recipientSiret equals to recipientSiretId
        defaultRecipientSirenShouldBeFound("recipientSiretId.equals=" + recipientSiretId);

        // Get all the recipientSirenList where recipientSiret equals to (recipientSiretId + 1)
        defaultRecipientSirenShouldNotBeFound("recipientSiretId.equals=" + (recipientSiretId + 1));
    }

    @Test
    @Transactional
    void getAllRecipientSirensByReferenceDetailsIsEqualToSomething() throws Exception {
        ReferenceDetails referenceDetails;
        if (TestUtil.findAll(em, ReferenceDetails.class).isEmpty()) {
            recipientSirenRepository.saveAndFlush(recipientSiren);
            referenceDetails = ReferenceDetailsResourceIT.createEntity(em);
        } else {
            referenceDetails = TestUtil.findAll(em, ReferenceDetails.class).get(0);
        }
        em.persist(referenceDetails);
        em.flush();
        recipientSiren.addReferenceDetails(referenceDetails);
        recipientSirenRepository.saveAndFlush(recipientSiren);
        Long referenceDetailsId = referenceDetails.getId();

        // Get all the recipientSirenList where referenceDetails equals to referenceDetailsId
        defaultRecipientSirenShouldBeFound("referenceDetailsId.equals=" + referenceDetailsId);

        // Get all the recipientSirenList where referenceDetails equals to (referenceDetailsId + 1)
        defaultRecipientSirenShouldNotBeFound("referenceDetailsId.equals=" + (referenceDetailsId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRecipientSirenShouldBeFound(String filter) throws Exception {
        restRecipientSirenMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recipientSiren.getId().intValue())))
            .andExpect(jsonPath("$.[*].identifiantLigneAdressage").value(hasItem(DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE)))
            .andExpect(jsonPath("$.[*].sirenDestinataire").value(hasItem(DEFAULT_SIREN_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].raisonSocialeDestinataire").value(hasItem(DEFAULT_RAISON_SOCIALE_DESTINATAIRE)))
            .andExpect(jsonPath("$.[*].typeEntiteDestinataire").value(hasItem(DEFAULT_TYPE_ENTITE_DESTINATAIRE.toString())));

        // Check, that the count call also returns 1
        restRecipientSirenMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRecipientSirenShouldNotBeFound(String filter) throws Exception {
        restRecipientSirenMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRecipientSirenMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRecipientSiren() throws Exception {
        // Get the recipientSiren
        restRecipientSirenMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRecipientSiren() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();

        // Update the recipientSiren
        RecipientSiren updatedRecipientSiren = recipientSirenRepository.findById(recipientSiren.getId()).get();
        // Disconnect from session so that the updates on updatedRecipientSiren are not directly saved in db
        em.detach(updatedRecipientSiren);
        updatedRecipientSiren
            .identifiantLigneAdressage(UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE)
            .sirenDestinataire(UPDATED_SIREN_DESTINATAIRE)
            .raisonSocialeDestinataire(UPDATED_RAISON_SOCIALE_DESTINATAIRE)
            .typeEntiteDestinataire(UPDATED_TYPE_ENTITE_DESTINATAIRE);
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(updatedRecipientSiren);

        restRecipientSirenMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recipientSirenDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isOk());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
        RecipientSiren testRecipientSiren = recipientSirenList.get(recipientSirenList.size() - 1);
        assertThat(testRecipientSiren.getIdentifiantLigneAdressage()).isEqualTo(UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE);
        assertThat(testRecipientSiren.getSirenDestinataire()).isEqualTo(UPDATED_SIREN_DESTINATAIRE);
        assertThat(testRecipientSiren.getRaisonSocialeDestinataire()).isEqualTo(UPDATED_RAISON_SOCIALE_DESTINATAIRE);
        assertThat(testRecipientSiren.getTypeEntiteDestinataire()).isEqualTo(UPDATED_TYPE_ENTITE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void putNonExistingRecipientSiren() throws Exception {
        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();
        recipientSiren.setId(count.incrementAndGet());

        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecipientSirenMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recipientSirenDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRecipientSiren() throws Exception {
        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();
        recipientSiren.setId(count.incrementAndGet());

        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSirenMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRecipientSiren() throws Exception {
        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();
        recipientSiren.setId(count.incrementAndGet());

        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSirenMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRecipientSirenWithPatch() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();

        // Update the recipientSiren using partial update
        RecipientSiren partialUpdatedRecipientSiren = new RecipientSiren();
        partialUpdatedRecipientSiren.setId(recipientSiren.getId());

        partialUpdatedRecipientSiren.raisonSocialeDestinataire(UPDATED_RAISON_SOCIALE_DESTINATAIRE);

        restRecipientSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecipientSiren.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRecipientSiren))
            )
            .andExpect(status().isOk());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
        RecipientSiren testRecipientSiren = recipientSirenList.get(recipientSirenList.size() - 1);
        assertThat(testRecipientSiren.getIdentifiantLigneAdressage()).isEqualTo(DEFAULT_IDENTIFIANT_LIGNE_ADRESSAGE);
        assertThat(testRecipientSiren.getSirenDestinataire()).isEqualTo(DEFAULT_SIREN_DESTINATAIRE);
        assertThat(testRecipientSiren.getRaisonSocialeDestinataire()).isEqualTo(UPDATED_RAISON_SOCIALE_DESTINATAIRE);
        assertThat(testRecipientSiren.getTypeEntiteDestinataire()).isEqualTo(DEFAULT_TYPE_ENTITE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void fullUpdateRecipientSirenWithPatch() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();

        // Update the recipientSiren using partial update
        RecipientSiren partialUpdatedRecipientSiren = new RecipientSiren();
        partialUpdatedRecipientSiren.setId(recipientSiren.getId());

        partialUpdatedRecipientSiren
            .identifiantLigneAdressage(UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE)
            .sirenDestinataire(UPDATED_SIREN_DESTINATAIRE)
            .raisonSocialeDestinataire(UPDATED_RAISON_SOCIALE_DESTINATAIRE)
            .typeEntiteDestinataire(UPDATED_TYPE_ENTITE_DESTINATAIRE);

        restRecipientSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecipientSiren.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedRecipientSiren))
            )
            .andExpect(status().isOk());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
        RecipientSiren testRecipientSiren = recipientSirenList.get(recipientSirenList.size() - 1);
        assertThat(testRecipientSiren.getIdentifiantLigneAdressage()).isEqualTo(UPDATED_IDENTIFIANT_LIGNE_ADRESSAGE);
        assertThat(testRecipientSiren.getSirenDestinataire()).isEqualTo(UPDATED_SIREN_DESTINATAIRE);
        assertThat(testRecipientSiren.getRaisonSocialeDestinataire()).isEqualTo(UPDATED_RAISON_SOCIALE_DESTINATAIRE);
        assertThat(testRecipientSiren.getTypeEntiteDestinataire()).isEqualTo(UPDATED_TYPE_ENTITE_DESTINATAIRE);
    }

    @Test
    @Transactional
    void patchNonExistingRecipientSiren() throws Exception {
        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();
        recipientSiren.setId(count.incrementAndGet());

        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecipientSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, recipientSirenDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRecipientSiren() throws Exception {
        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();
        recipientSiren.setId(count.incrementAndGet());

        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSirenMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRecipientSiren() throws Exception {
        int databaseSizeBeforeUpdate = recipientSirenRepository.findAll().size();
        recipientSiren.setId(count.incrementAndGet());

        // Create the RecipientSiren
        RecipientSirenDTO recipientSirenDTO = recipientSirenMapper.toDto(recipientSiren);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecipientSirenMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(recipientSirenDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecipientSiren in the database
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRecipientSiren() throws Exception {
        // Initialize the database
        recipientSirenRepository.saveAndFlush(recipientSiren);

        int databaseSizeBeforeDelete = recipientSirenRepository.findAll().size();

        // Delete the recipientSiren
        restRecipientSirenMockMvc
            .perform(delete(ENTITY_API_URL_ID, recipientSiren.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<RecipientSiren> recipientSirenList = recipientSirenRepository.findAll();
        assertThat(recipientSirenList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
