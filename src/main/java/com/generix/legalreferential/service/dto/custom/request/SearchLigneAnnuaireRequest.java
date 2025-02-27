package com.generix.legalreferential.service.dto.custom.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestReturnChamp;
import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestTrisDTO;
import com.generix.legalreferential.service.dto.custom.filter.SearchAnnuaireAddressLineRequestFiltresDTO;

import java.util.List;
import java.util.Map;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchLigneAnnuaireRequest {
    private SearchAnnuaireAddressLineRequestFiltresDTO filtres;
    private List<RequestTrisDTO> tris;
    private List<RequestReturnChamp> champs;
    private Long limite;
    private Long ignorer;

    public SearchLigneAnnuaireRequest() {
    }

    public SearchLigneAnnuaireRequest(SearchAnnuaireAddressLineRequestFiltresDTO filtres, List<RequestTrisDTO> tris, List<RequestReturnChamp> champs, Long limite, Long ignorer) {
        this.filtres = filtres;
        this.tris = tris;
        this.champs = champs;
        this.limite = limite;
        this.ignorer = ignorer;
    }

    public SearchAnnuaireAddressLineRequestFiltresDTO getFiltres() {
        return filtres;
    }

    public void setFiltres(SearchAnnuaireAddressLineRequestFiltresDTO filtres) {
        this.filtres = filtres;
    }

    public List<RequestTrisDTO> getTris() {
        return tris;
    }

    public void setTris(List<RequestTrisDTO> tris) {
        this.tris = tris;
    }

    public List<RequestReturnChamp> getChamps() {
        return champs;
    }

    public void setChamps(List<RequestReturnChamp> champs) {
        this.champs = champs;
    }

    public Long getLimite() {
        return limite;
    }

    public void setLimite(Long limite) {
        this.limite = limite;
    }

    public Long getIgnorer() {
        return ignorer;
    }

    public void setIgnorer(Long ignorer) {
        this.ignorer = ignorer;
    }
}
