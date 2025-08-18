package com.generix.legalreferential.servicev2;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.search.SearchLigneAnnuaire;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import feign.FeignException;
import java.time.LocalDate;
import java.util.*;

/**
 * Service Interface for managing {@link com.generix.legalreferential.domain.AddressLine}.
 */
public interface IAddressLineServiceV2 {
    AddressLineDTO save(AddressLineDTO addressLineDTO);

    InlineResponse200 findLigneAnnuaireByIdentifiantAdressage(
        String identifiantAdressage,
        LocalDate dateObservation,
        List<ChampLigneAnnuaire> champs,
        List<AddressLineInclureFields> inclure
    );

    LigneAnnuairePayloadHisto findLigneAnnuaireByInstanceId(
        Integer idInstance,
        UUID requestId,
        String acceptLanguage,
        List<ChampLigneAnnuaire> champs
    );

    void deleteAnnuaireAddresseLine(Integer idInstance, UUID requestId, String acceptLanguage, List<String> ppFRattachements);

    AnnuaireException extractDetailsFromFeignException(FeignException e);
    boolean isUniqueForPeriod(
        String siren,
        String addressSuffix,
        String siret,
        String routingCodeID,
        LocalDate startDate,
        LocalDate endDate,
        String platformMatricule
    );

    LigneAnnuairePost201Response patchAnnuaireAdresseLine(
        Integer idInstance,
        UpdatePatchLigneAnnuaireBody updatePatchLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    );

    void validateRequestForAdresseLine(
        String sirenValue,
        String siretValue,
        String routingCodeValue,
        String matriculePlateforme,
        String suffixe,
        String dateDebutEffet,
        String dateFinEffet,
        Boolean isForAdd,
        Boolean flux14Request
    );
    LigneAnnuairePost201Response CreateligneAnnuaire(
        CreateLigneAnnuaireBody createLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    );

    LigneAnnuairePost201Response PutligneAnnuaireByIdInstanceid(
        Integer idInstance,
        UpdatePutLigneAnnuaireBody updatePutLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    );

    LigneAnnuaireRecherchePost200Response searchLigneAnnuaire(String acceptLanguage, SearchLigneAnnuaire request);
}
