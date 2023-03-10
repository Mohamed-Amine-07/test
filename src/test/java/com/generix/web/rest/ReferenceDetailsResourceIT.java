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
import com.generix.domain.enumeration.FlagDestinationPdp;
import com.generix.domain.enumeration.Statut;
import com.generix.repository.ReferenceDetailsRepository;
import com.generix.service.criteria.ReferenceDetailsCriteria;
import com.generix.service.dto.ReferenceDetailsDTO;
import com.generix.service.mapper.ReferenceDetailsMapper;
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
 * Integration tests for the {@link ReferenceDetailsResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ReferenceDetailsResourceIT {

    private static final String DEFAULT_STATUT_LIGNE_FACTURATION = "AAAAAAA";
    private static final String UPDATED_STATUT_LIGNE_FACTURATION = "BBBBBBB";

    private static final FlagDestinationPdp DEFAULT_FLAG_DESTINATION_PDP = FlagDestinationPdp.PFP;
    private static final FlagDestinationPdp UPDATED_FLAG_DESTINATION_PDP = FlagDestinationPdp.PDP;

    private static final String DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP = "AAAAAAAAAA";
    private static final String UPDATED_IDENTIFIANT_DESTINATAIRE_PDP = "BBBBBBBBBB";

    private static final String DEFAULT_DESIGNATION_LIBELLE_PDP = "AAAAAAAAAA";
    private static final String UPDATED_DESIGNATION_LIBELLE_PDP = "BBBBBBBBBB";

    private static final String DEFAULT_CONTACT_DESTINATAIRE_PDP = "AAAAAAAAAA";
    private static final String UPDATED_CONTACT_DESTINATAIRE_PDP = "BBBBBBBBBB";

    private static final Instant DEFAULT_DATE_DEBUT_UTILISATION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_DEBUT_UTILISATION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_FIN_UTILISATION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_FIN_UTILISATION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Statut DEFAULT_STATUT_PDP = Statut.ACTIF;
    private static final Statut UPDATED_STATUT_PDP = Statut.INACTIF;

    private static final Boolean DEFAULT_STATUT_ENGAGEMENT = false;
    private static final Boolean UPDATED_STATUT_ENGAGEMENT = true;

    private static final Boolean DEFAULT_STATUT_SERVICE = false;
    private static final Boolean UPDATED_STATUT_SERVICE = true;

    private static final Boolean DEFAULT_GESTION_ENGAGEMENT_SERVICE = false;
    private static final Boolean UPDATED_GESTION_ENGAGEMENT_SERVICE = true;

    private static final Boolean DEFAULT_STATUT_MOA = false;
    private static final Boolean UPDATED_STATUT_MOA = true;

    private static final Boolean DEFAULT_STATUT_MOA_UNIQUE = false;
    private static final Boolean UPDATED_STATUT_MOA_UNIQUE = true;

    private static final Boolean DEFAULT_GETSION_STATUT_MISE_PAIEMENT = false;
    private static final Boolean UPDATED_GETSION_STATUT_MISE_PAIEMENT = true;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/reference-details";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ReferenceDetailsRepository referenceDetailsRepository;

    @Autowired
    private ReferenceDetailsMapper referenceDetailsMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReferenceDetailsMockMvc;

    private ReferenceDetails referenceDetails;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReferenceDetails createEntity(EntityManager em) {
        ReferenceDetails referenceDetails = new ReferenceDetails()
            .statutLigneFacturation(DEFAULT_STATUT_LIGNE_FACTURATION)
            .flagDestinationPdp(DEFAULT_FLAG_DESTINATION_PDP)
            .identifiantDestinatairePdp(DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP)
            .designationLibellePdp(DEFAULT_DESIGNATION_LIBELLE_PDP)
            .contactDestinatairePdp(DEFAULT_CONTACT_DESTINATAIRE_PDP)
            .dateDebutUtilisation(DEFAULT_DATE_DEBUT_UTILISATION)
            .dateFinUtilisation(DEFAULT_DATE_FIN_UTILISATION)
            .statutPdp(DEFAULT_STATUT_PDP)
            .statutEngagement(DEFAULT_STATUT_ENGAGEMENT)
            .statutService(DEFAULT_STATUT_SERVICE)
            .gestionEngagementService(DEFAULT_GESTION_ENGAGEMENT_SERVICE)
            .statutMoa(DEFAULT_STATUT_MOA)
            .statutMoaUnique(DEFAULT_STATUT_MOA_UNIQUE)
            .getsionStatutMisePaiement(DEFAULT_GETSION_STATUT_MISE_PAIEMENT)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return referenceDetails;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReferenceDetails createUpdatedEntity(EntityManager em) {
        ReferenceDetails referenceDetails = new ReferenceDetails()
            .statutLigneFacturation(UPDATED_STATUT_LIGNE_FACTURATION)
            .flagDestinationPdp(UPDATED_FLAG_DESTINATION_PDP)
            .identifiantDestinatairePdp(UPDATED_IDENTIFIANT_DESTINATAIRE_PDP)
            .designationLibellePdp(UPDATED_DESIGNATION_LIBELLE_PDP)
            .contactDestinatairePdp(UPDATED_CONTACT_DESTINATAIRE_PDP)
            .dateDebutUtilisation(UPDATED_DATE_DEBUT_UTILISATION)
            .dateFinUtilisation(UPDATED_DATE_FIN_UTILISATION)
            .statutPdp(UPDATED_STATUT_PDP)
            .statutEngagement(UPDATED_STATUT_ENGAGEMENT)
            .statutService(UPDATED_STATUT_SERVICE)
            .gestionEngagementService(UPDATED_GESTION_ENGAGEMENT_SERVICE)
            .statutMoa(UPDATED_STATUT_MOA)
            .statutMoaUnique(UPDATED_STATUT_MOA_UNIQUE)
            .getsionStatutMisePaiement(UPDATED_GETSION_STATUT_MISE_PAIEMENT)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        return referenceDetails;
    }

    @BeforeEach
    public void initTest() {
        referenceDetails = createEntity(em);
    }

    @Test
    @Transactional
    void createReferenceDetails() throws Exception {
        int databaseSizeBeforeCreate = referenceDetailsRepository.findAll().size();
        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);
        restReferenceDetailsMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isCreated());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeCreate + 1);
        ReferenceDetails testReferenceDetails = referenceDetailsList.get(referenceDetailsList.size() - 1);
        assertThat(testReferenceDetails.getStatutLigneFacturation()).isEqualTo(DEFAULT_STATUT_LIGNE_FACTURATION);
        assertThat(testReferenceDetails.getFlagDestinationPdp()).isEqualTo(DEFAULT_FLAG_DESTINATION_PDP);
        assertThat(testReferenceDetails.getIdentifiantDestinatairePdp()).isEqualTo(DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDesignationLibellePdp()).isEqualTo(DEFAULT_DESIGNATION_LIBELLE_PDP);
        assertThat(testReferenceDetails.getContactDestinatairePdp()).isEqualTo(DEFAULT_CONTACT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDateDebutUtilisation()).isEqualTo(DEFAULT_DATE_DEBUT_UTILISATION);
        assertThat(testReferenceDetails.getDateFinUtilisation()).isEqualTo(DEFAULT_DATE_FIN_UTILISATION);
        assertThat(testReferenceDetails.getStatutPdp()).isEqualTo(DEFAULT_STATUT_PDP);
        assertThat(testReferenceDetails.getStatutEngagement()).isEqualTo(DEFAULT_STATUT_ENGAGEMENT);
        assertThat(testReferenceDetails.getStatutService()).isEqualTo(DEFAULT_STATUT_SERVICE);
        assertThat(testReferenceDetails.getGestionEngagementService()).isEqualTo(DEFAULT_GESTION_ENGAGEMENT_SERVICE);
        assertThat(testReferenceDetails.getStatutMoa()).isEqualTo(DEFAULT_STATUT_MOA);
        assertThat(testReferenceDetails.getStatutMoaUnique()).isEqualTo(DEFAULT_STATUT_MOA_UNIQUE);
        assertThat(testReferenceDetails.getGetsionStatutMisePaiement()).isEqualTo(DEFAULT_GETSION_STATUT_MISE_PAIEMENT);
        assertThat(testReferenceDetails.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void createReferenceDetailsWithExistingId() throws Exception {
        // Create the ReferenceDetails with an existing ID
        referenceDetails.setId(1L);
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        int databaseSizeBeforeCreate = referenceDetailsRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReferenceDetailsMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStatutLigneFacturationIsRequired() throws Exception {
        int databaseSizeBeforeTest = referenceDetailsRepository.findAll().size();
        // set the field null
        referenceDetails.setStatutLigneFacturation(null);

        // Create the ReferenceDetails, which fails.
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        restReferenceDetailsMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isBadRequest());

        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllReferenceDetails() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList
        restReferenceDetailsMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(referenceDetails.getId().intValue())))
            .andExpect(jsonPath("$.[*].statutLigneFacturation").value(hasItem(DEFAULT_STATUT_LIGNE_FACTURATION)))
            .andExpect(jsonPath("$.[*].flagDestinationPdp").value(hasItem(DEFAULT_FLAG_DESTINATION_PDP.toString())))
            .andExpect(jsonPath("$.[*].identifiantDestinatairePdp").value(hasItem(DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP)))
            .andExpect(jsonPath("$.[*].designationLibellePdp").value(hasItem(DEFAULT_DESIGNATION_LIBELLE_PDP)))
            .andExpect(jsonPath("$.[*].contactDestinatairePdp").value(hasItem(DEFAULT_CONTACT_DESTINATAIRE_PDP)))
            .andExpect(jsonPath("$.[*].dateDebutUtilisation").value(hasItem(DEFAULT_DATE_DEBUT_UTILISATION.toString())))
            .andExpect(jsonPath("$.[*].dateFinUtilisation").value(hasItem(DEFAULT_DATE_FIN_UTILISATION.toString())))
            .andExpect(jsonPath("$.[*].statutPdp").value(hasItem(DEFAULT_STATUT_PDP.toString())))
            .andExpect(jsonPath("$.[*].statutEngagement").value(hasItem(DEFAULT_STATUT_ENGAGEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].statutService").value(hasItem(DEFAULT_STATUT_SERVICE.booleanValue())))
            .andExpect(jsonPath("$.[*].gestionEngagementService").value(hasItem(DEFAULT_GESTION_ENGAGEMENT_SERVICE.booleanValue())))
            .andExpect(jsonPath("$.[*].statutMoa").value(hasItem(DEFAULT_STATUT_MOA.booleanValue())))
            .andExpect(jsonPath("$.[*].statutMoaUnique").value(hasItem(DEFAULT_STATUT_MOA_UNIQUE.booleanValue())))
            .andExpect(jsonPath("$.[*].getsionStatutMisePaiement").value(hasItem(DEFAULT_GETSION_STATUT_MISE_PAIEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));
    }

    @Test
    @Transactional
    void getReferenceDetails() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get the referenceDetails
        restReferenceDetailsMockMvc
            .perform(get(ENTITY_API_URL_ID, referenceDetails.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(referenceDetails.getId().intValue()))
            .andExpect(jsonPath("$.statutLigneFacturation").value(DEFAULT_STATUT_LIGNE_FACTURATION))
            .andExpect(jsonPath("$.flagDestinationPdp").value(DEFAULT_FLAG_DESTINATION_PDP.toString()))
            .andExpect(jsonPath("$.identifiantDestinatairePdp").value(DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP))
            .andExpect(jsonPath("$.designationLibellePdp").value(DEFAULT_DESIGNATION_LIBELLE_PDP))
            .andExpect(jsonPath("$.contactDestinatairePdp").value(DEFAULT_CONTACT_DESTINATAIRE_PDP))
            .andExpect(jsonPath("$.dateDebutUtilisation").value(DEFAULT_DATE_DEBUT_UTILISATION.toString()))
            .andExpect(jsonPath("$.dateFinUtilisation").value(DEFAULT_DATE_FIN_UTILISATION.toString()))
            .andExpect(jsonPath("$.statutPdp").value(DEFAULT_STATUT_PDP.toString()))
            .andExpect(jsonPath("$.statutEngagement").value(DEFAULT_STATUT_ENGAGEMENT.booleanValue()))
            .andExpect(jsonPath("$.statutService").value(DEFAULT_STATUT_SERVICE.booleanValue()))
            .andExpect(jsonPath("$.gestionEngagementService").value(DEFAULT_GESTION_ENGAGEMENT_SERVICE.booleanValue()))
            .andExpect(jsonPath("$.statutMoa").value(DEFAULT_STATUT_MOA.booleanValue()))
            .andExpect(jsonPath("$.statutMoaUnique").value(DEFAULT_STATUT_MOA_UNIQUE.booleanValue()))
            .andExpect(jsonPath("$.getsionStatutMisePaiement").value(DEFAULT_GETSION_STATUT_MISE_PAIEMENT.booleanValue()))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()));
    }

    @Test
    @Transactional
    void getReferenceDetailsByIdFiltering() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        Long id = referenceDetails.getId();

        defaultReferenceDetailsShouldBeFound("id.equals=" + id);
        defaultReferenceDetailsShouldNotBeFound("id.notEquals=" + id);

        defaultReferenceDetailsShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultReferenceDetailsShouldNotBeFound("id.greaterThan=" + id);

        defaultReferenceDetailsShouldBeFound("id.lessThanOrEqual=" + id);
        defaultReferenceDetailsShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutLigneFacturationIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutLigneFacturation equals to DEFAULT_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldBeFound("statutLigneFacturation.equals=" + DEFAULT_STATUT_LIGNE_FACTURATION);

        // Get all the referenceDetailsList where statutLigneFacturation equals to UPDATED_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldNotBeFound("statutLigneFacturation.equals=" + UPDATED_STATUT_LIGNE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutLigneFacturationIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutLigneFacturation in DEFAULT_STATUT_LIGNE_FACTURATION or UPDATED_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldBeFound(
            "statutLigneFacturation.in=" + DEFAULT_STATUT_LIGNE_FACTURATION + "," + UPDATED_STATUT_LIGNE_FACTURATION
        );

        // Get all the referenceDetailsList where statutLigneFacturation equals to UPDATED_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldNotBeFound("statutLigneFacturation.in=" + UPDATED_STATUT_LIGNE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutLigneFacturationIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutLigneFacturation is not null
        defaultReferenceDetailsShouldBeFound("statutLigneFacturation.specified=true");

        // Get all the referenceDetailsList where statutLigneFacturation is null
        defaultReferenceDetailsShouldNotBeFound("statutLigneFacturation.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutLigneFacturationContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutLigneFacturation contains DEFAULT_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldBeFound("statutLigneFacturation.contains=" + DEFAULT_STATUT_LIGNE_FACTURATION);

        // Get all the referenceDetailsList where statutLigneFacturation contains UPDATED_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldNotBeFound("statutLigneFacturation.contains=" + UPDATED_STATUT_LIGNE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutLigneFacturationNotContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutLigneFacturation does not contain DEFAULT_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldNotBeFound("statutLigneFacturation.doesNotContain=" + DEFAULT_STATUT_LIGNE_FACTURATION);

        // Get all the referenceDetailsList where statutLigneFacturation does not contain UPDATED_STATUT_LIGNE_FACTURATION
        defaultReferenceDetailsShouldBeFound("statutLigneFacturation.doesNotContain=" + UPDATED_STATUT_LIGNE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByFlagDestinationPdpIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where flagDestinationPdp equals to DEFAULT_FLAG_DESTINATION_PDP
        defaultReferenceDetailsShouldBeFound("flagDestinationPdp.equals=" + DEFAULT_FLAG_DESTINATION_PDP);

        // Get all the referenceDetailsList where flagDestinationPdp equals to UPDATED_FLAG_DESTINATION_PDP
        defaultReferenceDetailsShouldNotBeFound("flagDestinationPdp.equals=" + UPDATED_FLAG_DESTINATION_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByFlagDestinationPdpIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where flagDestinationPdp in DEFAULT_FLAG_DESTINATION_PDP or UPDATED_FLAG_DESTINATION_PDP
        defaultReferenceDetailsShouldBeFound("flagDestinationPdp.in=" + DEFAULT_FLAG_DESTINATION_PDP + "," + UPDATED_FLAG_DESTINATION_PDP);

        // Get all the referenceDetailsList where flagDestinationPdp equals to UPDATED_FLAG_DESTINATION_PDP
        defaultReferenceDetailsShouldNotBeFound("flagDestinationPdp.in=" + UPDATED_FLAG_DESTINATION_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByFlagDestinationPdpIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where flagDestinationPdp is not null
        defaultReferenceDetailsShouldBeFound("flagDestinationPdp.specified=true");

        // Get all the referenceDetailsList where flagDestinationPdp is null
        defaultReferenceDetailsShouldNotBeFound("flagDestinationPdp.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByIdentifiantDestinatairePdpIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where identifiantDestinatairePdp equals to DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound("identifiantDestinatairePdp.equals=" + DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP);

        // Get all the referenceDetailsList where identifiantDestinatairePdp equals to UPDATED_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("identifiantDestinatairePdp.equals=" + UPDATED_IDENTIFIANT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByIdentifiantDestinatairePdpIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where identifiantDestinatairePdp in DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP or UPDATED_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound(
            "identifiantDestinatairePdp.in=" + DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP + "," + UPDATED_IDENTIFIANT_DESTINATAIRE_PDP
        );

        // Get all the referenceDetailsList where identifiantDestinatairePdp equals to UPDATED_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("identifiantDestinatairePdp.in=" + UPDATED_IDENTIFIANT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByIdentifiantDestinatairePdpIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where identifiantDestinatairePdp is not null
        defaultReferenceDetailsShouldBeFound("identifiantDestinatairePdp.specified=true");

        // Get all the referenceDetailsList where identifiantDestinatairePdp is null
        defaultReferenceDetailsShouldNotBeFound("identifiantDestinatairePdp.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByIdentifiantDestinatairePdpContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where identifiantDestinatairePdp contains DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound("identifiantDestinatairePdp.contains=" + DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP);

        // Get all the referenceDetailsList where identifiantDestinatairePdp contains UPDATED_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("identifiantDestinatairePdp.contains=" + UPDATED_IDENTIFIANT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByIdentifiantDestinatairePdpNotContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where identifiantDestinatairePdp does not contain DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("identifiantDestinatairePdp.doesNotContain=" + DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP);

        // Get all the referenceDetailsList where identifiantDestinatairePdp does not contain UPDATED_IDENTIFIANT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound("identifiantDestinatairePdp.doesNotContain=" + UPDATED_IDENTIFIANT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDesignationLibellePdpIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where designationLibellePdp equals to DEFAULT_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldBeFound("designationLibellePdp.equals=" + DEFAULT_DESIGNATION_LIBELLE_PDP);

        // Get all the referenceDetailsList where designationLibellePdp equals to UPDATED_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldNotBeFound("designationLibellePdp.equals=" + UPDATED_DESIGNATION_LIBELLE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDesignationLibellePdpIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where designationLibellePdp in DEFAULT_DESIGNATION_LIBELLE_PDP or UPDATED_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldBeFound(
            "designationLibellePdp.in=" + DEFAULT_DESIGNATION_LIBELLE_PDP + "," + UPDATED_DESIGNATION_LIBELLE_PDP
        );

        // Get all the referenceDetailsList where designationLibellePdp equals to UPDATED_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldNotBeFound("designationLibellePdp.in=" + UPDATED_DESIGNATION_LIBELLE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDesignationLibellePdpIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where designationLibellePdp is not null
        defaultReferenceDetailsShouldBeFound("designationLibellePdp.specified=true");

        // Get all the referenceDetailsList where designationLibellePdp is null
        defaultReferenceDetailsShouldNotBeFound("designationLibellePdp.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDesignationLibellePdpContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where designationLibellePdp contains DEFAULT_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldBeFound("designationLibellePdp.contains=" + DEFAULT_DESIGNATION_LIBELLE_PDP);

        // Get all the referenceDetailsList where designationLibellePdp contains UPDATED_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldNotBeFound("designationLibellePdp.contains=" + UPDATED_DESIGNATION_LIBELLE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDesignationLibellePdpNotContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where designationLibellePdp does not contain DEFAULT_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldNotBeFound("designationLibellePdp.doesNotContain=" + DEFAULT_DESIGNATION_LIBELLE_PDP);

        // Get all the referenceDetailsList where designationLibellePdp does not contain UPDATED_DESIGNATION_LIBELLE_PDP
        defaultReferenceDetailsShouldBeFound("designationLibellePdp.doesNotContain=" + UPDATED_DESIGNATION_LIBELLE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByContactDestinatairePdpIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where contactDestinatairePdp equals to DEFAULT_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound("contactDestinatairePdp.equals=" + DEFAULT_CONTACT_DESTINATAIRE_PDP);

        // Get all the referenceDetailsList where contactDestinatairePdp equals to UPDATED_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("contactDestinatairePdp.equals=" + UPDATED_CONTACT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByContactDestinatairePdpIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where contactDestinatairePdp in DEFAULT_CONTACT_DESTINATAIRE_PDP or UPDATED_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound(
            "contactDestinatairePdp.in=" + DEFAULT_CONTACT_DESTINATAIRE_PDP + "," + UPDATED_CONTACT_DESTINATAIRE_PDP
        );

        // Get all the referenceDetailsList where contactDestinatairePdp equals to UPDATED_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("contactDestinatairePdp.in=" + UPDATED_CONTACT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByContactDestinatairePdpIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where contactDestinatairePdp is not null
        defaultReferenceDetailsShouldBeFound("contactDestinatairePdp.specified=true");

        // Get all the referenceDetailsList where contactDestinatairePdp is null
        defaultReferenceDetailsShouldNotBeFound("contactDestinatairePdp.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByContactDestinatairePdpContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where contactDestinatairePdp contains DEFAULT_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound("contactDestinatairePdp.contains=" + DEFAULT_CONTACT_DESTINATAIRE_PDP);

        // Get all the referenceDetailsList where contactDestinatairePdp contains UPDATED_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("contactDestinatairePdp.contains=" + UPDATED_CONTACT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByContactDestinatairePdpNotContainsSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where contactDestinatairePdp does not contain DEFAULT_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldNotBeFound("contactDestinatairePdp.doesNotContain=" + DEFAULT_CONTACT_DESTINATAIRE_PDP);

        // Get all the referenceDetailsList where contactDestinatairePdp does not contain UPDATED_CONTACT_DESTINATAIRE_PDP
        defaultReferenceDetailsShouldBeFound("contactDestinatairePdp.doesNotContain=" + UPDATED_CONTACT_DESTINATAIRE_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDateDebutUtilisationIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where dateDebutUtilisation equals to DEFAULT_DATE_DEBUT_UTILISATION
        defaultReferenceDetailsShouldBeFound("dateDebutUtilisation.equals=" + DEFAULT_DATE_DEBUT_UTILISATION);

        // Get all the referenceDetailsList where dateDebutUtilisation equals to UPDATED_DATE_DEBUT_UTILISATION
        defaultReferenceDetailsShouldNotBeFound("dateDebutUtilisation.equals=" + UPDATED_DATE_DEBUT_UTILISATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDateDebutUtilisationIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where dateDebutUtilisation in DEFAULT_DATE_DEBUT_UTILISATION or UPDATED_DATE_DEBUT_UTILISATION
        defaultReferenceDetailsShouldBeFound(
            "dateDebutUtilisation.in=" + DEFAULT_DATE_DEBUT_UTILISATION + "," + UPDATED_DATE_DEBUT_UTILISATION
        );

        // Get all the referenceDetailsList where dateDebutUtilisation equals to UPDATED_DATE_DEBUT_UTILISATION
        defaultReferenceDetailsShouldNotBeFound("dateDebutUtilisation.in=" + UPDATED_DATE_DEBUT_UTILISATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDateDebutUtilisationIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where dateDebutUtilisation is not null
        defaultReferenceDetailsShouldBeFound("dateDebutUtilisation.specified=true");

        // Get all the referenceDetailsList where dateDebutUtilisation is null
        defaultReferenceDetailsShouldNotBeFound("dateDebutUtilisation.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDateFinUtilisationIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where dateFinUtilisation equals to DEFAULT_DATE_FIN_UTILISATION
        defaultReferenceDetailsShouldBeFound("dateFinUtilisation.equals=" + DEFAULT_DATE_FIN_UTILISATION);

        // Get all the referenceDetailsList where dateFinUtilisation equals to UPDATED_DATE_FIN_UTILISATION
        defaultReferenceDetailsShouldNotBeFound("dateFinUtilisation.equals=" + UPDATED_DATE_FIN_UTILISATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDateFinUtilisationIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where dateFinUtilisation in DEFAULT_DATE_FIN_UTILISATION or UPDATED_DATE_FIN_UTILISATION
        defaultReferenceDetailsShouldBeFound("dateFinUtilisation.in=" + DEFAULT_DATE_FIN_UTILISATION + "," + UPDATED_DATE_FIN_UTILISATION);

        // Get all the referenceDetailsList where dateFinUtilisation equals to UPDATED_DATE_FIN_UTILISATION
        defaultReferenceDetailsShouldNotBeFound("dateFinUtilisation.in=" + UPDATED_DATE_FIN_UTILISATION);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByDateFinUtilisationIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where dateFinUtilisation is not null
        defaultReferenceDetailsShouldBeFound("dateFinUtilisation.specified=true");

        // Get all the referenceDetailsList where dateFinUtilisation is null
        defaultReferenceDetailsShouldNotBeFound("dateFinUtilisation.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutPdpIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutPdp equals to DEFAULT_STATUT_PDP
        defaultReferenceDetailsShouldBeFound("statutPdp.equals=" + DEFAULT_STATUT_PDP);

        // Get all the referenceDetailsList where statutPdp equals to UPDATED_STATUT_PDP
        defaultReferenceDetailsShouldNotBeFound("statutPdp.equals=" + UPDATED_STATUT_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutPdpIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutPdp in DEFAULT_STATUT_PDP or UPDATED_STATUT_PDP
        defaultReferenceDetailsShouldBeFound("statutPdp.in=" + DEFAULT_STATUT_PDP + "," + UPDATED_STATUT_PDP);

        // Get all the referenceDetailsList where statutPdp equals to UPDATED_STATUT_PDP
        defaultReferenceDetailsShouldNotBeFound("statutPdp.in=" + UPDATED_STATUT_PDP);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutPdpIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutPdp is not null
        defaultReferenceDetailsShouldBeFound("statutPdp.specified=true");

        // Get all the referenceDetailsList where statutPdp is null
        defaultReferenceDetailsShouldNotBeFound("statutPdp.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutEngagementIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutEngagement equals to DEFAULT_STATUT_ENGAGEMENT
        defaultReferenceDetailsShouldBeFound("statutEngagement.equals=" + DEFAULT_STATUT_ENGAGEMENT);

        // Get all the referenceDetailsList where statutEngagement equals to UPDATED_STATUT_ENGAGEMENT
        defaultReferenceDetailsShouldNotBeFound("statutEngagement.equals=" + UPDATED_STATUT_ENGAGEMENT);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutEngagementIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutEngagement in DEFAULT_STATUT_ENGAGEMENT or UPDATED_STATUT_ENGAGEMENT
        defaultReferenceDetailsShouldBeFound("statutEngagement.in=" + DEFAULT_STATUT_ENGAGEMENT + "," + UPDATED_STATUT_ENGAGEMENT);

        // Get all the referenceDetailsList where statutEngagement equals to UPDATED_STATUT_ENGAGEMENT
        defaultReferenceDetailsShouldNotBeFound("statutEngagement.in=" + UPDATED_STATUT_ENGAGEMENT);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutEngagementIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutEngagement is not null
        defaultReferenceDetailsShouldBeFound("statutEngagement.specified=true");

        // Get all the referenceDetailsList where statutEngagement is null
        defaultReferenceDetailsShouldNotBeFound("statutEngagement.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutServiceIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutService equals to DEFAULT_STATUT_SERVICE
        defaultReferenceDetailsShouldBeFound("statutService.equals=" + DEFAULT_STATUT_SERVICE);

        // Get all the referenceDetailsList where statutService equals to UPDATED_STATUT_SERVICE
        defaultReferenceDetailsShouldNotBeFound("statutService.equals=" + UPDATED_STATUT_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutServiceIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutService in DEFAULT_STATUT_SERVICE or UPDATED_STATUT_SERVICE
        defaultReferenceDetailsShouldBeFound("statutService.in=" + DEFAULT_STATUT_SERVICE + "," + UPDATED_STATUT_SERVICE);

        // Get all the referenceDetailsList where statutService equals to UPDATED_STATUT_SERVICE
        defaultReferenceDetailsShouldNotBeFound("statutService.in=" + UPDATED_STATUT_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutServiceIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutService is not null
        defaultReferenceDetailsShouldBeFound("statutService.specified=true");

        // Get all the referenceDetailsList where statutService is null
        defaultReferenceDetailsShouldNotBeFound("statutService.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByGestionEngagementServiceIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where gestionEngagementService equals to DEFAULT_GESTION_ENGAGEMENT_SERVICE
        defaultReferenceDetailsShouldBeFound("gestionEngagementService.equals=" + DEFAULT_GESTION_ENGAGEMENT_SERVICE);

        // Get all the referenceDetailsList where gestionEngagementService equals to UPDATED_GESTION_ENGAGEMENT_SERVICE
        defaultReferenceDetailsShouldNotBeFound("gestionEngagementService.equals=" + UPDATED_GESTION_ENGAGEMENT_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByGestionEngagementServiceIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where gestionEngagementService in DEFAULT_GESTION_ENGAGEMENT_SERVICE or UPDATED_GESTION_ENGAGEMENT_SERVICE
        defaultReferenceDetailsShouldBeFound(
            "gestionEngagementService.in=" + DEFAULT_GESTION_ENGAGEMENT_SERVICE + "," + UPDATED_GESTION_ENGAGEMENT_SERVICE
        );

        // Get all the referenceDetailsList where gestionEngagementService equals to UPDATED_GESTION_ENGAGEMENT_SERVICE
        defaultReferenceDetailsShouldNotBeFound("gestionEngagementService.in=" + UPDATED_GESTION_ENGAGEMENT_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByGestionEngagementServiceIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where gestionEngagementService is not null
        defaultReferenceDetailsShouldBeFound("gestionEngagementService.specified=true");

        // Get all the referenceDetailsList where gestionEngagementService is null
        defaultReferenceDetailsShouldNotBeFound("gestionEngagementService.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutMoaIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutMoa equals to DEFAULT_STATUT_MOA
        defaultReferenceDetailsShouldBeFound("statutMoa.equals=" + DEFAULT_STATUT_MOA);

        // Get all the referenceDetailsList where statutMoa equals to UPDATED_STATUT_MOA
        defaultReferenceDetailsShouldNotBeFound("statutMoa.equals=" + UPDATED_STATUT_MOA);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutMoaIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutMoa in DEFAULT_STATUT_MOA or UPDATED_STATUT_MOA
        defaultReferenceDetailsShouldBeFound("statutMoa.in=" + DEFAULT_STATUT_MOA + "," + UPDATED_STATUT_MOA);

        // Get all the referenceDetailsList where statutMoa equals to UPDATED_STATUT_MOA
        defaultReferenceDetailsShouldNotBeFound("statutMoa.in=" + UPDATED_STATUT_MOA);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutMoaIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutMoa is not null
        defaultReferenceDetailsShouldBeFound("statutMoa.specified=true");

        // Get all the referenceDetailsList where statutMoa is null
        defaultReferenceDetailsShouldNotBeFound("statutMoa.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutMoaUniqueIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutMoaUnique equals to DEFAULT_STATUT_MOA_UNIQUE
        defaultReferenceDetailsShouldBeFound("statutMoaUnique.equals=" + DEFAULT_STATUT_MOA_UNIQUE);

        // Get all the referenceDetailsList where statutMoaUnique equals to UPDATED_STATUT_MOA_UNIQUE
        defaultReferenceDetailsShouldNotBeFound("statutMoaUnique.equals=" + UPDATED_STATUT_MOA_UNIQUE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutMoaUniqueIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutMoaUnique in DEFAULT_STATUT_MOA_UNIQUE or UPDATED_STATUT_MOA_UNIQUE
        defaultReferenceDetailsShouldBeFound("statutMoaUnique.in=" + DEFAULT_STATUT_MOA_UNIQUE + "," + UPDATED_STATUT_MOA_UNIQUE);

        // Get all the referenceDetailsList where statutMoaUnique equals to UPDATED_STATUT_MOA_UNIQUE
        defaultReferenceDetailsShouldNotBeFound("statutMoaUnique.in=" + UPDATED_STATUT_MOA_UNIQUE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByStatutMoaUniqueIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where statutMoaUnique is not null
        defaultReferenceDetailsShouldBeFound("statutMoaUnique.specified=true");

        // Get all the referenceDetailsList where statutMoaUnique is null
        defaultReferenceDetailsShouldNotBeFound("statutMoaUnique.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByGetsionStatutMisePaiementIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where getsionStatutMisePaiement equals to DEFAULT_GETSION_STATUT_MISE_PAIEMENT
        defaultReferenceDetailsShouldBeFound("getsionStatutMisePaiement.equals=" + DEFAULT_GETSION_STATUT_MISE_PAIEMENT);

        // Get all the referenceDetailsList where getsionStatutMisePaiement equals to UPDATED_GETSION_STATUT_MISE_PAIEMENT
        defaultReferenceDetailsShouldNotBeFound("getsionStatutMisePaiement.equals=" + UPDATED_GETSION_STATUT_MISE_PAIEMENT);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByGetsionStatutMisePaiementIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where getsionStatutMisePaiement in DEFAULT_GETSION_STATUT_MISE_PAIEMENT or UPDATED_GETSION_STATUT_MISE_PAIEMENT
        defaultReferenceDetailsShouldBeFound(
            "getsionStatutMisePaiement.in=" + DEFAULT_GETSION_STATUT_MISE_PAIEMENT + "," + UPDATED_GETSION_STATUT_MISE_PAIEMENT
        );

        // Get all the referenceDetailsList where getsionStatutMisePaiement equals to UPDATED_GETSION_STATUT_MISE_PAIEMENT
        defaultReferenceDetailsShouldNotBeFound("getsionStatutMisePaiement.in=" + UPDATED_GETSION_STATUT_MISE_PAIEMENT);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByGetsionStatutMisePaiementIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where getsionStatutMisePaiement is not null
        defaultReferenceDetailsShouldBeFound("getsionStatutMisePaiement.specified=true");

        // Get all the referenceDetailsList where getsionStatutMisePaiement is null
        defaultReferenceDetailsShouldNotBeFound("getsionStatutMisePaiement.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where modificationDate equals to DEFAULT_MODIFICATION_DATE
        defaultReferenceDetailsShouldBeFound("modificationDate.equals=" + DEFAULT_MODIFICATION_DATE);

        // Get all the referenceDetailsList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultReferenceDetailsShouldNotBeFound("modificationDate.equals=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where modificationDate in DEFAULT_MODIFICATION_DATE or UPDATED_MODIFICATION_DATE
        defaultReferenceDetailsShouldBeFound("modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE);

        // Get all the referenceDetailsList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultReferenceDetailsShouldNotBeFound("modificationDate.in=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        // Get all the referenceDetailsList where modificationDate is not null
        defaultReferenceDetailsShouldBeFound("modificationDate.specified=true");

        // Get all the referenceDetailsList where modificationDate is null
        defaultReferenceDetailsShouldNotBeFound("modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByRecipientRoutingCodeIsEqualToSomething() throws Exception {
        RecipientRoutingCode recipientRoutingCode;
        if (TestUtil.findAll(em, RecipientRoutingCode.class).isEmpty()) {
            referenceDetailsRepository.saveAndFlush(referenceDetails);
            recipientRoutingCode = RecipientRoutingCodeResourceIT.createEntity(em);
        } else {
            recipientRoutingCode = TestUtil.findAll(em, RecipientRoutingCode.class).get(0);
        }
        em.persist(recipientRoutingCode);
        em.flush();
        referenceDetails.setRecipientRoutingCode(recipientRoutingCode);
        referenceDetailsRepository.saveAndFlush(referenceDetails);
        Long recipientRoutingCodeId = recipientRoutingCode.getId();

        // Get all the referenceDetailsList where recipientRoutingCode equals to recipientRoutingCodeId
        defaultReferenceDetailsShouldBeFound("recipientRoutingCodeId.equals=" + recipientRoutingCodeId);

        // Get all the referenceDetailsList where recipientRoutingCode equals to (recipientRoutingCodeId + 1)
        defaultReferenceDetailsShouldNotBeFound("recipientRoutingCodeId.equals=" + (recipientRoutingCodeId + 1));
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByRecipientSirenDetailsIsEqualToSomething() throws Exception {
        RecipientSiren recipientSirenDetails;
        if (TestUtil.findAll(em, RecipientSiren.class).isEmpty()) {
            referenceDetailsRepository.saveAndFlush(referenceDetails);
            recipientSirenDetails = RecipientSirenResourceIT.createEntity(em);
        } else {
            recipientSirenDetails = TestUtil.findAll(em, RecipientSiren.class).get(0);
        }
        em.persist(recipientSirenDetails);
        em.flush();
        referenceDetails.setRecipientSirenDetails(recipientSirenDetails);
        referenceDetailsRepository.saveAndFlush(referenceDetails);
        Long recipientSirenDetailsId = recipientSirenDetails.getId();

        // Get all the referenceDetailsList where recipientSirenDetails equals to recipientSirenDetailsId
        defaultReferenceDetailsShouldBeFound("recipientSirenDetailsId.equals=" + recipientSirenDetailsId);

        // Get all the referenceDetailsList where recipientSirenDetails equals to (recipientSirenDetailsId + 1)
        defaultReferenceDetailsShouldNotBeFound("recipientSirenDetailsId.equals=" + (recipientSirenDetailsId + 1));
    }

    @Test
    @Transactional
    void getAllReferenceDetailsByRecipientSiretDetailsIsEqualToSomething() throws Exception {
        RecipientSiret recipientSiretDetails;
        if (TestUtil.findAll(em, RecipientSiret.class).isEmpty()) {
            referenceDetailsRepository.saveAndFlush(referenceDetails);
            recipientSiretDetails = RecipientSiretResourceIT.createEntity(em);
        } else {
            recipientSiretDetails = TestUtil.findAll(em, RecipientSiret.class).get(0);
        }
        em.persist(recipientSiretDetails);
        em.flush();
        referenceDetails.setRecipientSiretDetails(recipientSiretDetails);
        referenceDetailsRepository.saveAndFlush(referenceDetails);
        Long recipientSiretDetailsId = recipientSiretDetails.getId();

        // Get all the referenceDetailsList where recipientSiretDetails equals to recipientSiretDetailsId
        defaultReferenceDetailsShouldBeFound("recipientSiretDetailsId.equals=" + recipientSiretDetailsId);

        // Get all the referenceDetailsList where recipientSiretDetails equals to (recipientSiretDetailsId + 1)
        defaultReferenceDetailsShouldNotBeFound("recipientSiretDetailsId.equals=" + (recipientSiretDetailsId + 1));
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultReferenceDetailsShouldBeFound(String filter) throws Exception {
        restReferenceDetailsMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(referenceDetails.getId().intValue())))
            .andExpect(jsonPath("$.[*].statutLigneFacturation").value(hasItem(DEFAULT_STATUT_LIGNE_FACTURATION)))
            .andExpect(jsonPath("$.[*].flagDestinationPdp").value(hasItem(DEFAULT_FLAG_DESTINATION_PDP.toString())))
            .andExpect(jsonPath("$.[*].identifiantDestinatairePdp").value(hasItem(DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP)))
            .andExpect(jsonPath("$.[*].designationLibellePdp").value(hasItem(DEFAULT_DESIGNATION_LIBELLE_PDP)))
            .andExpect(jsonPath("$.[*].contactDestinatairePdp").value(hasItem(DEFAULT_CONTACT_DESTINATAIRE_PDP)))
            .andExpect(jsonPath("$.[*].dateDebutUtilisation").value(hasItem(DEFAULT_DATE_DEBUT_UTILISATION.toString())))
            .andExpect(jsonPath("$.[*].dateFinUtilisation").value(hasItem(DEFAULT_DATE_FIN_UTILISATION.toString())))
            .andExpect(jsonPath("$.[*].statutPdp").value(hasItem(DEFAULT_STATUT_PDP.toString())))
            .andExpect(jsonPath("$.[*].statutEngagement").value(hasItem(DEFAULT_STATUT_ENGAGEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].statutService").value(hasItem(DEFAULT_STATUT_SERVICE.booleanValue())))
            .andExpect(jsonPath("$.[*].gestionEngagementService").value(hasItem(DEFAULT_GESTION_ENGAGEMENT_SERVICE.booleanValue())))
            .andExpect(jsonPath("$.[*].statutMoa").value(hasItem(DEFAULT_STATUT_MOA.booleanValue())))
            .andExpect(jsonPath("$.[*].statutMoaUnique").value(hasItem(DEFAULT_STATUT_MOA_UNIQUE.booleanValue())))
            .andExpect(jsonPath("$.[*].getsionStatutMisePaiement").value(hasItem(DEFAULT_GETSION_STATUT_MISE_PAIEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));

        // Check, that the count call also returns 1
        restReferenceDetailsMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultReferenceDetailsShouldNotBeFound(String filter) throws Exception {
        restReferenceDetailsMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restReferenceDetailsMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingReferenceDetails() throws Exception {
        // Get the referenceDetails
        restReferenceDetailsMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReferenceDetails() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();

        // Update the referenceDetails
        ReferenceDetails updatedReferenceDetails = referenceDetailsRepository.findById(referenceDetails.getId()).get();
        // Disconnect from session so that the updates on updatedReferenceDetails are not directly saved in db
        em.detach(updatedReferenceDetails);
        updatedReferenceDetails
            .statutLigneFacturation(UPDATED_STATUT_LIGNE_FACTURATION)
            .flagDestinationPdp(UPDATED_FLAG_DESTINATION_PDP)
            .identifiantDestinatairePdp(UPDATED_IDENTIFIANT_DESTINATAIRE_PDP)
            .designationLibellePdp(UPDATED_DESIGNATION_LIBELLE_PDP)
            .contactDestinatairePdp(UPDATED_CONTACT_DESTINATAIRE_PDP)
            .dateDebutUtilisation(UPDATED_DATE_DEBUT_UTILISATION)
            .dateFinUtilisation(UPDATED_DATE_FIN_UTILISATION)
            .statutPdp(UPDATED_STATUT_PDP)
            .statutEngagement(UPDATED_STATUT_ENGAGEMENT)
            .statutService(UPDATED_STATUT_SERVICE)
            .gestionEngagementService(UPDATED_GESTION_ENGAGEMENT_SERVICE)
            .statutMoa(UPDATED_STATUT_MOA)
            .statutMoaUnique(UPDATED_STATUT_MOA_UNIQUE)
            .getsionStatutMisePaiement(UPDATED_GETSION_STATUT_MISE_PAIEMENT)
            .modificationDate(UPDATED_MODIFICATION_DATE);
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(updatedReferenceDetails);

        restReferenceDetailsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, referenceDetailsDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isOk());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
        ReferenceDetails testReferenceDetails = referenceDetailsList.get(referenceDetailsList.size() - 1);
        assertThat(testReferenceDetails.getStatutLigneFacturation()).isEqualTo(UPDATED_STATUT_LIGNE_FACTURATION);
        assertThat(testReferenceDetails.getFlagDestinationPdp()).isEqualTo(UPDATED_FLAG_DESTINATION_PDP);
        assertThat(testReferenceDetails.getIdentifiantDestinatairePdp()).isEqualTo(UPDATED_IDENTIFIANT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDesignationLibellePdp()).isEqualTo(UPDATED_DESIGNATION_LIBELLE_PDP);
        assertThat(testReferenceDetails.getContactDestinatairePdp()).isEqualTo(UPDATED_CONTACT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDateDebutUtilisation()).isEqualTo(UPDATED_DATE_DEBUT_UTILISATION);
        assertThat(testReferenceDetails.getDateFinUtilisation()).isEqualTo(UPDATED_DATE_FIN_UTILISATION);
        assertThat(testReferenceDetails.getStatutPdp()).isEqualTo(UPDATED_STATUT_PDP);
        assertThat(testReferenceDetails.getStatutEngagement()).isEqualTo(UPDATED_STATUT_ENGAGEMENT);
        assertThat(testReferenceDetails.getStatutService()).isEqualTo(UPDATED_STATUT_SERVICE);
        assertThat(testReferenceDetails.getGestionEngagementService()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_SERVICE);
        assertThat(testReferenceDetails.getStatutMoa()).isEqualTo(UPDATED_STATUT_MOA);
        assertThat(testReferenceDetails.getStatutMoaUnique()).isEqualTo(UPDATED_STATUT_MOA_UNIQUE);
        assertThat(testReferenceDetails.getGetsionStatutMisePaiement()).isEqualTo(UPDATED_GETSION_STATUT_MISE_PAIEMENT);
        assertThat(testReferenceDetails.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void putNonExistingReferenceDetails() throws Exception {
        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();
        referenceDetails.setId(count.incrementAndGet());

        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReferenceDetailsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, referenceDetailsDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReferenceDetails() throws Exception {
        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();
        referenceDetails.setId(count.incrementAndGet());

        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferenceDetailsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReferenceDetails() throws Exception {
        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();
        referenceDetails.setId(count.incrementAndGet());

        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferenceDetailsMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReferenceDetailsWithPatch() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();

        // Update the referenceDetails using partial update
        ReferenceDetails partialUpdatedReferenceDetails = new ReferenceDetails();
        partialUpdatedReferenceDetails.setId(referenceDetails.getId());

        partialUpdatedReferenceDetails
            .flagDestinationPdp(UPDATED_FLAG_DESTINATION_PDP)
            .contactDestinatairePdp(UPDATED_CONTACT_DESTINATAIRE_PDP)
            .statutPdp(UPDATED_STATUT_PDP)
            .statutMoaUnique(UPDATED_STATUT_MOA_UNIQUE);

        restReferenceDetailsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReferenceDetails.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedReferenceDetails))
            )
            .andExpect(status().isOk());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
        ReferenceDetails testReferenceDetails = referenceDetailsList.get(referenceDetailsList.size() - 1);
        assertThat(testReferenceDetails.getStatutLigneFacturation()).isEqualTo(DEFAULT_STATUT_LIGNE_FACTURATION);
        assertThat(testReferenceDetails.getFlagDestinationPdp()).isEqualTo(UPDATED_FLAG_DESTINATION_PDP);
        assertThat(testReferenceDetails.getIdentifiantDestinatairePdp()).isEqualTo(DEFAULT_IDENTIFIANT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDesignationLibellePdp()).isEqualTo(DEFAULT_DESIGNATION_LIBELLE_PDP);
        assertThat(testReferenceDetails.getContactDestinatairePdp()).isEqualTo(UPDATED_CONTACT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDateDebutUtilisation()).isEqualTo(DEFAULT_DATE_DEBUT_UTILISATION);
        assertThat(testReferenceDetails.getDateFinUtilisation()).isEqualTo(DEFAULT_DATE_FIN_UTILISATION);
        assertThat(testReferenceDetails.getStatutPdp()).isEqualTo(UPDATED_STATUT_PDP);
        assertThat(testReferenceDetails.getStatutEngagement()).isEqualTo(DEFAULT_STATUT_ENGAGEMENT);
        assertThat(testReferenceDetails.getStatutService()).isEqualTo(DEFAULT_STATUT_SERVICE);
        assertThat(testReferenceDetails.getGestionEngagementService()).isEqualTo(DEFAULT_GESTION_ENGAGEMENT_SERVICE);
        assertThat(testReferenceDetails.getStatutMoa()).isEqualTo(DEFAULT_STATUT_MOA);
        assertThat(testReferenceDetails.getStatutMoaUnique()).isEqualTo(UPDATED_STATUT_MOA_UNIQUE);
        assertThat(testReferenceDetails.getGetsionStatutMisePaiement()).isEqualTo(DEFAULT_GETSION_STATUT_MISE_PAIEMENT);
        assertThat(testReferenceDetails.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void fullUpdateReferenceDetailsWithPatch() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();

        // Update the referenceDetails using partial update
        ReferenceDetails partialUpdatedReferenceDetails = new ReferenceDetails();
        partialUpdatedReferenceDetails.setId(referenceDetails.getId());

        partialUpdatedReferenceDetails
            .statutLigneFacturation(UPDATED_STATUT_LIGNE_FACTURATION)
            .flagDestinationPdp(UPDATED_FLAG_DESTINATION_PDP)
            .identifiantDestinatairePdp(UPDATED_IDENTIFIANT_DESTINATAIRE_PDP)
            .designationLibellePdp(UPDATED_DESIGNATION_LIBELLE_PDP)
            .contactDestinatairePdp(UPDATED_CONTACT_DESTINATAIRE_PDP)
            .dateDebutUtilisation(UPDATED_DATE_DEBUT_UTILISATION)
            .dateFinUtilisation(UPDATED_DATE_FIN_UTILISATION)
            .statutPdp(UPDATED_STATUT_PDP)
            .statutEngagement(UPDATED_STATUT_ENGAGEMENT)
            .statutService(UPDATED_STATUT_SERVICE)
            .gestionEngagementService(UPDATED_GESTION_ENGAGEMENT_SERVICE)
            .statutMoa(UPDATED_STATUT_MOA)
            .statutMoaUnique(UPDATED_STATUT_MOA_UNIQUE)
            .getsionStatutMisePaiement(UPDATED_GETSION_STATUT_MISE_PAIEMENT)
            .modificationDate(UPDATED_MODIFICATION_DATE);

        restReferenceDetailsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReferenceDetails.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedReferenceDetails))
            )
            .andExpect(status().isOk());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
        ReferenceDetails testReferenceDetails = referenceDetailsList.get(referenceDetailsList.size() - 1);
        assertThat(testReferenceDetails.getStatutLigneFacturation()).isEqualTo(UPDATED_STATUT_LIGNE_FACTURATION);
        assertThat(testReferenceDetails.getFlagDestinationPdp()).isEqualTo(UPDATED_FLAG_DESTINATION_PDP);
        assertThat(testReferenceDetails.getIdentifiantDestinatairePdp()).isEqualTo(UPDATED_IDENTIFIANT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDesignationLibellePdp()).isEqualTo(UPDATED_DESIGNATION_LIBELLE_PDP);
        assertThat(testReferenceDetails.getContactDestinatairePdp()).isEqualTo(UPDATED_CONTACT_DESTINATAIRE_PDP);
        assertThat(testReferenceDetails.getDateDebutUtilisation()).isEqualTo(UPDATED_DATE_DEBUT_UTILISATION);
        assertThat(testReferenceDetails.getDateFinUtilisation()).isEqualTo(UPDATED_DATE_FIN_UTILISATION);
        assertThat(testReferenceDetails.getStatutPdp()).isEqualTo(UPDATED_STATUT_PDP);
        assertThat(testReferenceDetails.getStatutEngagement()).isEqualTo(UPDATED_STATUT_ENGAGEMENT);
        assertThat(testReferenceDetails.getStatutService()).isEqualTo(UPDATED_STATUT_SERVICE);
        assertThat(testReferenceDetails.getGestionEngagementService()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_SERVICE);
        assertThat(testReferenceDetails.getStatutMoa()).isEqualTo(UPDATED_STATUT_MOA);
        assertThat(testReferenceDetails.getStatutMoaUnique()).isEqualTo(UPDATED_STATUT_MOA_UNIQUE);
        assertThat(testReferenceDetails.getGetsionStatutMisePaiement()).isEqualTo(UPDATED_GETSION_STATUT_MISE_PAIEMENT);
        assertThat(testReferenceDetails.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void patchNonExistingReferenceDetails() throws Exception {
        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();
        referenceDetails.setId(count.incrementAndGet());

        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReferenceDetailsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, referenceDetailsDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReferenceDetails() throws Exception {
        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();
        referenceDetails.setId(count.incrementAndGet());

        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferenceDetailsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReferenceDetails() throws Exception {
        int databaseSizeBeforeUpdate = referenceDetailsRepository.findAll().size();
        referenceDetails.setId(count.incrementAndGet());

        // Create the ReferenceDetails
        ReferenceDetailsDTO referenceDetailsDTO = referenceDetailsMapper.toDto(referenceDetails);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferenceDetailsMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(referenceDetailsDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReferenceDetails in the database
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReferenceDetails() throws Exception {
        // Initialize the database
        referenceDetailsRepository.saveAndFlush(referenceDetails);

        int databaseSizeBeforeDelete = referenceDetailsRepository.findAll().size();

        // Delete the referenceDetails
        restReferenceDetailsMockMvc
            .perform(delete(ENTITY_API_URL_ID, referenceDetails.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<ReferenceDetails> referenceDetailsList = referenceDetailsRepository.findAll();
        assertThat(referenceDetailsList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
