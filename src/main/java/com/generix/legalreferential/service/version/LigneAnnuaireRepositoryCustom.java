package com.generix.legalreferential.service.version;

import com.generix.legalreferential.service.dto.custom.request.v1.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireSearchResponse;

public interface LigneAnnuaireRepositoryCustom {
    IAnnuaireSearchResponse searchLigneAnnuaire(SearchLigneAnnuaireRequest request);
}
