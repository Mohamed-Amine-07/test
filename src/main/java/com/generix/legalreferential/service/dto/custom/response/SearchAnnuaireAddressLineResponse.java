package com.generix.legalreferential.service.dto.custom.response;

import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.v1.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireSearchResponse;
import java.io.Serializable;
import java.util.List;

public class SearchAnnuaireAddressLineResponse implements IAnnuaireSearchResponse, Serializable {

    private static final long serialVersionUID = 255813131966242575L;

    private SearchLigneAnnuaireRequest recherche;
    private Long nombre_total_resultats;
    private List<AnnuaireAddressLineDTO> resultats;

    public SearchAnnuaireAddressLineResponse() {}

    public SearchAnnuaireAddressLineResponse(
        SearchLigneAnnuaireRequest recherche,
        Long nombre_total_resultats,
        List<AnnuaireAddressLineDTO> resultats
    ) {
        this.recherche = recherche;
        this.nombre_total_resultats = nombre_total_resultats;
        this.resultats = resultats;
    }

    public SearchLigneAnnuaireRequest getRecherche() {
        return recherche;
    }

    public void setRecherche(SearchLigneAnnuaireRequest recherche) {
        this.recherche = recherche;
    }

    public Long getNombre_total_resultats() {
        return nombre_total_resultats;
    }

    public void setNombre_total_resultats(Long nombre_total_resultats) {
        this.nombre_total_resultats = nombre_total_resultats;
    }

    public List<AnnuaireAddressLineDTO> getResultats() {
        return resultats;
    }

    public void setResultats(List<AnnuaireAddressLineDTO> resultats) {
        this.resultats = resultats;
    }
}
