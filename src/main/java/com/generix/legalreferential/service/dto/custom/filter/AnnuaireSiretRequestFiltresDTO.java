package com.generix.legalreferential.service.dto.custom.filter;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestSiretReturnChamp;

import java.io.Serializable;
import java.util.List;
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AnnuaireSiretRequestFiltresDTO implements Serializable {

    private static final long serialVersionUID = -7443068009479900256L;


    private FilterSiretRequestDTO filtres;

    private List<RequestSiretTrisDTO> tris;
    private Long limite;
    private Long ignorer;


    public AnnuaireSiretRequestFiltresDTO(FilterSiretRequestDTO filtres, List<RequestSiretTrisDTO> tris, Long limite, Long ignorer) {
        this.filtres = filtres;
        this.tris = tris;
        this.limite = limite;
        this.ignorer = ignorer;
    }

    public AnnuaireSiretRequestFiltresDTO() {
    }

    public FilterSiretRequestDTO getFiltres() {
        return filtres;
    }

    public void setFiltres(FilterSiretRequestDTO filtres) {
        this.filtres = filtres;
    }

    public List<RequestSiretTrisDTO> getTris() {
        return tris;
    }

    public void setTris(List<RequestSiretTrisDTO> tris) {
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
