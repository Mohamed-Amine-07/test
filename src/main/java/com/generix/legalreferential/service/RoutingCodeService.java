package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeDto;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageUpdateRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireRoutingCodeResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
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
    AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(String language, AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest);

    AnnuaireRoutingCodeDto getCodeRoutageByIdInstance(Long idInstance, List<String> champs);

    AnnuaireCodeRoutageResponse updateCodeRoutage(
        String language,
        Long idInstance,
        AnnuaireCodeRoutageUpdateRequest updateBody,
        List<String> rattachements
    );

    AnnuaireCodeRoutageResponse patchCodeRoutage(
        String language,
        Long idInstance,
        AnnuaireCodeRoutageUpdateRequest updateBody,
        List<String> rattachements
    );

    Optional<AnnuaireRoutingCodeWithSirenAndSiret> findByIdentifiantRoutageAndSiret(
        String siret,
        String identifiantRoutage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    );

    SearchAnnuaireRoutingCodeResponse searchByCriteria(AnnuaireRoutingCodeFiltresDTO annuaireRoutingCodeFiltresDTO);
    void validateRequestRoutingcode(
        String siret,
        String typeIdentifiantRoutage,
        String identifiantRoutage,
        Boolean update,
        Long routingCodeId
    );

    RoutingCodeDTO updateRoutingCodeFromFlux14(RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO);

    Optional<RoutingCodeDTO> findByRoutingCodeIDAndSiret(String routingCodeID , String siret);

}
