package com.byzaneo.generix.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.byzaneo.generix.IntegrationTest;
import com.byzaneo.generix.domain.ReferenceDetails;
import com.byzaneo.generix.domain.enumeration.FlagDestinationPdp;
import com.byzaneo.generix.domain.enumeration.Statut;
import com.byzaneo.generix.repository.ReferenceDetailsRepository;
import com.byzaneo.generix.service.dto.ReferenceDetailsDTO;
import com.byzaneo.generix.service.mapper.ReferenceDetailsMapper;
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
            .getsionStatutMisePaiement(DEFAULT_GETSION_STATUT_MISE_PAIEMENT);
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
            .getsionStatutMisePaiement(UPDATED_GETSION_STATUT_MISE_PAIEMENT);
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
            .andExpect(jsonPath("$.[*].getsionStatutMisePaiement").value(hasItem(DEFAULT_GETSION_STATUT_MISE_PAIEMENT.booleanValue())));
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
            .andExpect(jsonPath("$.getsionStatutMisePaiement").value(DEFAULT_GETSION_STATUT_MISE_PAIEMENT.booleanValue()));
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
            .getsionStatutMisePaiement(UPDATED_GETSION_STATUT_MISE_PAIEMENT);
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
            .getsionStatutMisePaiement(UPDATED_GETSION_STATUT_MISE_PAIEMENT);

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
