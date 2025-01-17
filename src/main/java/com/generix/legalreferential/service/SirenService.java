package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireSirenResponse;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.Siren}.
 */
public interface SirenService {
    /**
     * Save a siren.
     *
     * @param sirenDTO the entity to save.
     * @return the persisted entity.
     */
    SirenDTO save(SirenDTO sirenDTO);

    /**
     * Updates a siren.
     *
     * @param sirenDTO the entity to update.
     * @return the persisted entity.
     */
    SirenDTO update(SirenDTO sirenDTO);

    /**
     * Partially updates a siren.
     *
     * @param sirenDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SirenDTO> partialUpdate(SirenDTO sirenDTO);

    /**
     * Get all the sirens.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SirenDTO> findAll(Pageable pageable);

    /**
     * Get the "id" siren.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SirenDTO> findOne(Long id);

    Optional<SirenDTO> findBySiern(String siren);

    /**
     * Delete the "id" siren.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    /**
     * Find Siren By siren
     *
     * @param siren sirenNum
     * @return the entity
     */
    Optional<AnnuaireSirenResponse> findByCodeInseeAndEnvigueur(String siren, LocalDate dateObservation, List<String> champs);

    /**
     * Find Siren By idInstance
     *
     * @param siren sirenNum
     * @return the entity
     */
    Optional<AnnuaireSirenResponse> findByIdInstance(Long siren, List<String> champs);

    SearchAnnuaireSirenResponse searchByCriteria(AnnuaireSirenRequestFiltresDTO annuaireSirenRequestFiltresDTO);

    /**
     * Methode used to update Siren from incoming flux 14 request
     * @param requestFlux14SirenDTO
     * @return
     */
    SirenDTO updateSirenFromFlux14(RequestFlux14SirenDTO requestFlux14SirenDTO);
}
