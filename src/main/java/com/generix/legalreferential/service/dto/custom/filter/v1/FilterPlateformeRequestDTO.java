package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class FilterPlateformeRequestDTO implements Serializable {

    private static final long serialVersionUID = -1547089189296848833L;

    private FilterRequestDTO typePlateforme;
    private FilterRequestDTO matriculePlateforme;
    private FilterRequestDTO raisonSocialePlateforme;
    private FilterRequestDTO nomCommercialPlateforme;

    public FilterPlateformeRequestDTO() {}

    public FilterPlateformeRequestDTO(
        FilterRequestDTO typePlateforme,
        FilterRequestDTO matriculePlateforme,
        FilterRequestDTO raisonSocialePlateforme,
        FilterRequestDTO nomCommercialPlateforme
    ) {
        this.typePlateforme = typePlateforme;
        this.matriculePlateforme = matriculePlateforme;
        this.raisonSocialePlateforme = raisonSocialePlateforme;
        this.nomCommercialPlateforme = nomCommercialPlateforme;
    }

    public FilterRequestDTO getTypePlateforme() {
        return this.typePlateforme;
    }

    public void setTypePlateforme(FilterRequestDTO typePlateforme) {
        this.typePlateforme = typePlateforme;
    }

    public FilterRequestDTO getMatriculePlateforme() {
        return this.matriculePlateforme;
    }

    public void setMatriculePlateforme(FilterRequestDTO matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public FilterRequestDTO getRaisonSocialePlateforme() {
        return this.raisonSocialePlateforme;
    }

    public void setRaisonSocialePlateforme(FilterRequestDTO raisonSocialePlateforme) {
        this.raisonSocialePlateforme = raisonSocialePlateforme;
    }

    public FilterRequestDTO getNomCommercialPlateforme() {
        return this.nomCommercialPlateforme;
    }

    public void setNomCommercialPlateforme(FilterRequestDTO nomCommercialPlateforme) {
        this.nomCommercialPlateforme = nomCommercialPlateforme;
    }
}
