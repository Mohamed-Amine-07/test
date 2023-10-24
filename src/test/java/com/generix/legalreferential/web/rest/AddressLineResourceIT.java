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
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.domain.enumeration.TypeModificationCode;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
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
 * Integration tests for the {@link AddressLineResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
public class AddressLineResourceIT {

    private static final String DEFAULT_ADDRESS_LINE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LINE_CODE = "BBBBBBBBBB";

    private static final Instant DEFAULT_APPLICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_APPLICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final TypeModificationCode DEFAULT_CODE_TYPE_MODIFICATION = TypeModificationCode.A;
    private static final TypeModificationCode UPDATED_CODE_TYPE_MODIFICATION = TypeModificationCode.M;

    private static final String DEFAULT_MODIFICATION_ID = "AAAAAAAAAA";
    private static final String UPDATED_MODIFICATION_ID = "BBBBBBBBBB";

    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final TypeEntiteDestinataire UPDATED_ENTITY_TYPE = TypeEntiteDestinataire.ASSUJETTI;

    private static final Statut DEFAULT_INVOICING_LINE_STATUS = Statut.ACTIF;
    private static final Statut UPDATED_INVOICING_LINE_STATUS = Statut.INACTIF;

    private static final PlatformType DEFAULT_PLATFORM_TYPE = PlatformType.PPF;
    private static final PlatformType UPDATED_PLATFORM_TYPE = PlatformType.PDP;

    private static final Integer DEFAULT_PLATFORM_RECEPTION_REG_NUMBER = 1;
    private static final Integer UPDATED_PLATFORM_RECEPTION_REG_NUMBER = 2;
    private static final Integer SMALLER_PLATFORM_RECEPTION_REG_NUMBER = 1 - 1;

    private static final String DEFAULT_PDP_SOCIAL_RAISON = "AAAAAAAAAA";
    private static final String UPDATED_PDP_SOCIAL_RAISON = "BBBBBBBBBB";

    private static final String DEFAULT_PDP_COMMERCIAL_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PDP_COMMERCIAL_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT = "AAAAAAAAAA";
    private static final String UPDATED_PLATFORM_RECEPTION_DATA_CONTACT = "BBBBBBBBBB";

    private static final Instant DEFAULT_PLATFORM_PERIOD_START = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PLATFORM_PERIOD_START = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_PLATFORM_PERIOD_END = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PLATFORM_PERIOD_END = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Statut DEFAULT_PLATFORM_RECEPTION_STATE = Statut.ACTIF;
    private static final Statut UPDATED_PLATFORM_RECEPTION_STATE = Statut.INACTIF;

    private static final Boolean DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT = false;
    private static final Boolean UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT = true;

    private static final Boolean DEFAULT_MANAGEMENT_SERVICE = false;
    private static final Boolean UPDATED_MANAGEMENT_SERVICE = true;

    private static final Boolean DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL = false;
    private static final Boolean UPDATED_MANAGEMENT_SERVICE_OR_LEGAL = true;

    private static final Boolean DEFAULT_MOA = false;
    private static final Boolean UPDATED_MOA = true;

    private static final Boolean DEFAULT_MOA_ONLY = false;
    private static final Boolean UPDATED_MOA_ONLY = true;

    private static final Boolean DEFAULT_MANAGEMENT_STATE_PAYMENT = false;
    private static final Boolean UPDATED_MANAGEMENT_STATE_PAYMENT = true;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/address-lines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AddressLineRepository addressLineRepository;

    @Autowired
    private AddressLineMapper addressLineMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAddressLineMockMvc;

    private AddressLine addressLine;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AddressLine createEntity(EntityManager em) {
        AddressLine addressLine = new AddressLine()
            .addressLineCode(DEFAULT_ADDRESS_LINE_CODE)
            .applicationDate(DEFAULT_APPLICATION_DATE)
            .codeTypeModification(DEFAULT_CODE_TYPE_MODIFICATION)
            .modificationId(DEFAULT_MODIFICATION_ID)
            .entityType(DEFAULT_ENTITY_TYPE)
            .invoicingLineStatus(DEFAULT_INVOICING_LINE_STATUS)
            .platformType(DEFAULT_PLATFORM_TYPE)
            .platformReceptionRegNumber(DEFAULT_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(DEFAULT_PDP_SOCIAL_RAISON)
            .pdpCommercialName(DEFAULT_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(DEFAULT_PLATFORM_PERIOD_START)
            .platformPeriodEnd(DEFAULT_PLATFORM_PERIOD_END)
            .platformReceptionState(DEFAULT_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(DEFAULT_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(DEFAULT_MOA)
            .moaOnly(DEFAULT_MOA_ONLY)
            .managementStatePayment(DEFAULT_MANAGEMENT_STATE_PAYMENT)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return addressLine;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AddressLine createUpdatedEntity(EntityManager em) {
        AddressLine addressLine = new AddressLine()
            .addressLineCode(UPDATED_ADDRESS_LINE_CODE)
            .applicationDate(UPDATED_APPLICATION_DATE)
            .codeTypeModification(UPDATED_CODE_TYPE_MODIFICATION)
            .modificationId(UPDATED_MODIFICATION_ID)
            .entityType(UPDATED_ENTITY_TYPE)
            .invoicingLineStatus(UPDATED_INVOICING_LINE_STATUS)
            .platformType(UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(UPDATED_PDP_SOCIAL_RAISON)
            .pdpCommercialName(UPDATED_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(UPDATED_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(UPDATED_PLATFORM_PERIOD_START)
            .platformPeriodEnd(UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(UPDATED_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(UPDATED_MOA)
            .moaOnly(UPDATED_MOA_ONLY)
            .managementStatePayment(UPDATED_MANAGEMENT_STATE_PAYMENT)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        return addressLine;
    }

    @BeforeEach
    public void initTest() {
        addressLine = createEntity(em);
    }

    @Test
    @Transactional
    void createAddressLine() throws Exception {
        int databaseSizeBeforeCreate = addressLineRepository.findAll().size();
        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);
        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeCreate + 1);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(DEFAULT_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(DEFAULT_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(DEFAULT_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(DEFAULT_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(DEFAULT_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(DEFAULT_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(DEFAULT_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(DEFAULT_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(DEFAULT_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact()).isEqualTo(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(DEFAULT_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(DEFAULT_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(DEFAULT_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(DEFAULT_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(DEFAULT_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(DEFAULT_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(DEFAULT_MANAGEMENT_STATE_PAYMENT);
        assertThat(testAddressLine.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void createAddressLineWithExistingId() throws Exception {
        // Create the AddressLine with an existing ID
        addressLine.setId(1L);
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        int databaseSizeBeforeCreate = addressLineRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkAddressLineCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setAddressLineCode(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCodeTypeModificationIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setCodeTypeModification(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModificationIdIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setModificationId(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntityTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setEntityType(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInvoicingLineStatusIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setInvoicingLineStatus(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlatformTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setPlatformType(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlatformReceptionRegNumberIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setPlatformReceptionRegNumber(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPdpSocialRaisonIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setPdpSocialRaison(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlatformReceptionStateIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setPlatformReceptionState(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModificationDateIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setModificationDate(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        restAddressLineMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAddressLines() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList
        restAddressLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(addressLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].addressLineCode").value(hasItem(DEFAULT_ADDRESS_LINE_CODE)))
            .andExpect(jsonPath("$.[*].applicationDate").value(hasItem(DEFAULT_APPLICATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].codeTypeModification").value(hasItem(DEFAULT_CODE_TYPE_MODIFICATION.toString())))
            .andExpect(jsonPath("$.[*].modificationId").value(hasItem(DEFAULT_MODIFICATION_ID)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(DEFAULT_ENTITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].invoicingLineStatus").value(hasItem(DEFAULT_INVOICING_LINE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].platformType").value(hasItem(DEFAULT_PLATFORM_TYPE.toString())))
            .andExpect(jsonPath("$.[*].platformReceptionRegNumber").value(hasItem(DEFAULT_PLATFORM_RECEPTION_REG_NUMBER)))
            .andExpect(jsonPath("$.[*].pdpSocialRaison").value(hasItem(DEFAULT_PDP_SOCIAL_RAISON)))
            .andExpect(jsonPath("$.[*].pdpCommercialName").value(hasItem(DEFAULT_PDP_COMMERCIAL_NAME)))
            .andExpect(jsonPath("$.[*].platformReceptionDataContact").value(hasItem(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT)))
            .andExpect(jsonPath("$.[*].platformPeriodStart").value(hasItem(DEFAULT_PLATFORM_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].platformPeriodEnd").value(hasItem(DEFAULT_PLATFORM_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].platformReceptionState").value(hasItem(DEFAULT_PLATFORM_RECEPTION_STATE.toString())))
            .andExpect(jsonPath("$.[*].managementLegalEngagement").value(hasItem(DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].managementService").value(hasItem(DEFAULT_MANAGEMENT_SERVICE.booleanValue())))
            .andExpect(jsonPath("$.[*].managementServiceOrLegal").value(hasItem(DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL.booleanValue())))
            .andExpect(jsonPath("$.[*].moa").value(hasItem(DEFAULT_MOA.booleanValue())))
            .andExpect(jsonPath("$.[*].moaOnly").value(hasItem(DEFAULT_MOA_ONLY.booleanValue())))
            .andExpect(jsonPath("$.[*].managementStatePayment").value(hasItem(DEFAULT_MANAGEMENT_STATE_PAYMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));
    }

    @Test
    @Transactional
    void getAddressLine() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get the addressLine
        restAddressLineMockMvc
            .perform(get(ENTITY_API_URL_ID, addressLine.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(addressLine.getId().intValue()))
            .andExpect(jsonPath("$.addressLineCode").value(DEFAULT_ADDRESS_LINE_CODE))
            .andExpect(jsonPath("$.applicationDate").value(DEFAULT_APPLICATION_DATE.toString()))
            .andExpect(jsonPath("$.codeTypeModification").value(DEFAULT_CODE_TYPE_MODIFICATION.toString()))
            .andExpect(jsonPath("$.modificationId").value(DEFAULT_MODIFICATION_ID))
            .andExpect(jsonPath("$.entityType").value(DEFAULT_ENTITY_TYPE.toString()))
            .andExpect(jsonPath("$.invoicingLineStatus").value(DEFAULT_INVOICING_LINE_STATUS.toString()))
            .andExpect(jsonPath("$.platformType").value(DEFAULT_PLATFORM_TYPE.toString()))
            .andExpect(jsonPath("$.platformReceptionRegNumber").value(DEFAULT_PLATFORM_RECEPTION_REG_NUMBER))
            .andExpect(jsonPath("$.pdpSocialRaison").value(DEFAULT_PDP_SOCIAL_RAISON))
            .andExpect(jsonPath("$.pdpCommercialName").value(DEFAULT_PDP_COMMERCIAL_NAME))
            .andExpect(jsonPath("$.platformReceptionDataContact").value(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT))
            .andExpect(jsonPath("$.platformPeriodStart").value(DEFAULT_PLATFORM_PERIOD_START.toString()))
            .andExpect(jsonPath("$.platformPeriodEnd").value(DEFAULT_PLATFORM_PERIOD_END.toString()))
            .andExpect(jsonPath("$.platformReceptionState").value(DEFAULT_PLATFORM_RECEPTION_STATE.toString()))
            .andExpect(jsonPath("$.managementLegalEngagement").value(DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT.booleanValue()))
            .andExpect(jsonPath("$.managementService").value(DEFAULT_MANAGEMENT_SERVICE.booleanValue()))
            .andExpect(jsonPath("$.managementServiceOrLegal").value(DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL.booleanValue()))
            .andExpect(jsonPath("$.moa").value(DEFAULT_MOA.booleanValue()))
            .andExpect(jsonPath("$.moaOnly").value(DEFAULT_MOA_ONLY.booleanValue()))
            .andExpect(jsonPath("$.managementStatePayment").value(DEFAULT_MANAGEMENT_STATE_PAYMENT.booleanValue()))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()));
    }

    @Test
    @Transactional
    void getAddressLinesByIdFiltering() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        Long id = addressLine.getId();

        defaultAddressLineShouldBeFound("id.equals=" + id);
        defaultAddressLineShouldNotBeFound("id.notEquals=" + id);

        defaultAddressLineShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultAddressLineShouldNotBeFound("id.greaterThan=" + id);

        defaultAddressLineShouldBeFound("id.lessThanOrEqual=" + id);
        defaultAddressLineShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineCode equals to DEFAULT_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.equals=" + DEFAULT_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode equals to UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.equals=" + UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineCode in DEFAULT_ADDRESS_LINE_CODE or UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.in=" + DEFAULT_ADDRESS_LINE_CODE + "," + UPDATED_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode equals to UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.in=" + UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineCode is not null
        defaultAddressLineShouldBeFound("addressLineCode.specified=true");

        // Get all the addressLineList where addressLineCode is null
        defaultAddressLineShouldNotBeFound("addressLineCode.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineCode contains DEFAULT_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.contains=" + DEFAULT_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode contains UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.contains=" + UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineCode does not contain DEFAULT_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.doesNotContain=" + DEFAULT_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode does not contain UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.doesNotContain=" + UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByApplicationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where applicationDate equals to DEFAULT_APPLICATION_DATE
        defaultAddressLineShouldBeFound("applicationDate.equals=" + DEFAULT_APPLICATION_DATE);

        // Get all the addressLineList where applicationDate equals to UPDATED_APPLICATION_DATE
        defaultAddressLineShouldNotBeFound("applicationDate.equals=" + UPDATED_APPLICATION_DATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByApplicationDateIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where applicationDate in DEFAULT_APPLICATION_DATE or UPDATED_APPLICATION_DATE
        defaultAddressLineShouldBeFound("applicationDate.in=" + DEFAULT_APPLICATION_DATE + "," + UPDATED_APPLICATION_DATE);

        // Get all the addressLineList where applicationDate equals to UPDATED_APPLICATION_DATE
        defaultAddressLineShouldNotBeFound("applicationDate.in=" + UPDATED_APPLICATION_DATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByApplicationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where applicationDate is not null
        defaultAddressLineShouldBeFound("applicationDate.specified=true");

        // Get all the addressLineList where applicationDate is null
        defaultAddressLineShouldNotBeFound("applicationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByCodeTypeModificationIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where codeTypeModification equals to DEFAULT_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldBeFound("codeTypeModification.equals=" + DEFAULT_CODE_TYPE_MODIFICATION);

        // Get all the addressLineList where codeTypeModification equals to UPDATED_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldNotBeFound("codeTypeModification.equals=" + UPDATED_CODE_TYPE_MODIFICATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByCodeTypeModificationIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where codeTypeModification in DEFAULT_CODE_TYPE_MODIFICATION or UPDATED_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldBeFound("codeTypeModification.in=" + DEFAULT_CODE_TYPE_MODIFICATION + "," + UPDATED_CODE_TYPE_MODIFICATION);

        // Get all the addressLineList where codeTypeModification equals to UPDATED_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldNotBeFound("codeTypeModification.in=" + UPDATED_CODE_TYPE_MODIFICATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByCodeTypeModificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where codeTypeModification is not null
        defaultAddressLineShouldBeFound("codeTypeModification.specified=true");

        // Get all the addressLineList where codeTypeModification is null
        defaultAddressLineShouldNotBeFound("codeTypeModification.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationId equals to DEFAULT_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.equals=" + DEFAULT_MODIFICATION_ID);

        // Get all the addressLineList where modificationId equals to UPDATED_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.equals=" + UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationId in DEFAULT_MODIFICATION_ID or UPDATED_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.in=" + DEFAULT_MODIFICATION_ID + "," + UPDATED_MODIFICATION_ID);

        // Get all the addressLineList where modificationId equals to UPDATED_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.in=" + UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationId is not null
        defaultAddressLineShouldBeFound("modificationId.specified=true");

        // Get all the addressLineList where modificationId is null
        defaultAddressLineShouldNotBeFound("modificationId.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationId contains DEFAULT_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.contains=" + DEFAULT_MODIFICATION_ID);

        // Get all the addressLineList where modificationId contains UPDATED_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.contains=" + UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationId does not contain DEFAULT_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.doesNotContain=" + DEFAULT_MODIFICATION_ID);

        // Get all the addressLineList where modificationId does not contain UPDATED_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.doesNotContain=" + UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEntityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where entityType equals to DEFAULT_ENTITY_TYPE
        defaultAddressLineShouldBeFound("entityType.equals=" + DEFAULT_ENTITY_TYPE);

        // Get all the addressLineList where entityType equals to UPDATED_ENTITY_TYPE
        defaultAddressLineShouldNotBeFound("entityType.equals=" + UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEntityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where entityType in DEFAULT_ENTITY_TYPE or UPDATED_ENTITY_TYPE
        defaultAddressLineShouldBeFound("entityType.in=" + DEFAULT_ENTITY_TYPE + "," + UPDATED_ENTITY_TYPE);

        // Get all the addressLineList where entityType equals to UPDATED_ENTITY_TYPE
        defaultAddressLineShouldNotBeFound("entityType.in=" + UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEntityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where entityType is not null
        defaultAddressLineShouldBeFound("entityType.specified=true");

        // Get all the addressLineList where entityType is null
        defaultAddressLineShouldNotBeFound("entityType.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where invoicingLineStatus equals to DEFAULT_INVOICING_LINE_STATUS
        defaultAddressLineShouldBeFound("invoicingLineStatus.equals=" + DEFAULT_INVOICING_LINE_STATUS);

        // Get all the addressLineList where invoicingLineStatus equals to UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.equals=" + UPDATED_INVOICING_LINE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where invoicingLineStatus in DEFAULT_INVOICING_LINE_STATUS or UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldBeFound("invoicingLineStatus.in=" + DEFAULT_INVOICING_LINE_STATUS + "," + UPDATED_INVOICING_LINE_STATUS);

        // Get all the addressLineList where invoicingLineStatus equals to UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.in=" + UPDATED_INVOICING_LINE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where invoicingLineStatus is not null
        defaultAddressLineShouldBeFound("invoicingLineStatus.specified=true");

        // Get all the addressLineList where invoicingLineStatus is null
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformType equals to DEFAULT_PLATFORM_TYPE
        defaultAddressLineShouldBeFound("platformType.equals=" + DEFAULT_PLATFORM_TYPE);

        // Get all the addressLineList where platformType equals to UPDATED_PLATFORM_TYPE
        defaultAddressLineShouldNotBeFound("platformType.equals=" + UPDATED_PLATFORM_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformTypeIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformType in DEFAULT_PLATFORM_TYPE or UPDATED_PLATFORM_TYPE
        defaultAddressLineShouldBeFound("platformType.in=" + DEFAULT_PLATFORM_TYPE + "," + UPDATED_PLATFORM_TYPE);

        // Get all the addressLineList where platformType equals to UPDATED_PLATFORM_TYPE
        defaultAddressLineShouldNotBeFound("platformType.in=" + UPDATED_PLATFORM_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformType is not null
        defaultAddressLineShouldBeFound("platformType.specified=true");

        // Get all the addressLineList where platformType is null
        defaultAddressLineShouldNotBeFound("platformType.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber equals to DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.equals=" + DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);

        // Get all the addressLineList where platformReceptionRegNumber equals to UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.equals=" + UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber in DEFAULT_PLATFORM_RECEPTION_REG_NUMBER or UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound(
            "platformReceptionRegNumber.in=" + DEFAULT_PLATFORM_RECEPTION_REG_NUMBER + "," + UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        );

        // Get all the addressLineList where platformReceptionRegNumber equals to UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.in=" + UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is not null
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.specified=true");

        // Get all the addressLineList where platformReceptionRegNumber is null
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is greater than or equal to DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.greaterThanOrEqual=" + DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);

        // Get all the addressLineList where platformReceptionRegNumber is greater than or equal to UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.greaterThanOrEqual=" + UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is less than or equal to DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.lessThanOrEqual=" + DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);

        // Get all the addressLineList where platformReceptionRegNumber is less than or equal to SMALLER_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.lessThanOrEqual=" + SMALLER_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is less than DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.lessThan=" + DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);

        // Get all the addressLineList where platformReceptionRegNumber is less than UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.lessThan=" + UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is greater than DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.greaterThan=" + DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);

        // Get all the addressLineList where platformReceptionRegNumber is greater than SMALLER_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.greaterThan=" + SMALLER_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpSocialRaison equals to DEFAULT_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.equals=" + DEFAULT_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison equals to UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.equals=" + UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpSocialRaison in DEFAULT_PDP_SOCIAL_RAISON or UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.in=" + DEFAULT_PDP_SOCIAL_RAISON + "," + UPDATED_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison equals to UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.in=" + UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpSocialRaison is not null
        defaultAddressLineShouldBeFound("pdpSocialRaison.specified=true");

        // Get all the addressLineList where pdpSocialRaison is null
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpSocialRaison contains DEFAULT_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.contains=" + DEFAULT_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison contains UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.contains=" + UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpSocialRaison does not contain DEFAULT_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.doesNotContain=" + DEFAULT_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison does not contain UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.doesNotContain=" + UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpCommercialName equals to DEFAULT_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.equals=" + DEFAULT_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName equals to UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.equals=" + UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpCommercialName in DEFAULT_PDP_COMMERCIAL_NAME or UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.in=" + DEFAULT_PDP_COMMERCIAL_NAME + "," + UPDATED_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName equals to UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.in=" + UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpCommercialName is not null
        defaultAddressLineShouldBeFound("pdpCommercialName.specified=true");

        // Get all the addressLineList where pdpCommercialName is null
        defaultAddressLineShouldNotBeFound("pdpCommercialName.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpCommercialName contains DEFAULT_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.contains=" + DEFAULT_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName contains UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.contains=" + UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpCommercialName does not contain DEFAULT_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.doesNotContain=" + DEFAULT_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName does not contain UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.doesNotContain=" + UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionDataContact equals to DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound("platformReceptionDataContact.equals=" + DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);

        // Get all the addressLineList where platformReceptionDataContact equals to UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound("platformReceptionDataContact.equals=" + UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionDataContact in DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT or UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound(
            "platformReceptionDataContact.in=" + DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT + "," + UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        );

        // Get all the addressLineList where platformReceptionDataContact equals to UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound("platformReceptionDataContact.in=" + UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionDataContact is not null
        defaultAddressLineShouldBeFound("platformReceptionDataContact.specified=true");

        // Get all the addressLineList where platformReceptionDataContact is null
        defaultAddressLineShouldNotBeFound("platformReceptionDataContact.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionDataContact contains DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound("platformReceptionDataContact.contains=" + DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);

        // Get all the addressLineList where platformReceptionDataContact contains UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound("platformReceptionDataContact.contains=" + UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionDataContact does not contain DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound("platformReceptionDataContact.doesNotContain=" + DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);

        // Get all the addressLineList where platformReceptionDataContact does not contain UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound("platformReceptionDataContact.doesNotContain=" + UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformPeriodStart equals to DEFAULT_PLATFORM_PERIOD_START
        defaultAddressLineShouldBeFound("platformPeriodStart.equals=" + DEFAULT_PLATFORM_PERIOD_START);

        // Get all the addressLineList where platformPeriodStart equals to UPDATED_PLATFORM_PERIOD_START
        defaultAddressLineShouldNotBeFound("platformPeriodStart.equals=" + UPDATED_PLATFORM_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformPeriodStart in DEFAULT_PLATFORM_PERIOD_START or UPDATED_PLATFORM_PERIOD_START
        defaultAddressLineShouldBeFound("platformPeriodStart.in=" + DEFAULT_PLATFORM_PERIOD_START + "," + UPDATED_PLATFORM_PERIOD_START);

        // Get all the addressLineList where platformPeriodStart equals to UPDATED_PLATFORM_PERIOD_START
        defaultAddressLineShouldNotBeFound("platformPeriodStart.in=" + UPDATED_PLATFORM_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformPeriodStart is not null
        defaultAddressLineShouldBeFound("platformPeriodStart.specified=true");

        // Get all the addressLineList where platformPeriodStart is null
        defaultAddressLineShouldNotBeFound("platformPeriodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformPeriodEnd equals to DEFAULT_PLATFORM_PERIOD_END
        defaultAddressLineShouldBeFound("platformPeriodEnd.equals=" + DEFAULT_PLATFORM_PERIOD_END);

        // Get all the addressLineList where platformPeriodEnd equals to UPDATED_PLATFORM_PERIOD_END
        defaultAddressLineShouldNotBeFound("platformPeriodEnd.equals=" + UPDATED_PLATFORM_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformPeriodEnd in DEFAULT_PLATFORM_PERIOD_END or UPDATED_PLATFORM_PERIOD_END
        defaultAddressLineShouldBeFound("platformPeriodEnd.in=" + DEFAULT_PLATFORM_PERIOD_END + "," + UPDATED_PLATFORM_PERIOD_END);

        // Get all the addressLineList where platformPeriodEnd equals to UPDATED_PLATFORM_PERIOD_END
        defaultAddressLineShouldNotBeFound("platformPeriodEnd.in=" + UPDATED_PLATFORM_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformPeriodEnd is not null
        defaultAddressLineShouldBeFound("platformPeriodEnd.specified=true");

        // Get all the addressLineList where platformPeriodEnd is null
        defaultAddressLineShouldNotBeFound("platformPeriodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionStateIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionState equals to DEFAULT_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldBeFound("platformReceptionState.equals=" + DEFAULT_PLATFORM_RECEPTION_STATE);

        // Get all the addressLineList where platformReceptionState equals to UPDATED_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldNotBeFound("platformReceptionState.equals=" + UPDATED_PLATFORM_RECEPTION_STATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionStateIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionState in DEFAULT_PLATFORM_RECEPTION_STATE or UPDATED_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldBeFound(
            "platformReceptionState.in=" + DEFAULT_PLATFORM_RECEPTION_STATE + "," + UPDATED_PLATFORM_RECEPTION_STATE
        );

        // Get all the addressLineList where platformReceptionState equals to UPDATED_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldNotBeFound("platformReceptionState.in=" + UPDATED_PLATFORM_RECEPTION_STATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionStateIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where platformReceptionState is not null
        defaultAddressLineShouldBeFound("platformReceptionState.specified=true");

        // Get all the addressLineList where platformReceptionState is null
        defaultAddressLineShouldNotBeFound("platformReceptionState.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementLegalEngagementIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementLegalEngagement equals to DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldBeFound("managementLegalEngagement.equals=" + DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT);

        // Get all the addressLineList where managementLegalEngagement equals to UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldNotBeFound("managementLegalEngagement.equals=" + UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementLegalEngagementIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementLegalEngagement in DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT or UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldBeFound(
            "managementLegalEngagement.in=" + DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT + "," + UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        );

        // Get all the addressLineList where managementLegalEngagement equals to UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldNotBeFound("managementLegalEngagement.in=" + UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementLegalEngagementIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementLegalEngagement is not null
        defaultAddressLineShouldBeFound("managementLegalEngagement.specified=true");

        // Get all the addressLineList where managementLegalEngagement is null
        defaultAddressLineShouldNotBeFound("managementLegalEngagement.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementService equals to DEFAULT_MANAGEMENT_SERVICE
        defaultAddressLineShouldBeFound("managementService.equals=" + DEFAULT_MANAGEMENT_SERVICE);

        // Get all the addressLineList where managementService equals to UPDATED_MANAGEMENT_SERVICE
        defaultAddressLineShouldNotBeFound("managementService.equals=" + UPDATED_MANAGEMENT_SERVICE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementService in DEFAULT_MANAGEMENT_SERVICE or UPDATED_MANAGEMENT_SERVICE
        defaultAddressLineShouldBeFound("managementService.in=" + DEFAULT_MANAGEMENT_SERVICE + "," + UPDATED_MANAGEMENT_SERVICE);

        // Get all the addressLineList where managementService equals to UPDATED_MANAGEMENT_SERVICE
        defaultAddressLineShouldNotBeFound("managementService.in=" + UPDATED_MANAGEMENT_SERVICE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementService is not null
        defaultAddressLineShouldBeFound("managementService.specified=true");

        // Get all the addressLineList where managementService is null
        defaultAddressLineShouldNotBeFound("managementService.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceOrLegalIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementServiceOrLegal equals to DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldBeFound("managementServiceOrLegal.equals=" + DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL);

        // Get all the addressLineList where managementServiceOrLegal equals to UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldNotBeFound("managementServiceOrLegal.equals=" + UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceOrLegalIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementServiceOrLegal in DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL or UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldBeFound(
            "managementServiceOrLegal.in=" + DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL + "," + UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        );

        // Get all the addressLineList where managementServiceOrLegal equals to UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldNotBeFound("managementServiceOrLegal.in=" + UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceOrLegalIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementServiceOrLegal is not null
        defaultAddressLineShouldBeFound("managementServiceOrLegal.specified=true");

        // Get all the addressLineList where managementServiceOrLegal is null
        defaultAddressLineShouldNotBeFound("managementServiceOrLegal.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moa equals to DEFAULT_MOA
        defaultAddressLineShouldBeFound("moa.equals=" + DEFAULT_MOA);

        // Get all the addressLineList where moa equals to UPDATED_MOA
        defaultAddressLineShouldNotBeFound("moa.equals=" + UPDATED_MOA);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moa in DEFAULT_MOA or UPDATED_MOA
        defaultAddressLineShouldBeFound("moa.in=" + DEFAULT_MOA + "," + UPDATED_MOA);

        // Get all the addressLineList where moa equals to UPDATED_MOA
        defaultAddressLineShouldNotBeFound("moa.in=" + UPDATED_MOA);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moa is not null
        defaultAddressLineShouldBeFound("moa.specified=true");

        // Get all the addressLineList where moa is null
        defaultAddressLineShouldNotBeFound("moa.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaOnlyIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moaOnly equals to DEFAULT_MOA_ONLY
        defaultAddressLineShouldBeFound("moaOnly.equals=" + DEFAULT_MOA_ONLY);

        // Get all the addressLineList where moaOnly equals to UPDATED_MOA_ONLY
        defaultAddressLineShouldNotBeFound("moaOnly.equals=" + UPDATED_MOA_ONLY);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaOnlyIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moaOnly in DEFAULT_MOA_ONLY or UPDATED_MOA_ONLY
        defaultAddressLineShouldBeFound("moaOnly.in=" + DEFAULT_MOA_ONLY + "," + UPDATED_MOA_ONLY);

        // Get all the addressLineList where moaOnly equals to UPDATED_MOA_ONLY
        defaultAddressLineShouldNotBeFound("moaOnly.in=" + UPDATED_MOA_ONLY);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaOnlyIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moaOnly is not null
        defaultAddressLineShouldBeFound("moaOnly.specified=true");

        // Get all the addressLineList where moaOnly is null
        defaultAddressLineShouldNotBeFound("moaOnly.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementStatePaymentIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementStatePayment equals to DEFAULT_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldBeFound("managementStatePayment.equals=" + DEFAULT_MANAGEMENT_STATE_PAYMENT);

        // Get all the addressLineList where managementStatePayment equals to UPDATED_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldNotBeFound("managementStatePayment.equals=" + UPDATED_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementStatePaymentIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementStatePayment in DEFAULT_MANAGEMENT_STATE_PAYMENT or UPDATED_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldBeFound(
            "managementStatePayment.in=" + DEFAULT_MANAGEMENT_STATE_PAYMENT + "," + UPDATED_MANAGEMENT_STATE_PAYMENT
        );

        // Get all the addressLineList where managementStatePayment equals to UPDATED_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldNotBeFound("managementStatePayment.in=" + UPDATED_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementStatePaymentIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where managementStatePayment is not null
        defaultAddressLineShouldBeFound("managementStatePayment.specified=true");

        // Get all the addressLineList where managementStatePayment is null
        defaultAddressLineShouldNotBeFound("managementStatePayment.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationDate equals to DEFAULT_MODIFICATION_DATE
        defaultAddressLineShouldBeFound("modificationDate.equals=" + DEFAULT_MODIFICATION_DATE);

        // Get all the addressLineList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultAddressLineShouldNotBeFound("modificationDate.equals=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationDate in DEFAULT_MODIFICATION_DATE or UPDATED_MODIFICATION_DATE
        defaultAddressLineShouldBeFound("modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE);

        // Get all the addressLineList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultAddressLineShouldNotBeFound("modificationDate.in=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where modificationDate is not null
        defaultAddressLineShouldBeFound("modificationDate.specified=true");

        // Get all the addressLineList where modificationDate is null
        defaultAddressLineShouldNotBeFound("modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPkRoutingCodeIsEqualToSomething() throws Exception {
        RoutingCode pkRoutingCode;
        if (TestUtil.findAll(em, RoutingCode.class).isEmpty()) {
            addressLineRepository.saveAndFlush(addressLine);
            pkRoutingCode = RoutingCodeResourceIT.createEntity(em);
        } else {
            pkRoutingCode = TestUtil.findAll(em, RoutingCode.class).get(0);
        }
        em.persist(pkRoutingCode);
        em.flush();
        addressLine.setPkRoutingCode(pkRoutingCode);
        addressLineRepository.saveAndFlush(addressLine);
        Long pkRoutingCodeId = pkRoutingCode.getId();

        // Get all the addressLineList where pkRoutingCode equals to pkRoutingCodeId
        defaultAddressLineShouldBeFound("pkRoutingCodeId.equals=" + pkRoutingCodeId);

        // Get all the addressLineList where pkRoutingCode equals to (pkRoutingCodeId + 1)
        defaultAddressLineShouldNotBeFound("pkRoutingCodeId.equals=" + (pkRoutingCodeId + 1));
    }

    @Test
    @Transactional
    void getAllAddressLinesByFkAddressLineSirenIsEqualToSomething() throws Exception {
        Siren fkAddressLineSiren;
        if (TestUtil.findAll(em, Siren.class).isEmpty()) {
            addressLineRepository.saveAndFlush(addressLine);
            fkAddressLineSiren = SirenResourceIT.createEntity(em);
        } else {
            fkAddressLineSiren = TestUtil.findAll(em, Siren.class).get(0);
        }
        em.persist(fkAddressLineSiren);
        em.flush();
        addressLine.setFkAddressLineSiren(fkAddressLineSiren);
        addressLineRepository.saveAndFlush(addressLine);
        Long fkAddressLineSirenId = fkAddressLineSiren.getId();

        // Get all the addressLineList where fkAddressLineSiren equals to fkAddressLineSirenId
        defaultAddressLineShouldBeFound("fkAddressLineSirenId.equals=" + fkAddressLineSirenId);

        // Get all the addressLineList where fkAddressLineSiren equals to (fkAddressLineSirenId + 1)
        defaultAddressLineShouldNotBeFound("fkAddressLineSirenId.equals=" + (fkAddressLineSirenId + 1));
    }

    @Test
    @Transactional
    void getAllAddressLinesByFkAddressLineSiretIsEqualToSomething() throws Exception {
        Siret fkAddressLineSiret;
        if (TestUtil.findAll(em, Siret.class).isEmpty()) {
            addressLineRepository.saveAndFlush(addressLine);
            fkAddressLineSiret = SiretResourceIT.createEntity(em);
        } else {
            fkAddressLineSiret = TestUtil.findAll(em, Siret.class).get(0);
        }
        em.persist(fkAddressLineSiret);
        em.flush();
        addressLine.setFkAddressLineSiret(fkAddressLineSiret);
        addressLineRepository.saveAndFlush(addressLine);
        Long fkAddressLineSiretId = fkAddressLineSiret.getId();

        // Get all the addressLineList where fkAddressLineSiret equals to fkAddressLineSiretId
        defaultAddressLineShouldBeFound("fkAddressLineSiretId.equals=" + fkAddressLineSiretId);

        // Get all the addressLineList where fkAddressLineSiret equals to (fkAddressLineSiretId + 1)
        defaultAddressLineShouldNotBeFound("fkAddressLineSiretId.equals=" + (fkAddressLineSiretId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAddressLineShouldBeFound(String filter) throws Exception {
        restAddressLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(addressLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].addressLineCode").value(hasItem(DEFAULT_ADDRESS_LINE_CODE)))
            .andExpect(jsonPath("$.[*].applicationDate").value(hasItem(DEFAULT_APPLICATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].codeTypeModification").value(hasItem(DEFAULT_CODE_TYPE_MODIFICATION.toString())))
            .andExpect(jsonPath("$.[*].modificationId").value(hasItem(DEFAULT_MODIFICATION_ID)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(DEFAULT_ENTITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].invoicingLineStatus").value(hasItem(DEFAULT_INVOICING_LINE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].platformType").value(hasItem(DEFAULT_PLATFORM_TYPE.toString())))
            .andExpect(jsonPath("$.[*].platformReceptionRegNumber").value(hasItem(DEFAULT_PLATFORM_RECEPTION_REG_NUMBER)))
            .andExpect(jsonPath("$.[*].pdpSocialRaison").value(hasItem(DEFAULT_PDP_SOCIAL_RAISON)))
            .andExpect(jsonPath("$.[*].pdpCommercialName").value(hasItem(DEFAULT_PDP_COMMERCIAL_NAME)))
            .andExpect(jsonPath("$.[*].platformReceptionDataContact").value(hasItem(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT)))
            .andExpect(jsonPath("$.[*].platformPeriodStart").value(hasItem(DEFAULT_PLATFORM_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].platformPeriodEnd").value(hasItem(DEFAULT_PLATFORM_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].platformReceptionState").value(hasItem(DEFAULT_PLATFORM_RECEPTION_STATE.toString())))
            .andExpect(jsonPath("$.[*].managementLegalEngagement").value(hasItem(DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].managementService").value(hasItem(DEFAULT_MANAGEMENT_SERVICE.booleanValue())))
            .andExpect(jsonPath("$.[*].managementServiceOrLegal").value(hasItem(DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL.booleanValue())))
            .andExpect(jsonPath("$.[*].moa").value(hasItem(DEFAULT_MOA.booleanValue())))
            .andExpect(jsonPath("$.[*].moaOnly").value(hasItem(DEFAULT_MOA_ONLY.booleanValue())))
            .andExpect(jsonPath("$.[*].managementStatePayment").value(hasItem(DEFAULT_MANAGEMENT_STATE_PAYMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));

        // Check, that the count call also returns 1
        restAddressLineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAddressLineShouldNotBeFound(String filter) throws Exception {
        restAddressLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAddressLineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAddressLine() throws Exception {
        // Get the addressLine
        restAddressLineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAddressLine() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();

        // Update the addressLine
        AddressLine updatedAddressLine = addressLineRepository.findById(addressLine.getId()).get();
        // Disconnect from session so that the updates on updatedAddressLine are not directly saved in db
        em.detach(updatedAddressLine);
        updatedAddressLine
            .addressLineCode(UPDATED_ADDRESS_LINE_CODE)
            .applicationDate(UPDATED_APPLICATION_DATE)
            .codeTypeModification(UPDATED_CODE_TYPE_MODIFICATION)
            .modificationId(UPDATED_MODIFICATION_ID)
            .entityType(UPDATED_ENTITY_TYPE)
            .invoicingLineStatus(UPDATED_INVOICING_LINE_STATUS)
            .platformType(UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(UPDATED_PDP_SOCIAL_RAISON)
            .pdpCommercialName(UPDATED_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(UPDATED_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(UPDATED_PLATFORM_PERIOD_START)
            .platformPeriodEnd(UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(UPDATED_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(UPDATED_MOA)
            .moaOnly(UPDATED_MOA_ONLY)
            .managementStatePayment(UPDATED_MANAGEMENT_STATE_PAYMENT)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(updatedAddressLine);

        restAddressLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, addressLineDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isOk());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(UPDATED_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(UPDATED_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(UPDATED_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(UPDATED_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(UPDATED_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(UPDATED_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(UPDATED_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(UPDATED_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(UPDATED_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact()).isEqualTo(UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(UPDATED_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(UPDATED_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(UPDATED_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(UPDATED_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(UPDATED_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(UPDATED_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(UPDATED_MANAGEMENT_STATE_PAYMENT);
        assertThat(testAddressLine.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void putNonExistingAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();
        addressLine.setId(count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAddressLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, addressLineDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();
        addressLine.setId(count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAddressLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();
        addressLine.setId(count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAddressLineMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAddressLineWithPatch() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();

        // Update the addressLine using partial update
        AddressLine partialUpdatedAddressLine = new AddressLine();
        partialUpdatedAddressLine.setId(addressLine.getId());

        partialUpdatedAddressLine
            .addressLineCode(UPDATED_ADDRESS_LINE_CODE)
            .codeTypeModification(UPDATED_CODE_TYPE_MODIFICATION)
            .platformType(UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpCommercialName(UPDATED_PDP_COMMERCIAL_NAME)
            .platformPeriodEnd(UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementServiceOrLegal(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restAddressLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAddressLine.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAddressLine))
            )
            .andExpect(status().isOk());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(UPDATED_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(DEFAULT_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(UPDATED_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(DEFAULT_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(DEFAULT_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(DEFAULT_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(UPDATED_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(DEFAULT_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(UPDATED_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact()).isEqualTo(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(DEFAULT_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(UPDATED_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(UPDATED_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(DEFAULT_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(DEFAULT_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(DEFAULT_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(DEFAULT_MANAGEMENT_STATE_PAYMENT);
        assertThat(testAddressLine.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void fullUpdateAddressLineWithPatch() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();

        // Update the addressLine using partial update
        AddressLine partialUpdatedAddressLine = new AddressLine();
        partialUpdatedAddressLine.setId(addressLine.getId());

        partialUpdatedAddressLine
            .addressLineCode(UPDATED_ADDRESS_LINE_CODE)
            .applicationDate(UPDATED_APPLICATION_DATE)
            .codeTypeModification(UPDATED_CODE_TYPE_MODIFICATION)
            .modificationId(UPDATED_MODIFICATION_ID)
            .entityType(UPDATED_ENTITY_TYPE)
            .invoicingLineStatus(UPDATED_INVOICING_LINE_STATUS)
            .platformType(UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(UPDATED_PDP_SOCIAL_RAISON)
            .pdpCommercialName(UPDATED_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(UPDATED_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(UPDATED_PLATFORM_PERIOD_START)
            .platformPeriodEnd(UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(UPDATED_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(UPDATED_MOA)
            .moaOnly(UPDATED_MOA_ONLY)
            .managementStatePayment(UPDATED_MANAGEMENT_STATE_PAYMENT)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restAddressLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAddressLine.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAddressLine))
            )
            .andExpect(status().isOk());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(UPDATED_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(UPDATED_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(UPDATED_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(UPDATED_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(UPDATED_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(UPDATED_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(UPDATED_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(UPDATED_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(UPDATED_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact()).isEqualTo(UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(UPDATED_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(UPDATED_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(UPDATED_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(UPDATED_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(UPDATED_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(UPDATED_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(UPDATED_MANAGEMENT_STATE_PAYMENT);
        assertThat(testAddressLine.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void patchNonExistingAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();
        addressLine.setId(count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAddressLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, addressLineDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();
        addressLine.setId(count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAddressLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = addressLineRepository.findAll().size();
        addressLine.setId(count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAddressLineMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAddressLine() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        int databaseSizeBeforeDelete = addressLineRepository.findAll().size();

        // Delete the addressLine
        restAddressLineMockMvc
            .perform(delete(ENTITY_API_URL_ID, addressLine.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AddressLine> addressLineList = addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
