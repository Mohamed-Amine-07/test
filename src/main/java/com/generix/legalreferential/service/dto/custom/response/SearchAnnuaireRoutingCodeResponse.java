package com.generix.legalreferential.service.dto.custom.response;

import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireResponse;
import java.io.Serializable;
import java.util.List;

public class SearchAnnuaireRoutingCodeResponse implements IAnnuaireResponse, Serializable {

    private static final long serialVersionUID = 255813131966242575L;

    private AnnuaireRoutingCodeFiltresDTO recherche;
    private Long nombre_total_resultats;
    private List<AnnuaireRoutingCodeWithSirenAndSiret> resultats;

    public SearchAnnuaireRoutingCodeResponse() {}

    public SearchAnnuaireRoutingCodeResponse(
        Long nombre_total_resultats,
        AnnuaireRoutingCodeFiltresDTO recherche,
        List<AnnuaireRoutingCodeWithSirenAndSiret> resultats
    ) {
        this.nombre_total_resultats = nombre_total_resultats;
        this.recherche = recherche;
        this.resultats = resultats;
    }

    public Long getNombre_total_resultats() {
        return this.nombre_total_resultats;
    }

    public void setNombre_total_resultats(Long nombre_total_resultats) {
        this.nombre_total_resultats = nombre_total_resultats;
    }

    public AnnuaireRoutingCodeFiltresDTO getRecherche() {
        return this.recherche;
    }

    public void setRecherche(AnnuaireRoutingCodeFiltresDTO recherche) {
        this.recherche = recherche;
    }

    public List<AnnuaireRoutingCodeWithSirenAndSiret> getResultats() {
        return this.resultats;
    }

    public void setResultats(List<AnnuaireRoutingCodeWithSirenAndSiret> resultats) {
        this.resultats = resultats;
    }
}
