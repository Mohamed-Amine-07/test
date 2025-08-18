package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class FilterEtablissementRequestDTO implements Serializable {

    private static final long serialVersionUID = -7254083313451093203L;

    private FilterRequestDTO siret;
    private FilterRequestDTO denominationSiret;
    private FilterAdresseSiretRequestDTO adresseSiret;

    public FilterEtablissementRequestDTO() {}

    public FilterEtablissementRequestDTO(
        FilterRequestDTO siret,
        FilterRequestDTO denominationSiret,
        FilterAdresseSiretRequestDTO adresseSiret
    ) {
        this.siret = siret;
        this.denominationSiret = denominationSiret;
        this.adresseSiret = adresseSiret;
    }

    public FilterRequestDTO getSiret() {
        return this.siret;
    }

    public void setSiret(FilterRequestDTO siret) {
        this.siret = siret;
    }

    public FilterRequestDTO getDenominationSiret() {
        return this.denominationSiret;
    }

    public void setDenominationSiret(FilterRequestDTO denominationSiret) {
        this.denominationSiret = denominationSiret;
    }

    public FilterAdresseSiretRequestDTO getAdresseSiret() {
        return this.adresseSiret;
    }

    public void setAdresseSiret(FilterAdresseSiretRequestDTO adresseSiret) {
        this.adresseSiret = adresseSiret;
    }
}
