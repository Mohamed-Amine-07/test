package com.generix.legalreferential.service.dto.custom.response;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import java.io.Serializable;
import java.util.List;

public class AnnuaireAddressLineResponse implements Serializable {

    private static final long serialVersionUID = 255813131966242575L;

    private AnnuaireAddressLineRequest recherche;
    private Long nombre_total_resultats;
    private List<AnnuaireAddressLineDTO> resultats;

    public AnnuaireAddressLineResponse() {}

    public AnnuaireAddressLineResponse(
        Long nombre_total_resultats,
        AnnuaireAddressLineRequest recherche,
        List<AnnuaireAddressLineDTO> resultats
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

    public AnnuaireAddressLineRequest getRecherche() {
        return this.recherche;
    }

    public void setRecherche(AnnuaireAddressLineRequest recherche) {
        this.recherche = recherche;
    }

    public List<AnnuaireAddressLineDTO> getResultats() {
        return this.resultats;
    }

    public void setResultats(List<AnnuaireAddressLineDTO> resultats) {
        this.resultats = resultats;
    }
}
