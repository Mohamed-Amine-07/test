package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.RoutingCodeDTO;

import java.time.LocalDate;
import java.util.List;

import java.util.Optional;

import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.RoutingCode}.
 */
public interface RoutingCodeService {
    /**
     * Save a routingCode.
     *
     * @param routingCodeDTO the entity to save.
     * @return the persisted entity.
     */
    RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO);

    /**
     * Updates a routingCode.
     *
     * @param routingCodeDTO the entity to update.
     * @return the persisted entity.
     */
    RoutingCodeDTO update(RoutingCodeDTO routingCodeDTO);

    /**
     * Partially updates a routingCode.
     *
     * @param routingCodeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RoutingCodeDTO> partialUpdate(RoutingCodeDTO routingCodeDTO);

    /**
     * Get all the routingCodes.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RoutingCodeDTO> findAll(Pageable pageable);

    /**
     * Get the "id" routingCode.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RoutingCodeDTO> findOne(Long id);

    /**
     * Delete the "id" routingCode.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
    Optional<RoutingCodeDTO> findByRoutingCodeID(String routingCodeID);
    Optional<RoutingCodeDTO> findBySiretAndCodeRoutage(
        String siret,
        String identifiantAdressage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    );

    AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest);

    AnnuaireCodeRoutageRequest getCodeRoutageByIdInstance (Long idInstance ,List<String> champs);
}
