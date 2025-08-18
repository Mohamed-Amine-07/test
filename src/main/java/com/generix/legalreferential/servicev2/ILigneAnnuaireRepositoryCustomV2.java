package com.generix.legalreferential.servicev2;

import com.generix.legalreferential.dtov2.response.LigneAnnuaireRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.SearchLigneAnnuaire;

public interface ILigneAnnuaireRepositoryCustomV2 {
    LigneAnnuaireRecherchePost200Response searchLigneAnnuaire(SearchLigneAnnuaire request);
}
