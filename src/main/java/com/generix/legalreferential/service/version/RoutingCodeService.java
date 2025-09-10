package com.generix.legalreferential.service.version;

import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.common.*;
import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.request.common.*;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireResponse;
import java.time.LocalDate;
import java.util.*;
import org.springframework.data.domain.*;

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

    AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(
        String language,
        AnnuaireCodeRoutageCreateRequestCommon annuaireCodeRoutageRequest
    );

    AnnuaireRoutingCodeDTOCommon getCodeRoutageByIdInstance(Long idInstance, List<String> champs);

    AnnuaireCodeRoutageResponse updateCodeRoutage(
        String language,
        Long idInstance,
        AnnuaireCodeRoutageUpdateRequestCommon updateBody,
        List<String> rattachements
    );

    AnnuaireCodeRoutageResponse patchCodeRoutage(
        String language,
        Long idInstance,
        AnnuaireCodeRoutageUpdateRequestCommon updateBody,
        List<String> rattachements
    );

    Optional<AnnuaireRoutingCodeWithSirenAndSiretCommon> findByIdentifiantRoutageAndSiret(
        String siret,
        String identifiantRoutage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    );

    IAnnuaireResponse searchByCriteria(AnnuaireRoutingCodeFiltresDTO annuaireRoutingCodeFiltresDTO);

    void validateRequestRoutingcode(
        String siret,
        String typeIdentifiantRoutage,
        String identifiantRoutage,
        Boolean update,
        Long routingCodeId
    );

    RoutingCodeDTO updateRoutingCodeFromFlux14(RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO);

    Optional<RoutingCodeDTO> findLatestActiveRoutingCodeAndSiret(String routingCodeID, String siret);

    Optional<RoutingCodeDTO> findByRoutingCodeAndSiret(String routingCodeID, String siret);
}
