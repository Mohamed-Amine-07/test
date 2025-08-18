package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class FilterAdresseSiretRequestDTO implements Serializable {

    private static final long serialVersionUID = 4904374723191693038L;

    private FilterRequestDTO lignesAdresseSiret;
    private FilterRequestDTO codePostalSiret;
    private FilterRequestDTO localiteSiret;
    private FilterRequestDTO codePaysSiret;

    public FilterAdresseSiretRequestDTO() {}

    public FilterAdresseSiretRequestDTO(
        FilterRequestDTO lignesAdresseSiret,
        FilterRequestDTO codePostalSiret,
        FilterRequestDTO localiteSiret,
        FilterRequestDTO codePaysSiret
    ) {
        this.lignesAdresseSiret = lignesAdresseSiret;
        this.codePostalSiret = codePostalSiret;
        this.localiteSiret = localiteSiret;
        this.codePaysSiret = codePaysSiret;
    }

    public FilterRequestDTO getLignesAdresseSiret() {
        return this.lignesAdresseSiret;
    }

    public void setLignesAdresseSiret(FilterRequestDTO lignesAdresseSiret) {
        this.lignesAdresseSiret = lignesAdresseSiret;
    }

    public FilterRequestDTO getCodePostalSiret() {
        return this.codePostalSiret;
    }

    public void setCodePostalSiret(FilterRequestDTO codePostalSiret) {
        this.codePostalSiret = codePostalSiret;
    }

    public FilterRequestDTO getLocaliteSiret() {
        return this.localiteSiret;
    }

    public void setLocaliteSiret(FilterRequestDTO localiteSiret) {
        this.localiteSiret = localiteSiret;
    }

    public FilterRequestDTO getCodePaysSiret() {
        return this.codePaysSiret;
    }

    public void setCodePaysSiret(FilterRequestDTO codePaysSiret) {
        this.codePaysSiret = codePaysSiret;
    }
}
