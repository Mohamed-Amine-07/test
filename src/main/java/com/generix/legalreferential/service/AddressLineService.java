package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestAdresseLigneFlux14DTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.AddressLine}.
 */
public interface AddressLineService {
    /**
     * Save a addressLine.
     *
     * @param addressLineDTO the entity to save.
     * @return the persisted entity.
     */
    AddressLineDTO save(AddressLineDTO addressLineDTO);

    void deleteAnnuaireAddresseLine(String language, Long idInstance);

    AnnuaireAddressLineRequestResponse createAnnuaireAddresseLine(
        AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody,
        List<String> rattachements,
        String language
    );
    AddressLineDTO updateAdressLigneFromFlux14(RequestAdresseLigneFlux14DTO requestAdresseLigneFlux14DTO);

    void validateRequestForAdresseLine(
        String sirenValue,
        String siretValue,
        String routingCodeValue,
        String matriculePlateforme,
        String suffixe,
        String dateDebutEffet,
        String dateFinEffet,
        Boolean isForAdd
    );

    boolean isUniqueForPeriod(
        String siren,
        String addressSuffix,
        String siret,
        String routingCodeID,
        LocalDate startDate,
        LocalDate endDate,
        String platformMatricule
    );

    /**
     * Updates a addressLine.
     *
     * @param addressLineDTO the entity to update.
     * @return the persisted entity.
     */
    AddressLineDTO update(AddressLineDTO addressLineDTO);

    /**
     * Partially updates a addressLine.
     *
     * @param addressLineDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AddressLineDTO> partialUpdate(AddressLineDTO addressLineDTO);

    /**
     * Get all the addressLines.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<AddressLineDTO> findAll(Pageable pageable);

    /**
     * Get the "id" addressLine.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AddressLineDTO> findOne(Long id);

    /**
     * Delete the "id" addressLine.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    /**
     * Search by Criteria
     *
     * @param addressLineRequest
     * @return
     */
    AnnuaireAddressLineResponse searchByCriteria(AnnuaireAddressLineRequest addressLineRequest);

    Optional<AnnuaireAddressLineDTO> findByIdentifiantAdressage(
        String identifiantAdressage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    );

    AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs);

    AnnuaireAddressLineRequestResponse patchAnnuaireAdresseLine(
        Long idInstance,
        AnnuaireAdressLinePutRequestBody updateBody,
        List<String> rattachements,
        String language
    );
}
