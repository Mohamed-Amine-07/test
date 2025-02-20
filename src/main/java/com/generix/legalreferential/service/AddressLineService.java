package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import com.generix.legalreferential.service.dto.validation.SirenNumberConstraint;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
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
    AddressLineDTO updateAdressLigneFromFlux14(RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO);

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

    /**
     * Finds an {@link AddressLineDTO} by the provided criteria including Siren, effect begin date, Siret, routing identifier,
     * and address suffix. The method delegates the search to the repository and then maps the result to a DTO.
     *
     * @param siren The Siren number associated with the address line. This value must not be null and should be a valid Siren number.
     * @param dateDebutEffet The effect begin date of the address line. This value must not be null and should follow the required date format.
     * @param siret The Siret number associated with the address line (optional).
     * @param identifiantRoutage The routing code identifier associated with the address line (optional).
     * @param suffix The suffix of the address line (optional).
     * @return The corresponding {@link Optional<AddressLineDTO>} if a matching address line is found, or null if no matching address line is found.
     */
    Optional<AddressLineDTO> findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
        @Nonnull @SirenNumberConstraint String siren,
        @Nonnull @DateFormatConstraint String dateDebutEffet,
        @Nullable String siret,
        @Nullable String identifiantRoutage,
        @Nullable String suffix
    );


    List<String> getUserRoles();


    public SearchAnnuaireAddressLineResponse searchLigneAnnuaire(SearchLigneAnnuaireRequest request);

}
