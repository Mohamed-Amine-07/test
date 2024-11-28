package com.generix.legalreferential.service.dto.custom.response;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireSiretRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;

import java.io.Serializable;
import java.util.List;

public class SearchAnnuaireSiretResponse implements Serializable {

    private static final long serialVersionUID = 255813131966242575L;

    private AnnuaireSiretRequestFiltresDTO recherche;
    private Long nombre_total_resultats;
    private List<AnnuaireSiretResponse> resultats;

    public SearchAnnuaireSiretResponse() {}

    public SearchAnnuaireSiretResponse(
        Long nombre_total_resultats,
        AnnuaireSiretRequestFiltresDTO recherche,
        List<AnnuaireSiretResponse> resultats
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

    public AnnuaireSiretRequestFiltresDTO getRecherche() {
        return this.recherche;
    }

    public void setRecherche(AnnuaireSiretRequestFiltresDTO recherche) {
        this.recherche = recherche;
    }

    public List<AnnuaireSiretResponse> getResultats() {
        return this.resultats;
    }

    public void setResultats(List<AnnuaireSiretResponse> resultats) {
        this.resultats = resultats;
    }
}
