package com.generix.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.generix.IntegrationTest;
import com.generix.domain.References;
import com.generix.repository.ReferencesRepository;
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

    private static final Long DEFAULT_NUM_SIREN = 1L;
    private static final Long UPDATED_NUM_SIREN = 2L;

    private static final String DEFAULT_RAISON_SOCIALE = "AAAAAAAAAA";
    private static final String UPDATED_RAISON_SOCIALE = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_ENTIT = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_ENTIT = "BBBBBBBBBB";

    private static final Long DEFAULT_NUM_SIRET = 1L;
    private static final Long UPDATED_NUM_SIRET = 2L;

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

    private static final Long DEFAULT_MATRICULE_PLATEFORME_RECEPTION = 1L;
    private static final Long UPDATED_MATRICULE_PLATEFORME_RECEPTION = 2L;

    private static final String DEFAULT_LIBELLE_PLATEFORME_RECEPTION = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE_PLATEFORME_RECEPTION = "BBBBBBBBBB";

    private static final String DEFAULT_DONNEE_CONTACT_PLATEFORME_RECEPTION = "AAAAAAAAAA";
    private static final String UPDATED_DONNEE_CONTACT_PLATEFORME_RECEPTION = "BBBBBBBBBB";

    private static final Instant DEFAULT_DATE_DEBUT_VALIDITE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_DEBUT_VALIDITE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATEFIN_VALIDITE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATEFIN_VALIDITE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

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
            .datefinValidite(DEFAULT_DATEFIN_VALIDITE)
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
            .datefinValidite(UPDATED_DATEFIN_VALIDITE)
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
        assertThat(testReferences.getDatefinValidite()).isEqualTo(DEFAULT_DATEFIN_VALIDITE);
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
            .andExpect(jsonPath("$.[*].datefinValidite").value(hasItem(DEFAULT_DATEFIN_VALIDITE.toString())))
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
            .andExpect(jsonPath("$.datefinValidite").value(DEFAULT_DATEFIN_VALIDITE.toString()))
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
            .datefinValidite(UPDATED_DATEFIN_VALIDITE)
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
        assertThat(testReferences.getDatefinValidite()).isEqualTo(UPDATED_DATEFIN_VALIDITE);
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
            .datefinValidite(UPDATED_DATEFIN_VALIDITE)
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
        assertThat(testReferences.getDatefinValidite()).isEqualTo(UPDATED_DATEFIN_VALIDITE);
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
            .datefinValidite(UPDATED_DATEFIN_VALIDITE)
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
        assertThat(testReferences.getDatefinValidite()).isEqualTo(UPDATED_DATEFIN_VALIDITE);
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
