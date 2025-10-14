package com.generix.legalreferential.servicev2;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.ChampCodeRoutage;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import java.util.*;
import com.generix.legalreferential.dtov2.annuaire.CodeRoutageExistingInfo;

public interface IRoutingCodeServiceV2 {

  RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO);
  void delete(Long id);
  void validateRequestRoutingcode(String siret, String typeIdentifiantRoutage, String identifiantRoutage, Boolean update, Long routingCodeId);
  CodeRoutagePayloadHisto getCodeRoutageByIdInstance(Integer idInstance, List<ChampCodeRoutage> champs);

  CodeRoutagePost201Response patchCodeRoutage(String acceptLanguage, Integer idInstance, UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody, List<String> ppFRattachements);

  CodeRoutagePost201Response updateCodeRoutage(String acceptLanguage, Integer idInstance, UpdatePutCodeRoutageBody updatePutCodeRoutageBody, List<String> ppFRattachements);

  CodeRoutagePost201Response createAnnuaireCodeRoutage(String acceptLanguage, CreateCodeRoutageBody createCodeRoutageBody);

  CodeRoutageRecherchePost200Response searchByCriteria(SearchCodeRoutage searchCodeRoutage);

  Optional<CodeRoutagePayloadHistoUleEta> findByIdentifiantRoutageAndSiret(String siret, String identifiantRoutage, Date dateObservation, List<ChampCodeRoutage> champs, List<String> inclure);

  /**
   * Find existing routing code by identifiantRoutage and siret (any status),
   * returns Optional of minimal info (idInstance, administrativeStatus) when found.
   */
  Optional<CodeRoutageExistingInfo> findExistingInfoByIdentifiantRoutageAndSiret(String identifiantRoutage, String siret);

}
