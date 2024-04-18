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
import com.generix.legalreferential.repository.PermissionsMatrixRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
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
 * Integration tests for the {@link AddressLineResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "LEGALREF_ADMIN" })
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

    private static final Instant DEFAULT_PLATFORM_PERIOD_END = Instant.ofEpochMilli(0L).plus(2, ChronoUnit.MINUTES);
    private static final Instant UPDATED_PLATFORM_PERIOD_END = Instant.now().truncatedTo(ChronoUnit.MILLIS).plus(2, ChronoUnit.MINUTES);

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
    private static final String ENTITY_API_URL_ID = AddressLineResourceIT.ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(AddressLineResourceIT.random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AddressLineRepository addressLineRepository;

    @Autowired
    private SirenRepository sirenRepository;

    @Autowired
    private AddressLineMapper addressLineMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAddressLineMockMvc;

    @Autowired
    private PermissionsMatrixRepository permissionsMatrixRepository;

    private AddressLine addressLine;

    public static MockedStatic<SecurityUtils> mockedStatic;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static AddressLine createEntity(EntityManager em) {
        AddressLine addressLine = new AddressLine()
            .addressLineCode(AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE)
            .applicationDate(AddressLineResourceIT.DEFAULT_APPLICATION_DATE)
            .codeTypeModification(AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION)
            .modificationId(AddressLineResourceIT.DEFAULT_MODIFICATION_ID)
            .entityType(AddressLineResourceIT.DEFAULT_ENTITY_TYPE)
            .invoicingLineStatus(AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS)
            .platformType(AddressLineResourceIT.DEFAULT_PLATFORM_TYPE)
            .platformReceptionRegNumber(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON)
            .pdpCommercialName(AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START)
            .platformPeriodEnd(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END)
            .platformReceptionState(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(AddressLineResourceIT.DEFAULT_MOA)
            .moaOnly(AddressLineResourceIT.DEFAULT_MOA_ONLY)
            .managementStatePayment(AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT);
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
            .addressLineCode(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE)
            .applicationDate(AddressLineResourceIT.UPDATED_APPLICATION_DATE)
            .codeTypeModification(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION)
            .modificationId(AddressLineResourceIT.UPDATED_MODIFICATION_ID)
            .entityType(AddressLineResourceIT.UPDATED_ENTITY_TYPE)
            .invoicingLineStatus(AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS)
            .platformType(AddressLineResourceIT.UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON)
            .pdpCommercialName(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START)
            .platformPeriodEnd(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(AddressLineResourceIT.UPDATED_MOA)
            .moaOnly(AddressLineResourceIT.UPDATED_MOA_ONLY)
            .managementStatePayment(AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);
        return addressLine;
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
        //super.initTest();
        this.addressLine = AddressLineResourceIT.createEntity(this.em);
        Siren siren = this.sirenRepository.saveAndFlush(SirenResourceIT.createEntity(this.em));
        this.addressLine.setFkAddressLineSiren(siren);
    }

    @Test
    @Transactional
    void createAddressLine() throws Exception {
        int databaseSizeBeforeCreate = this.addressLineRepository.findAll().size();
        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);
        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeCreate + 1);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(AddressLineResourceIT.DEFAULT_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(AddressLineResourceIT.DEFAULT_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(AddressLineResourceIT.DEFAULT_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact())
            .isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(AddressLineResourceIT.DEFAULT_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(AddressLineResourceIT.DEFAULT_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void createAddressLineWithExistingId() throws Exception {
        // Create the AddressLine with an existing ID
        this.addressLine.setId(1L);
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        int databaseSizeBeforeCreate = this.addressLineRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkAddressLineCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setAddressLineCode(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCodeTypeModificationIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setCodeTypeModification(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModificationIdIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setModificationId(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntityTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setEntityType(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInvoicingLineStatusIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setInvoicingLineStatus(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlatformTypeIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setPlatformType(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlatformReceptionRegNumberIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setPlatformReceptionRegNumber(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPdpSocialRaisonIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setPdpSocialRaison(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlatformReceptionStateIsRequired() throws Exception {
        int databaseSizeBeforeTest = this.addressLineRepository.findAll().size();
        // set the field null
        this.addressLine.setPlatformReceptionState(null);

        // Create the AddressLine, which fails.
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        this.restAddressLineMockMvc.perform(
                post(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAddressLines() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.addressLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].addressLineCode").value(hasItem(AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE)))
            .andExpect(jsonPath("$.[*].applicationDate").value(hasItem(AddressLineResourceIT.DEFAULT_APPLICATION_DATE.toString())))
            .andExpect(
                jsonPath("$.[*].codeTypeModification").value(hasItem(AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION.toString()))
            )
            .andExpect(jsonPath("$.[*].modificationId").value(hasItem(AddressLineResourceIT.DEFAULT_MODIFICATION_ID)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(AddressLineResourceIT.DEFAULT_ENTITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].invoicingLineStatus").value(hasItem(AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].platformType").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_TYPE.toString())))
            .andExpect(
                jsonPath("$.[*].platformReceptionRegNumber").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER))
            )
            .andExpect(jsonPath("$.[*].pdpSocialRaison").value(hasItem(AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON)))
            .andExpect(jsonPath("$.[*].pdpCommercialName").value(hasItem(AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME)))
            .andExpect(
                jsonPath("$.[*].platformReceptionDataContact").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT))
            )
            .andExpect(jsonPath("$.[*].platformPeriodStart").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].platformPeriodEnd").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END.toString())))
            .andExpect(
                jsonPath("$.[*].platformReceptionState").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE.toString()))
            )
            .andExpect(
                jsonPath("$.[*].managementLegalEngagement")
                    .value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT.booleanValue()))
            )
            .andExpect(jsonPath("$.[*].managementService").value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE.booleanValue())))
            .andExpect(
                jsonPath("$.[*].managementServiceOrLegal")
                    .value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL.booleanValue()))
            )
            .andExpect(jsonPath("$.[*].moa").value(hasItem(AddressLineResourceIT.DEFAULT_MOA.booleanValue())))
            .andExpect(jsonPath("$.[*].moaOnly").value(hasItem(AddressLineResourceIT.DEFAULT_MOA_ONLY.booleanValue())))
            .andExpect(
                jsonPath("$.[*].managementStatePayment")
                    .value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT.booleanValue()))
            );
    }

    @Test
    @Transactional
    void getAddressLine() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get the addressLine
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL_ID, this.addressLine.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(this.addressLine.getId().intValue()))
            .andExpect(jsonPath("$.addressLineCode").value(AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE))
            .andExpect(jsonPath("$.applicationDate").value(AddressLineResourceIT.DEFAULT_APPLICATION_DATE.toString()))
            .andExpect(jsonPath("$.codeTypeModification").value(AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION.toString()))
            .andExpect(jsonPath("$.modificationId").value(AddressLineResourceIT.DEFAULT_MODIFICATION_ID))
            .andExpect(jsonPath("$.entityType").value(AddressLineResourceIT.DEFAULT_ENTITY_TYPE.toString()))
            .andExpect(jsonPath("$.invoicingLineStatus").value(AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS.toString()))
            .andExpect(jsonPath("$.platformType").value(AddressLineResourceIT.DEFAULT_PLATFORM_TYPE.toString()))
            .andExpect(jsonPath("$.platformReceptionRegNumber").value(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER))
            .andExpect(jsonPath("$.pdpSocialRaison").value(AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON))
            .andExpect(jsonPath("$.pdpCommercialName").value(AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME))
            .andExpect(jsonPath("$.platformReceptionDataContact").value(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT))
            .andExpect(jsonPath("$.platformPeriodStart").value(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START.toString()))
            .andExpect(jsonPath("$.platformPeriodEnd").value(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END.toString()))
            .andExpect(jsonPath("$.platformReceptionState").value(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE.toString()))
            .andExpect(
                jsonPath("$.managementLegalEngagement").value(AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT.booleanValue())
            )
            .andExpect(jsonPath("$.managementService").value(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE.booleanValue()))
            .andExpect(
                jsonPath("$.managementServiceOrLegal").value(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL.booleanValue())
            )
            .andExpect(jsonPath("$.moa").value(AddressLineResourceIT.DEFAULT_MOA.booleanValue()))
            .andExpect(jsonPath("$.moaOnly").value(AddressLineResourceIT.DEFAULT_MOA_ONLY.booleanValue()))
            .andExpect(jsonPath("$.managementStatePayment").value(AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT.booleanValue()));
    }

    @Test
    @Transactional
    void getAddressLinesByIdFiltering() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        Long id = this.addressLine.getId();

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
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where addressLineCode equals to DEFAULT_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.equals=" + AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode equals to UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.equals=" + AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where addressLineCode in DEFAULT_ADDRESS_LINE_CODE or UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound(
            "addressLineCode.in=" + AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE + "," + AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE
        );

        // Get all the addressLineList where addressLineCode equals to UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.in=" + AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where addressLineCode is not null
        defaultAddressLineShouldBeFound("addressLineCode.specified=true");

        // Get all the addressLineList where addressLineCode is null
        defaultAddressLineShouldNotBeFound("addressLineCode.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where addressLineCode contains DEFAULT_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.contains=" + AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode contains UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.contains=" + AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineCodeNotContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where addressLineCode does not contain DEFAULT_ADDRESS_LINE_CODE
        defaultAddressLineShouldNotBeFound("addressLineCode.doesNotContain=" + AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE);

        // Get all the addressLineList where addressLineCode does not contain UPDATED_ADDRESS_LINE_CODE
        defaultAddressLineShouldBeFound("addressLineCode.doesNotContain=" + AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByApplicationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where applicationDate equals to DEFAULT_APPLICATION_DATE
        defaultAddressLineShouldBeFound("applicationDate.equals=" + AddressLineResourceIT.DEFAULT_APPLICATION_DATE);

        // Get all the addressLineList where applicationDate equals to UPDATED_APPLICATION_DATE
        defaultAddressLineShouldNotBeFound("applicationDate.equals=" + AddressLineResourceIT.UPDATED_APPLICATION_DATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByApplicationDateIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where applicationDate in DEFAULT_APPLICATION_DATE or UPDATED_APPLICATION_DATE
        defaultAddressLineShouldBeFound(
            "applicationDate.in=" + AddressLineResourceIT.DEFAULT_APPLICATION_DATE + "," + AddressLineResourceIT.UPDATED_APPLICATION_DATE
        );

        // Get all the addressLineList where applicationDate equals to UPDATED_APPLICATION_DATE
        defaultAddressLineShouldNotBeFound("applicationDate.in=" + AddressLineResourceIT.UPDATED_APPLICATION_DATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByApplicationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where applicationDate is not null
        defaultAddressLineShouldBeFound("applicationDate.specified=true");

        // Get all the addressLineList where applicationDate is null
        defaultAddressLineShouldNotBeFound("applicationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByCodeTypeModificationIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where codeTypeModification equals to DEFAULT_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldBeFound("codeTypeModification.equals=" + AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION);

        // Get all the addressLineList where codeTypeModification equals to UPDATED_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldNotBeFound("codeTypeModification.equals=" + AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByCodeTypeModificationIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where codeTypeModification in DEFAULT_CODE_TYPE_MODIFICATION or UPDATED_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldBeFound(
            "codeTypeModification.in=" +
            AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION +
            "," +
            AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION
        );

        // Get all the addressLineList where codeTypeModification equals to UPDATED_CODE_TYPE_MODIFICATION
        defaultAddressLineShouldNotBeFound("codeTypeModification.in=" + AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByCodeTypeModificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where codeTypeModification is not null
        defaultAddressLineShouldBeFound("codeTypeModification.specified=true");

        // Get all the addressLineList where codeTypeModification is null
        defaultAddressLineShouldNotBeFound("codeTypeModification.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where modificationId equals to DEFAULT_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.equals=" + AddressLineResourceIT.DEFAULT_MODIFICATION_ID);

        // Get all the addressLineList where modificationId equals to UPDATED_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.equals=" + AddressLineResourceIT.UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where modificationId in DEFAULT_MODIFICATION_ID or UPDATED_MODIFICATION_ID
        defaultAddressLineShouldBeFound(
            "modificationId.in=" + AddressLineResourceIT.DEFAULT_MODIFICATION_ID + "," + AddressLineResourceIT.UPDATED_MODIFICATION_ID
        );

        // Get all the addressLineList where modificationId equals to UPDATED_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.in=" + AddressLineResourceIT.UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where modificationId is not null
        defaultAddressLineShouldBeFound("modificationId.specified=true");

        // Get all the addressLineList where modificationId is null
        defaultAddressLineShouldNotBeFound("modificationId.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where modificationId contains DEFAULT_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.contains=" + AddressLineResourceIT.DEFAULT_MODIFICATION_ID);

        // Get all the addressLineList where modificationId contains UPDATED_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.contains=" + AddressLineResourceIT.UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByModificationIdNotContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where modificationId does not contain DEFAULT_MODIFICATION_ID
        defaultAddressLineShouldNotBeFound("modificationId.doesNotContain=" + AddressLineResourceIT.DEFAULT_MODIFICATION_ID);

        // Get all the addressLineList where modificationId does not contain UPDATED_MODIFICATION_ID
        defaultAddressLineShouldBeFound("modificationId.doesNotContain=" + AddressLineResourceIT.UPDATED_MODIFICATION_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEntityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where entityType equals to DEFAULT_ENTITY_TYPE
        defaultAddressLineShouldBeFound("entityType.equals=" + AddressLineResourceIT.DEFAULT_ENTITY_TYPE);

        // Get all the addressLineList where entityType equals to UPDATED_ENTITY_TYPE
        defaultAddressLineShouldNotBeFound("entityType.equals=" + AddressLineResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEntityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where entityType in DEFAULT_ENTITY_TYPE or UPDATED_ENTITY_TYPE
        defaultAddressLineShouldBeFound(
            "entityType.in=" + AddressLineResourceIT.DEFAULT_ENTITY_TYPE + "," + AddressLineResourceIT.UPDATED_ENTITY_TYPE
        );

        // Get all the addressLineList where entityType equals to UPDATED_ENTITY_TYPE
        defaultAddressLineShouldNotBeFound("entityType.in=" + AddressLineResourceIT.UPDATED_ENTITY_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEntityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where entityType is not null
        defaultAddressLineShouldBeFound("entityType.specified=true");

        // Get all the addressLineList where entityType is null
        defaultAddressLineShouldNotBeFound("entityType.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where invoicingLineStatus equals to DEFAULT_INVOICING_LINE_STATUS
        defaultAddressLineShouldBeFound("invoicingLineStatus.equals=" + AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS);

        // Get all the addressLineList where invoicingLineStatus equals to UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.equals=" + AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where invoicingLineStatus in DEFAULT_INVOICING_LINE_STATUS or UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldBeFound(
            "invoicingLineStatus.in=" +
            AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS +
            "," +
            AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS
        );

        // Get all the addressLineList where invoicingLineStatus equals to UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.in=" + AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where invoicingLineStatus is not null
        defaultAddressLineShouldBeFound("invoicingLineStatus.specified=true");

        // Get all the addressLineList where invoicingLineStatus is null
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformType equals to DEFAULT_PLATFORM_TYPE
        defaultAddressLineShouldBeFound("platformType.equals=" + AddressLineResourceIT.DEFAULT_PLATFORM_TYPE);

        // Get all the addressLineList where platformType equals to UPDATED_PLATFORM_TYPE
        defaultAddressLineShouldNotBeFound("platformType.equals=" + AddressLineResourceIT.UPDATED_PLATFORM_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformTypeIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformType in DEFAULT_PLATFORM_TYPE or UPDATED_PLATFORM_TYPE
        defaultAddressLineShouldBeFound(
            "platformType.in=" + AddressLineResourceIT.DEFAULT_PLATFORM_TYPE + "," + AddressLineResourceIT.UPDATED_PLATFORM_TYPE
        );

        // Get all the addressLineList where platformType equals to UPDATED_PLATFORM_TYPE
        defaultAddressLineShouldNotBeFound("platformType.in=" + AddressLineResourceIT.UPDATED_PLATFORM_TYPE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformType is not null
        defaultAddressLineShouldBeFound("platformType.specified=true");

        // Get all the addressLineList where platformType is null
        defaultAddressLineShouldNotBeFound("platformType.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber equals to DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.equals=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER);

        // Get all the addressLineList where platformReceptionRegNumber equals to UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound(
            "platformReceptionRegNumber.equals=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber in DEFAULT_PLATFORM_RECEPTION_REG_NUMBER or UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound(
            "platformReceptionRegNumber.in=" +
            AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER +
            "," +
            AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        );

        // Get all the addressLineList where platformReceptionRegNumber equals to UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.in=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is not null
        defaultAddressLineShouldBeFound("platformReceptionRegNumber.specified=true");

        // Get all the addressLineList where platformReceptionRegNumber is null
        defaultAddressLineShouldNotBeFound("platformReceptionRegNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is greater than or equal to DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound(
            "platformReceptionRegNumber.greaterThanOrEqual=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        );

        // Get all the addressLineList where platformReceptionRegNumber is greater than or equal to UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound(
            "platformReceptionRegNumber.greaterThanOrEqual=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is less than or equal to DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound(
            "platformReceptionRegNumber.lessThanOrEqual=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        );

        // Get all the addressLineList where platformReceptionRegNumber is less than or equal to SMALLER_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound(
            "platformReceptionRegNumber.lessThanOrEqual=" + AddressLineResourceIT.SMALLER_PLATFORM_RECEPTION_REG_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is less than DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound(
            "platformReceptionRegNumber.lessThan=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        );

        // Get all the addressLineList where platformReceptionRegNumber is less than UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound(
            "platformReceptionRegNumber.lessThan=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionRegNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionRegNumber is greater than DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldNotBeFound(
            "platformReceptionRegNumber.greaterThan=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER
        );

        // Get all the addressLineList where platformReceptionRegNumber is greater than SMALLER_PLATFORM_RECEPTION_REG_NUMBER
        defaultAddressLineShouldBeFound(
            "platformReceptionRegNumber.greaterThan=" + AddressLineResourceIT.SMALLER_PLATFORM_RECEPTION_REG_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpSocialRaison equals to DEFAULT_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.equals=" + AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison equals to UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.equals=" + AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpSocialRaison in DEFAULT_PDP_SOCIAL_RAISON or UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound(
            "pdpSocialRaison.in=" + AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON + "," + AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON
        );

        // Get all the addressLineList where pdpSocialRaison equals to UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.in=" + AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpSocialRaison is not null
        defaultAddressLineShouldBeFound("pdpSocialRaison.specified=true");

        // Get all the addressLineList where pdpSocialRaison is null
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpSocialRaison contains DEFAULT_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.contains=" + AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison contains UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.contains=" + AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpSocialRaisonNotContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpSocialRaison does not contain DEFAULT_PDP_SOCIAL_RAISON
        defaultAddressLineShouldNotBeFound("pdpSocialRaison.doesNotContain=" + AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON);

        // Get all the addressLineList where pdpSocialRaison does not contain UPDATED_PDP_SOCIAL_RAISON
        defaultAddressLineShouldBeFound("pdpSocialRaison.doesNotContain=" + AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpCommercialName equals to DEFAULT_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.equals=" + AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName equals to UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.equals=" + AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpCommercialName in DEFAULT_PDP_COMMERCIAL_NAME or UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound(
            "pdpCommercialName.in=" +
            AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME +
            "," +
            AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME
        );

        // Get all the addressLineList where pdpCommercialName equals to UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.in=" + AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpCommercialName is not null
        defaultAddressLineShouldBeFound("pdpCommercialName.specified=true");

        // Get all the addressLineList where pdpCommercialName is null
        defaultAddressLineShouldNotBeFound("pdpCommercialName.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpCommercialName contains DEFAULT_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.contains=" + AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName contains UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.contains=" + AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpCommercialNameNotContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where pdpCommercialName does not contain DEFAULT_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldNotBeFound("pdpCommercialName.doesNotContain=" + AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME);

        // Get all the addressLineList where pdpCommercialName does not contain UPDATED_PDP_COMMERCIAL_NAME
        defaultAddressLineShouldBeFound("pdpCommercialName.doesNotContain=" + AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionDataContact equals to DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound(
            "platformReceptionDataContact.equals=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        );

        // Get all the addressLineList where platformReceptionDataContact equals to UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound(
            "platformReceptionDataContact.equals=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionDataContact in DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT or UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound(
            "platformReceptionDataContact.in=" +
            AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT +
            "," +
            AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        );

        // Get all the addressLineList where platformReceptionDataContact equals to UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound(
            "platformReceptionDataContact.in=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionDataContact is not null
        defaultAddressLineShouldBeFound("platformReceptionDataContact.specified=true");

        // Get all the addressLineList where platformReceptionDataContact is null
        defaultAddressLineShouldNotBeFound("platformReceptionDataContact.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionDataContact contains DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound(
            "platformReceptionDataContact.contains=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        );

        // Get all the addressLineList where platformReceptionDataContact contains UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound(
            "platformReceptionDataContact.contains=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionDataContactNotContainsSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionDataContact does not contain DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldNotBeFound(
            "platformReceptionDataContact.doesNotContain=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT
        );

        // Get all the addressLineList where platformReceptionDataContact does not contain UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        defaultAddressLineShouldBeFound(
            "platformReceptionDataContact.doesNotContain=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT
        );
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformPeriodStart equals to DEFAULT_PLATFORM_PERIOD_START
        defaultAddressLineShouldBeFound("platformPeriodStart.equals=" + AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START);

        // Get all the addressLineList where platformPeriodStart equals to UPDATED_PLATFORM_PERIOD_START
        defaultAddressLineShouldNotBeFound("platformPeriodStart.equals=" + AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformPeriodStart in DEFAULT_PLATFORM_PERIOD_START or UPDATED_PLATFORM_PERIOD_START
        defaultAddressLineShouldBeFound(
            "platformPeriodStart.in=" +
            AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START +
            "," +
            AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START
        );

        // Get all the addressLineList where platformPeriodStart equals to UPDATED_PLATFORM_PERIOD_START
        defaultAddressLineShouldNotBeFound("platformPeriodStart.in=" + AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformPeriodStart is not null
        defaultAddressLineShouldBeFound("platformPeriodStart.specified=true");

        // Get all the addressLineList where platformPeriodStart is null
        defaultAddressLineShouldNotBeFound("platformPeriodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformPeriodEnd equals to DEFAULT_PLATFORM_PERIOD_END
        defaultAddressLineShouldBeFound("platformPeriodEnd.equals=" + AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END);

        // Get all the addressLineList where platformPeriodEnd equals to UPDATED_PLATFORM_PERIOD_END
        defaultAddressLineShouldNotBeFound("platformPeriodEnd.equals=" + AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformPeriodEnd in DEFAULT_PLATFORM_PERIOD_END or UPDATED_PLATFORM_PERIOD_END
        defaultAddressLineShouldBeFound(
            "platformPeriodEnd.in=" +
            AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END +
            "," +
            AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END
        );

        // Get all the addressLineList where platformPeriodEnd equals to UPDATED_PLATFORM_PERIOD_END
        defaultAddressLineShouldNotBeFound("platformPeriodEnd.in=" + AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformPeriodEnd is not null
        defaultAddressLineShouldBeFound("platformPeriodEnd.specified=true");

        // Get all the addressLineList where platformPeriodEnd is null
        defaultAddressLineShouldNotBeFound("platformPeriodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionStateIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionState equals to DEFAULT_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldBeFound("platformReceptionState.equals=" + AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE);

        // Get all the addressLineList where platformReceptionState equals to UPDATED_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldNotBeFound("platformReceptionState.equals=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionStateIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionState in DEFAULT_PLATFORM_RECEPTION_STATE or UPDATED_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldBeFound(
            "platformReceptionState.in=" +
            AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE +
            "," +
            AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE
        );

        // Get all the addressLineList where platformReceptionState equals to UPDATED_PLATFORM_RECEPTION_STATE
        defaultAddressLineShouldNotBeFound("platformReceptionState.in=" + AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPlatformReceptionStateIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where platformReceptionState is not null
        defaultAddressLineShouldBeFound("platformReceptionState.specified=true");

        // Get all the addressLineList where platformReceptionState is null
        defaultAddressLineShouldNotBeFound("platformReceptionState.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementLegalEngagementIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementLegalEngagement equals to DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldBeFound("managementLegalEngagement.equals=" + AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT);

        // Get all the addressLineList where managementLegalEngagement equals to UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldNotBeFound("managementLegalEngagement.equals=" + AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementLegalEngagementIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementLegalEngagement in DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT or UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldBeFound(
            "managementLegalEngagement.in=" +
            AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT +
            "," +
            AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        );

        // Get all the addressLineList where managementLegalEngagement equals to UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT
        defaultAddressLineShouldNotBeFound("managementLegalEngagement.in=" + AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementLegalEngagementIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementLegalEngagement is not null
        defaultAddressLineShouldBeFound("managementLegalEngagement.specified=true");

        // Get all the addressLineList where managementLegalEngagement is null
        defaultAddressLineShouldNotBeFound("managementLegalEngagement.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementService equals to DEFAULT_MANAGEMENT_SERVICE
        defaultAddressLineShouldBeFound("managementService.equals=" + AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE);

        // Get all the addressLineList where managementService equals to UPDATED_MANAGEMENT_SERVICE
        defaultAddressLineShouldNotBeFound("managementService.equals=" + AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementService in DEFAULT_MANAGEMENT_SERVICE or UPDATED_MANAGEMENT_SERVICE
        defaultAddressLineShouldBeFound(
            "managementService.in=" +
            AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE +
            "," +
            AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE
        );

        // Get all the addressLineList where managementService equals to UPDATED_MANAGEMENT_SERVICE
        defaultAddressLineShouldNotBeFound("managementService.in=" + AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementService is not null
        defaultAddressLineShouldBeFound("managementService.specified=true");

        // Get all the addressLineList where managementService is null
        defaultAddressLineShouldNotBeFound("managementService.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceOrLegalIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementServiceOrLegal equals to DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldBeFound("managementServiceOrLegal.equals=" + AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL);

        // Get all the addressLineList where managementServiceOrLegal equals to UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldNotBeFound("managementServiceOrLegal.equals=" + AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceOrLegalIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementServiceOrLegal in DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL or UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldBeFound(
            "managementServiceOrLegal.in=" +
            AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL +
            "," +
            AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        );

        // Get all the addressLineList where managementServiceOrLegal equals to UPDATED_MANAGEMENT_SERVICE_OR_LEGAL
        defaultAddressLineShouldNotBeFound("managementServiceOrLegal.in=" + AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementServiceOrLegalIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementServiceOrLegal is not null
        defaultAddressLineShouldBeFound("managementServiceOrLegal.specified=true");

        // Get all the addressLineList where managementServiceOrLegal is null
        defaultAddressLineShouldNotBeFound("managementServiceOrLegal.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where moa equals to DEFAULT_MOA
        defaultAddressLineShouldBeFound("moa.equals=" + AddressLineResourceIT.DEFAULT_MOA);

        // Get all the addressLineList where moa equals to UPDATED_MOA
        defaultAddressLineShouldNotBeFound("moa.equals=" + AddressLineResourceIT.UPDATED_MOA);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where moa in DEFAULT_MOA or UPDATED_MOA
        defaultAddressLineShouldBeFound("moa.in=" + AddressLineResourceIT.DEFAULT_MOA + "," + AddressLineResourceIT.UPDATED_MOA);

        // Get all the addressLineList where moa equals to UPDATED_MOA
        defaultAddressLineShouldNotBeFound("moa.in=" + AddressLineResourceIT.UPDATED_MOA);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where moa is not null
        defaultAddressLineShouldBeFound("moa.specified=true");

        // Get all the addressLineList where moa is null
        defaultAddressLineShouldNotBeFound("moa.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaOnlyIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where moaOnly equals to DEFAULT_MOA_ONLY
        defaultAddressLineShouldBeFound("moaOnly.equals=" + AddressLineResourceIT.DEFAULT_MOA_ONLY);

        // Get all the addressLineList where moaOnly equals to UPDATED_MOA_ONLY
        defaultAddressLineShouldNotBeFound("moaOnly.equals=" + AddressLineResourceIT.UPDATED_MOA_ONLY);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaOnlyIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where moaOnly in DEFAULT_MOA_ONLY or UPDATED_MOA_ONLY
        defaultAddressLineShouldBeFound(
            "moaOnly.in=" + AddressLineResourceIT.DEFAULT_MOA_ONLY + "," + AddressLineResourceIT.UPDATED_MOA_ONLY
        );

        // Get all the addressLineList where moaOnly equals to UPDATED_MOA_ONLY
        defaultAddressLineShouldNotBeFound("moaOnly.in=" + AddressLineResourceIT.UPDATED_MOA_ONLY);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaOnlyIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where moaOnly is not null
        defaultAddressLineShouldBeFound("moaOnly.specified=true");

        // Get all the addressLineList where moaOnly is null
        defaultAddressLineShouldNotBeFound("moaOnly.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementStatePaymentIsEqualToSomething() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementStatePayment equals to DEFAULT_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldBeFound("managementStatePayment.equals=" + AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT);

        // Get all the addressLineList where managementStatePayment equals to UPDATED_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldNotBeFound("managementStatePayment.equals=" + AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementStatePaymentIsInShouldWork() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementStatePayment in DEFAULT_MANAGEMENT_STATE_PAYMENT or UPDATED_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldBeFound(
            "managementStatePayment.in=" +
            AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT +
            "," +
            AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT
        );

        // Get all the addressLineList where managementStatePayment equals to UPDATED_MANAGEMENT_STATE_PAYMENT
        defaultAddressLineShouldNotBeFound("managementStatePayment.in=" + AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByManagementStatePaymentIsNullOrNotNull() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        // Get all the addressLineList where managementStatePayment is not null
        defaultAddressLineShouldBeFound("managementStatePayment.specified=true");

        // Get all the addressLineList where managementStatePayment is null
        defaultAddressLineShouldNotBeFound("managementStatePayment.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPkRoutingCodeIsEqualToSomething() throws Exception {
        RoutingCode pkRoutingCode;
        if (TestUtil.findAll(this.em, RoutingCode.class).isEmpty()) {
            this.addressLineRepository.saveAndFlush(this.addressLine);
            Siret siret = SiretResourceIT.createEntity(this.em);
            siret.setFkSiretSiren(this.addressLine.getFkAddressLineSiren());
            this.em.persist(siret);
            pkRoutingCode = RoutingCodeResourceIT.createEntity(this.em);
            pkRoutingCode.setFkRoutingCodeSiret(siret);
        } else {
            pkRoutingCode = TestUtil.findAll(this.em, RoutingCode.class).get(0);
        }
        this.em.persist(pkRoutingCode);
        this.em.flush();
        this.addressLine.setPkRoutingCode(pkRoutingCode);
        this.addressLineRepository.saveAndFlush(this.addressLine);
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
        if (TestUtil.findAll(this.em, Siren.class).isEmpty()) {
            this.addressLineRepository.saveAndFlush(this.addressLine);
            fkAddressLineSiren = SirenResourceIT.createEntity(this.em);
        } else {
            fkAddressLineSiren = TestUtil.findAll(this.em, Siren.class).get(0);
        }
        this.em.persist(fkAddressLineSiren);
        this.em.flush();
        this.addressLine.setFkAddressLineSiren(fkAddressLineSiren);
        this.addressLineRepository.saveAndFlush(this.addressLine);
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
        if (TestUtil.findAll(this.em, Siret.class).isEmpty()) {
            this.addressLineRepository.saveAndFlush(this.addressLine);
            fkAddressLineSiret = SiretResourceIT.createEntity(this.em);
            fkAddressLineSiret.setFkSiretSiren(this.addressLine.getFkAddressLineSiren());
        } else {
            fkAddressLineSiret = TestUtil.findAll(this.em, Siret.class).get(0);
        }
        this.em.persist(fkAddressLineSiret);
        this.em.flush();
        this.addressLine.setFkAddressLineSiret(fkAddressLineSiret);
        this.addressLineRepository.saveAndFlush(this.addressLine);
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
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(this.addressLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].addressLineCode").value(hasItem(AddressLineResourceIT.DEFAULT_ADDRESS_LINE_CODE)))
            .andExpect(jsonPath("$.[*].applicationDate").value(hasItem(AddressLineResourceIT.DEFAULT_APPLICATION_DATE.toString())))
            .andExpect(
                jsonPath("$.[*].codeTypeModification").value(hasItem(AddressLineResourceIT.DEFAULT_CODE_TYPE_MODIFICATION.toString()))
            )
            .andExpect(jsonPath("$.[*].modificationId").value(hasItem(AddressLineResourceIT.DEFAULT_MODIFICATION_ID)))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(AddressLineResourceIT.DEFAULT_ENTITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].invoicingLineStatus").value(hasItem(AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].platformType").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_TYPE.toString())))
            .andExpect(
                jsonPath("$.[*].platformReceptionRegNumber").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_REG_NUMBER))
            )
            .andExpect(jsonPath("$.[*].pdpSocialRaison").value(hasItem(AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON)))
            .andExpect(jsonPath("$.[*].pdpCommercialName").value(hasItem(AddressLineResourceIT.DEFAULT_PDP_COMMERCIAL_NAME)))
            .andExpect(
                jsonPath("$.[*].platformReceptionDataContact").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT))
            )
            .andExpect(jsonPath("$.[*].platformPeriodStart").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].platformPeriodEnd").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_END.toString())))
            .andExpect(
                jsonPath("$.[*].platformReceptionState").value(hasItem(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_STATE.toString()))
            )
            .andExpect(
                jsonPath("$.[*].managementLegalEngagement")
                    .value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT.booleanValue()))
            )
            .andExpect(jsonPath("$.[*].managementService").value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE.booleanValue())))
            .andExpect(
                jsonPath("$.[*].managementServiceOrLegal")
                    .value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL.booleanValue()))
            )
            .andExpect(jsonPath("$.[*].moa").value(hasItem(AddressLineResourceIT.DEFAULT_MOA.booleanValue())))
            .andExpect(jsonPath("$.[*].moaOnly").value(hasItem(AddressLineResourceIT.DEFAULT_MOA_ONLY.booleanValue())))
            .andExpect(
                jsonPath("$.[*].managementStatePayment")
                    .value(hasItem(AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT.booleanValue()))
            );

        // Check, that the count call also returns 1
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAddressLineShouldNotBeFound(String filter) throws Exception {
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAddressLine() throws Exception {
        // Get the addressLine
        this.restAddressLineMockMvc.perform(get(AddressLineResourceIT.ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAddressLine() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();

        // Update the addressLine
        AddressLine updatedAddressLine = this.addressLineRepository.findById(this.addressLine.getId()).get();
        // Disconnect from session so that the updates on updatedAddressLine are not directly saved in db
        this.em.detach(updatedAddressLine);
        updatedAddressLine
            .addressLineCode(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE)
            .applicationDate(AddressLineResourceIT.UPDATED_APPLICATION_DATE)
            .codeTypeModification(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION)
            .modificationId(AddressLineResourceIT.UPDATED_MODIFICATION_ID)
            .entityType(AddressLineResourceIT.UPDATED_ENTITY_TYPE)
            .invoicingLineStatus(AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS)
            .platformType(AddressLineResourceIT.UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON)
            .pdpCommercialName(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START)
            .platformPeriodEnd(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(AddressLineResourceIT.UPDATED_MOA)
            .moaOnly(AddressLineResourceIT.UPDATED_MOA_ONLY)
            .managementStatePayment(AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(updatedAddressLine);

        this.restAddressLineMockMvc.perform(
                put(AddressLineResourceIT.ENTITY_API_URL_ID, addressLineDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isOk());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(AddressLineResourceIT.UPDATED_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(AddressLineResourceIT.UPDATED_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(AddressLineResourceIT.UPDATED_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact())
            .isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(AddressLineResourceIT.UPDATED_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(AddressLineResourceIT.UPDATED_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void putNonExistingAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();
        this.addressLine.setId(AddressLineResourceIT.count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restAddressLineMockMvc.perform(
                put(AddressLineResourceIT.ENTITY_API_URL_ID, addressLineDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();
        this.addressLine.setId(AddressLineResourceIT.count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restAddressLineMockMvc.perform(
                put(AddressLineResourceIT.ENTITY_API_URL_ID, AddressLineResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();
        this.addressLine.setId(AddressLineResourceIT.count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restAddressLineMockMvc.perform(
                put(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAddressLineWithPatch() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();

        // Update the addressLine using partial update
        AddressLine partialUpdatedAddressLine = new AddressLine();
        partialUpdatedAddressLine.setId(this.addressLine.getId());

        partialUpdatedAddressLine
            .addressLineCode(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE)
            .codeTypeModification(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION)
            .platformType(AddressLineResourceIT.UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpCommercialName(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME)
            .platformPeriodEnd(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementServiceOrLegal(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);

        this.restAddressLineMockMvc.perform(
                patch(AddressLineResourceIT.ENTITY_API_URL_ID, partialUpdatedAddressLine.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAddressLine))
            )
            .andExpect(status().isOk());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(AddressLineResourceIT.DEFAULT_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(AddressLineResourceIT.DEFAULT_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(AddressLineResourceIT.DEFAULT_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(AddressLineResourceIT.DEFAULT_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(AddressLineResourceIT.DEFAULT_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact())
            .isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(AddressLineResourceIT.DEFAULT_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(AddressLineResourceIT.DEFAULT_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(AddressLineResourceIT.DEFAULT_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(AddressLineResourceIT.DEFAULT_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(AddressLineResourceIT.DEFAULT_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void fullUpdateAddressLineWithPatch() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();

        // Update the addressLine using partial update
        AddressLine partialUpdatedAddressLine = new AddressLine();
        partialUpdatedAddressLine.setId(this.addressLine.getId());

        partialUpdatedAddressLine
            .addressLineCode(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE)
            .applicationDate(AddressLineResourceIT.UPDATED_APPLICATION_DATE)
            .codeTypeModification(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION)
            .modificationId(AddressLineResourceIT.UPDATED_MODIFICATION_ID)
            .entityType(AddressLineResourceIT.UPDATED_ENTITY_TYPE)
            .invoicingLineStatus(AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS)
            .platformType(AddressLineResourceIT.UPDATED_PLATFORM_TYPE)
            .platformReceptionRegNumber(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON)
            .pdpCommercialName(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START)
            .platformPeriodEnd(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END)
            .platformReceptionState(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(AddressLineResourceIT.UPDATED_MOA)
            .moaOnly(AddressLineResourceIT.UPDATED_MOA_ONLY)
            .managementStatePayment(AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);

        this.restAddressLineMockMvc.perform(
                patch(AddressLineResourceIT.ENTITY_API_URL_ID, partialUpdatedAddressLine.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAddressLine))
            )
            .andExpect(status().isOk());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
        AddressLine testAddressLine = addressLineList.get(addressLineList.size() - 1);
        assertThat(testAddressLine.getAddressLineCode()).isEqualTo(AddressLineResourceIT.UPDATED_ADDRESS_LINE_CODE);
        assertThat(testAddressLine.getApplicationDate()).isEqualTo(AddressLineResourceIT.UPDATED_APPLICATION_DATE);
        assertThat(testAddressLine.getCodeTypeModification()).isEqualTo(AddressLineResourceIT.UPDATED_CODE_TYPE_MODIFICATION);
        assertThat(testAddressLine.getModificationId()).isEqualTo(AddressLineResourceIT.UPDATED_MODIFICATION_ID);
        assertThat(testAddressLine.getEntityType()).isEqualTo(AddressLineResourceIT.UPDATED_ENTITY_TYPE);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(AddressLineResourceIT.UPDATED_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPlatformType()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_TYPE);
        assertThat(testAddressLine.getPlatformReceptionRegNumber()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_REG_NUMBER);
        assertThat(testAddressLine.getPdpSocialRaison()).isEqualTo(AddressLineResourceIT.UPDATED_PDP_SOCIAL_RAISON);
        assertThat(testAddressLine.getPdpCommercialName()).isEqualTo(AddressLineResourceIT.UPDATED_PDP_COMMERCIAL_NAME);
        assertThat(testAddressLine.getPlatformReceptionDataContact())
            .isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_DATA_CONTACT);
        assertThat(testAddressLine.getPlatformPeriodStart()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_START);
        assertThat(testAddressLine.getPlatformPeriodEnd()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_PERIOD_END);
        assertThat(testAddressLine.getPlatformReceptionState()).isEqualTo(AddressLineResourceIT.UPDATED_PLATFORM_RECEPTION_STATE);
        assertThat(testAddressLine.getManagementLegalEngagement()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT);
        assertThat(testAddressLine.getManagementService()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE);
        assertThat(testAddressLine.getManagementServiceOrLegal()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_SERVICE_OR_LEGAL);
        assertThat(testAddressLine.getMoa()).isEqualTo(AddressLineResourceIT.UPDATED_MOA);
        assertThat(testAddressLine.getMoaOnly()).isEqualTo(AddressLineResourceIT.UPDATED_MOA_ONLY);
        assertThat(testAddressLine.getManagementStatePayment()).isEqualTo(AddressLineResourceIT.UPDATED_MANAGEMENT_STATE_PAYMENT);
    }

    @Test
    @Transactional
    void patchNonExistingAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();
        this.addressLine.setId(AddressLineResourceIT.count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        this.restAddressLineMockMvc.perform(
                patch(AddressLineResourceIT.ENTITY_API_URL_ID, addressLineDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();
        this.addressLine.setId(AddressLineResourceIT.count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restAddressLineMockMvc.perform(
                patch(AddressLineResourceIT.ENTITY_API_URL_ID, AddressLineResourceIT.count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAddressLine() throws Exception {
        int databaseSizeBeforeUpdate = this.addressLineRepository.findAll().size();
        this.addressLine.setId(AddressLineResourceIT.count.incrementAndGet());

        // Create the AddressLine
        AddressLineDTO addressLineDTO = this.addressLineMapper.toDto(this.addressLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        this.restAddressLineMockMvc.perform(
                patch(AddressLineResourceIT.ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(addressLineDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AddressLine in the database
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAddressLine() throws Exception {
        // Initialize the database
        this.addressLineRepository.saveAndFlush(this.addressLine);

        int databaseSizeBeforeDelete = this.addressLineRepository.findAll().size();

        // Delete the addressLine
        this.restAddressLineMockMvc.perform(
                delete(AddressLineResourceIT.ENTITY_API_URL_ID, this.addressLine.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AddressLine> addressLineList = this.addressLineRepository.findAll();
        assertThat(addressLineList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
