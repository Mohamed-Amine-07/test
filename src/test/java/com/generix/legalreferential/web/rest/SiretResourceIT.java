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
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.mapper.SiretMapper;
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
 * Integration tests for the {@link SiretResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = { "ROLE_ADMIN" })
class SiretResourceIT {

    private static final String DEFAULT_SIRET_NUM = "AAAAAAAAAA";
    private static final String UPDATED_SIRET_NUM = "BBBBBBBBBB";

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/sirets";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private SiretRepository siretRepository;

    @Autowired
    private SiretMapper siretMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSiretMockMvc;

    private Siret siret;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siret createEntity(EntityManager em) {
        Siret siret = new Siret().siretNum(DEFAULT_SIRET_NUM).modificationDate(DEFAULT_MODIFICATION_DATE);
        return siret;
    }

    /**
     * Create an updated entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siret createUpdatedEntity(EntityManager em) {
        Siret siret = new Siret().siretNum(UPDATED_SIRET_NUM).modificationDate(UPDATED_MODIFICATION_DATE);
        return siret;
    }

    @BeforeEach
    public void initTest() {
        siret = createEntity(em);
    }

    @Test
    @Transactional
    void createSiret() throws Exception {
        int databaseSizeBeforeCreate = siretRepository.findAll().size();
        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);
        restSiretMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isCreated());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeCreate + 1);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(DEFAULT_SIRET_NUM);
        assertThat(testSiret.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void createSiretWithExistingId() throws Exception {
        // Create the Siret with an existing ID
        siret.setId(1L);
        SiretDTO siretDTO = siretMapper.toDto(siret);

        int databaseSizeBeforeCreate = siretRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSiretMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSiretNumIsRequired() throws Exception {
        int databaseSizeBeforeTest = siretRepository.findAll().size();
        // set the field null
        siret.setSiretNum(null);

        // Create the Siret, which fails.
        SiretDTO siretDTO = siretMapper.toDto(siret);

        restSiretMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSirets() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList
        restSiretMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(siret.getId().intValue())))
            .andExpect(jsonPath("$.[*].siretNum").value(hasItem(DEFAULT_SIRET_NUM)))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));
    }

    @Test
    @Transactional
    void getSiret() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get the siret
        restSiretMockMvc
            .perform(get(ENTITY_API_URL_ID, siret.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(siret.getId().intValue()))
            .andExpect(jsonPath("$.siretNum").value(DEFAULT_SIRET_NUM))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()));
    }

    @Test
    @Transactional
    void getSiretsByIdFiltering() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        Long id = siret.getId();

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
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where siretNum equals to DEFAULT_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.equals=" + DEFAULT_SIRET_NUM);

        // Get all the siretList where siretNum equals to UPDATED_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.equals=" + UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumIsInShouldWork() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where siretNum in DEFAULT_SIRET_NUM or UPDATED_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.in=" + DEFAULT_SIRET_NUM + "," + UPDATED_SIRET_NUM);

        // Get all the siretList where siretNum equals to UPDATED_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.in=" + UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where siretNum is not null
        defaultSiretShouldBeFound("siretNum.specified=true");

        // Get all the siretList where siretNum is null
        defaultSiretShouldNotBeFound("siretNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumContainsSomething() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where siretNum contains DEFAULT_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.contains=" + DEFAULT_SIRET_NUM);

        // Get all the siretList where siretNum contains UPDATED_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.contains=" + UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsBySiretNumNotContainsSomething() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where siretNum does not contain DEFAULT_SIRET_NUM
        defaultSiretShouldNotBeFound("siretNum.doesNotContain=" + DEFAULT_SIRET_NUM);

        // Get all the siretList where siretNum does not contain UPDATED_SIRET_NUM
        defaultSiretShouldBeFound("siretNum.doesNotContain=" + UPDATED_SIRET_NUM);
    }

    @Test
    @Transactional
    void getAllSiretsByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where modificationDate equals to DEFAULT_MODIFICATION_DATE
        defaultSiretShouldBeFound("modificationDate.equals=" + DEFAULT_MODIFICATION_DATE);

        // Get all the siretList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultSiretShouldNotBeFound("modificationDate.equals=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllSiretsByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where modificationDate in DEFAULT_MODIFICATION_DATE or UPDATED_MODIFICATION_DATE
        defaultSiretShouldBeFound("modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE);

        // Get all the siretList where modificationDate equals to UPDATED_MODIFICATION_DATE
        defaultSiretShouldNotBeFound("modificationDate.in=" + UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void getAllSiretsByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        // Get all the siretList where modificationDate is not null
        defaultSiretShouldBeFound("modificationDate.specified=true");

        // Get all the siretList where modificationDate is null
        defaultSiretShouldNotBeFound("modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSiretsByPkRoutingCodeIsEqualToSomething() throws Exception {
        RoutingCode pkRoutingCode;
        if (TestUtil.findAll(em, RoutingCode.class).isEmpty()) {
            siretRepository.saveAndFlush(siret);
            pkRoutingCode = RoutingCodeResourceIT.createEntity(em);
        } else {
            pkRoutingCode = TestUtil.findAll(em, RoutingCode.class).get(0);
        }
        em.persist(pkRoutingCode);
        em.flush();
        siret.addPkRoutingCode(pkRoutingCode);
        siretRepository.saveAndFlush(siret);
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
        if (TestUtil.findAll(em, AddressLine.class).isEmpty()) {
            siretRepository.saveAndFlush(siret);
            pkAddressLine = AddressLineResourceIT.createEntity(em);
        } else {
            pkAddressLine = TestUtil.findAll(em, AddressLine.class).get(0);
        }
        em.persist(pkAddressLine);
        em.flush();
        siret.addPkAddressLine(pkAddressLine);
        siretRepository.saveAndFlush(siret);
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
        if (TestUtil.findAll(em, Siren.class).isEmpty()) {
            siretRepository.saveAndFlush(siret);
            fkSiretSiren = SirenResourceIT.createEntity(em);
        } else {
            fkSiretSiren = TestUtil.findAll(em, Siren.class).get(0);
        }
        em.persist(fkSiretSiren);
        em.flush();
        siret.setFkSiretSiren(fkSiretSiren);
        siretRepository.saveAndFlush(siret);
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
        restSiretMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(siret.getId().intValue())))
            .andExpect(jsonPath("$.[*].siretNum").value(hasItem(DEFAULT_SIRET_NUM)))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())));

        // Check, that the count call also returns 1
        restSiretMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSiretShouldNotBeFound(String filter) throws Exception {
        restSiretMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSiretMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSiret() throws Exception {
        // Get the siret
        restSiretMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSiret() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        int databaseSizeBeforeUpdate = siretRepository.findAll().size();

        // Update the siret
        Siret updatedSiret = siretRepository.findById(siret.getId()).get();
        // Disconnect from session so that the updates on updatedSiret are not directly saved in db
        em.detach(updatedSiret);
        updatedSiret.siretNum(UPDATED_SIRET_NUM).modificationDate(UPDATED_MODIFICATION_DATE);
        SiretDTO siretDTO = siretMapper.toDto(updatedSiret);

        restSiretMockMvc
            .perform(
                put(ENTITY_API_URL_ID, siretDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(UPDATED_SIRET_NUM);
        assertThat(testSiret.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void putNonExistingSiret() throws Exception {
        int databaseSizeBeforeUpdate = siretRepository.findAll().size();
        siret.setId(count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSiretMockMvc
            .perform(
                put(ENTITY_API_URL_ID, siretDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSiret() throws Exception {
        int databaseSizeBeforeUpdate = siretRepository.findAll().size();
        siret.setId(count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSiretMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSiret() throws Exception {
        int databaseSizeBeforeUpdate = siretRepository.findAll().size();
        siret.setId(count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSiretMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSiretWithPatch() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        int databaseSizeBeforeUpdate = siretRepository.findAll().size();

        // Update the siret using partial update
        Siret partialUpdatedSiret = new Siret();
        partialUpdatedSiret.setId(siret.getId());

        partialUpdatedSiret.siretNum(UPDATED_SIRET_NUM);

        restSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSiret.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiret))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(UPDATED_SIRET_NUM);
        assertThat(testSiret.getModificationDate()).isEqualTo(DEFAULT_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void fullUpdateSiretWithPatch() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        int databaseSizeBeforeUpdate = siretRepository.findAll().size();

        // Update the siret using partial update
        Siret partialUpdatedSiret = new Siret();
        partialUpdatedSiret.setId(siret.getId());

        partialUpdatedSiret.siretNum(UPDATED_SIRET_NUM).modificationDate(UPDATED_MODIFICATION_DATE);

        restSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSiret.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSiret))
            )
            .andExpect(status().isOk());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
        Siret testSiret = siretList.get(siretList.size() - 1);
        assertThat(testSiret.getSiretNum()).isEqualTo(UPDATED_SIRET_NUM);
        assertThat(testSiret.getModificationDate()).isEqualTo(UPDATED_MODIFICATION_DATE);
    }

    @Test
    @Transactional
    void patchNonExistingSiret() throws Exception {
        int databaseSizeBeforeUpdate = siretRepository.findAll().size();
        siret.setId(count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, siretDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSiret() throws Exception {
        int databaseSizeBeforeUpdate = siretRepository.findAll().size();
        siret.setId(count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSiretMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSiret() throws Exception {
        int databaseSizeBeforeUpdate = siretRepository.findAll().size();
        siret.setId(count.incrementAndGet());

        // Create the Siret
        SiretDTO siretDTO = siretMapper.toDto(siret);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSiretMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(siretDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Siret in the database
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSiret() throws Exception {
        // Initialize the database
        siretRepository.saveAndFlush(siret);

        int databaseSizeBeforeDelete = siretRepository.findAll().size();

        // Delete the siret
        restSiretMockMvc
            .perform(delete(ENTITY_API_URL_ID, siret.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Siret> siretList = siretRepository.findAll();
        assertThat(siretList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
