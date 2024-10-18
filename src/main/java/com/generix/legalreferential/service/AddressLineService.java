package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.UpdatePatchLigneAnnuaireBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineAddRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineAddResponse;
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

    void deleteAnnuaireAddresseLine(Long idInstance);
    AnnuaireAddressLineAddResponse annuaireAddresseLineAdd(AnnuaireAdressLineAddRequest annuaireAdressLineAddRequest , List<String> rattachements);
   void validateCreateLigneAnnuaireRequest(List<String> rattachements);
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
    AnnuaireAddressLineAddResponse patchLigneAnnuaireAdresseLine(Long idInstance, UpdatePatchLigneAnnuaireBody updateBody);
}
