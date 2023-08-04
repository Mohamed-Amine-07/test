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
import com.generix.legalreferential.domain.enumeration.Statut;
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
@WithMockUser(authorities = { "ROLE_ADMIN" })
class AddressLineResourceIT {

    private static final String DEFAULT_ADDRESS_LINE_ID = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LINE_ID = "BBBBBBBBBB";

    private static final String DEFAULT_INVOICING_LINE_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_INVOICING_LINE_STATUS = "BBBBBBBBBB";

    private static final Boolean DEFAULT_PDP_DESTINATION_FLAG = false;
    private static final Boolean UPDATED_PDP_DESTINATION_FLAG = true;

    private static final String DEFAULT_PDP_DESTINATION_IDENTIFIER = "AAAAAAAAAA";
    private static final String UPDATED_PDP_DESTINATION_IDENTIFIER = "BBBBBBBBBB";

    private static final String DEFAULT_PDP_LABEL_DESIGNATION = "AAAAAAAAAA";
    private static final String UPDATED_PDP_LABEL_DESIGNATION = "BBBBBBBBBB";

    private static final String DEFAULT_PDP_RECIPIENT_CONTACT = "AAAAAAAAAA";
    private static final String UPDATED_PDP_RECIPIENT_CONTACT = "BBBBBBBBBB";

    private static final Instant DEFAULT_DATE_OF_USE_START = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_OF_USE_START = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_OF_USE_END = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_OF_USE_END = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_PDP_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_PDP_STATUS = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ENGAGEMENT_STATUS = false;
    private static final Boolean UPDATED_ENGAGEMENT_STATUS = true;

    private static final Boolean DEFAULT_SERVICE_STATUS = false;
    private static final Boolean UPDATED_SERVICE_STATUS = true;

    private static final Boolean DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT = false;
    private static final Boolean UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT = true;

    private static final Statut DEFAULT_MOA_STATUS = Statut.ACTIF;
    private static final Statut UPDATED_MOA_STATUS = Statut.INACTIF;

    private static final Boolean DEFAULT_UNIQUE_MOA_STATUS = false;
    private static final Boolean UPDATED_UNIQUE_MOA_STATUS = true;

    private static final Boolean DEFAULT_PAYMENT_STATUS_MANAGEMENT = false;
    private static final Boolean UPDATED_PAYMENT_STATUS_MANAGEMENT = true;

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
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static AddressLine createEntity(EntityManager em) {
        AddressLine addressLine = new AddressLine()
            .addressLineId(DEFAULT_ADDRESS_LINE_ID)
            .invoicingLineStatus(DEFAULT_INVOICING_LINE_STATUS)
            .pdpDestinationFlag(DEFAULT_PDP_DESTINATION_FLAG)
            .pdpDestinationIdentifier(DEFAULT_PDP_DESTINATION_IDENTIFIER)
            .pdpLabelDesignation(DEFAULT_PDP_LABEL_DESIGNATION)
            .pdpRecipientContact(DEFAULT_PDP_RECIPIENT_CONTACT)
            .dateOfUseStart(DEFAULT_DATE_OF_USE_START)
            .dateOfUseEnd(DEFAULT_DATE_OF_USE_END)
            .pdpStatus(DEFAULT_PDP_STATUS)
            .engagementStatus(DEFAULT_ENGAGEMENT_STATUS)
            .serviceStatus(DEFAULT_SERVICE_STATUS)
            .engagementServiceManagement(DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT)
            .moaStatus(DEFAULT_MOA_STATUS)
            .uniqueMoaStatus(DEFAULT_UNIQUE_MOA_STATUS)
            .paymentStatusManagement(DEFAULT_PAYMENT_STATUS_MANAGEMENT)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return addressLine;
    }

    /**
     * Create an updated entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static AddressLine createUpdatedEntity(EntityManager em) {
        AddressLine addressLine = new AddressLine()
            .addressLineId(UPDATED_ADDRESS_LINE_ID)
            .invoicingLineStatus(UPDATED_INVOICING_LINE_STATUS)
            .pdpDestinationFlag(UPDATED_PDP_DESTINATION_FLAG)
            .pdpDestinationIdentifier(UPDATED_PDP_DESTINATION_IDENTIFIER)
            .pdpLabelDesignation(UPDATED_PDP_LABEL_DESIGNATION)
            .pdpRecipientContact(UPDATED_PDP_RECIPIENT_CONTACT)
            .dateOfUseStart(UPDATED_DATE_OF_USE_START)
            .dateOfUseEnd(UPDATED_DATE_OF_USE_END)
            .pdpStatus(UPDATED_PDP_STATUS)
            .engagementStatus(UPDATED_ENGAGEMENT_STATUS)
            .serviceStatus(UPDATED_SERVICE_STATUS)
            .engagementServiceManagement(UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT)
            .moaStatus(UPDATED_MOA_STATUS)
            .uniqueMoaStatus(UPDATED_UNIQUE_MOA_STATUS)
            .paymentStatusManagement(UPDATED_PAYMENT_STATUS_MANAGEMENT)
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
        assertThat(testAddressLine.getAddressLineId()).isEqualTo(DEFAULT_ADDRESS_LINE_ID);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(DEFAULT_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPdpDestinationFlag()).isEqualTo(DEFAULT_PDP_DESTINATION_FLAG);
        assertThat(testAddressLine.getPdpDestinationIdentifier()).isEqualTo(DEFAULT_PDP_DESTINATION_IDENTIFIER);
        assertThat(testAddressLine.getPdpLabelDesignation()).isEqualTo(DEFAULT_PDP_LABEL_DESIGNATION);
        assertThat(testAddressLine.getPdpRecipientContact()).isEqualTo(DEFAULT_PDP_RECIPIENT_CONTACT);
        assertThat(testAddressLine.getDateOfUseStart()).isEqualTo(DEFAULT_DATE_OF_USE_START);
        assertThat(testAddressLine.getDateOfUseEnd()).isEqualTo(DEFAULT_DATE_OF_USE_END);
        assertThat(testAddressLine.getPdpStatus()).isEqualTo(DEFAULT_PDP_STATUS);
        assertThat(testAddressLine.getEngagementStatus()).isEqualTo(DEFAULT_ENGAGEMENT_STATUS);
        assertThat(testAddressLine.getServiceStatus()).isEqualTo(DEFAULT_SERVICE_STATUS);
        assertThat(testAddressLine.getEngagementServiceManagement()).isEqualTo(DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT);
        assertThat(testAddressLine.getMoaStatus()).isEqualTo(DEFAULT_MOA_STATUS);
        assertThat(testAddressLine.getUniqueMoaStatus()).isEqualTo(DEFAULT_UNIQUE_MOA_STATUS);
        assertThat(testAddressLine.getPaymentStatusManagement()).isEqualTo(DEFAULT_PAYMENT_STATUS_MANAGEMENT);
        assertThat(testAddressLine.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    @WithMockUser(authorities = { "ROLE_USER" })
    void createAddressLineNotAuthorized() throws Exception {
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
            .andExpect(status().isForbidden());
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
    void checkAddressLineIdIsRequired() throws Exception {
        int databaseSizeBeforeTest = addressLineRepository.findAll().size();
        // set the field null
        addressLine.setAddressLineId(null);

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
            .andExpect(jsonPath("$.[*].addressLineId").value(hasItem(DEFAULT_ADDRESS_LINE_ID)))
            .andExpect(jsonPath("$.[*].invoicingLineStatus").value(hasItem(DEFAULT_INVOICING_LINE_STATUS)))
            .andExpect(jsonPath("$.[*].pdpDestinationFlag").value(hasItem(DEFAULT_PDP_DESTINATION_FLAG.booleanValue())))
            .andExpect(jsonPath("$.[*].pdpDestinationIdentifier").value(hasItem(DEFAULT_PDP_DESTINATION_IDENTIFIER)))
            .andExpect(jsonPath("$.[*].pdpLabelDesignation").value(hasItem(DEFAULT_PDP_LABEL_DESIGNATION)))
            .andExpect(jsonPath("$.[*].pdpRecipientContact").value(hasItem(DEFAULT_PDP_RECIPIENT_CONTACT)))
            .andExpect(jsonPath("$.[*].dateOfUseStart").value(hasItem(DEFAULT_DATE_OF_USE_START.toString())))
            .andExpect(jsonPath("$.[*].dateOfUseEnd").value(hasItem(DEFAULT_DATE_OF_USE_END.toString())))
            .andExpect(jsonPath("$.[*].pdpStatus").value(hasItem(DEFAULT_PDP_STATUS)))
            .andExpect(jsonPath("$.[*].engagementStatus").value(hasItem(DEFAULT_ENGAGEMENT_STATUS.booleanValue())))
            .andExpect(jsonPath("$.[*].serviceStatus").value(hasItem(DEFAULT_SERVICE_STATUS.booleanValue())))
            .andExpect(jsonPath("$.[*].engagementServiceManagement").value(hasItem(DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].moaStatus").value(hasItem(DEFAULT_MOA_STATUS.toString())))
            .andExpect(jsonPath("$.[*].uniqueMoaStatus").value(hasItem(DEFAULT_UNIQUE_MOA_STATUS.booleanValue())))
            .andExpect(jsonPath("$.[*].paymentStatusManagement").value(hasItem(DEFAULT_PAYMENT_STATUS_MANAGEMENT.booleanValue())))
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
            .andExpect(jsonPath("$.addressLineId").value(DEFAULT_ADDRESS_LINE_ID))
            .andExpect(jsonPath("$.invoicingLineStatus").value(DEFAULT_INVOICING_LINE_STATUS))
            .andExpect(jsonPath("$.pdpDestinationFlag").value(DEFAULT_PDP_DESTINATION_FLAG.booleanValue()))
            .andExpect(jsonPath("$.pdpDestinationIdentifier").value(DEFAULT_PDP_DESTINATION_IDENTIFIER))
            .andExpect(jsonPath("$.pdpLabelDesignation").value(DEFAULT_PDP_LABEL_DESIGNATION))
            .andExpect(jsonPath("$.pdpRecipientContact").value(DEFAULT_PDP_RECIPIENT_CONTACT))
            .andExpect(jsonPath("$.dateOfUseStart").value(DEFAULT_DATE_OF_USE_START.toString()))
            .andExpect(jsonPath("$.dateOfUseEnd").value(DEFAULT_DATE_OF_USE_END.toString()))
            .andExpect(jsonPath("$.pdpStatus").value(DEFAULT_PDP_STATUS))
            .andExpect(jsonPath("$.engagementStatus").value(DEFAULT_ENGAGEMENT_STATUS.booleanValue()))
            .andExpect(jsonPath("$.serviceStatus").value(DEFAULT_SERVICE_STATUS.booleanValue()))
            .andExpect(jsonPath("$.engagementServiceManagement").value(DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT.booleanValue()))
            .andExpect(jsonPath("$.moaStatus").value(DEFAULT_MOA_STATUS.toString()))
            .andExpect(jsonPath("$.uniqueMoaStatus").value(DEFAULT_UNIQUE_MOA_STATUS.booleanValue()))
            .andExpect(jsonPath("$.paymentStatusManagement").value(DEFAULT_PAYMENT_STATUS_MANAGEMENT.booleanValue()))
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
    void getAllAddressLinesByAddressLineIdIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineId equals to DEFAULT_ADDRESS_LINE_ID
        defaultAddressLineShouldBeFound("addressLineId.equals=" + DEFAULT_ADDRESS_LINE_ID);

        // Get all the addressLineList where addressLineId equals to UPDATED_ADDRESS_LINE_ID
        defaultAddressLineShouldNotBeFound("addressLineId.equals=" + UPDATED_ADDRESS_LINE_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineIdIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineId in DEFAULT_ADDRESS_LINE_ID or UPDATED_ADDRESS_LINE_ID
        defaultAddressLineShouldBeFound("addressLineId.in=" + DEFAULT_ADDRESS_LINE_ID + "," + UPDATED_ADDRESS_LINE_ID);

        // Get all the addressLineList where addressLineId equals to UPDATED_ADDRESS_LINE_ID
        defaultAddressLineShouldNotBeFound("addressLineId.in=" + UPDATED_ADDRESS_LINE_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineId is not null
        defaultAddressLineShouldBeFound("addressLineId.specified=true");

        // Get all the addressLineList where addressLineId is null
        defaultAddressLineShouldNotBeFound("addressLineId.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineIdContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineId contains DEFAULT_ADDRESS_LINE_ID
        defaultAddressLineShouldBeFound("addressLineId.contains=" + DEFAULT_ADDRESS_LINE_ID);

        // Get all the addressLineList where addressLineId contains UPDATED_ADDRESS_LINE_ID
        defaultAddressLineShouldNotBeFound("addressLineId.contains=" + UPDATED_ADDRESS_LINE_ID);
    }

    @Test
    @Transactional
    void getAllAddressLinesByAddressLineIdNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where addressLineId does not contain DEFAULT_ADDRESS_LINE_ID
        defaultAddressLineShouldNotBeFound("addressLineId.doesNotContain=" + DEFAULT_ADDRESS_LINE_ID);

        // Get all the addressLineList where addressLineId does not contain UPDATED_ADDRESS_LINE_ID
        defaultAddressLineShouldBeFound("addressLineId.doesNotContain=" + UPDATED_ADDRESS_LINE_ID);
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
    void getAllAddressLinesByInvoicingLineStatusContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where invoicingLineStatus contains DEFAULT_INVOICING_LINE_STATUS
        defaultAddressLineShouldBeFound("invoicingLineStatus.contains=" + DEFAULT_INVOICING_LINE_STATUS);

        // Get all the addressLineList where invoicingLineStatus contains UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.contains=" + UPDATED_INVOICING_LINE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByInvoicingLineStatusNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where invoicingLineStatus does not contain DEFAULT_INVOICING_LINE_STATUS
        defaultAddressLineShouldNotBeFound("invoicingLineStatus.doesNotContain=" + DEFAULT_INVOICING_LINE_STATUS);

        // Get all the addressLineList where invoicingLineStatus does not contain UPDATED_INVOICING_LINE_STATUS
        defaultAddressLineShouldBeFound("invoicingLineStatus.doesNotContain=" + UPDATED_INVOICING_LINE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationFlagIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationFlag equals to DEFAULT_PDP_DESTINATION_FLAG
        defaultAddressLineShouldBeFound("pdpDestinationFlag.equals=" + DEFAULT_PDP_DESTINATION_FLAG);

        // Get all the addressLineList where pdpDestinationFlag equals to UPDATED_PDP_DESTINATION_FLAG
        defaultAddressLineShouldNotBeFound("pdpDestinationFlag.equals=" + UPDATED_PDP_DESTINATION_FLAG);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationFlagIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationFlag in DEFAULT_PDP_DESTINATION_FLAG or UPDATED_PDP_DESTINATION_FLAG
        defaultAddressLineShouldBeFound("pdpDestinationFlag.in=" + DEFAULT_PDP_DESTINATION_FLAG + "," + UPDATED_PDP_DESTINATION_FLAG);

        // Get all the addressLineList where pdpDestinationFlag equals to UPDATED_PDP_DESTINATION_FLAG
        defaultAddressLineShouldNotBeFound("pdpDestinationFlag.in=" + UPDATED_PDP_DESTINATION_FLAG);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationFlagIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationFlag is not null
        defaultAddressLineShouldBeFound("pdpDestinationFlag.specified=true");

        // Get all the addressLineList where pdpDestinationFlag is null
        defaultAddressLineShouldNotBeFound("pdpDestinationFlag.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationIdentifierIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationIdentifier equals to DEFAULT_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldBeFound("pdpDestinationIdentifier.equals=" + DEFAULT_PDP_DESTINATION_IDENTIFIER);

        // Get all the addressLineList where pdpDestinationIdentifier equals to UPDATED_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldNotBeFound("pdpDestinationIdentifier.equals=" + UPDATED_PDP_DESTINATION_IDENTIFIER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationIdentifierIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationIdentifier in DEFAULT_PDP_DESTINATION_IDENTIFIER or UPDATED_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldBeFound(
            "pdpDestinationIdentifier.in=" + DEFAULT_PDP_DESTINATION_IDENTIFIER + "," + UPDATED_PDP_DESTINATION_IDENTIFIER
        );

        // Get all the addressLineList where pdpDestinationIdentifier equals to UPDATED_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldNotBeFound("pdpDestinationIdentifier.in=" + UPDATED_PDP_DESTINATION_IDENTIFIER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationIdentifierIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationIdentifier is not null
        defaultAddressLineShouldBeFound("pdpDestinationIdentifier.specified=true");

        // Get all the addressLineList where pdpDestinationIdentifier is null
        defaultAddressLineShouldNotBeFound("pdpDestinationIdentifier.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationIdentifierContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationIdentifier contains DEFAULT_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldBeFound("pdpDestinationIdentifier.contains=" + DEFAULT_PDP_DESTINATION_IDENTIFIER);

        // Get all the addressLineList where pdpDestinationIdentifier contains UPDATED_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldNotBeFound("pdpDestinationIdentifier.contains=" + UPDATED_PDP_DESTINATION_IDENTIFIER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpDestinationIdentifierNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpDestinationIdentifier does not contain DEFAULT_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldNotBeFound("pdpDestinationIdentifier.doesNotContain=" + DEFAULT_PDP_DESTINATION_IDENTIFIER);

        // Get all the addressLineList where pdpDestinationIdentifier does not contain UPDATED_PDP_DESTINATION_IDENTIFIER
        defaultAddressLineShouldBeFound("pdpDestinationIdentifier.doesNotContain=" + UPDATED_PDP_DESTINATION_IDENTIFIER);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpLabelDesignationIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpLabelDesignation equals to DEFAULT_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldBeFound("pdpLabelDesignation.equals=" + DEFAULT_PDP_LABEL_DESIGNATION);

        // Get all the addressLineList where pdpLabelDesignation equals to UPDATED_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldNotBeFound("pdpLabelDesignation.equals=" + UPDATED_PDP_LABEL_DESIGNATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpLabelDesignationIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpLabelDesignation in DEFAULT_PDP_LABEL_DESIGNATION or UPDATED_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldBeFound("pdpLabelDesignation.in=" + DEFAULT_PDP_LABEL_DESIGNATION + "," + UPDATED_PDP_LABEL_DESIGNATION);

        // Get all the addressLineList where pdpLabelDesignation equals to UPDATED_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldNotBeFound("pdpLabelDesignation.in=" + UPDATED_PDP_LABEL_DESIGNATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpLabelDesignationIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpLabelDesignation is not null
        defaultAddressLineShouldBeFound("pdpLabelDesignation.specified=true");

        // Get all the addressLineList where pdpLabelDesignation is null
        defaultAddressLineShouldNotBeFound("pdpLabelDesignation.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpLabelDesignationContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpLabelDesignation contains DEFAULT_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldBeFound("pdpLabelDesignation.contains=" + DEFAULT_PDP_LABEL_DESIGNATION);

        // Get all the addressLineList where pdpLabelDesignation contains UPDATED_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldNotBeFound("pdpLabelDesignation.contains=" + UPDATED_PDP_LABEL_DESIGNATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpLabelDesignationNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpLabelDesignation does not contain DEFAULT_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldNotBeFound("pdpLabelDesignation.doesNotContain=" + DEFAULT_PDP_LABEL_DESIGNATION);

        // Get all the addressLineList where pdpLabelDesignation does not contain UPDATED_PDP_LABEL_DESIGNATION
        defaultAddressLineShouldBeFound("pdpLabelDesignation.doesNotContain=" + UPDATED_PDP_LABEL_DESIGNATION);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpRecipientContactIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpRecipientContact equals to DEFAULT_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldBeFound("pdpRecipientContact.equals=" + DEFAULT_PDP_RECIPIENT_CONTACT);

        // Get all the addressLineList where pdpRecipientContact equals to UPDATED_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldNotBeFound("pdpRecipientContact.equals=" + UPDATED_PDP_RECIPIENT_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpRecipientContactIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpRecipientContact in DEFAULT_PDP_RECIPIENT_CONTACT or UPDATED_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldBeFound("pdpRecipientContact.in=" + DEFAULT_PDP_RECIPIENT_CONTACT + "," + UPDATED_PDP_RECIPIENT_CONTACT);

        // Get all the addressLineList where pdpRecipientContact equals to UPDATED_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldNotBeFound("pdpRecipientContact.in=" + UPDATED_PDP_RECIPIENT_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpRecipientContactIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpRecipientContact is not null
        defaultAddressLineShouldBeFound("pdpRecipientContact.specified=true");

        // Get all the addressLineList where pdpRecipientContact is null
        defaultAddressLineShouldNotBeFound("pdpRecipientContact.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpRecipientContactContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpRecipientContact contains DEFAULT_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldBeFound("pdpRecipientContact.contains=" + DEFAULT_PDP_RECIPIENT_CONTACT);

        // Get all the addressLineList where pdpRecipientContact contains UPDATED_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldNotBeFound("pdpRecipientContact.contains=" + UPDATED_PDP_RECIPIENT_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpRecipientContactNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpRecipientContact does not contain DEFAULT_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldNotBeFound("pdpRecipientContact.doesNotContain=" + DEFAULT_PDP_RECIPIENT_CONTACT);

        // Get all the addressLineList where pdpRecipientContact does not contain UPDATED_PDP_RECIPIENT_CONTACT
        defaultAddressLineShouldBeFound("pdpRecipientContact.doesNotContain=" + UPDATED_PDP_RECIPIENT_CONTACT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByDateOfUseStartIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where dateOfUseStart equals to DEFAULT_DATE_OF_USE_START
        defaultAddressLineShouldBeFound("dateOfUseStart.equals=" + DEFAULT_DATE_OF_USE_START);

        // Get all the addressLineList where dateOfUseStart equals to UPDATED_DATE_OF_USE_START
        defaultAddressLineShouldNotBeFound("dateOfUseStart.equals=" + UPDATED_DATE_OF_USE_START);
    }

    @Test
    @Transactional
    void getAllAddressLinesByDateOfUseStartIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where dateOfUseStart in DEFAULT_DATE_OF_USE_START or UPDATED_DATE_OF_USE_START
        defaultAddressLineShouldBeFound("dateOfUseStart.in=" + DEFAULT_DATE_OF_USE_START + "," + UPDATED_DATE_OF_USE_START);

        // Get all the addressLineList where dateOfUseStart equals to UPDATED_DATE_OF_USE_START
        defaultAddressLineShouldNotBeFound("dateOfUseStart.in=" + UPDATED_DATE_OF_USE_START);
    }

    @Test
    @Transactional
    void getAllAddressLinesByDateOfUseStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where dateOfUseStart is not null
        defaultAddressLineShouldBeFound("dateOfUseStart.specified=true");

        // Get all the addressLineList where dateOfUseStart is null
        defaultAddressLineShouldNotBeFound("dateOfUseStart.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByDateOfUseEndIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where dateOfUseEnd equals to DEFAULT_DATE_OF_USE_END
        defaultAddressLineShouldBeFound("dateOfUseEnd.equals=" + DEFAULT_DATE_OF_USE_END);

        // Get all the addressLineList where dateOfUseEnd equals to UPDATED_DATE_OF_USE_END
        defaultAddressLineShouldNotBeFound("dateOfUseEnd.equals=" + UPDATED_DATE_OF_USE_END);
    }

    @Test
    @Transactional
    void getAllAddressLinesByDateOfUseEndIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where dateOfUseEnd in DEFAULT_DATE_OF_USE_END or UPDATED_DATE_OF_USE_END
        defaultAddressLineShouldBeFound("dateOfUseEnd.in=" + DEFAULT_DATE_OF_USE_END + "," + UPDATED_DATE_OF_USE_END);

        // Get all the addressLineList where dateOfUseEnd equals to UPDATED_DATE_OF_USE_END
        defaultAddressLineShouldNotBeFound("dateOfUseEnd.in=" + UPDATED_DATE_OF_USE_END);
    }

    @Test
    @Transactional
    void getAllAddressLinesByDateOfUseEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where dateOfUseEnd is not null
        defaultAddressLineShouldBeFound("dateOfUseEnd.specified=true");

        // Get all the addressLineList where dateOfUseEnd is null
        defaultAddressLineShouldNotBeFound("dateOfUseEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpStatus equals to DEFAULT_PDP_STATUS
        defaultAddressLineShouldBeFound("pdpStatus.equals=" + DEFAULT_PDP_STATUS);

        // Get all the addressLineList where pdpStatus equals to UPDATED_PDP_STATUS
        defaultAddressLineShouldNotBeFound("pdpStatus.equals=" + UPDATED_PDP_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpStatusIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpStatus in DEFAULT_PDP_STATUS or UPDATED_PDP_STATUS
        defaultAddressLineShouldBeFound("pdpStatus.in=" + DEFAULT_PDP_STATUS + "," + UPDATED_PDP_STATUS);

        // Get all the addressLineList where pdpStatus equals to UPDATED_PDP_STATUS
        defaultAddressLineShouldNotBeFound("pdpStatus.in=" + UPDATED_PDP_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpStatus is not null
        defaultAddressLineShouldBeFound("pdpStatus.specified=true");

        // Get all the addressLineList where pdpStatus is null
        defaultAddressLineShouldNotBeFound("pdpStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpStatusContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpStatus contains DEFAULT_PDP_STATUS
        defaultAddressLineShouldBeFound("pdpStatus.contains=" + DEFAULT_PDP_STATUS);

        // Get all the addressLineList where pdpStatus contains UPDATED_PDP_STATUS
        defaultAddressLineShouldNotBeFound("pdpStatus.contains=" + UPDATED_PDP_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPdpStatusNotContainsSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where pdpStatus does not contain DEFAULT_PDP_STATUS
        defaultAddressLineShouldNotBeFound("pdpStatus.doesNotContain=" + DEFAULT_PDP_STATUS);

        // Get all the addressLineList where pdpStatus does not contain UPDATED_PDP_STATUS
        defaultAddressLineShouldBeFound("pdpStatus.doesNotContain=" + UPDATED_PDP_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEngagementStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where engagementStatus equals to DEFAULT_ENGAGEMENT_STATUS
        defaultAddressLineShouldBeFound("engagementStatus.equals=" + DEFAULT_ENGAGEMENT_STATUS);

        // Get all the addressLineList where engagementStatus equals to UPDATED_ENGAGEMENT_STATUS
        defaultAddressLineShouldNotBeFound("engagementStatus.equals=" + UPDATED_ENGAGEMENT_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEngagementStatusIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where engagementStatus in DEFAULT_ENGAGEMENT_STATUS or UPDATED_ENGAGEMENT_STATUS
        defaultAddressLineShouldBeFound("engagementStatus.in=" + DEFAULT_ENGAGEMENT_STATUS + "," + UPDATED_ENGAGEMENT_STATUS);

        // Get all the addressLineList where engagementStatus equals to UPDATED_ENGAGEMENT_STATUS
        defaultAddressLineShouldNotBeFound("engagementStatus.in=" + UPDATED_ENGAGEMENT_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEngagementStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where engagementStatus is not null
        defaultAddressLineShouldBeFound("engagementStatus.specified=true");

        // Get all the addressLineList where engagementStatus is null
        defaultAddressLineShouldNotBeFound("engagementStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByServiceStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where serviceStatus equals to DEFAULT_SERVICE_STATUS
        defaultAddressLineShouldBeFound("serviceStatus.equals=" + DEFAULT_SERVICE_STATUS);

        // Get all the addressLineList where serviceStatus equals to UPDATED_SERVICE_STATUS
        defaultAddressLineShouldNotBeFound("serviceStatus.equals=" + UPDATED_SERVICE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByServiceStatusIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where serviceStatus in DEFAULT_SERVICE_STATUS or UPDATED_SERVICE_STATUS
        defaultAddressLineShouldBeFound("serviceStatus.in=" + DEFAULT_SERVICE_STATUS + "," + UPDATED_SERVICE_STATUS);

        // Get all the addressLineList where serviceStatus equals to UPDATED_SERVICE_STATUS
        defaultAddressLineShouldNotBeFound("serviceStatus.in=" + UPDATED_SERVICE_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByServiceStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where serviceStatus is not null
        defaultAddressLineShouldBeFound("serviceStatus.specified=true");

        // Get all the addressLineList where serviceStatus is null
        defaultAddressLineShouldNotBeFound("serviceStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByEngagementServiceManagementIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where engagementServiceManagement equals to DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT
        defaultAddressLineShouldBeFound("engagementServiceManagement.equals=" + DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT);

        // Get all the addressLineList where engagementServiceManagement equals to UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT
        defaultAddressLineShouldNotBeFound("engagementServiceManagement.equals=" + UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEngagementServiceManagementIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where engagementServiceManagement in DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT or UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT
        defaultAddressLineShouldBeFound(
            "engagementServiceManagement.in=" + DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT + "," + UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT
        );

        // Get all the addressLineList where engagementServiceManagement equals to UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT
        defaultAddressLineShouldNotBeFound("engagementServiceManagement.in=" + UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByEngagementServiceManagementIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where engagementServiceManagement is not null
        defaultAddressLineShouldBeFound("engagementServiceManagement.specified=true");

        // Get all the addressLineList where engagementServiceManagement is null
        defaultAddressLineShouldNotBeFound("engagementServiceManagement.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moaStatus equals to DEFAULT_MOA_STATUS
        defaultAddressLineShouldBeFound("moaStatus.equals=" + DEFAULT_MOA_STATUS);

        // Get all the addressLineList where moaStatus equals to UPDATED_MOA_STATUS
        defaultAddressLineShouldNotBeFound("moaStatus.equals=" + UPDATED_MOA_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaStatusIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moaStatus in DEFAULT_MOA_STATUS or UPDATED_MOA_STATUS
        defaultAddressLineShouldBeFound("moaStatus.in=" + DEFAULT_MOA_STATUS + "," + UPDATED_MOA_STATUS);

        // Get all the addressLineList where moaStatus equals to UPDATED_MOA_STATUS
        defaultAddressLineShouldNotBeFound("moaStatus.in=" + UPDATED_MOA_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByMoaStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where moaStatus is not null
        defaultAddressLineShouldBeFound("moaStatus.specified=true");

        // Get all the addressLineList where moaStatus is null
        defaultAddressLineShouldNotBeFound("moaStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByUniqueMoaStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where uniqueMoaStatus equals to DEFAULT_UNIQUE_MOA_STATUS
        defaultAddressLineShouldBeFound("uniqueMoaStatus.equals=" + DEFAULT_UNIQUE_MOA_STATUS);

        // Get all the addressLineList where uniqueMoaStatus equals to UPDATED_UNIQUE_MOA_STATUS
        defaultAddressLineShouldNotBeFound("uniqueMoaStatus.equals=" + UPDATED_UNIQUE_MOA_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByUniqueMoaStatusIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where uniqueMoaStatus in DEFAULT_UNIQUE_MOA_STATUS or UPDATED_UNIQUE_MOA_STATUS
        defaultAddressLineShouldBeFound("uniqueMoaStatus.in=" + DEFAULT_UNIQUE_MOA_STATUS + "," + UPDATED_UNIQUE_MOA_STATUS);

        // Get all the addressLineList where uniqueMoaStatus equals to UPDATED_UNIQUE_MOA_STATUS
        defaultAddressLineShouldNotBeFound("uniqueMoaStatus.in=" + UPDATED_UNIQUE_MOA_STATUS);
    }

    @Test
    @Transactional
    void getAllAddressLinesByUniqueMoaStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where uniqueMoaStatus is not null
        defaultAddressLineShouldBeFound("uniqueMoaStatus.specified=true");

        // Get all the addressLineList where uniqueMoaStatus is null
        defaultAddressLineShouldNotBeFound("uniqueMoaStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAddressLinesByPaymentStatusManagementIsEqualToSomething() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where paymentStatusManagement equals to DEFAULT_PAYMENT_STATUS_MANAGEMENT
        defaultAddressLineShouldBeFound("paymentStatusManagement.equals=" + DEFAULT_PAYMENT_STATUS_MANAGEMENT);

        // Get all the addressLineList where paymentStatusManagement equals to UPDATED_PAYMENT_STATUS_MANAGEMENT
        defaultAddressLineShouldNotBeFound("paymentStatusManagement.equals=" + UPDATED_PAYMENT_STATUS_MANAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPaymentStatusManagementIsInShouldWork() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where paymentStatusManagement in DEFAULT_PAYMENT_STATUS_MANAGEMENT or UPDATED_PAYMENT_STATUS_MANAGEMENT
        defaultAddressLineShouldBeFound(
            "paymentStatusManagement.in=" + DEFAULT_PAYMENT_STATUS_MANAGEMENT + "," + UPDATED_PAYMENT_STATUS_MANAGEMENT
        );

        // Get all the addressLineList where paymentStatusManagement equals to UPDATED_PAYMENT_STATUS_MANAGEMENT
        defaultAddressLineShouldNotBeFound("paymentStatusManagement.in=" + UPDATED_PAYMENT_STATUS_MANAGEMENT);
    }

    @Test
    @Transactional
    void getAllAddressLinesByPaymentStatusManagementIsNullOrNotNull() throws Exception {
        // Initialize the database
        addressLineRepository.saveAndFlush(addressLine);

        // Get all the addressLineList where paymentStatusManagement is not null
        defaultAddressLineShouldBeFound("paymentStatusManagement.specified=true");

        // Get all the addressLineList where paymentStatusManagement is null
        defaultAddressLineShouldNotBeFound("paymentStatusManagement.specified=false");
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
            .andExpect(jsonPath("$.[*].addressLineId").value(hasItem(DEFAULT_ADDRESS_LINE_ID)))
            .andExpect(jsonPath("$.[*].invoicingLineStatus").value(hasItem(DEFAULT_INVOICING_LINE_STATUS)))
            .andExpect(jsonPath("$.[*].pdpDestinationFlag").value(hasItem(DEFAULT_PDP_DESTINATION_FLAG.booleanValue())))
            .andExpect(jsonPath("$.[*].pdpDestinationIdentifier").value(hasItem(DEFAULT_PDP_DESTINATION_IDENTIFIER)))
            .andExpect(jsonPath("$.[*].pdpLabelDesignation").value(hasItem(DEFAULT_PDP_LABEL_DESIGNATION)))
            .andExpect(jsonPath("$.[*].pdpRecipientContact").value(hasItem(DEFAULT_PDP_RECIPIENT_CONTACT)))
            .andExpect(jsonPath("$.[*].dateOfUseStart").value(hasItem(DEFAULT_DATE_OF_USE_START.toString())))
            .andExpect(jsonPath("$.[*].dateOfUseEnd").value(hasItem(DEFAULT_DATE_OF_USE_END.toString())))
            .andExpect(jsonPath("$.[*].pdpStatus").value(hasItem(DEFAULT_PDP_STATUS)))
            .andExpect(jsonPath("$.[*].engagementStatus").value(hasItem(DEFAULT_ENGAGEMENT_STATUS.booleanValue())))
            .andExpect(jsonPath("$.[*].serviceStatus").value(hasItem(DEFAULT_SERVICE_STATUS.booleanValue())))
            .andExpect(jsonPath("$.[*].engagementServiceManagement").value(hasItem(DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].moaStatus").value(hasItem(DEFAULT_MOA_STATUS.toString())))
            .andExpect(jsonPath("$.[*].uniqueMoaStatus").value(hasItem(DEFAULT_UNIQUE_MOA_STATUS.booleanValue())))
            .andExpect(jsonPath("$.[*].paymentStatusManagement").value(hasItem(DEFAULT_PAYMENT_STATUS_MANAGEMENT.booleanValue())))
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
            .addressLineId(UPDATED_ADDRESS_LINE_ID)
            .invoicingLineStatus(UPDATED_INVOICING_LINE_STATUS)
            .pdpDestinationFlag(UPDATED_PDP_DESTINATION_FLAG)
            .pdpDestinationIdentifier(UPDATED_PDP_DESTINATION_IDENTIFIER)
            .pdpLabelDesignation(UPDATED_PDP_LABEL_DESIGNATION)
            .pdpRecipientContact(UPDATED_PDP_RECIPIENT_CONTACT)
            .dateOfUseStart(UPDATED_DATE_OF_USE_START)
            .dateOfUseEnd(UPDATED_DATE_OF_USE_END)
            .pdpStatus(UPDATED_PDP_STATUS)
            .engagementStatus(UPDATED_ENGAGEMENT_STATUS)
            .serviceStatus(UPDATED_SERVICE_STATUS)
            .engagementServiceManagement(UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT)
            .moaStatus(UPDATED_MOA_STATUS)
            .uniqueMoaStatus(UPDATED_UNIQUE_MOA_STATUS)
            .paymentStatusManagement(UPDATED_PAYMENT_STATUS_MANAGEMENT)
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
        assertThat(testAddressLine.getAddressLineId()).isEqualTo(UPDATED_ADDRESS_LINE_ID);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(UPDATED_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPdpDestinationFlag()).isEqualTo(UPDATED_PDP_DESTINATION_FLAG);
        assertThat(testAddressLine.getPdpDestinationIdentifier()).isEqualTo(UPDATED_PDP_DESTINATION_IDENTIFIER);
        assertThat(testAddressLine.getPdpLabelDesignation()).isEqualTo(UPDATED_PDP_LABEL_DESIGNATION);
        assertThat(testAddressLine.getPdpRecipientContact()).isEqualTo(UPDATED_PDP_RECIPIENT_CONTACT);
        assertThat(testAddressLine.getDateOfUseStart()).isEqualTo(UPDATED_DATE_OF_USE_START);
        assertThat(testAddressLine.getDateOfUseEnd()).isEqualTo(UPDATED_DATE_OF_USE_END);
        assertThat(testAddressLine.getPdpStatus()).isEqualTo(UPDATED_PDP_STATUS);
        assertThat(testAddressLine.getEngagementStatus()).isEqualTo(UPDATED_ENGAGEMENT_STATUS);
        assertThat(testAddressLine.getServiceStatus()).isEqualTo(UPDATED_SERVICE_STATUS);
        assertThat(testAddressLine.getEngagementServiceManagement()).isEqualTo(UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT);
        assertThat(testAddressLine.getMoaStatus()).isEqualTo(UPDATED_MOA_STATUS);
        assertThat(testAddressLine.getUniqueMoaStatus()).isEqualTo(UPDATED_UNIQUE_MOA_STATUS);
        assertThat(testAddressLine.getPaymentStatusManagement()).isEqualTo(UPDATED_PAYMENT_STATUS_MANAGEMENT);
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
            .addressLineId(UPDATED_ADDRESS_LINE_ID)
            .pdpDestinationFlag(UPDATED_PDP_DESTINATION_FLAG)
            .dateOfUseStart(UPDATED_DATE_OF_USE_START)
            .dateOfUseEnd(UPDATED_DATE_OF_USE_END)
            .engagementStatus(UPDATED_ENGAGEMENT_STATUS)
            .moaStatus(UPDATED_MOA_STATUS)
            .uniqueMoaStatus(UPDATED_UNIQUE_MOA_STATUS)
            .paymentStatusManagement(UPDATED_PAYMENT_STATUS_MANAGEMENT);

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
        assertThat(testAddressLine.getAddressLineId()).isEqualTo(UPDATED_ADDRESS_LINE_ID);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(DEFAULT_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPdpDestinationFlag()).isEqualTo(UPDATED_PDP_DESTINATION_FLAG);
        assertThat(testAddressLine.getPdpDestinationIdentifier()).isEqualTo(DEFAULT_PDP_DESTINATION_IDENTIFIER);
        assertThat(testAddressLine.getPdpLabelDesignation()).isEqualTo(DEFAULT_PDP_LABEL_DESIGNATION);
        assertThat(testAddressLine.getPdpRecipientContact()).isEqualTo(DEFAULT_PDP_RECIPIENT_CONTACT);
        assertThat(testAddressLine.getDateOfUseStart()).isEqualTo(UPDATED_DATE_OF_USE_START);
        assertThat(testAddressLine.getDateOfUseEnd()).isEqualTo(UPDATED_DATE_OF_USE_END);
        assertThat(testAddressLine.getPdpStatus()).isEqualTo(DEFAULT_PDP_STATUS);
        assertThat(testAddressLine.getEngagementStatus()).isEqualTo(UPDATED_ENGAGEMENT_STATUS);
        assertThat(testAddressLine.getServiceStatus()).isEqualTo(DEFAULT_SERVICE_STATUS);
        assertThat(testAddressLine.getEngagementServiceManagement()).isEqualTo(DEFAULT_ENGAGEMENT_SERVICE_MANAGEMENT);
        assertThat(testAddressLine.getMoaStatus()).isEqualTo(UPDATED_MOA_STATUS);
        assertThat(testAddressLine.getUniqueMoaStatus()).isEqualTo(UPDATED_UNIQUE_MOA_STATUS);
        assertThat(testAddressLine.getPaymentStatusManagement()).isEqualTo(UPDATED_PAYMENT_STATUS_MANAGEMENT);
        assertThat(testAddressLine.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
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
            .addressLineId(UPDATED_ADDRESS_LINE_ID)
            .invoicingLineStatus(UPDATED_INVOICING_LINE_STATUS)
            .pdpDestinationFlag(UPDATED_PDP_DESTINATION_FLAG)
            .pdpDestinationIdentifier(UPDATED_PDP_DESTINATION_IDENTIFIER)
            .pdpLabelDesignation(UPDATED_PDP_LABEL_DESIGNATION)
            .pdpRecipientContact(UPDATED_PDP_RECIPIENT_CONTACT)
            .dateOfUseStart(UPDATED_DATE_OF_USE_START)
            .dateOfUseEnd(UPDATED_DATE_OF_USE_END)
            .pdpStatus(UPDATED_PDP_STATUS)
            .engagementStatus(UPDATED_ENGAGEMENT_STATUS)
            .serviceStatus(UPDATED_SERVICE_STATUS)
            .engagementServiceManagement(UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT)
            .moaStatus(UPDATED_MOA_STATUS)
            .uniqueMoaStatus(UPDATED_UNIQUE_MOA_STATUS)
            .paymentStatusManagement(UPDATED_PAYMENT_STATUS_MANAGEMENT)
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
        assertThat(testAddressLine.getAddressLineId()).isEqualTo(UPDATED_ADDRESS_LINE_ID);
        assertThat(testAddressLine.getInvoicingLineStatus()).isEqualTo(UPDATED_INVOICING_LINE_STATUS);
        assertThat(testAddressLine.getPdpDestinationFlag()).isEqualTo(UPDATED_PDP_DESTINATION_FLAG);
        assertThat(testAddressLine.getPdpDestinationIdentifier()).isEqualTo(UPDATED_PDP_DESTINATION_IDENTIFIER);
        assertThat(testAddressLine.getPdpLabelDesignation()).isEqualTo(UPDATED_PDP_LABEL_DESIGNATION);
        assertThat(testAddressLine.getPdpRecipientContact()).isEqualTo(UPDATED_PDP_RECIPIENT_CONTACT);
        assertThat(testAddressLine.getDateOfUseStart()).isEqualTo(UPDATED_DATE_OF_USE_START);
        assertThat(testAddressLine.getDateOfUseEnd()).isEqualTo(UPDATED_DATE_OF_USE_END);
        assertThat(testAddressLine.getPdpStatus()).isEqualTo(UPDATED_PDP_STATUS);
        assertThat(testAddressLine.getEngagementStatus()).isEqualTo(UPDATED_ENGAGEMENT_STATUS);
        assertThat(testAddressLine.getServiceStatus()).isEqualTo(UPDATED_SERVICE_STATUS);
        assertThat(testAddressLine.getEngagementServiceManagement()).isEqualTo(UPDATED_ENGAGEMENT_SERVICE_MANAGEMENT);
        assertThat(testAddressLine.getMoaStatus()).isEqualTo(UPDATED_MOA_STATUS);
        assertThat(testAddressLine.getUniqueMoaStatus()).isEqualTo(UPDATED_UNIQUE_MOA_STATUS);
        assertThat(testAddressLine.getPaymentStatusManagement()).isEqualTo(UPDATED_PAYMENT_STATUS_MANAGEMENT);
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
