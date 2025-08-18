package com.generix.legalreferential.service.dto.custom.response;

import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireSirenRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.response.common.IAnnuaireSearchResponse;
import java.io.Serializable;
import java.util.List;

public class SearchAnnuaireSirenResponse implements IAnnuaireSearchResponse, Serializable {

    private static final long serialVersionUID = 2502022337783364024L;

    private AnnuaireSirenRequestFiltresDTO recherche;
    private Long nombre_total_resultats;
    private List<AnnuaireSirenResponse> resultats;

    public SearchAnnuaireSirenResponse() {}

    public SearchAnnuaireSirenResponse(
        AnnuaireSirenRequestFiltresDTO recherche,
        Long nombre_total_resultats,
        List<AnnuaireSirenResponse> resultats
    ) {
        this.recherche = recherche;
        this.nombre_total_resultats = nombre_total_resultats;
        this.resultats = resultats;
    }

    public AnnuaireSirenRequestFiltresDTO getRecherche() {
        return recherche;
    }

    public void setRecherche(AnnuaireSirenRequestFiltresDTO recherche) {
        this.recherche = recherche;
    }

    public Long getNombre_total_resultats() {
        return nombre_total_resultats;
    }

    public void setNombre_total_resultats(Long nombre_total_resultats) {
        this.nombre_total_resultats = nombre_total_resultats;
    }

    public List<AnnuaireSirenResponse> getResultats() {
        return resultats;
    }

    public void setResultats(List<AnnuaireSirenResponse> resultats) {
        this.resultats = resultats;
    }
}
