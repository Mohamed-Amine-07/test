package com.generix.legalreferential.service.version;

import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireSiretWithSirenDTO;
import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SiretDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSiretResponse;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireSearchResponse;
import java.time.LocalDate;
import java.util.*;
import org.springframework.data.domain.*;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Siret}.
 */
public interface SiretService {
    /**
     * Save a siret.
     *
     * @param siretDTO the entity to save.
     * @return the persisted entity.
     */
    SiretDTO save(SiretDTO siretDTO);

    SiretDTO findBysiret(String siret);

    /**
     * Updates a siret.
     *
     * @param siretDTO the entity to update.
     * @return the persisted entity.
     */
    SiretDTO update(SiretDTO siretDTO);

    /**
     * Partially updates a siret.
     *
     * @param siretDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SiretDTO> partialUpdate(SiretDTO siretDTO);

    /**
     * Get all the sirets.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SiretDTO> findAll(Pageable pageable);

    /**
     * Get the "id" siret.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SiretDTO> findOne(Long id);

    /**
     * Delete the "id" siret.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    /**
     * Find Siret By instanceID
     *
     * @param instanceID instanceID
     * @param champs     list of field to be set
     * @return the entity
     */
    Optional<AnnuaireSiretResponse> findByIdInstance(Long instanceID, List<String> champs);

    /**
     * Find Siret By codeInsee
     *
     * @param codeInsee       instanceID
     * @param dateObservation observation date
     * @param champs          list of field to be set
     * @param inclure         list of object to be set
     * @return the entity
     */
    Optional<AnnuaireSiretWithSirenDTO> findByCodeInseeAndEnvigueur(
        String codeInsee,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    );

    IAnnuaireSearchResponse searchByCriteria(AnnuaireSiretRequestFiltresDTO annuaireSiretRequestFiltresDTO);

    Optional<SiretDTO> findBySiret(String siret);

    SiretDTO updateSiretFromFlux14(RequestFlux14SiretDTO requestFlux14SiretDTO);

    Optional<SiretDTO> findLatestActiveSiret(String siret);
}
