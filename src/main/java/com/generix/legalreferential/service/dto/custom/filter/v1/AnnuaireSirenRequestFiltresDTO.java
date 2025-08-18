package com.generix.legalreferential.service.dto.custom.filter.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import java.io.Serializable;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)

public class AnnuaireSirenRequestFiltresDTO implements Serializable {

    private static final long serialVersionUID = -7443068009479900256L;

    @Valid
    private FilterSirenRequestDTO filtres;

    private List<RequestSirenTrisDTO> tris;
    private Long limite;
    private Long ignorer;

    public AnnuaireSirenRequestFiltresDTO(FilterSirenRequestDTO filtres, List<RequestSirenTrisDTO> tris, Long limite, Long ignorer) {
        this.filtres = filtres;
        this.tris = tris;
        this.limite = limite;
        this.ignorer = ignorer;
    }

    public AnnuaireSirenRequestFiltresDTO() {
    }

    public FilterSirenRequestDTO getFiltres() {
        return filtres;
    }

    public void setFiltres(FilterSirenRequestDTO filtres) {
        this.filtres = filtres;
    }

    public List<RequestSirenTrisDTO> getTris() {
        return tris;
    }

    public void setTris(List<RequestSirenTrisDTO> tris) {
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
