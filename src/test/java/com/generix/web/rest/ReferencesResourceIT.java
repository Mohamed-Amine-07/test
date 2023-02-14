package com.generix.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.generix.IntegrationTest;
import com.generix.domain.References;
import com.generix.repository.ReferencesRepository;
import com.generix.service.criteria.ReferencesCriteria;
import com.generix.service.dto.ReferencesDTO;
import com.generix.service.mapper.ReferencesMapper;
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
 * Integration tests for the {@link ReferencesResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ReferencesResourceIT {

    private static final String DEFAULT_CODE_LIGNE_ADRESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_CODE_LIGNE_ADRESSAGE = "BBBBBBBBBB";

    private static final Long DEFAULT_NUM_SIREN = 0L;
    private static final Long UPDATED_NUM_SIREN = 1L;
    private static final Long SMALLER_NUM_SIREN = 0L - 1L;

    private static final String DEFAULT_RAISON_SOCIALE = "AAAAAAAAAA";
    private static final String UPDATED_RAISON_SOCIALE = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_ENTIT = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_ENTIT = "BBBBBBBBBB";

    private static final Long DEFAULT_NUM_SIRET = 0L;
    private static final Long UPDATED_NUM_SIRET = 1L;
    private static final Long SMALLER_NUM_SIRET = 0L - 1L;

    private static final String DEFAULT_CODE_ROUTAGE = "AAAAAAAAAA";
    private static final String UPDATED_CODE_ROUTAGE = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE_CODE_ROUTAGE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE_CODE_ROUTAGE = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_CODE_ROUTAGE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_CODE_ROUTAGE = "BBBBBBBBBB";

    private static final String DEFAULT_STATUT_LIGNE_DE_FACTURATION = "AAAAAAA";
    private static final String UPDATED_STATUT_LIGNE_DE_FACTURATION = "BBBBBBB";

    private static final String DEFAULT_FLAG_PLATEFORME_RECEPTION = "AAA";
    private static final String UPDATED_FLAG_PLATEFORME_RECEPTION = "BBB";

    private static final Long DEFAULT_MATRICULE_PLATEFORME_RECEPTION = 0L;
    private static final Long UPDATED_MATRICULE_PLATEFORME_RECEPTION = 1L;
    private static final Long SMALLER_MATRICULE_PLATEFORME_RECEPTION = 0L - 1L;

    private static final String DEFAULT_LIBELLE_PLATEFORME_RECEPTION = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE_PLATEFORME_RECEPTION = "BBBBBBBBBB";

    private static final String DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION = "AAAAAAAAAA";
    private static final String UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION = "BBBBBBBBBB";

    private static final Instant DEFAULT_DATE_DEBUT_VALIDITE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_DEBUT_VALIDITE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_FIN_VALIDITE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_FIN_VALIDITE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_STATUT_PLATEFORME_RECEPTION = "AAAAAAA";
    private static final String UPDATED_STATUT_PLATEFORME_RECEPTION = "BBBBBBB";

    private static final Boolean DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE = false;
    private static final Boolean UPDATED_GESTION_ENGAGEMENT_JURIDIQUE = true;

    private static final Boolean DEFAULT_GESTION_SERVICE = false;
    private static final Boolean UPDATED_GESTION_SERVICE = true;

    private static final Boolean DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE = false;
    private static final Boolean UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE = true;

    private static final Boolean DEFAULT_M_OA = false;
    private static final Boolean UPDATED_M_OA = true;

    private static final Boolean DEFAULT_M_OA_UNIQUEMENT = false;
    private static final Boolean UPDATED_M_OA_UNIQUEMENT = true;

    private static final Boolean DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT = false;
    private static final Boolean UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT = true;

    private static final String DEFAULT_NUM_TVA = "AAAAAAAAAA";
    private static final String UPDATED_NUM_TVA = "BBBBBBBBBB";

    private static final String DEFAULT_CODE_GCN = "AAAAAAAAAA";
    private static final String UPDATED_CODE_GCN = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/references";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ReferencesRepository referencesRepository;

    @Autowired
    private ReferencesMapper referencesMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReferencesMockMvc;

    private References references;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static References createEntity(EntityManager em) {
        References references = new References()
            .codeLigneAdressage(DEFAULT_CODE_LIGNE_ADRESSAGE)
            .numSIREN(DEFAULT_NUM_SIREN)
            .raisonSociale(DEFAULT_RAISON_SOCIALE)
            .typeEntit(DEFAULT_TYPE_ENTIT)
            .numSIRET(DEFAULT_NUM_SIRET)
            .codeRoutage(DEFAULT_CODE_ROUTAGE)
            .libelleCodeRoutage(DEFAULT_LIBELLE_CODE_ROUTAGE)
            .typeCodeRoutage(DEFAULT_TYPE_CODE_ROUTAGE)
            .statutLigneDeFacturation(DEFAULT_STATUT_LIGNE_DE_FACTURATION)
            .flagPlateformeReception(DEFAULT_FLAG_PLATEFORME_RECEPTION)
            .matriculePlateformeReception(DEFAULT_MATRICULE_PLATEFORME_RECEPTION)
            .libellePlateformeReception(DEFAULT_LIBELLE_PLATEFORME_RECEPTION)
            .donneeContactPlateformeReception(DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION)
            .dateDebutValidite(DEFAULT_DATE_DEBUT_VALIDITE)
            .dateFinValidite(DEFAULT_DATE_FIN_VALIDITE)
            .statutPlateformeReception(DEFAULT_STATUT_PLATEFORME_RECEPTION)
            .gestionEngagementJuridique(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE)
            .gestionService(DEFAULT_GESTION_SERVICE)
            .gestionEngagementJuridiqueOuService(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE)
            .mOA(DEFAULT_M_OA)
            .mOAUniquement(DEFAULT_M_OA_UNIQUEMENT)
            .gestionStatutMiseEnPaiement(DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT)
            .numTVA(DEFAULT_NUM_TVA)
            .codeGCN(DEFAULT_CODE_GCN);
        return references;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static References createUpdatedEntity(EntityManager em) {
        References references = new References()
            .codeLigneAdressage(UPDATED_CODE_LIGNE_ADRESSAGE)
            .numSIREN(UPDATED_NUM_SIREN)
            .raisonSociale(UPDATED_RAISON_SOCIALE)
            .typeEntit(UPDATED_TYPE_ENTIT)
            .numSIRET(UPDATED_NUM_SIRET)
            .codeRoutage(UPDATED_CODE_ROUTAGE)
            .libelleCodeRoutage(UPDATED_LIBELLE_CODE_ROUTAGE)
            .typeCodeRoutage(UPDATED_TYPE_CODE_ROUTAGE)
            .statutLigneDeFacturation(UPDATED_STATUT_LIGNE_DE_FACTURATION)
            .flagPlateformeReception(UPDATED_FLAG_PLATEFORME_RECEPTION)
            .matriculePlateformeReception(UPDATED_MATRICULE_PLATEFORME_RECEPTION)
            .libellePlateformeReception(UPDATED_LIBELLE_PLATEFORME_RECEPTION)
            .donneeContactPlateformeReception(UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION)
            .dateDebutValidite(UPDATED_DATE_DEBUT_VALIDITE)
            .dateFinValidite(UPDATED_DATE_FIN_VALIDITE)
            .statutPlateformeReception(UPDATED_STATUT_PLATEFORME_RECEPTION)
            .gestionEngagementJuridique(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE)
            .gestionService(UPDATED_GESTION_SERVICE)
            .gestionEngagementJuridiqueOuService(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE)
            .mOA(UPDATED_M_OA)
            .mOAUniquement(UPDATED_M_OA_UNIQUEMENT)
            .gestionStatutMiseEnPaiement(UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT)
            .numTVA(UPDATED_NUM_TVA)
            .codeGCN(UPDATED_CODE_GCN);
        return references;
    }

    @BeforeEach
    public void initTest() {
        references = createEntity(em);
    }

    @Test
    @Transactional
    void createReferences() throws Exception {
        int databaseSizeBeforeCreate = referencesRepository.findAll().size();
        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);
        restReferencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referencesDTO)))
            .andExpect(status().isCreated());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeCreate + 1);
        References testReferences = referencesList.get(referencesList.size() - 1);
        assertThat(testReferences.getCodeLigneAdressage()).isEqualTo(DEFAULT_CODE_LIGNE_ADRESSAGE);
        assertThat(testReferences.getNumSIREN()).isEqualTo(DEFAULT_NUM_SIREN);
        assertThat(testReferences.getRaisonSociale()).isEqualTo(DEFAULT_RAISON_SOCIALE);
        assertThat(testReferences.getTypeEntit()).isEqualTo(DEFAULT_TYPE_ENTIT);
        assertThat(testReferences.getNumSIRET()).isEqualTo(DEFAULT_NUM_SIRET);
        assertThat(testReferences.getCodeRoutage()).isEqualTo(DEFAULT_CODE_ROUTAGE);
        assertThat(testReferences.getLibelleCodeRoutage()).isEqualTo(DEFAULT_LIBELLE_CODE_ROUTAGE);
        assertThat(testReferences.getTypeCodeRoutage()).isEqualTo(DEFAULT_TYPE_CODE_ROUTAGE);
        assertThat(testReferences.getStatutLigneDeFacturation()).isEqualTo(DEFAULT_STATUT_LIGNE_DE_FACTURATION);
        assertThat(testReferences.getFlagPlateformeReception()).isEqualTo(DEFAULT_FLAG_PLATEFORME_RECEPTION);
        assertThat(testReferences.getMatriculePlateformeReception()).isEqualTo(DEFAULT_MATRICULE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getLibellePlateformeReception()).isEqualTo(DEFAULT_LIBELLE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDonneeContactPlateformeReception()).isEqualTo(DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDateDebutValidite()).isEqualTo(DEFAULT_DATE_DEBUT_VALIDITE);
        assertThat(testReferences.getDateFinValidite()).isEqualTo(DEFAULT_DATE_FIN_VALIDITE);
        assertThat(testReferences.getStatutPlateformeReception()).isEqualTo(DEFAULT_STATUT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getGestionEngagementJuridique()).isEqualTo(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE);
        assertThat(testReferences.getGestionService()).isEqualTo(DEFAULT_GESTION_SERVICE);
        assertThat(testReferences.getGestionEngagementJuridiqueOuService()).isEqualTo(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);
        assertThat(testReferences.getmOA()).isEqualTo(DEFAULT_M_OA);
        assertThat(testReferences.getmOAUniquement()).isEqualTo(DEFAULT_M_OA_UNIQUEMENT);
        assertThat(testReferences.getGestionStatutMiseEnPaiement()).isEqualTo(DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT);
        assertThat(testReferences.getNumTVA()).isEqualTo(DEFAULT_NUM_TVA);
        assertThat(testReferences.getCodeGCN()).isEqualTo(DEFAULT_CODE_GCN);
    }

    @Test
    @Transactional
    void createReferencesWithExistingId() throws Exception {
        // Create the References with an existing ID
        references.setId(1L);
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        int databaseSizeBeforeCreate = referencesRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReferencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referencesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllReferences() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList
        restReferencesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(references.getId().intValue())))
            .andExpect(jsonPath("$.[*].codeLigneAdressage").value(hasItem(DEFAULT_CODE_LIGNE_ADRESSAGE)))
            .andExpect(jsonPath("$.[*].numSIREN").value(hasItem(DEFAULT_NUM_SIREN.intValue())))
            .andExpect(jsonPath("$.[*].raisonSociale").value(hasItem(DEFAULT_RAISON_SOCIALE)))
            .andExpect(jsonPath("$.[*].typeEntit").value(hasItem(DEFAULT_TYPE_ENTIT)))
            .andExpect(jsonPath("$.[*].numSIRET").value(hasItem(DEFAULT_NUM_SIRET.intValue())))
            .andExpect(jsonPath("$.[*].codeRoutage").value(hasItem(DEFAULT_CODE_ROUTAGE)))
            .andExpect(jsonPath("$.[*].libelleCodeRoutage").value(hasItem(DEFAULT_LIBELLE_CODE_ROUTAGE)))
            .andExpect(jsonPath("$.[*].typeCodeRoutage").value(hasItem(DEFAULT_TYPE_CODE_ROUTAGE)))
            .andExpect(jsonPath("$.[*].statutLigneDeFacturation").value(hasItem(DEFAULT_STATUT_LIGNE_DE_FACTURATION)))
            .andExpect(jsonPath("$.[*].flagPlateformeReception").value(hasItem(DEFAULT_FLAG_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].matriculePlateformeReception").value(hasItem(DEFAULT_MATRICULE_PLATEFORME_RECEPTION.intValue())))
            .andExpect(jsonPath("$.[*].libellePlateformeReception").value(hasItem(DEFAULT_LIBELLE_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].donneeContactPlateformeReception").value(hasItem(DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].dateDebutValidite").value(hasItem(DEFAULT_DATE_DEBUT_VALIDITE.toString())))
            .andExpect(jsonPath("$.[*].dateFinValidite").value(hasItem(DEFAULT_DATE_FIN_VALIDITE.toString())))
            .andExpect(jsonPath("$.[*].statutPlateformeReception").value(hasItem(DEFAULT_STATUT_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].gestionEngagementJuridique").value(hasItem(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE.booleanValue())))
            .andExpect(jsonPath("$.[*].gestionService").value(hasItem(DEFAULT_GESTION_SERVICE.booleanValue())))
            .andExpect(
                jsonPath("$.[*].gestionEngagementJuridiqueOuService")
                    .value(hasItem(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE.booleanValue()))
            )
            .andExpect(jsonPath("$.[*].mOA").value(hasItem(DEFAULT_M_OA.booleanValue())))
            .andExpect(jsonPath("$.[*].mOAUniquement").value(hasItem(DEFAULT_M_OA_UNIQUEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].gestionStatutMiseEnPaiement").value(hasItem(DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].numTVA").value(hasItem(DEFAULT_NUM_TVA)))
            .andExpect(jsonPath("$.[*].codeGCN").value(hasItem(DEFAULT_CODE_GCN)));
    }

    @Test
    @Transactional
    void getReferences() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get the references
        restReferencesMockMvc
            .perform(get(ENTITY_API_URL_ID, references.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(references.getId().intValue()))
            .andExpect(jsonPath("$.codeLigneAdressage").value(DEFAULT_CODE_LIGNE_ADRESSAGE))
            .andExpect(jsonPath("$.numSIREN").value(DEFAULT_NUM_SIREN.intValue()))
            .andExpect(jsonPath("$.raisonSociale").value(DEFAULT_RAISON_SOCIALE))
            .andExpect(jsonPath("$.typeEntit").value(DEFAULT_TYPE_ENTIT))
            .andExpect(jsonPath("$.numSIRET").value(DEFAULT_NUM_SIRET.intValue()))
            .andExpect(jsonPath("$.codeRoutage").value(DEFAULT_CODE_ROUTAGE))
            .andExpect(jsonPath("$.libelleCodeRoutage").value(DEFAULT_LIBELLE_CODE_ROUTAGE))
            .andExpect(jsonPath("$.typeCodeRoutage").value(DEFAULT_TYPE_CODE_ROUTAGE))
            .andExpect(jsonPath("$.statutLigneDeFacturation").value(DEFAULT_STATUT_LIGNE_DE_FACTURATION))
            .andExpect(jsonPath("$.flagPlateformeReception").value(DEFAULT_FLAG_PLATEFORME_RECEPTION))
            .andExpect(jsonPath("$.matriculePlateformeReception").value(DEFAULT_MATRICULE_PLATEFORME_RECEPTION.intValue()))
            .andExpect(jsonPath("$.libellePlateformeReception").value(DEFAULT_LIBELLE_PLATEFORME_RECEPTION))
            .andExpect(jsonPath("$.donneeContactPlateformeReception").value(DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION))
            .andExpect(jsonPath("$.dateDebutValidite").value(DEFAULT_DATE_DEBUT_VALIDITE.toString()))
            .andExpect(jsonPath("$.dateFinValidite").value(DEFAULT_DATE_FIN_VALIDITE.toString()))
            .andExpect(jsonPath("$.statutPlateformeReception").value(DEFAULT_STATUT_PLATEFORME_RECEPTION))
            .andExpect(jsonPath("$.gestionEngagementJuridique").value(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE.booleanValue()))
            .andExpect(jsonPath("$.gestionService").value(DEFAULT_GESTION_SERVICE.booleanValue()))
            .andExpect(
                jsonPath("$.gestionEngagementJuridiqueOuService").value(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE.booleanValue())
            )
            .andExpect(jsonPath("$.mOA").value(DEFAULT_M_OA.booleanValue()))
            .andExpect(jsonPath("$.mOAUniquement").value(DEFAULT_M_OA_UNIQUEMENT.booleanValue()))
            .andExpect(jsonPath("$.gestionStatutMiseEnPaiement").value(DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT.booleanValue()))
            .andExpect(jsonPath("$.numTVA").value(DEFAULT_NUM_TVA))
            .andExpect(jsonPath("$.codeGCN").value(DEFAULT_CODE_GCN));
    }

    @Test
    @Transactional
    void getReferencesByIdFiltering() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        Long id = references.getId();

        defaultReferencesShouldBeFound("id.equals=" + id);
        defaultReferencesShouldNotBeFound("id.notEquals=" + id);

        defaultReferencesShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultReferencesShouldNotBeFound("id.greaterThan=" + id);

        defaultReferencesShouldBeFound("id.lessThanOrEqual=" + id);
        defaultReferencesShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeLigneAdressageIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeLigneAdressage equals to DEFAULT_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldBeFound("codeLigneAdressage.equals=" + DEFAULT_CODE_LIGNE_ADRESSAGE);

        // Get all the referencesList where codeLigneAdressage equals to UPDATED_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldNotBeFound("codeLigneAdressage.equals=" + UPDATED_CODE_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeLigneAdressageIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeLigneAdressage in DEFAULT_CODE_LIGNE_ADRESSAGE or UPDATED_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldBeFound("codeLigneAdressage.in=" + DEFAULT_CODE_LIGNE_ADRESSAGE + "," + UPDATED_CODE_LIGNE_ADRESSAGE);

        // Get all the referencesList where codeLigneAdressage equals to UPDATED_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldNotBeFound("codeLigneAdressage.in=" + UPDATED_CODE_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeLigneAdressageIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeLigneAdressage is not null
        defaultReferencesShouldBeFound("codeLigneAdressage.specified=true");

        // Get all the referencesList where codeLigneAdressage is null
        defaultReferencesShouldNotBeFound("codeLigneAdressage.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByCodeLigneAdressageContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeLigneAdressage contains DEFAULT_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldBeFound("codeLigneAdressage.contains=" + DEFAULT_CODE_LIGNE_ADRESSAGE);

        // Get all the referencesList where codeLigneAdressage contains UPDATED_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldNotBeFound("codeLigneAdressage.contains=" + UPDATED_CODE_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeLigneAdressageNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeLigneAdressage does not contain DEFAULT_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldNotBeFound("codeLigneAdressage.doesNotContain=" + DEFAULT_CODE_LIGNE_ADRESSAGE);

        // Get all the referencesList where codeLigneAdressage does not contain UPDATED_CODE_LIGNE_ADRESSAGE
        defaultReferencesShouldBeFound("codeLigneAdressage.doesNotContain=" + UPDATED_CODE_LIGNE_ADRESSAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN equals to DEFAULT_NUM_SIREN
        defaultReferencesShouldBeFound("numSIREN.equals=" + DEFAULT_NUM_SIREN);

        // Get all the referencesList where numSIREN equals to UPDATED_NUM_SIREN
        defaultReferencesShouldNotBeFound("numSIREN.equals=" + UPDATED_NUM_SIREN);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN in DEFAULT_NUM_SIREN or UPDATED_NUM_SIREN
        defaultReferencesShouldBeFound("numSIREN.in=" + DEFAULT_NUM_SIREN + "," + UPDATED_NUM_SIREN);

        // Get all the referencesList where numSIREN equals to UPDATED_NUM_SIREN
        defaultReferencesShouldNotBeFound("numSIREN.in=" + UPDATED_NUM_SIREN);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN is not null
        defaultReferencesShouldBeFound("numSIREN.specified=true");

        // Get all the referencesList where numSIREN is null
        defaultReferencesShouldNotBeFound("numSIREN.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN is greater than or equal to DEFAULT_NUM_SIREN
        defaultReferencesShouldBeFound("numSIREN.greaterThanOrEqual=" + DEFAULT_NUM_SIREN);

        // Get all the referencesList where numSIREN is greater than or equal to (DEFAULT_NUM_SIREN + 1)
        defaultReferencesShouldNotBeFound("numSIREN.greaterThanOrEqual=" + (DEFAULT_NUM_SIREN + 1));
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN is less than or equal to DEFAULT_NUM_SIREN
        defaultReferencesShouldBeFound("numSIREN.lessThanOrEqual=" + DEFAULT_NUM_SIREN);

        // Get all the referencesList where numSIREN is less than or equal to SMALLER_NUM_SIREN
        defaultReferencesShouldNotBeFound("numSIREN.lessThanOrEqual=" + SMALLER_NUM_SIREN);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsLessThanSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN is less than DEFAULT_NUM_SIREN
        defaultReferencesShouldNotBeFound("numSIREN.lessThan=" + DEFAULT_NUM_SIREN);

        // Get all the referencesList where numSIREN is less than (DEFAULT_NUM_SIREN + 1)
        defaultReferencesShouldBeFound("numSIREN.lessThan=" + (DEFAULT_NUM_SIREN + 1));
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRENIsGreaterThanSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIREN is greater than DEFAULT_NUM_SIREN
        defaultReferencesShouldNotBeFound("numSIREN.greaterThan=" + DEFAULT_NUM_SIREN);

        // Get all the referencesList where numSIREN is greater than SMALLER_NUM_SIREN
        defaultReferencesShouldBeFound("numSIREN.greaterThan=" + SMALLER_NUM_SIREN);
    }

    @Test
    @Transactional
    void getAllReferencesByRaisonSocialeIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where raisonSociale equals to DEFAULT_RAISON_SOCIALE
        defaultReferencesShouldBeFound("raisonSociale.equals=" + DEFAULT_RAISON_SOCIALE);

        // Get all the referencesList where raisonSociale equals to UPDATED_RAISON_SOCIALE
        defaultReferencesShouldNotBeFound("raisonSociale.equals=" + UPDATED_RAISON_SOCIALE);
    }

    @Test
    @Transactional
    void getAllReferencesByRaisonSocialeIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where raisonSociale in DEFAULT_RAISON_SOCIALE or UPDATED_RAISON_SOCIALE
        defaultReferencesShouldBeFound("raisonSociale.in=" + DEFAULT_RAISON_SOCIALE + "," + UPDATED_RAISON_SOCIALE);

        // Get all the referencesList where raisonSociale equals to UPDATED_RAISON_SOCIALE
        defaultReferencesShouldNotBeFound("raisonSociale.in=" + UPDATED_RAISON_SOCIALE);
    }

    @Test
    @Transactional
    void getAllReferencesByRaisonSocialeIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where raisonSociale is not null
        defaultReferencesShouldBeFound("raisonSociale.specified=true");

        // Get all the referencesList where raisonSociale is null
        defaultReferencesShouldNotBeFound("raisonSociale.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByRaisonSocialeContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where raisonSociale contains DEFAULT_RAISON_SOCIALE
        defaultReferencesShouldBeFound("raisonSociale.contains=" + DEFAULT_RAISON_SOCIALE);

        // Get all the referencesList where raisonSociale contains UPDATED_RAISON_SOCIALE
        defaultReferencesShouldNotBeFound("raisonSociale.contains=" + UPDATED_RAISON_SOCIALE);
    }

    @Test
    @Transactional
    void getAllReferencesByRaisonSocialeNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where raisonSociale does not contain DEFAULT_RAISON_SOCIALE
        defaultReferencesShouldNotBeFound("raisonSociale.doesNotContain=" + DEFAULT_RAISON_SOCIALE);

        // Get all the referencesList where raisonSociale does not contain UPDATED_RAISON_SOCIALE
        defaultReferencesShouldBeFound("raisonSociale.doesNotContain=" + UPDATED_RAISON_SOCIALE);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeEntitIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeEntit equals to DEFAULT_TYPE_ENTIT
        defaultReferencesShouldBeFound("typeEntit.equals=" + DEFAULT_TYPE_ENTIT);

        // Get all the referencesList where typeEntit equals to UPDATED_TYPE_ENTIT
        defaultReferencesShouldNotBeFound("typeEntit.equals=" + UPDATED_TYPE_ENTIT);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeEntitIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeEntit in DEFAULT_TYPE_ENTIT or UPDATED_TYPE_ENTIT
        defaultReferencesShouldBeFound("typeEntit.in=" + DEFAULT_TYPE_ENTIT + "," + UPDATED_TYPE_ENTIT);

        // Get all the referencesList where typeEntit equals to UPDATED_TYPE_ENTIT
        defaultReferencesShouldNotBeFound("typeEntit.in=" + UPDATED_TYPE_ENTIT);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeEntitIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeEntit is not null
        defaultReferencesShouldBeFound("typeEntit.specified=true");

        // Get all the referencesList where typeEntit is null
        defaultReferencesShouldNotBeFound("typeEntit.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByTypeEntitContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeEntit contains DEFAULT_TYPE_ENTIT
        defaultReferencesShouldBeFound("typeEntit.contains=" + DEFAULT_TYPE_ENTIT);

        // Get all the referencesList where typeEntit contains UPDATED_TYPE_ENTIT
        defaultReferencesShouldNotBeFound("typeEntit.contains=" + UPDATED_TYPE_ENTIT);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeEntitNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeEntit does not contain DEFAULT_TYPE_ENTIT
        defaultReferencesShouldNotBeFound("typeEntit.doesNotContain=" + DEFAULT_TYPE_ENTIT);

        // Get all the referencesList where typeEntit does not contain UPDATED_TYPE_ENTIT
        defaultReferencesShouldBeFound("typeEntit.doesNotContain=" + UPDATED_TYPE_ENTIT);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET equals to DEFAULT_NUM_SIRET
        defaultReferencesShouldBeFound("numSIRET.equals=" + DEFAULT_NUM_SIRET);

        // Get all the referencesList where numSIRET equals to UPDATED_NUM_SIRET
        defaultReferencesShouldNotBeFound("numSIRET.equals=" + UPDATED_NUM_SIRET);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET in DEFAULT_NUM_SIRET or UPDATED_NUM_SIRET
        defaultReferencesShouldBeFound("numSIRET.in=" + DEFAULT_NUM_SIRET + "," + UPDATED_NUM_SIRET);

        // Get all the referencesList where numSIRET equals to UPDATED_NUM_SIRET
        defaultReferencesShouldNotBeFound("numSIRET.in=" + UPDATED_NUM_SIRET);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET is not null
        defaultReferencesShouldBeFound("numSIRET.specified=true");

        // Get all the referencesList where numSIRET is null
        defaultReferencesShouldNotBeFound("numSIRET.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET is greater than or equal to DEFAULT_NUM_SIRET
        defaultReferencesShouldBeFound("numSIRET.greaterThanOrEqual=" + DEFAULT_NUM_SIRET);

        // Get all the referencesList where numSIRET is greater than or equal to (DEFAULT_NUM_SIRET + 1)
        defaultReferencesShouldNotBeFound("numSIRET.greaterThanOrEqual=" + (DEFAULT_NUM_SIRET + 1));
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET is less than or equal to DEFAULT_NUM_SIRET
        defaultReferencesShouldBeFound("numSIRET.lessThanOrEqual=" + DEFAULT_NUM_SIRET);

        // Get all the referencesList where numSIRET is less than or equal to SMALLER_NUM_SIRET
        defaultReferencesShouldNotBeFound("numSIRET.lessThanOrEqual=" + SMALLER_NUM_SIRET);
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsLessThanSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET is less than DEFAULT_NUM_SIRET
        defaultReferencesShouldNotBeFound("numSIRET.lessThan=" + DEFAULT_NUM_SIRET);

        // Get all the referencesList where numSIRET is less than (DEFAULT_NUM_SIRET + 1)
        defaultReferencesShouldBeFound("numSIRET.lessThan=" + (DEFAULT_NUM_SIRET + 1));
    }

    @Test
    @Transactional
    void getAllReferencesByNumSIRETIsGreaterThanSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numSIRET is greater than DEFAULT_NUM_SIRET
        defaultReferencesShouldNotBeFound("numSIRET.greaterThan=" + DEFAULT_NUM_SIRET);

        // Get all the referencesList where numSIRET is greater than SMALLER_NUM_SIRET
        defaultReferencesShouldBeFound("numSIRET.greaterThan=" + SMALLER_NUM_SIRET);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeRoutageIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeRoutage equals to DEFAULT_CODE_ROUTAGE
        defaultReferencesShouldBeFound("codeRoutage.equals=" + DEFAULT_CODE_ROUTAGE);

        // Get all the referencesList where codeRoutage equals to UPDATED_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("codeRoutage.equals=" + UPDATED_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeRoutageIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeRoutage in DEFAULT_CODE_ROUTAGE or UPDATED_CODE_ROUTAGE
        defaultReferencesShouldBeFound("codeRoutage.in=" + DEFAULT_CODE_ROUTAGE + "," + UPDATED_CODE_ROUTAGE);

        // Get all the referencesList where codeRoutage equals to UPDATED_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("codeRoutage.in=" + UPDATED_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeRoutageIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeRoutage is not null
        defaultReferencesShouldBeFound("codeRoutage.specified=true");

        // Get all the referencesList where codeRoutage is null
        defaultReferencesShouldNotBeFound("codeRoutage.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByCodeRoutageContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeRoutage contains DEFAULT_CODE_ROUTAGE
        defaultReferencesShouldBeFound("codeRoutage.contains=" + DEFAULT_CODE_ROUTAGE);

        // Get all the referencesList where codeRoutage contains UPDATED_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("codeRoutage.contains=" + UPDATED_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeRoutageNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeRoutage does not contain DEFAULT_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("codeRoutage.doesNotContain=" + DEFAULT_CODE_ROUTAGE);

        // Get all the referencesList where codeRoutage does not contain UPDATED_CODE_ROUTAGE
        defaultReferencesShouldBeFound("codeRoutage.doesNotContain=" + UPDATED_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByLibelleCodeRoutageIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libelleCodeRoutage equals to DEFAULT_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("libelleCodeRoutage.equals=" + DEFAULT_LIBELLE_CODE_ROUTAGE);

        // Get all the referencesList where libelleCodeRoutage equals to UPDATED_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("libelleCodeRoutage.equals=" + UPDATED_LIBELLE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByLibelleCodeRoutageIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libelleCodeRoutage in DEFAULT_LIBELLE_CODE_ROUTAGE or UPDATED_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("libelleCodeRoutage.in=" + DEFAULT_LIBELLE_CODE_ROUTAGE + "," + UPDATED_LIBELLE_CODE_ROUTAGE);

        // Get all the referencesList where libelleCodeRoutage equals to UPDATED_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("libelleCodeRoutage.in=" + UPDATED_LIBELLE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByLibelleCodeRoutageIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libelleCodeRoutage is not null
        defaultReferencesShouldBeFound("libelleCodeRoutage.specified=true");

        // Get all the referencesList where libelleCodeRoutage is null
        defaultReferencesShouldNotBeFound("libelleCodeRoutage.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByLibelleCodeRoutageContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libelleCodeRoutage contains DEFAULT_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("libelleCodeRoutage.contains=" + DEFAULT_LIBELLE_CODE_ROUTAGE);

        // Get all the referencesList where libelleCodeRoutage contains UPDATED_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("libelleCodeRoutage.contains=" + UPDATED_LIBELLE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByLibelleCodeRoutageNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libelleCodeRoutage does not contain DEFAULT_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("libelleCodeRoutage.doesNotContain=" + DEFAULT_LIBELLE_CODE_ROUTAGE);

        // Get all the referencesList where libelleCodeRoutage does not contain UPDATED_LIBELLE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("libelleCodeRoutage.doesNotContain=" + UPDATED_LIBELLE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeCodeRoutageIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeCodeRoutage equals to DEFAULT_TYPE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("typeCodeRoutage.equals=" + DEFAULT_TYPE_CODE_ROUTAGE);

        // Get all the referencesList where typeCodeRoutage equals to UPDATED_TYPE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("typeCodeRoutage.equals=" + UPDATED_TYPE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeCodeRoutageIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeCodeRoutage in DEFAULT_TYPE_CODE_ROUTAGE or UPDATED_TYPE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("typeCodeRoutage.in=" + DEFAULT_TYPE_CODE_ROUTAGE + "," + UPDATED_TYPE_CODE_ROUTAGE);

        // Get all the referencesList where typeCodeRoutage equals to UPDATED_TYPE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("typeCodeRoutage.in=" + UPDATED_TYPE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeCodeRoutageIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeCodeRoutage is not null
        defaultReferencesShouldBeFound("typeCodeRoutage.specified=true");

        // Get all the referencesList where typeCodeRoutage is null
        defaultReferencesShouldNotBeFound("typeCodeRoutage.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByTypeCodeRoutageContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeCodeRoutage contains DEFAULT_TYPE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("typeCodeRoutage.contains=" + DEFAULT_TYPE_CODE_ROUTAGE);

        // Get all the referencesList where typeCodeRoutage contains UPDATED_TYPE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("typeCodeRoutage.contains=" + UPDATED_TYPE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByTypeCodeRoutageNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where typeCodeRoutage does not contain DEFAULT_TYPE_CODE_ROUTAGE
        defaultReferencesShouldNotBeFound("typeCodeRoutage.doesNotContain=" + DEFAULT_TYPE_CODE_ROUTAGE);

        // Get all the referencesList where typeCodeRoutage does not contain UPDATED_TYPE_CODE_ROUTAGE
        defaultReferencesShouldBeFound("typeCodeRoutage.doesNotContain=" + UPDATED_TYPE_CODE_ROUTAGE);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutLigneDeFacturationIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutLigneDeFacturation equals to DEFAULT_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldBeFound("statutLigneDeFacturation.equals=" + DEFAULT_STATUT_LIGNE_DE_FACTURATION);

        // Get all the referencesList where statutLigneDeFacturation equals to UPDATED_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldNotBeFound("statutLigneDeFacturation.equals=" + UPDATED_STATUT_LIGNE_DE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutLigneDeFacturationIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutLigneDeFacturation in DEFAULT_STATUT_LIGNE_DE_FACTURATION or UPDATED_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldBeFound(
            "statutLigneDeFacturation.in=" + DEFAULT_STATUT_LIGNE_DE_FACTURATION + "," + UPDATED_STATUT_LIGNE_DE_FACTURATION
        );

        // Get all the referencesList where statutLigneDeFacturation equals to UPDATED_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldNotBeFound("statutLigneDeFacturation.in=" + UPDATED_STATUT_LIGNE_DE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutLigneDeFacturationIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutLigneDeFacturation is not null
        defaultReferencesShouldBeFound("statutLigneDeFacturation.specified=true");

        // Get all the referencesList where statutLigneDeFacturation is null
        defaultReferencesShouldNotBeFound("statutLigneDeFacturation.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByStatutLigneDeFacturationContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutLigneDeFacturation contains DEFAULT_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldBeFound("statutLigneDeFacturation.contains=" + DEFAULT_STATUT_LIGNE_DE_FACTURATION);

        // Get all the referencesList where statutLigneDeFacturation contains UPDATED_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldNotBeFound("statutLigneDeFacturation.contains=" + UPDATED_STATUT_LIGNE_DE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutLigneDeFacturationNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutLigneDeFacturation does not contain DEFAULT_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldNotBeFound("statutLigneDeFacturation.doesNotContain=" + DEFAULT_STATUT_LIGNE_DE_FACTURATION);

        // Get all the referencesList where statutLigneDeFacturation does not contain UPDATED_STATUT_LIGNE_DE_FACTURATION
        defaultReferencesShouldBeFound("statutLigneDeFacturation.doesNotContain=" + UPDATED_STATUT_LIGNE_DE_FACTURATION);
    }

    @Test
    @Transactional
    void getAllReferencesByFlagPlateformeReceptionIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where flagPlateformeReception equals to DEFAULT_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("flagPlateformeReception.equals=" + DEFAULT_FLAG_PLATEFORME_RECEPTION);

        // Get all the referencesList where flagPlateformeReception equals to UPDATED_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("flagPlateformeReception.equals=" + UPDATED_FLAG_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByFlagPlateformeReceptionIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where flagPlateformeReception in DEFAULT_FLAG_PLATEFORME_RECEPTION or UPDATED_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound(
            "flagPlateformeReception.in=" + DEFAULT_FLAG_PLATEFORME_RECEPTION + "," + UPDATED_FLAG_PLATEFORME_RECEPTION
        );

        // Get all the referencesList where flagPlateformeReception equals to UPDATED_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("flagPlateformeReception.in=" + UPDATED_FLAG_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByFlagPlateformeReceptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where flagPlateformeReception is not null
        defaultReferencesShouldBeFound("flagPlateformeReception.specified=true");

        // Get all the referencesList where flagPlateformeReception is null
        defaultReferencesShouldNotBeFound("flagPlateformeReception.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByFlagPlateformeReceptionContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where flagPlateformeReception contains DEFAULT_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("flagPlateformeReception.contains=" + DEFAULT_FLAG_PLATEFORME_RECEPTION);

        // Get all the referencesList where flagPlateformeReception contains UPDATED_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("flagPlateformeReception.contains=" + UPDATED_FLAG_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByFlagPlateformeReceptionNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where flagPlateformeReception does not contain DEFAULT_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("flagPlateformeReception.doesNotContain=" + DEFAULT_FLAG_PLATEFORME_RECEPTION);

        // Get all the referencesList where flagPlateformeReception does not contain UPDATED_FLAG_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("flagPlateformeReception.doesNotContain=" + UPDATED_FLAG_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception equals to DEFAULT_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("matriculePlateformeReception.equals=" + DEFAULT_MATRICULE_PLATEFORME_RECEPTION);

        // Get all the referencesList where matriculePlateformeReception equals to UPDATED_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("matriculePlateformeReception.equals=" + UPDATED_MATRICULE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception in DEFAULT_MATRICULE_PLATEFORME_RECEPTION or UPDATED_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound(
            "matriculePlateformeReception.in=" + DEFAULT_MATRICULE_PLATEFORME_RECEPTION + "," + UPDATED_MATRICULE_PLATEFORME_RECEPTION
        );

        // Get all the referencesList where matriculePlateformeReception equals to UPDATED_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("matriculePlateformeReception.in=" + UPDATED_MATRICULE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception is not null
        defaultReferencesShouldBeFound("matriculePlateformeReception.specified=true");

        // Get all the referencesList where matriculePlateformeReception is null
        defaultReferencesShouldNotBeFound("matriculePlateformeReception.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception is greater than or equal to DEFAULT_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("matriculePlateformeReception.greaterThanOrEqual=" + DEFAULT_MATRICULE_PLATEFORME_RECEPTION);

        // Get all the referencesList where matriculePlateformeReception is greater than or equal to (DEFAULT_MATRICULE_PLATEFORME_RECEPTION + 1)
        defaultReferencesShouldNotBeFound(
            "matriculePlateformeReception.greaterThanOrEqual=" + (DEFAULT_MATRICULE_PLATEFORME_RECEPTION + 1)
        );
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception is less than or equal to DEFAULT_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("matriculePlateformeReception.lessThanOrEqual=" + DEFAULT_MATRICULE_PLATEFORME_RECEPTION);

        // Get all the referencesList where matriculePlateformeReception is less than or equal to SMALLER_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("matriculePlateformeReception.lessThanOrEqual=" + SMALLER_MATRICULE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsLessThanSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception is less than DEFAULT_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("matriculePlateformeReception.lessThan=" + DEFAULT_MATRICULE_PLATEFORME_RECEPTION);

        // Get all the referencesList where matriculePlateformeReception is less than (DEFAULT_MATRICULE_PLATEFORME_RECEPTION + 1)
        defaultReferencesShouldBeFound("matriculePlateformeReception.lessThan=" + (DEFAULT_MATRICULE_PLATEFORME_RECEPTION + 1));
    }

    @Test
    @Transactional
    void getAllReferencesByMatriculePlateformeReceptionIsGreaterThanSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where matriculePlateformeReception is greater than DEFAULT_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("matriculePlateformeReception.greaterThan=" + DEFAULT_MATRICULE_PLATEFORME_RECEPTION);

        // Get all the referencesList where matriculePlateformeReception is greater than SMALLER_MATRICULE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("matriculePlateformeReception.greaterThan=" + SMALLER_MATRICULE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByLibellePlateformeReceptionIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libellePlateformeReception equals to DEFAULT_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("libellePlateformeReception.equals=" + DEFAULT_LIBELLE_PLATEFORME_RECEPTION);

        // Get all the referencesList where libellePlateformeReception equals to UPDATED_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("libellePlateformeReception.equals=" + UPDATED_LIBELLE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByLibellePlateformeReceptionIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libellePlateformeReception in DEFAULT_LIBELLE_PLATEFORME_RECEPTION or UPDATED_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound(
            "libellePlateformeReception.in=" + DEFAULT_LIBELLE_PLATEFORME_RECEPTION + "," + UPDATED_LIBELLE_PLATEFORME_RECEPTION
        );

        // Get all the referencesList where libellePlateformeReception equals to UPDATED_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("libellePlateformeReception.in=" + UPDATED_LIBELLE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByLibellePlateformeReceptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libellePlateformeReception is not null
        defaultReferencesShouldBeFound("libellePlateformeReception.specified=true");

        // Get all the referencesList where libellePlateformeReception is null
        defaultReferencesShouldNotBeFound("libellePlateformeReception.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByLibellePlateformeReceptionContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libellePlateformeReception contains DEFAULT_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("libellePlateformeReception.contains=" + DEFAULT_LIBELLE_PLATEFORME_RECEPTION);

        // Get all the referencesList where libellePlateformeReception contains UPDATED_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("libellePlateformeReception.contains=" + UPDATED_LIBELLE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByLibellePlateformeReceptionNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where libellePlateformeReception does not contain DEFAULT_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("libellePlateformeReception.doesNotContain=" + DEFAULT_LIBELLE_PLATEFORME_RECEPTION);

        // Get all the referencesList where libellePlateformeReception does not contain UPDATED_LIBELLE_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("libellePlateformeReception.doesNotContain=" + UPDATED_LIBELLE_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByDonneeContactPlateformeReceptionIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where donneeContactPlateformeReception equals to DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("donneeContactPlateformeReception.equals=" + DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION);

        // Get all the referencesList where donneeContactPlateformeReception equals to UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("donneeContactPlateformeReception.equals=" + UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByDonneeContactPlateformeReceptionIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where donneeContactPlateformeReception in DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION or UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound(
            "donneeContactPlateformeReception.in=" +
            DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION +
            "," +
            UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION
        );

        // Get all the referencesList where donneeContactPlateformeReception equals to UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("donneeContactPlateformeReception.in=" + UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByDonneeContactPlateformeReceptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where donneeContactPlateformeReception is not null
        defaultReferencesShouldBeFound("donneeContactPlateformeReception.specified=true");

        // Get all the referencesList where donneeContactPlateformeReception is null
        defaultReferencesShouldNotBeFound("donneeContactPlateformeReception.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByDonneeContactPlateformeReceptionContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where donneeContactPlateformeReception contains DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("donneeContactPlateformeReception.contains=" + DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION);

        // Get all the referencesList where donneeContactPlateformeReception contains UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("donneeContactPlateformeReception.contains=" + UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByDonneeContactPlateformeReceptionNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where donneeContactPlateformeReception does not contain DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("donneeContactPlateformeReception.doesNotContain=" + DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION);

        // Get all the referencesList where donneeContactPlateformeReception does not contain UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("donneeContactPlateformeReception.doesNotContain=" + UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByDateDebutValiditeIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where dateDebutValidite equals to DEFAULT_DATE_DEBUT_VALIDITE
        defaultReferencesShouldBeFound("dateDebutValidite.equals=" + DEFAULT_DATE_DEBUT_VALIDITE);

        // Get all the referencesList where dateDebutValidite equals to UPDATED_DATE_DEBUT_VALIDITE
        defaultReferencesShouldNotBeFound("dateDebutValidite.equals=" + UPDATED_DATE_DEBUT_VALIDITE);
    }

    @Test
    @Transactional
    void getAllReferencesByDateDebutValiditeIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where dateDebutValidite in DEFAULT_DATE_DEBUT_VALIDITE or UPDATED_DATE_DEBUT_VALIDITE
        defaultReferencesShouldBeFound("dateDebutValidite.in=" + DEFAULT_DATE_DEBUT_VALIDITE + "," + UPDATED_DATE_DEBUT_VALIDITE);

        // Get all the referencesList where dateDebutValidite equals to UPDATED_DATE_DEBUT_VALIDITE
        defaultReferencesShouldNotBeFound("dateDebutValidite.in=" + UPDATED_DATE_DEBUT_VALIDITE);
    }

    @Test
    @Transactional
    void getAllReferencesByDateDebutValiditeIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where dateDebutValidite is not null
        defaultReferencesShouldBeFound("dateDebutValidite.specified=true");

        // Get all the referencesList where dateDebutValidite is null
        defaultReferencesShouldNotBeFound("dateDebutValidite.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByDateFinValiditeIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where dateFinValidite equals to DEFAULT_DATE_FIN_VALIDITE
        defaultReferencesShouldBeFound("dateFinValidite.equals=" + DEFAULT_DATE_FIN_VALIDITE);

        // Get all the referencesList where dateFinValidite equals to UPDATED_DATE_FIN_VALIDITE
        defaultReferencesShouldNotBeFound("dateFinValidite.equals=" + UPDATED_DATE_FIN_VALIDITE);
    }

    @Test
    @Transactional
    void getAllReferencesByDateFinValiditeIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where dateFinValidite in DEFAULT_DATE_FIN_VALIDITE or UPDATED_DATE_FIN_VALIDITE
        defaultReferencesShouldBeFound("dateFinValidite.in=" + DEFAULT_DATE_FIN_VALIDITE + "," + UPDATED_DATE_FIN_VALIDITE);

        // Get all the referencesList where dateFinValidite equals to UPDATED_DATE_FIN_VALIDITE
        defaultReferencesShouldNotBeFound("dateFinValidite.in=" + UPDATED_DATE_FIN_VALIDITE);
    }

    @Test
    @Transactional
    void getAllReferencesByDateFinValiditeIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where dateFinValidite is not null
        defaultReferencesShouldBeFound("dateFinValidite.specified=true");

        // Get all the referencesList where dateFinValidite is null
        defaultReferencesShouldNotBeFound("dateFinValidite.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByStatutPlateformeReceptionIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutPlateformeReception equals to DEFAULT_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("statutPlateformeReception.equals=" + DEFAULT_STATUT_PLATEFORME_RECEPTION);

        // Get all the referencesList where statutPlateformeReception equals to UPDATED_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("statutPlateformeReception.equals=" + UPDATED_STATUT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutPlateformeReceptionIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutPlateformeReception in DEFAULT_STATUT_PLATEFORME_RECEPTION or UPDATED_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound(
            "statutPlateformeReception.in=" + DEFAULT_STATUT_PLATEFORME_RECEPTION + "," + UPDATED_STATUT_PLATEFORME_RECEPTION
        );

        // Get all the referencesList where statutPlateformeReception equals to UPDATED_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("statutPlateformeReception.in=" + UPDATED_STATUT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutPlateformeReceptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutPlateformeReception is not null
        defaultReferencesShouldBeFound("statutPlateformeReception.specified=true");

        // Get all the referencesList where statutPlateformeReception is null
        defaultReferencesShouldNotBeFound("statutPlateformeReception.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByStatutPlateformeReceptionContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutPlateformeReception contains DEFAULT_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("statutPlateformeReception.contains=" + DEFAULT_STATUT_PLATEFORME_RECEPTION);

        // Get all the referencesList where statutPlateformeReception contains UPDATED_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("statutPlateformeReception.contains=" + UPDATED_STATUT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByStatutPlateformeReceptionNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where statutPlateformeReception does not contain DEFAULT_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldNotBeFound("statutPlateformeReception.doesNotContain=" + DEFAULT_STATUT_PLATEFORME_RECEPTION);

        // Get all the referencesList where statutPlateformeReception does not contain UPDATED_STATUT_PLATEFORME_RECEPTION
        defaultReferencesShouldBeFound("statutPlateformeReception.doesNotContain=" + UPDATED_STATUT_PLATEFORME_RECEPTION);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionEngagementJuridiqueIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionEngagementJuridique equals to DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE
        defaultReferencesShouldBeFound("gestionEngagementJuridique.equals=" + DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE);

        // Get all the referencesList where gestionEngagementJuridique equals to UPDATED_GESTION_ENGAGEMENT_JURIDIQUE
        defaultReferencesShouldNotBeFound("gestionEngagementJuridique.equals=" + UPDATED_GESTION_ENGAGEMENT_JURIDIQUE);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionEngagementJuridiqueIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionEngagementJuridique in DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE or UPDATED_GESTION_ENGAGEMENT_JURIDIQUE
        defaultReferencesShouldBeFound(
            "gestionEngagementJuridique.in=" + DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE + "," + UPDATED_GESTION_ENGAGEMENT_JURIDIQUE
        );

        // Get all the referencesList where gestionEngagementJuridique equals to UPDATED_GESTION_ENGAGEMENT_JURIDIQUE
        defaultReferencesShouldNotBeFound("gestionEngagementJuridique.in=" + UPDATED_GESTION_ENGAGEMENT_JURIDIQUE);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionEngagementJuridiqueIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionEngagementJuridique is not null
        defaultReferencesShouldBeFound("gestionEngagementJuridique.specified=true");

        // Get all the referencesList where gestionEngagementJuridique is null
        defaultReferencesShouldNotBeFound("gestionEngagementJuridique.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByGestionServiceIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionService equals to DEFAULT_GESTION_SERVICE
        defaultReferencesShouldBeFound("gestionService.equals=" + DEFAULT_GESTION_SERVICE);

        // Get all the referencesList where gestionService equals to UPDATED_GESTION_SERVICE
        defaultReferencesShouldNotBeFound("gestionService.equals=" + UPDATED_GESTION_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionServiceIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionService in DEFAULT_GESTION_SERVICE or UPDATED_GESTION_SERVICE
        defaultReferencesShouldBeFound("gestionService.in=" + DEFAULT_GESTION_SERVICE + "," + UPDATED_GESTION_SERVICE);

        // Get all the referencesList where gestionService equals to UPDATED_GESTION_SERVICE
        defaultReferencesShouldNotBeFound("gestionService.in=" + UPDATED_GESTION_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionServiceIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionService is not null
        defaultReferencesShouldBeFound("gestionService.specified=true");

        // Get all the referencesList where gestionService is null
        defaultReferencesShouldNotBeFound("gestionService.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByGestionEngagementJuridiqueOuServiceIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionEngagementJuridiqueOuService equals to DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE
        defaultReferencesShouldBeFound("gestionEngagementJuridiqueOuService.equals=" + DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);

        // Get all the referencesList where gestionEngagementJuridiqueOuService equals to UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE
        defaultReferencesShouldNotBeFound("gestionEngagementJuridiqueOuService.equals=" + UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionEngagementJuridiqueOuServiceIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionEngagementJuridiqueOuService in DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE or UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE
        defaultReferencesShouldBeFound(
            "gestionEngagementJuridiqueOuService.in=" +
            DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE +
            "," +
            UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE
        );

        // Get all the referencesList where gestionEngagementJuridiqueOuService equals to UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE
        defaultReferencesShouldNotBeFound("gestionEngagementJuridiqueOuService.in=" + UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionEngagementJuridiqueOuServiceIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionEngagementJuridiqueOuService is not null
        defaultReferencesShouldBeFound("gestionEngagementJuridiqueOuService.specified=true");

        // Get all the referencesList where gestionEngagementJuridiqueOuService is null
        defaultReferencesShouldNotBeFound("gestionEngagementJuridiqueOuService.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesBymOAIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where mOA equals to DEFAULT_M_OA
        defaultReferencesShouldBeFound("mOA.equals=" + DEFAULT_M_OA);

        // Get all the referencesList where mOA equals to UPDATED_M_OA
        defaultReferencesShouldNotBeFound("mOA.equals=" + UPDATED_M_OA);
    }

    @Test
    @Transactional
    void getAllReferencesBymOAIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where mOA in DEFAULT_M_OA or UPDATED_M_OA
        defaultReferencesShouldBeFound("mOA.in=" + DEFAULT_M_OA + "," + UPDATED_M_OA);

        // Get all the referencesList where mOA equals to UPDATED_M_OA
        defaultReferencesShouldNotBeFound("mOA.in=" + UPDATED_M_OA);
    }

    @Test
    @Transactional
    void getAllReferencesBymOAIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where mOA is not null
        defaultReferencesShouldBeFound("mOA.specified=true");

        // Get all the referencesList where mOA is null
        defaultReferencesShouldNotBeFound("mOA.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesBymOAUniquementIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where mOAUniquement equals to DEFAULT_M_OA_UNIQUEMENT
        defaultReferencesShouldBeFound("mOAUniquement.equals=" + DEFAULT_M_OA_UNIQUEMENT);

        // Get all the referencesList where mOAUniquement equals to UPDATED_M_OA_UNIQUEMENT
        defaultReferencesShouldNotBeFound("mOAUniquement.equals=" + UPDATED_M_OA_UNIQUEMENT);
    }

    @Test
    @Transactional
    void getAllReferencesBymOAUniquementIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where mOAUniquement in DEFAULT_M_OA_UNIQUEMENT or UPDATED_M_OA_UNIQUEMENT
        defaultReferencesShouldBeFound("mOAUniquement.in=" + DEFAULT_M_OA_UNIQUEMENT + "," + UPDATED_M_OA_UNIQUEMENT);

        // Get all the referencesList where mOAUniquement equals to UPDATED_M_OA_UNIQUEMENT
        defaultReferencesShouldNotBeFound("mOAUniquement.in=" + UPDATED_M_OA_UNIQUEMENT);
    }

    @Test
    @Transactional
    void getAllReferencesBymOAUniquementIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where mOAUniquement is not null
        defaultReferencesShouldBeFound("mOAUniquement.specified=true");

        // Get all the referencesList where mOAUniquement is null
        defaultReferencesShouldNotBeFound("mOAUniquement.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByGestionStatutMiseEnPaiementIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionStatutMiseEnPaiement equals to DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT
        defaultReferencesShouldBeFound("gestionStatutMiseEnPaiement.equals=" + DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT);

        // Get all the referencesList where gestionStatutMiseEnPaiement equals to UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT
        defaultReferencesShouldNotBeFound("gestionStatutMiseEnPaiement.equals=" + UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionStatutMiseEnPaiementIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionStatutMiseEnPaiement in DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT or UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT
        defaultReferencesShouldBeFound(
            "gestionStatutMiseEnPaiement.in=" + DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT + "," + UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT
        );

        // Get all the referencesList where gestionStatutMiseEnPaiement equals to UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT
        defaultReferencesShouldNotBeFound("gestionStatutMiseEnPaiement.in=" + UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT);
    }

    @Test
    @Transactional
    void getAllReferencesByGestionStatutMiseEnPaiementIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where gestionStatutMiseEnPaiement is not null
        defaultReferencesShouldBeFound("gestionStatutMiseEnPaiement.specified=true");

        // Get all the referencesList where gestionStatutMiseEnPaiement is null
        defaultReferencesShouldNotBeFound("gestionStatutMiseEnPaiement.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByNumTVAIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numTVA equals to DEFAULT_NUM_TVA
        defaultReferencesShouldBeFound("numTVA.equals=" + DEFAULT_NUM_TVA);

        // Get all the referencesList where numTVA equals to UPDATED_NUM_TVA
        defaultReferencesShouldNotBeFound("numTVA.equals=" + UPDATED_NUM_TVA);
    }

    @Test
    @Transactional
    void getAllReferencesByNumTVAIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numTVA in DEFAULT_NUM_TVA or UPDATED_NUM_TVA
        defaultReferencesShouldBeFound("numTVA.in=" + DEFAULT_NUM_TVA + "," + UPDATED_NUM_TVA);

        // Get all the referencesList where numTVA equals to UPDATED_NUM_TVA
        defaultReferencesShouldNotBeFound("numTVA.in=" + UPDATED_NUM_TVA);
    }

    @Test
    @Transactional
    void getAllReferencesByNumTVAIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numTVA is not null
        defaultReferencesShouldBeFound("numTVA.specified=true");

        // Get all the referencesList where numTVA is null
        defaultReferencesShouldNotBeFound("numTVA.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByNumTVAContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numTVA contains DEFAULT_NUM_TVA
        defaultReferencesShouldBeFound("numTVA.contains=" + DEFAULT_NUM_TVA);

        // Get all the referencesList where numTVA contains UPDATED_NUM_TVA
        defaultReferencesShouldNotBeFound("numTVA.contains=" + UPDATED_NUM_TVA);
    }

    @Test
    @Transactional
    void getAllReferencesByNumTVANotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where numTVA does not contain DEFAULT_NUM_TVA
        defaultReferencesShouldNotBeFound("numTVA.doesNotContain=" + DEFAULT_NUM_TVA);

        // Get all the referencesList where numTVA does not contain UPDATED_NUM_TVA
        defaultReferencesShouldBeFound("numTVA.doesNotContain=" + UPDATED_NUM_TVA);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeGCNIsEqualToSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeGCN equals to DEFAULT_CODE_GCN
        defaultReferencesShouldBeFound("codeGCN.equals=" + DEFAULT_CODE_GCN);

        // Get all the referencesList where codeGCN equals to UPDATED_CODE_GCN
        defaultReferencesShouldNotBeFound("codeGCN.equals=" + UPDATED_CODE_GCN);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeGCNIsInShouldWork() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeGCN in DEFAULT_CODE_GCN or UPDATED_CODE_GCN
        defaultReferencesShouldBeFound("codeGCN.in=" + DEFAULT_CODE_GCN + "," + UPDATED_CODE_GCN);

        // Get all the referencesList where codeGCN equals to UPDATED_CODE_GCN
        defaultReferencesShouldNotBeFound("codeGCN.in=" + UPDATED_CODE_GCN);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeGCNIsNullOrNotNull() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeGCN is not null
        defaultReferencesShouldBeFound("codeGCN.specified=true");

        // Get all the referencesList where codeGCN is null
        defaultReferencesShouldNotBeFound("codeGCN.specified=false");
    }

    @Test
    @Transactional
    void getAllReferencesByCodeGCNContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeGCN contains DEFAULT_CODE_GCN
        defaultReferencesShouldBeFound("codeGCN.contains=" + DEFAULT_CODE_GCN);

        // Get all the referencesList where codeGCN contains UPDATED_CODE_GCN
        defaultReferencesShouldNotBeFound("codeGCN.contains=" + UPDATED_CODE_GCN);
    }

    @Test
    @Transactional
    void getAllReferencesByCodeGCNNotContainsSomething() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        // Get all the referencesList where codeGCN does not contain DEFAULT_CODE_GCN
        defaultReferencesShouldNotBeFound("codeGCN.doesNotContain=" + DEFAULT_CODE_GCN);

        // Get all the referencesList where codeGCN does not contain UPDATED_CODE_GCN
        defaultReferencesShouldBeFound("codeGCN.doesNotContain=" + UPDATED_CODE_GCN);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultReferencesShouldBeFound(String filter) throws Exception {
        restReferencesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(references.getId().intValue())))
            .andExpect(jsonPath("$.[*].codeLigneAdressage").value(hasItem(DEFAULT_CODE_LIGNE_ADRESSAGE)))
            .andExpect(jsonPath("$.[*].numSIREN").value(hasItem(DEFAULT_NUM_SIREN.intValue())))
            .andExpect(jsonPath("$.[*].raisonSociale").value(hasItem(DEFAULT_RAISON_SOCIALE)))
            .andExpect(jsonPath("$.[*].typeEntit").value(hasItem(DEFAULT_TYPE_ENTIT)))
            .andExpect(jsonPath("$.[*].numSIRET").value(hasItem(DEFAULT_NUM_SIRET.intValue())))
            .andExpect(jsonPath("$.[*].codeRoutage").value(hasItem(DEFAULT_CODE_ROUTAGE)))
            .andExpect(jsonPath("$.[*].libelleCodeRoutage").value(hasItem(DEFAULT_LIBELLE_CODE_ROUTAGE)))
            .andExpect(jsonPath("$.[*].typeCodeRoutage").value(hasItem(DEFAULT_TYPE_CODE_ROUTAGE)))
            .andExpect(jsonPath("$.[*].statutLigneDeFacturation").value(hasItem(DEFAULT_STATUT_LIGNE_DE_FACTURATION)))
            .andExpect(jsonPath("$.[*].flagPlateformeReception").value(hasItem(DEFAULT_FLAG_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].matriculePlateformeReception").value(hasItem(DEFAULT_MATRICULE_PLATEFORME_RECEPTION.intValue())))
            .andExpect(jsonPath("$.[*].libellePlateformeReception").value(hasItem(DEFAULT_LIBELLE_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].donneeContactPlateformeReception").value(hasItem(DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].dateDebutValidite").value(hasItem(DEFAULT_DATE_DEBUT_VALIDITE.toString())))
            .andExpect(jsonPath("$.[*].dateFinValidite").value(hasItem(DEFAULT_DATE_FIN_VALIDITE.toString())))
            .andExpect(jsonPath("$.[*].statutPlateformeReception").value(hasItem(DEFAULT_STATUT_PLATEFORME_RECEPTION)))
            .andExpect(jsonPath("$.[*].gestionEngagementJuridique").value(hasItem(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE.booleanValue())))
            .andExpect(jsonPath("$.[*].gestionService").value(hasItem(DEFAULT_GESTION_SERVICE.booleanValue())))
            .andExpect(
                jsonPath("$.[*].gestionEngagementJuridiqueOuService")
                    .value(hasItem(DEFAULT_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE.booleanValue()))
            )
            .andExpect(jsonPath("$.[*].mOA").value(hasItem(DEFAULT_M_OA.booleanValue())))
            .andExpect(jsonPath("$.[*].mOAUniquement").value(hasItem(DEFAULT_M_OA_UNIQUEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].gestionStatutMiseEnPaiement").value(hasItem(DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT.booleanValue())))
            .andExpect(jsonPath("$.[*].numTVA").value(hasItem(DEFAULT_NUM_TVA)))
            .andExpect(jsonPath("$.[*].codeGCN").value(hasItem(DEFAULT_CODE_GCN)));

        // Check, that the count call also returns 1
        restReferencesMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultReferencesShouldNotBeFound(String filter) throws Exception {
        restReferencesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restReferencesMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingReferences() throws Exception {
        // Get the references
        restReferencesMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReferences() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();

        // Update the references
        References updatedReferences = referencesRepository.findById(references.getId()).get();
        // Disconnect from session so that the updates on updatedReferences are not directly saved in db
        em.detach(updatedReferences);
        updatedReferences
            .codeLigneAdressage(UPDATED_CODE_LIGNE_ADRESSAGE)
            .numSIREN(UPDATED_NUM_SIREN)
            .raisonSociale(UPDATED_RAISON_SOCIALE)
            .typeEntit(UPDATED_TYPE_ENTIT)
            .numSIRET(UPDATED_NUM_SIRET)
            .codeRoutage(UPDATED_CODE_ROUTAGE)
            .libelleCodeRoutage(UPDATED_LIBELLE_CODE_ROUTAGE)
            .typeCodeRoutage(UPDATED_TYPE_CODE_ROUTAGE)
            .statutLigneDeFacturation(UPDATED_STATUT_LIGNE_DE_FACTURATION)
            .flagPlateformeReception(UPDATED_FLAG_PLATEFORME_RECEPTION)
            .matriculePlateformeReception(UPDATED_MATRICULE_PLATEFORME_RECEPTION)
            .libellePlateformeReception(UPDATED_LIBELLE_PLATEFORME_RECEPTION)
            .donneeContactPlateformeReception(UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION)
            .dateDebutValidite(UPDATED_DATE_DEBUT_VALIDITE)
            .dateFinValidite(UPDATED_DATE_FIN_VALIDITE)
            .statutPlateformeReception(UPDATED_STATUT_PLATEFORME_RECEPTION)
            .gestionEngagementJuridique(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE)
            .gestionService(UPDATED_GESTION_SERVICE)
            .gestionEngagementJuridiqueOuService(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE)
            .mOA(UPDATED_M_OA)
            .mOAUniquement(UPDATED_M_OA_UNIQUEMENT)
            .gestionStatutMiseEnPaiement(UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT)
            .numTVA(UPDATED_NUM_TVA)
            .codeGCN(UPDATED_CODE_GCN);
        ReferencesDTO referencesDTO = referencesMapper.toDto(updatedReferences);

        restReferencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, referencesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(referencesDTO))
            )
            .andExpect(status().isOk());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
        References testReferences = referencesList.get(referencesList.size() - 1);
        assertThat(testReferences.getCodeLigneAdressage()).isEqualTo(UPDATED_CODE_LIGNE_ADRESSAGE);
        assertThat(testReferences.getNumSIREN()).isEqualTo(UPDATED_NUM_SIREN);
        assertThat(testReferences.getRaisonSociale()).isEqualTo(UPDATED_RAISON_SOCIALE);
        assertThat(testReferences.getTypeEntit()).isEqualTo(UPDATED_TYPE_ENTIT);
        assertThat(testReferences.getNumSIRET()).isEqualTo(UPDATED_NUM_SIRET);
        assertThat(testReferences.getCodeRoutage()).isEqualTo(UPDATED_CODE_ROUTAGE);
        assertThat(testReferences.getLibelleCodeRoutage()).isEqualTo(UPDATED_LIBELLE_CODE_ROUTAGE);
        assertThat(testReferences.getTypeCodeRoutage()).isEqualTo(UPDATED_TYPE_CODE_ROUTAGE);
        assertThat(testReferences.getStatutLigneDeFacturation()).isEqualTo(UPDATED_STATUT_LIGNE_DE_FACTURATION);
        assertThat(testReferences.getFlagPlateformeReception()).isEqualTo(UPDATED_FLAG_PLATEFORME_RECEPTION);
        assertThat(testReferences.getMatriculePlateformeReception()).isEqualTo(UPDATED_MATRICULE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getLibellePlateformeReception()).isEqualTo(UPDATED_LIBELLE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDonneeContactPlateformeReception()).isEqualTo(UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDateDebutValidite()).isEqualTo(UPDATED_DATE_DEBUT_VALIDITE);
        assertThat(testReferences.getDateFinValidite()).isEqualTo(UPDATED_DATE_FIN_VALIDITE);
        assertThat(testReferences.getStatutPlateformeReception()).isEqualTo(UPDATED_STATUT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getGestionEngagementJuridique()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE);
        assertThat(testReferences.getGestionService()).isEqualTo(UPDATED_GESTION_SERVICE);
        assertThat(testReferences.getGestionEngagementJuridiqueOuService()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);
        assertThat(testReferences.getmOA()).isEqualTo(UPDATED_M_OA);
        assertThat(testReferences.getmOAUniquement()).isEqualTo(UPDATED_M_OA_UNIQUEMENT);
        assertThat(testReferences.getGestionStatutMiseEnPaiement()).isEqualTo(UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT);
        assertThat(testReferences.getNumTVA()).isEqualTo(UPDATED_NUM_TVA);
        assertThat(testReferences.getCodeGCN()).isEqualTo(UPDATED_CODE_GCN);
    }

    @Test
    @Transactional
    void putNonExistingReferences() throws Exception {
        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();
        references.setId(count.incrementAndGet());

        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReferencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, referencesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(referencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReferences() throws Exception {
        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();
        references.setId(count.incrementAndGet());

        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(referencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReferences() throws Exception {
        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();
        references.setId(count.incrementAndGet());

        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferencesMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(referencesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReferencesWithPatch() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();

        // Update the references using partial update
        References partialUpdatedReferences = new References();
        partialUpdatedReferences.setId(references.getId());

        partialUpdatedReferences
            .numSIREN(UPDATED_NUM_SIREN)
            .codeRoutage(UPDATED_CODE_ROUTAGE)
            .libelleCodeRoutage(UPDATED_LIBELLE_CODE_ROUTAGE)
            .typeCodeRoutage(UPDATED_TYPE_CODE_ROUTAGE)
            .flagPlateformeReception(UPDATED_FLAG_PLATEFORME_RECEPTION)
            .matriculePlateformeReception(UPDATED_MATRICULE_PLATEFORME_RECEPTION)
            .libellePlateformeReception(UPDATED_LIBELLE_PLATEFORME_RECEPTION)
            .dateFinValidite(UPDATED_DATE_FIN_VALIDITE)
            .statutPlateformeReception(UPDATED_STATUT_PLATEFORME_RECEPTION)
            .gestionEngagementJuridique(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE)
            .gestionEngagementJuridiqueOuService(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE)
            .mOAUniquement(UPDATED_M_OA_UNIQUEMENT)
            .codeGCN(UPDATED_CODE_GCN);

        restReferencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReferences.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedReferences))
            )
            .andExpect(status().isOk());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
        References testReferences = referencesList.get(referencesList.size() - 1);
        assertThat(testReferences.getCodeLigneAdressage()).isEqualTo(DEFAULT_CODE_LIGNE_ADRESSAGE);
        assertThat(testReferences.getNumSIREN()).isEqualTo(UPDATED_NUM_SIREN);
        assertThat(testReferences.getRaisonSociale()).isEqualTo(DEFAULT_RAISON_SOCIALE);
        assertThat(testReferences.getTypeEntit()).isEqualTo(DEFAULT_TYPE_ENTIT);
        assertThat(testReferences.getNumSIRET()).isEqualTo(DEFAULT_NUM_SIRET);
        assertThat(testReferences.getCodeRoutage()).isEqualTo(UPDATED_CODE_ROUTAGE);
        assertThat(testReferences.getLibelleCodeRoutage()).isEqualTo(UPDATED_LIBELLE_CODE_ROUTAGE);
        assertThat(testReferences.getTypeCodeRoutage()).isEqualTo(UPDATED_TYPE_CODE_ROUTAGE);
        assertThat(testReferences.getStatutLigneDeFacturation()).isEqualTo(DEFAULT_STATUT_LIGNE_DE_FACTURATION);
        assertThat(testReferences.getFlagPlateformeReception()).isEqualTo(UPDATED_FLAG_PLATEFORME_RECEPTION);
        assertThat(testReferences.getMatriculePlateformeReception()).isEqualTo(UPDATED_MATRICULE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getLibellePlateformeReception()).isEqualTo(UPDATED_LIBELLE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDonneeContactPlateformeReception()).isEqualTo(DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDateDebutValidite()).isEqualTo(DEFAULT_DATE_DEBUT_VALIDITE);
        assertThat(testReferences.getDateFinValidite()).isEqualTo(UPDATED_DATE_FIN_VALIDITE);
        assertThat(testReferences.getStatutPlateformeReception()).isEqualTo(UPDATED_STATUT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getGestionEngagementJuridique()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE);
        assertThat(testReferences.getGestionService()).isEqualTo(DEFAULT_GESTION_SERVICE);
        assertThat(testReferences.getGestionEngagementJuridiqueOuService()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);
        assertThat(testReferences.getmOA()).isEqualTo(DEFAULT_M_OA);
        assertThat(testReferences.getmOAUniquement()).isEqualTo(UPDATED_M_OA_UNIQUEMENT);
        assertThat(testReferences.getGestionStatutMiseEnPaiement()).isEqualTo(DEFAULT_GESTION_STATUT_MISE_EN_PAIEMENT);
        assertThat(testReferences.getNumTVA()).isEqualTo(DEFAULT_NUM_TVA);
        assertThat(testReferences.getCodeGCN()).isEqualTo(UPDATED_CODE_GCN);
    }

    @Test
    @Transactional
    void fullUpdateReferencesWithPatch() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();

        // Update the references using partial update
        References partialUpdatedReferences = new References();
        partialUpdatedReferences.setId(references.getId());

        partialUpdatedReferences
            .codeLigneAdressage(UPDATED_CODE_LIGNE_ADRESSAGE)
            .numSIREN(UPDATED_NUM_SIREN)
            .raisonSociale(UPDATED_RAISON_SOCIALE)
            .typeEntit(UPDATED_TYPE_ENTIT)
            .numSIRET(UPDATED_NUM_SIRET)
            .codeRoutage(UPDATED_CODE_ROUTAGE)
            .libelleCodeRoutage(UPDATED_LIBELLE_CODE_ROUTAGE)
            .typeCodeRoutage(UPDATED_TYPE_CODE_ROUTAGE)
            .statutLigneDeFacturation(UPDATED_STATUT_LIGNE_DE_FACTURATION)
            .flagPlateformeReception(UPDATED_FLAG_PLATEFORME_RECEPTION)
            .matriculePlateformeReception(UPDATED_MATRICULE_PLATEFORME_RECEPTION)
            .libellePlateformeReception(UPDATED_LIBELLE_PLATEFORME_RECEPTION)
            .donneeContactPlateformeReception(UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION)
            .dateDebutValidite(UPDATED_DATE_DEBUT_VALIDITE)
            .dateFinValidite(UPDATED_DATE_FIN_VALIDITE)
            .statutPlateformeReception(UPDATED_STATUT_PLATEFORME_RECEPTION)
            .gestionEngagementJuridique(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE)
            .gestionService(UPDATED_GESTION_SERVICE)
            .gestionEngagementJuridiqueOuService(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE)
            .mOA(UPDATED_M_OA)
            .mOAUniquement(UPDATED_M_OA_UNIQUEMENT)
            .gestionStatutMiseEnPaiement(UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT)
            .numTVA(UPDATED_NUM_TVA)
            .codeGCN(UPDATED_CODE_GCN);

        restReferencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReferences.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedReferences))
            )
            .andExpect(status().isOk());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
        References testReferences = referencesList.get(referencesList.size() - 1);
        assertThat(testReferences.getCodeLigneAdressage()).isEqualTo(UPDATED_CODE_LIGNE_ADRESSAGE);
        assertThat(testReferences.getNumSIREN()).isEqualTo(UPDATED_NUM_SIREN);
        assertThat(testReferences.getRaisonSociale()).isEqualTo(UPDATED_RAISON_SOCIALE);
        assertThat(testReferences.getTypeEntit()).isEqualTo(UPDATED_TYPE_ENTIT);
        assertThat(testReferences.getNumSIRET()).isEqualTo(UPDATED_NUM_SIRET);
        assertThat(testReferences.getCodeRoutage()).isEqualTo(UPDATED_CODE_ROUTAGE);
        assertThat(testReferences.getLibelleCodeRoutage()).isEqualTo(UPDATED_LIBELLE_CODE_ROUTAGE);
        assertThat(testReferences.getTypeCodeRoutage()).isEqualTo(UPDATED_TYPE_CODE_ROUTAGE);
        assertThat(testReferences.getStatutLigneDeFacturation()).isEqualTo(UPDATED_STATUT_LIGNE_DE_FACTURATION);
        assertThat(testReferences.getFlagPlateformeReception()).isEqualTo(UPDATED_FLAG_PLATEFORME_RECEPTION);
        assertThat(testReferences.getMatriculePlateformeReception()).isEqualTo(UPDATED_MATRICULE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getLibellePlateformeReception()).isEqualTo(UPDATED_LIBELLE_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDonneeContactPlateformeReception()).isEqualTo(UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getDateDebutValidite()).isEqualTo(UPDATED_DATE_DEBUT_VALIDITE);
        assertThat(testReferences.getDateFinValidite()).isEqualTo(UPDATED_DATE_FIN_VALIDITE);
        assertThat(testReferences.getStatutPlateformeReception()).isEqualTo(UPDATED_STATUT_PLATEFORME_RECEPTION);
        assertThat(testReferences.getGestionEngagementJuridique()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE);
        assertThat(testReferences.getGestionService()).isEqualTo(UPDATED_GESTION_SERVICE);
        assertThat(testReferences.getGestionEngagementJuridiqueOuService()).isEqualTo(UPDATED_GESTION_ENGAGEMENT_JURIDIQUE_OU_SERVICE);
        assertThat(testReferences.getmOA()).isEqualTo(UPDATED_M_OA);
        assertThat(testReferences.getmOAUniquement()).isEqualTo(UPDATED_M_OA_UNIQUEMENT);
        assertThat(testReferences.getGestionStatutMiseEnPaiement()).isEqualTo(UPDATED_GESTION_STATUT_MISE_EN_PAIEMENT);
        assertThat(testReferences.getNumTVA()).isEqualTo(UPDATED_NUM_TVA);
        assertThat(testReferences.getCodeGCN()).isEqualTo(UPDATED_CODE_GCN);
    }

    @Test
    @Transactional
    void patchNonExistingReferences() throws Exception {
        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();
        references.setId(count.incrementAndGet());

        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReferencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, referencesDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(referencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReferences() throws Exception {
        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();
        references.setId(count.incrementAndGet());

        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(referencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReferences() throws Exception {
        int databaseSizeBeforeUpdate = referencesRepository.findAll().size();
        references.setId(count.incrementAndGet());

        // Create the References
        ReferencesDTO referencesDTO = referencesMapper.toDto(references);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReferencesMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(referencesDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the References in the database
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReferences() throws Exception {
        // Initialize the database
        referencesRepository.saveAndFlush(references);

        int databaseSizeBeforeDelete = referencesRepository.findAll().size();

        // Delete the references
        restReferencesMockMvc
            .perform(delete(ENTITY_API_URL_ID, references.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<References> referencesList = referencesRepository.findAll();
        assertThat(referencesList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
