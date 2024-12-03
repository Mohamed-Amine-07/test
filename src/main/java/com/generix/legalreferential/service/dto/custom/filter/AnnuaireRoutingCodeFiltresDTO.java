package com.generix.legalreferential.service.dto.custom.filter;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChampRoutingCode;

import java.io.Serializable;
import java.util.List;
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AnnuaireRoutingCodeFiltresDTO implements Serializable {

    private static final long serialVersionUID = -7443068009479900256L;


    private FilterRoutingCodeRequestDTO filtres;

    private List<RequestRoutingCodeTrisDTO> tris;
    private Long limite;
    private Long ignorer;


    public AnnuaireRoutingCodeFiltresDTO(FilterRoutingCodeRequestDTO filtres, List<RequestRoutingCodeTrisDTO> tris, Long limite, Long ignorer) {
        this.filtres = filtres;
        this.tris = tris;
        this.limite = limite;
        this.ignorer = ignorer;
    }

    public AnnuaireRoutingCodeFiltresDTO() {
    }

    public FilterRoutingCodeRequestDTO getFiltres() {
        return filtres;
    }

    public void setFiltres(FilterRoutingCodeRequestDTO filtres) {
        this.filtres = filtres;
    }

    public List<RequestRoutingCodeTrisDTO> getTris() {
        return tris;
    }

    public void setTris(List<RequestRoutingCodeTrisDTO> tris) {
        this.tris = tris;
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
