package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.request.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireAddressLineResponse;

public interface LigneAnnuaireRepositoryCustom {
    SearchAnnuaireAddressLineResponse searchLigneAnnuaire(SearchLigneAnnuaireRequest request);

}
