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
import com.generix.legalreferential.domain.enumeration.TypeEntity;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.mapper.SiretMapper;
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
 * Integration tests for the {@link SiretResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN" })
public class SiretResourceIT {

    private static final String DEFAULT_SIRET_NUM = "AAAAAAAAAA";
    private static final String UPDATED_SIRET_NUM = "BBBBBBBBBB";

    private static final TypeEntity DEFAULT_PRINCIPAL_ESTABLISHMENT = TypeEntity.P;
    private static final TypeEntity UPDATED_PRINCIPAL_ESTABLISHMENT = TypeEntity.S;

    private static final String DEFAULT_ISSUER = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";
    private static final String DEFAULT_CLIENTID = "legalref_client";
    private static final String DEFAULT_OWNER = "legalref_admin";

    private static final String DEFAULT_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS_LIGNE_1 = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LIGNE_1 = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS_LIGNE_2 = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LIGNE_2 = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS_LIGNE_3 = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LIGNE_3 = "BBBBBBBBBB";

    private static final String DEFAULT_TOWN = "AAAAAAAAAA";
    private static final String UPDATED_TOWN = "BBBBBBBBBB";

    private static final Integer DEFAULT_POSTAL_CODE = 1;
    private static final Integer UPDATED_POSTAL_CODE = 2;
    private static final Integer SMALLER_POSTAL_CODE = 1 - 1;

    private static final String DEFAULT_COUNTRY = "AAAAAAAAAA";
    private static final String UPDATED_COUNTRY = "BBBBBBBBBB";

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/sirets";
    private static final String ENTITY_API_URL_ID = SiretResourceIT.ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(SiretResourceIT.random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private SiretRepository siretRepository;

    @Autowired
    private SiretMapper siretMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSiretMockMvc;

    private Siret siret;

    public static MockedStatic<SecurityUtils> mockedStatic;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siret createEntity(EntityManager em) {
        Siret siret = new Siret()
            .siretNum(SiretResourceIT.DEFAULT_SIRET_NUM)
            .principalEstablishment(SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT)
            .label(SiretResourceIT.DEFAULT_LABEL)
            .addressLigne1(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1)
            .addressLigne2(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2)
            .addressLigne3(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3)
            .town(SiretResourceIT.DEFAULT_TOWN)
            .postalCode(SiretResourceIT.DEFAULT_POSTAL_CODE)
            .country(SiretResourceIT.DEFAULT_COUNTRY);
        siret.setIssuer(SiretResourceIT.DEFAULT_ISSUER);
        siret.setClientID(SiretResourceIT.DEFAULT_CLIENTID);
        siret.setOwner(SiretResourceIT.DEFAULT_OWNER);
        return siret;
    }

    /**
     * Create an updated entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siret createUpdatedEntity(EntityManager em) {
        Siret siret = new Siret()
            .siretNum(SiretResourceIT.UPDATED_SIRET_NUM)
            .principalEstablishment(SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT)
            .label(SiretResourceIT.UPDATED_LABEL)
            .addressLigne1(SiretResourceIT.UPDATED_ADDRESS_LIGNE_1)
            .addressLigne2(SiretResourceIT.UPDATED_ADDRESS_LIGNE_2)
            .addressLigne3(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3)
            .town(SiretResourceIT.UPDATED_TOWN)
            .postalCode(SiretResourceIT.UPDATED_POSTAL_CODE)
            .country(SiretResourceIT.UPDATED_COUNTRY);
        siret.setIssuer(SiretResourceIT.DEFAULT_ISSUER);
        siret.setClientID(SiretResourceIT.DEFAULT_CLIENTID);
        siret.setOwner(SiretResourceIT.DEFAULT_OWNER);
        return siret;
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
        this.siret = SiretResourceIT.createEntity(this.em);
        Siren siren = SirenResourceIT.createEntity(this.em);
        this.em.persist(siren);
        this.siret.setFkSiretSiren(siren);
    }

    @Test
    @Transactional
    void createSiret() throws Exception {
        int databaseSizeBeforeCreate = this.siretRepository.findAll().size();
        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);
        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isCreated());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeCreate + 1);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(SiretResourceIT.DEFAULT_SIRET_NUM);
        assertThat(testSiret.getPrincipalEstablishment()).isEqualTo(SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT);
        assertThat(testSiret.getLabel()).isEqualTo(SiretResourceIT.DEFAULT_LABEL);
        assertThat(testSiret.getAddressLigne1()).isEqualTo(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1);
        assertThat(testSiret.getAddressLigne2()).isEqualTo(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2);
        assertThat(testSiret.getAddressLigne3()).isEqualTo(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3);
        assertThat(testSiret.getTown()).isEqualTo(SiretResourceIT.DEFAULT_TOWN);
        assertThat(testSiret.getPostalCode()).isEqualTo(SiretResourceIT.DEFAULT_POSTAL_CODE);
        assertThat(testSiret.getCountry()).isEqualTo(SiretResourceIT.DEFAULT_COUNTRY);
    }

    @Test
    @Transactional
    void createSiretWithExistingId() throws Exception {
        // Create the Siret with an existing ID
        this.siret.setId(1L);
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        int databaseSizeBeforeCreate = this.siretRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSiretNumIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setSiretNum(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrincipalEstablishmentIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setPrincipalEstablishment(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLabelIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setLabel(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAddressLigne1IsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setAddressLigne1(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAddressLigne2IsNotRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setAddressLigne2(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isCreated());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(1);
    }

    @Test
    @Transactional
    void checkAddressLigne3IsNotRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setAddressLigne3(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isCreated());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(1);
    }

    @Test
    @Transactional
    void checkTownIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setTown(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPostalCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setPostalCode(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCountryIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.siretRepository.findAll().size();
        // set the field null
        this.siret.setCountry(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        this.restSiretMockMvc.perform(
                post(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSirets() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.siret.getId().intValue())))
            .andExpect(jsonPath("$.[*].siretNum").value(hasItem(SiretResourceIT.DEFAULT_SIRET_NUM)))
            .andExpect(jsonPath("$.[*].principalEstablishment").value(hasItem(SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT.toString())))
            .andExpect(jsonPath("$.[*].label").value(hasItem(SiretResourceIT.DEFAULT_LABEL)))
            .andExpect(jsonPath("$.[*].addressLigne1").value(hasItem(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1)))
            .andExpect(jsonPath("$.[*].addressLigne2").value(hasItem(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2)))
            .andExpect(jsonPath("$.[*].addressLigne3").value(hasItem(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3)))
            .andExpect(jsonPath("$.[*].town").value(hasItem(SiretResourceIT.DEFAULT_TOWN)))
            .andExpect(jsonPath("$.[*].postalCode").value(hasItem(SiretResourceIT.DEFAULT_POSTAL_CODE)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(SiretResourceIT.DEFAULT_COUNTRY)));
    }

    @Test
    @Transactional
    void getSiret() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get the siret
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL_ID, this.siret.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(this.siret.getId().intValue()))
            .andExpect(jsonPath("$.siretNum").value(SiretResourceIT.DEFAULT_SIRET_NUM))
            .andExpect(jsonPath("$.principalEstablishment").value(SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT.toString()))
            .andExpect(jsonPath("$.label").value(SiretResourceIT.DEFAULT_LABEL))
            .andExpect(jsonPath("$.addressLigne1").value(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1))
            .andExpect(jsonPath("$.addressLigne2").value(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2))
            .andExpect(jsonPath("$.addressLigne3").value(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3))
            .andExpect(jsonPath("$.town").value(SiretResourceIT.DEFAULT_TOWN))
            .andExpect(jsonPath("$.postalCode").value(SiretResourceIT.DEFAULT_POSTAL_CODE))
            .andExpect(jsonPath("$.country").value(SiretResourceIT.DEFAULT_COUNTRY));
    }

    @Test
    @Transactional
    void getSiretsByIdFiltering() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        Long id = this.siret.getId();

        defaultSiretShouldBeFound("id.equals=" + id);
        defaultSiretShouldNotBeFound("id.notEquals=" + id);

        defaultSiretShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultSiretShouldNotBeFound("id.greaterThan=" + id);

        defaultSiretShouldBeFound("id.lessThanOrEqual=" + id);
        defaultSiretShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumIsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where siretNum equals to DEFAULT_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.equals=" + SiretResourceIT.DEFAULT_SIRET_NUM);

        // Get all the siretList where siretNum equals to UPDATED_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.equals=" + SiretResourceIT.UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumIsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where siretNum in DEFAULT_SIRET_NUM or UPDATED_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.in=" + SiretResourceIT.DEFAULT_SIRET_NUM + "," + SiretResourceIT.UPDATED_SIRET_NUM);

        // Get all the siretList where siretNum equals to UPDATED_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.in=" + SiretResourceIT.UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where siretNum is not null
        defaultSiretShouldBeFound("siretNum.specified=true");

        // Get all the siretList where siretNum is null
        defaultSiretShouldNotBeFound("siretNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where siretNum contains DEFAULT_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.contains=" + SiretResourceIT.DEFAULT_SIRET_NUM);

        // Get all the siretList where siretNum contains UPDATED_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.contains=" + SiretResourceIT.UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumNotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where siretNum does not contain DEFAULT_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.doesNotContain=" + SiretResourceIT.DEFAULT_SIRET_NUM);

        // Get all the siretList where siretNum does not contain UPDATED_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.doesNotContain=" + SiretResourceIT.UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsByPrincipalEstablishmentIsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where principalEstablishment equals to DEFAULT_PRINCIPAL_ESTABLISHMENT
        defaultSiretShouldBeFound("principalEstablishment.equals=" + SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT);

        // Get all the siretList where principalEstablishment equals to UPDATED_PRINCIPAL_ESTABLISHMENT
        defaultSiretShouldNotBeFound("principalEstablishment.equals=" + SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT);
    }

    @Test
    @Transactional
    void getAllSiretsByPrincipalEstablishmentIsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where principalEstablishment in DEFAULT_PRINCIPAL_ESTABLISHMENT or UPDATED_PRINCIPAL_ESTABLISHMENT
        defaultSiretShouldBeFound(
            "principalEstablishment.in=" +
            SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT +
            "," +
            SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT
        );

        // Get all the siretList where principalEstablishment equals to UPDATED_PRINCIPAL_ESTABLISHMENT
        defaultSiretShouldNotBeFound("principalEstablishment.in=" + SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT);
    }

    @Test
    @Transactional
    void getAllSiretsByPrincipalEstablishmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where principalEstablishment is not null
        defaultSiretShouldBeFound("principalEstablishment.specified=true");

        // Get all the siretList where principalEstablishment is null
        defaultSiretShouldNotBeFound("principalEstablishment.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByLabelIsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where label equals to DEFAULT_LABEL
        defaultSiretShouldBeFound("label.equals=" + SiretResourceIT.DEFAULT_LABEL);

        // Get all the siretList where label equals to UPDATED_LABEL
        defaultSiretShouldNotBeFound("label.equals=" + SiretResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllSiretsByLabelIsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where label in DEFAULT_LABEL or UPDATED_LABEL
        defaultSiretShouldBeFound("label.in=" + SiretResourceIT.DEFAULT_LABEL + "," + SiretResourceIT.UPDATED_LABEL);

        // Get all the siretList where label equals to UPDATED_LABEL
        defaultSiretShouldNotBeFound("label.in=" + SiretResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllSiretsByLabelIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where label is not null
        defaultSiretShouldBeFound("label.specified=true");

        // Get all the siretList where label is null
        defaultSiretShouldNotBeFound("label.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByLabelContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where label contains DEFAULT_LABEL
        defaultSiretShouldBeFound("label.contains=" + SiretResourceIT.DEFAULT_LABEL);

        // Get all the siretList where label contains UPDATED_LABEL
        defaultSiretShouldNotBeFound("label.contains=" + SiretResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllSiretsByLabelNotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where label does not contain DEFAULT_LABEL
        defaultSiretShouldNotBeFound("label.doesNotContain=" + SiretResourceIT.DEFAULT_LABEL);

        // Get all the siretList where label does not contain UPDATED_LABEL
        defaultSiretShouldBeFound("label.doesNotContain=" + SiretResourceIT.UPDATED_LABEL);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne1IsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne1 equals to DEFAULT_ADDRESS_LIGNE_1
        defaultSiretShouldBeFound("addressLigne1.equals=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1);

        // Get all the siretList where addressLigne1 equals to UPDATED_ADDRESS_LIGNE_1
        defaultSiretShouldNotBeFound("addressLigne1.equals=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_1);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne1IsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne1 in DEFAULT_ADDRESS_LIGNE_1 or UPDATED_ADDRESS_LIGNE_1
        defaultSiretShouldBeFound(
            "addressLigne1.in=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1 + "," + SiretResourceIT.UPDATED_ADDRESS_LIGNE_1
        );

        // Get all the siretList where addressLigne1 equals to UPDATED_ADDRESS_LIGNE_1
        defaultSiretShouldNotBeFound("addressLigne1.in=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_1);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne1IsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne1 is not null
        defaultSiretShouldBeFound("addressLigne1.specified=true");

        // Get all the siretList where addressLigne1 is null
        defaultSiretShouldNotBeFound("addressLigne1.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne1ContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne1 contains DEFAULT_ADDRESS_LIGNE_1
        defaultSiretShouldBeFound("addressLigne1.contains=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1);

        // Get all the siretList where addressLigne1 contains UPDATED_ADDRESS_LIGNE_1
        defaultSiretShouldNotBeFound("addressLigne1.contains=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_1);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne1NotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne1 does not contain DEFAULT_ADDRESS_LIGNE_1
        defaultSiretShouldNotBeFound("addressLigne1.doesNotContain=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1);

        // Get all the siretList where addressLigne1 does not contain UPDATED_ADDRESS_LIGNE_1
        defaultSiretShouldBeFound("addressLigne1.doesNotContain=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_1);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne2IsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne2 equals to DEFAULT_ADDRESS_LIGNE_2
        defaultSiretShouldBeFound("addressLigne2.equals=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2);

        // Get all the siretList where addressLigne2 equals to UPDATED_ADDRESS_LIGNE_2
        defaultSiretShouldNotBeFound("addressLigne2.equals=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_2);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne2IsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne2 in DEFAULT_ADDRESS_LIGNE_2 or UPDATED_ADDRESS_LIGNE_2
        defaultSiretShouldBeFound(
            "addressLigne2.in=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2 + "," + SiretResourceIT.UPDATED_ADDRESS_LIGNE_2
        );

        // Get all the siretList where addressLigne2 equals to UPDATED_ADDRESS_LIGNE_2
        defaultSiretShouldNotBeFound("addressLigne2.in=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_2);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne2IsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne2 is not null
        defaultSiretShouldBeFound("addressLigne2.specified=true");

        // Get all the siretList where addressLigne2 is null
        defaultSiretShouldNotBeFound("addressLigne2.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne2ContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne2 contains DEFAULT_ADDRESS_LIGNE_2
        defaultSiretShouldBeFound("addressLigne2.contains=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2);

        // Get all the siretList where addressLigne2 contains UPDATED_ADDRESS_LIGNE_2
        defaultSiretShouldNotBeFound("addressLigne2.contains=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_2);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne2NotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne2 does not contain DEFAULT_ADDRESS_LIGNE_2
        defaultSiretShouldNotBeFound("addressLigne2.doesNotContain=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2);

        // Get all the siretList where addressLigne2 does not contain UPDATED_ADDRESS_LIGNE_2
        defaultSiretShouldBeFound("addressLigne2.doesNotContain=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_2);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne3IsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne3 equals to DEFAULT_ADDRESS_LIGNE_3
        defaultSiretShouldBeFound("addressLigne3.equals=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3);

        // Get all the siretList where addressLigne3 equals to UPDATED_ADDRESS_LIGNE_3
        defaultSiretShouldNotBeFound("addressLigne3.equals=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne3IsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne3 in DEFAULT_ADDRESS_LIGNE_3 or UPDATED_ADDRESS_LIGNE_3
        defaultSiretShouldBeFound(
            "addressLigne3.in=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3 + "," + SiretResourceIT.UPDATED_ADDRESS_LIGNE_3
        );

        // Get all the siretList where addressLigne3 equals to UPDATED_ADDRESS_LIGNE_3
        defaultSiretShouldNotBeFound("addressLigne3.in=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne3IsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne3 is not null
        defaultSiretShouldBeFound("addressLigne3.specified=true");

        // Get all the siretList where addressLigne3 is null
        defaultSiretShouldNotBeFound("addressLigne3.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne3ContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne3 contains DEFAULT_ADDRESS_LIGNE_3
        defaultSiretShouldBeFound("addressLigne3.contains=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3);

        // Get all the siretList where addressLigne3 contains UPDATED_ADDRESS_LIGNE_3
        defaultSiretShouldNotBeFound("addressLigne3.contains=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
    }

    @Test
    @Transactional
    void getAllSiretsByAddressLigne3NotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where addressLigne3 does not contain DEFAULT_ADDRESS_LIGNE_3
        defaultSiretShouldNotBeFound("addressLigne3.doesNotContain=" + SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3);

        // Get all the siretList where addressLigne3 does not contain UPDATED_ADDRESS_LIGNE_3
        defaultSiretShouldBeFound("addressLigne3.doesNotContain=" + SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
    }

    @Test
    @Transactional
    void getAllSiretsByTownIsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where town equals to DEFAULT_TOWN
        defaultSiretShouldBeFound("town.equals=" + SiretResourceIT.DEFAULT_TOWN);

        // Get all the siretList where town equals to UPDATED_TOWN
        defaultSiretShouldNotBeFound("town.equals=" + SiretResourceIT.UPDATED_TOWN);
    }

    @Test
    @Transactional
    void getAllSiretsByTownIsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where town in DEFAULT_TOWN or UPDATED_TOWN
        defaultSiretShouldBeFound("town.in=" + SiretResourceIT.DEFAULT_TOWN + "," + SiretResourceIT.UPDATED_TOWN);

        // Get all the siretList where town equals to UPDATED_TOWN
        defaultSiretShouldNotBeFound("town.in=" + SiretResourceIT.UPDATED_TOWN);
    }

    @Test
    @Transactional
    void getAllSiretsByTownIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where town is not null
        defaultSiretShouldBeFound("town.specified=true");

        // Get all the siretList where town is null
        defaultSiretShouldNotBeFound("town.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByTownContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where town contains DEFAULT_TOWN
        defaultSiretShouldBeFound("town.contains=" + SiretResourceIT.DEFAULT_TOWN);

        // Get all the siretList where town contains UPDATED_TOWN
        defaultSiretShouldNotBeFound("town.contains=" + SiretResourceIT.UPDATED_TOWN);
    }

    @Test
    @Transactional
    void getAllSiretsByTownNotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where town does not contain DEFAULT_TOWN
        defaultSiretShouldNotBeFound("town.doesNotContain=" + SiretResourceIT.DEFAULT_TOWN);

        // Get all the siretList where town does not contain UPDATED_TOWN
        defaultSiretShouldBeFound("town.doesNotContain=" + SiretResourceIT.UPDATED_TOWN);
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode equals to DEFAULT_POSTAL_CODE
        defaultSiretShouldBeFound("postalCode.equals=" + SiretResourceIT.DEFAULT_POSTAL_CODE);

        // Get all the siretList where postalCode equals to UPDATED_POSTAL_CODE
        defaultSiretShouldNotBeFound("postalCode.equals=" + SiretResourceIT.UPDATED_POSTAL_CODE);
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode in DEFAULT_POSTAL_CODE or UPDATED_POSTAL_CODE
        defaultSiretShouldBeFound("postalCode.in=" + SiretResourceIT.DEFAULT_POSTAL_CODE + "," + SiretResourceIT.UPDATED_POSTAL_CODE);

        // Get all the siretList where postalCode equals to UPDATED_POSTAL_CODE
        defaultSiretShouldNotBeFound("postalCode.in=" + SiretResourceIT.UPDATED_POSTAL_CODE);
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode is not null
        defaultSiretShouldBeFound("postalCode.specified=true");

        // Get all the siretList where postalCode is null
        defaultSiretShouldNotBeFound("postalCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode is greater than or equal to DEFAULT_POSTAL_CODE
        defaultSiretShouldBeFound("postalCode.greaterThanOrEqual=" + SiretResourceIT.DEFAULT_POSTAL_CODE);

        // Get all the siretList where postalCode is greater than or equal to UPDATED_POSTAL_CODE
        defaultSiretShouldNotBeFound("postalCode.greaterThanOrEqual=" + SiretResourceIT.UPDATED_POSTAL_CODE);
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode is less than or equal to DEFAULT_POSTAL_CODE
        defaultSiretShouldBeFound("postalCode.lessThanOrEqual=" + SiretResourceIT.DEFAULT_POSTAL_CODE);

        // Get all the siretList where postalCode is less than or equal to SMALLER_POSTAL_CODE
        defaultSiretShouldNotBeFound("postalCode.lessThanOrEqual=" + SiretResourceIT.SMALLER_POSTAL_CODE);
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsLessThanSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode is less than DEFAULT_POSTAL_CODE
        defaultSiretShouldNotBeFound("postalCode.lessThan=" + SiretResourceIT.DEFAULT_POSTAL_CODE);

        // Get all the siretList where postalCode is less than UPDATED_POSTAL_CODE
        defaultSiretShouldBeFound("postalCode.lessThan=" + SiretResourceIT.UPDATED_POSTAL_CODE);
    }

    @Test
    @Transactional
    void getAllSiretsByPostalCodeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where postalCode is greater than DEFAULT_POSTAL_CODE
        defaultSiretShouldNotBeFound("postalCode.greaterThan=" + SiretResourceIT.DEFAULT_POSTAL_CODE);

        // Get all the siretList where postalCode is greater than SMALLER_POSTAL_CODE
        defaultSiretShouldBeFound("postalCode.greaterThan=" + SiretResourceIT.SMALLER_POSTAL_CODE);
    }

    @Test
    @Transactional
    void getAllSiretsByCountryIsEqualToSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where country equals to DEFAULT_COUNTRY
        defaultSiretShouldBeFound("country.equals=" + SiretResourceIT.DEFAULT_COUNTRY);

        // Get all the siretList where country equals to UPDATED_COUNTRY
        defaultSiretShouldNotBeFound("country.equals=" + SiretResourceIT.UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllSiretsByCountryIsInShouldWork() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where country in DEFAULT_COUNTRY or UPDATED_COUNTRY
        defaultSiretShouldBeFound("country.in=" + SiretResourceIT.DEFAULT_COUNTRY + "," + SiretResourceIT.UPDATED_COUNTRY);

        // Get all the siretList where country equals to UPDATED_COUNTRY
        defaultSiretShouldNotBeFound("country.in=" + SiretResourceIT.UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllSiretsByCountryIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where country is not null
        defaultSiretShouldBeFound("country.specified=true");

        // Get all the siretList where country is null
        defaultSiretShouldNotBeFound("country.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByCountryContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where country contains DEFAULT_COUNTRY
        defaultSiretShouldBeFound("country.contains=" + SiretResourceIT.DEFAULT_COUNTRY);

        // Get all the siretList where country contains UPDATED_COUNTRY
        defaultSiretShouldNotBeFound("country.contains=" + SiretResourceIT.UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllSiretsByCountryNotContainsSomething() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        // Get all the siretList where country does not contain DEFAULT_COUNTRY
        defaultSiretShouldNotBeFound("country.doesNotContain=" + SiretResourceIT.DEFAULT_COUNTRY);

        // Get all the siretList where country does not contain UPDATED_COUNTRY
        defaultSiretShouldBeFound("country.doesNotContain=" + SiretResourceIT.UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllSiretsByPkRoutingCodeIsEqualToSomething() throws Exception {
        RoutingCode pkRoutingCode;
        if (TestUtil.findAll(this.em, RoutingCode.class).isEmpty()) {
            this.siretRepository.saveAndFlush(this.siret);
            pkRoutingCode = RoutingCodeResourceIT.createEntity(this.em);
            Siren siren = SirenResourceIT.createEntity(this.em);
            siren.setSirenNum("AAAAAAAA1");
            this.em.persist(siren);
            Siret siret = SiretResourceIT.createEntity(this.em);
            siret.setSiretNum("AAAAAAAA12");
            siret.setFkSiretSiren(siren);
            this.em.persist(siret);
            pkRoutingCode.setFkRoutingCodeSiret(siret);
        } else {
            pkRoutingCode = TestUtil.findAll(this.em, RoutingCode.class).get(0);
        }
        this.em.persist(pkRoutingCode);
        this.em.flush();
        this.siret.addPkRoutingCode(pkRoutingCode);
        this.siretRepository.saveAndFlush(this.siret);
        Long pkRoutingCodeId = pkRoutingCode.getId();

        // Get all the siretList where pkRoutingCode equals to pkRoutingCodeId
        defaultSiretShouldBeFound("pkRoutingCodeId.equals=" + pkRoutingCodeId);

        // Get all the siretList where pkRoutingCode equals to (pkRoutingCodeId + 1)
        defaultSiretShouldNotBeFound("pkRoutingCodeId.equals=" + (pkRoutingCodeId + 1));
    }

    @Test
    @Transactional
    void getAllSiretsByPkAddressLineIsEqualToSomething() throws Exception {
        AddressLine pkAddressLine;
        if (TestUtil.findAll(this.em, AddressLine.class).isEmpty()) {
            this.siretRepository.saveAndFlush(this.siret);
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
        this.siret.addPkAddressLine(pkAddressLine);
        this.siretRepository.saveAndFlush(this.siret);
        Long pkAddressLineId = pkAddressLine.getId();

        // Get all the siretList where pkAddressLine equals to pkAddressLineId
        defaultSiretShouldBeFound("pkAddressLineId.equals=" + pkAddressLineId);

        // Get all the siretList where pkAddressLine equals to (pkAddressLineId + 1)
        defaultSiretShouldNotBeFound("pkAddressLineId.equals=" + (pkAddressLineId + 1));
    }

    @Test
    @Transactional
    void getAllSiretsByFkSiretSirenIsEqualToSomething() throws Exception {
        Siren fkSiretSiren;
        if (TestUtil.findAll(this.em, Siren.class).isEmpty()) {
            this.siretRepository.saveAndFlush(this.siret);
            fkSiretSiren = SirenResourceIT.createEntity(this.em);
        } else {
            fkSiretSiren = TestUtil.findAll(this.em, Siren.class).get(0);
        }
        this.em.persist(fkSiretSiren);
        this.em.flush();
        this.siret.setFkSiretSiren(fkSiretSiren);
        this.siretRepository.saveAndFlush(this.siret);
        Long fkSiretSirenId = fkSiretSiren.getId();

        // Get all the siretList where fkSiretSiren equals to fkSiretSirenId
        defaultSiretShouldBeFound("fkSiretSirenId.equals=" + fkSiretSirenId);

        // Get all the siretList where fkSiretSiren equals to (fkSiretSirenId + 1)
        defaultSiretShouldNotBeFound("fkSiretSirenId.equals=" + (fkSiretSirenId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSiretShouldBeFound(String filter) throws Exception {
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.siret.getId().intValue())))
            .andExpect(jsonPath("$.[*].siretNum").value(hasItem(SiretResourceIT.DEFAULT_SIRET_NUM)))
            .andExpect(jsonPath("$.[*].principalEstablishment").value(hasItem(SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT.toString())))
            .andExpect(jsonPath("$.[*].label").value(hasItem(SiretResourceIT.DEFAULT_LABEL)))
            .andExpect(jsonPath("$.[*].addressLigne1").value(hasItem(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1)))
            .andExpect(jsonPath("$.[*].addressLigne2").value(hasItem(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2)))
            .andExpect(jsonPath("$.[*].addressLigne3").value(hasItem(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_3)))
            .andExpect(jsonPath("$.[*].town").value(hasItem(SiretResourceIT.DEFAULT_TOWN)))
            .andExpect(jsonPath("$.[*].postalCode").value(hasItem(SiretResourceIT.DEFAULT_POSTAL_CODE)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(SiretResourceIT.DEFAULT_COUNTRY)));

        // Check, that the count call also returns 1
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSiretShouldNotBeFound(String filter) throws Exception {
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSiret() throws Exception {
        // Get the siret
        this.restSiretMockMvc.perform(get(SiretResourceIT.ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSiret() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();

        // Update the siret
        Siret updatedSiret = this.siretRepository.findById(this.siret.getId()).get();
        // Disconnect from session so that the updates on updatedSiret are not directly saved in db
        this.em.detach(updatedSiret);
        updatedSiret
            .siretNum(SiretResourceIT.UPDATED_SIRET_NUM)
            .principalEstablishment(SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT)
            .label(SiretResourceIT.UPDATED_LABEL)
            .addressLigne1(SiretResourceIT.UPDATED_ADDRESS_LIGNE_1)
            .addressLigne2(SiretResourceIT.UPDATED_ADDRESS_LIGNE_2)
            .addressLigne3(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3)
            .town(SiretResourceIT.UPDATED_TOWN)
            .postalCode(SiretResourceIT.UPDATED_POSTAL_CODE)
            .country(SiretResourceIT.UPDATED_COUNTRY);
        SiretDTO siretDTO = this.siretMapper.toDto(updatedSiret);

        this.restSiretMockMvc.perform(
                put(SiretResourceIT.ENTITY_API_URL_ID, siretDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(SiretResourceIT.UPDATED_SIRET_NUM);
        assertThat(testSiret.getPrincipalEstablishment()).isEqualTo(SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT);
        assertThat(testSiret.getLabel()).isEqualTo(SiretResourceIT.UPDATED_LABEL);
        assertThat(testSiret.getAddressLigne1()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_1);
        assertThat(testSiret.getAddressLigne2()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_2);
        assertThat(testSiret.getAddressLigne3()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
        assertThat(testSiret.getTown()).isEqualTo(SiretResourceIT.UPDATED_TOWN);
        assertThat(testSiret.getPostalCode()).isEqualTo(SiretResourceIT.UPDATED_POSTAL_CODE);
        assertThat(testSiret.getCountry()).isEqualTo(SiretResourceIT.UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void putNonExistingSiret() throws Exception {
        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();
        this.siret.setId(SiretResourceIT.count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restSiretMockMvc.perform(
                put(SiretResourceIT.ENTITY_API_URL_ID, siretDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSiret() throws Exception {
        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();
        this.siret.setId(SiretResourceIT.count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSiretMockMvc.perform(
                put(SiretResourceIT.ENTITY_API_URL_ID, SiretResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSiret() throws Exception {
        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();
        this.siret.setId(SiretResourceIT.count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSiretMockMvc.perform(
                put(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSiretWithPatch() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();

        // Update the siret using partial update
        Siret partialUpdatedSiret = new Siret();
        partialUpdatedSiret.setId(this.siret.getId());

        partialUpdatedSiret
            .siretNum(SiretResourceIT.UPDATED_SIRET_NUM)
            .label(SiretResourceIT.UPDATED_LABEL)
            .addressLigne3(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);

        this.restSiretMockMvc.perform(
                patch(SiretResourceIT.ENTITY_API_URL_ID, partialUpdatedSiret.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiret))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(SiretResourceIT.UPDATED_SIRET_NUM);
        assertThat(testSiret.getPrincipalEstablishment()).isEqualTo(SiretResourceIT.DEFAULT_PRINCIPAL_ESTABLISHMENT);
        assertThat(testSiret.getLabel()).isEqualTo(SiretResourceIT.UPDATED_LABEL);
        assertThat(testSiret.getAddressLigne1()).isEqualTo(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_1);
        assertThat(testSiret.getAddressLigne2()).isEqualTo(SiretResourceIT.DEFAULT_ADDRESS_LIGNE_2);
        assertThat(testSiret.getAddressLigne3()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
        assertThat(testSiret.getTown()).isEqualTo(SiretResourceIT.DEFAULT_TOWN);
        assertThat(testSiret.getPostalCode()).isEqualTo(SiretResourceIT.DEFAULT_POSTAL_CODE);
        assertThat(testSiret.getCountry()).isEqualTo(SiretResourceIT.DEFAULT_COUNTRY);
    }

    @Test
    @Transactional
    void fullUpdateSiretWithPatch() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();

        // Update the siret using partial update
        Siret partialUpdatedSiret = new Siret();
        partialUpdatedSiret.setId(this.siret.getId());

        partialUpdatedSiret
            .siretNum(SiretResourceIT.UPDATED_SIRET_NUM)
            .principalEstablishment(SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT)
            .label(SiretResourceIT.UPDATED_LABEL)
            .addressLigne1(SiretResourceIT.UPDATED_ADDRESS_LIGNE_1)
            .addressLigne2(SiretResourceIT.UPDATED_ADDRESS_LIGNE_2)
            .addressLigne3(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3)
            .town(SiretResourceIT.UPDATED_TOWN)
            .postalCode(SiretResourceIT.UPDATED_POSTAL_CODE)
            .country(SiretResourceIT.UPDATED_COUNTRY);

        this.restSiretMockMvc.perform(
                patch(SiretResourceIT.ENTITY_API_URL_ID, partialUpdatedSiret.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiret))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(SiretResourceIT.UPDATED_SIRET_NUM);
        assertThat(testSiret.getPrincipalEstablishment()).isEqualTo(SiretResourceIT.UPDATED_PRINCIPAL_ESTABLISHMENT);
        assertThat(testSiret.getLabel()).isEqualTo(SiretResourceIT.UPDATED_LABEL);
        assertThat(testSiret.getAddressLigne1()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_1);
        assertThat(testSiret.getAddressLigne2()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_2);
        assertThat(testSiret.getAddressLigne3()).isEqualTo(SiretResourceIT.UPDATED_ADDRESS_LIGNE_3);
        assertThat(testSiret.getTown()).isEqualTo(SiretResourceIT.UPDATED_TOWN);
        assertThat(testSiret.getPostalCode()).isEqualTo(SiretResourceIT.UPDATED_POSTAL_CODE);
        assertThat(testSiret.getCountry()).isEqualTo(SiretResourceIT.UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void patchNonExistingSiret() throws Exception {
        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();
        this.siret.setId(SiretResourceIT.count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restSiretMockMvc.perform(
                patch(SiretResourceIT.ENTITY_API_URL_ID, siretDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSiret() throws Exception {
        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();
        this.siret.setId(SiretResourceIT.count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSiretMockMvc.perform(
                patch(SiretResourceIT.ENTITY_API_URL_ID, SiretResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSiret() throws Exception {
        int databaseSizeBeforeUpdate = this.siretRepository.findAll().size();
        this.siret.setId(SiretResourceIT.count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = this.siretMapper.toDto(this.siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restSiretMockMvc.perform(
                patch(SiretResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siret in the database
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSiret() throws Exception {
        // Initialize the database
        this.siretRepository.saveAndFlush(this.siret);

        int databaseSizeBeforeDelete = this.siretRepository.findAll().size();

        // Delete the siret
        this.restSiretMockMvc.perform(
                delete(SiretResourceIT.ENTITY_API_URL_ID, this.siret.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Siret> siretList = this.siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
