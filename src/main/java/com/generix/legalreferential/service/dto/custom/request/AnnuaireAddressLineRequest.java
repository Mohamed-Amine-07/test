package com.generix.legalreferential.service.dto.custom.request;

import com.generix.legalreferential.service.dto.custom.enumeration.RequestReturnChamp;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireAddressLineRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestTrisDTO;
import java.io.Serializable;
import java.util.List;

public class AnnuaireAddressLineRequest implements Serializable {

    private static final long serialVersionUID = 4167385214414299190L;
    private AnnuaireAddressLineRequestFiltresDTO filtres;
    private List<RequestTrisDTO> tris;
    private List<RequestReturnChamp> champs;
    private Long limite;
    private Long ignorer;

    public AnnuaireAddressLineRequest() {}

    public AnnuaireAddressLineRequest(
        AnnuaireAddressLineRequestFiltresDTO filtres,
        List<RequestTrisDTO> tris,
        List<RequestReturnChamp> champs,
        Long limite,
        Long ignorer
    ) {
        this.filtres = filtres;
        this.tris = tris;
        this.champs = champs;
        this.limite = limite;
        this.ignorer = ignorer;
    }

    public AnnuaireAddressLineRequestFiltresDTO getFiltres() {
        return this.filtres;
    }

    public void setFiltres(AnnuaireAddressLineRequestFiltresDTO filtres) {
        this.filtres = filtres;
    }

    public List<RequestTrisDTO> getTris() {
        return this.tris;
    }

    public void setTris(List<RequestTrisDTO> tris) {
        this.tris = tris;
    }

    public List<RequestReturnChamp> getChamps() {
        return this.champs;
    }

    public void setChamps(List<RequestReturnChamp> champs) {
        this.champs = champs;
    }

    public Long getLimite() {
        return this.limite;
    }

    public void setLimite(Long limite) {
        this.limite = limite;
    }

    public Long getIgnorer() {
        return this.ignorer;
    }

    public void setIgnorer(Long ignorer) {
        this.ignorer = ignorer;
    }
}
