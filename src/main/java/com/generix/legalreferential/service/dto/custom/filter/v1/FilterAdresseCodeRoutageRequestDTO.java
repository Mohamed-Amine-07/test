package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class FilterAdresseCodeRoutageRequestDTO implements Serializable {

    private static final long serialVersionUID = -411221838383599122L;

    private FilterRequestDTO lignesAdresseCodeRoutage;
    private FilterRequestDTO codePostalCodeRoutage;
    private FilterRequestDTO localiteCodeRoutage;
    private FilterRequestDTO codePaysCodeRoutage;

    public FilterAdresseCodeRoutageRequestDTO() {}

    public FilterAdresseCodeRoutageRequestDTO(
        FilterRequestDTO lignesAdresseCodeRoutage,
        FilterRequestDTO codePostalCodeRoutage,
        FilterRequestDTO localiteCodeRoutage,
        FilterRequestDTO codePaysCodeRoutage
    ) {
        this.lignesAdresseCodeRoutage = lignesAdresseCodeRoutage;
        this.codePostalCodeRoutage = codePostalCodeRoutage;
        this.localiteCodeRoutage = localiteCodeRoutage;
        this.codePaysCodeRoutage = codePaysCodeRoutage;
    }

    public FilterRequestDTO getLignesAdresseCodeRoutage() {
        return this.lignesAdresseCodeRoutage;
    }

    public void setLignesAdresseCodeRoutage(FilterRequestDTO lignesAdresseCodeRoutage) {
        this.lignesAdresseCodeRoutage = lignesAdresseCodeRoutage;
    }

    public FilterRequestDTO getCodePostalCodeRoutage() {
        return this.codePostalCodeRoutage;
    }

    public void setCodePostalCodeRoutage(FilterRequestDTO codePostalCodeRoutage) {
        this.codePostalCodeRoutage = codePostalCodeRoutage;
    }

    public FilterRequestDTO getLocaliteCodeRoutage() {
        return this.localiteCodeRoutage;
    }

    public void setLocaliteCodeRoutage(FilterRequestDTO localiteCodeRoutage) {
        this.localiteCodeRoutage = localiteCodeRoutage;
    }

    public FilterRequestDTO getCodePaysCodeRoutage() {
        return this.codePaysCodeRoutage;
    }

    public void setCodePaysCodeRoutage(FilterRequestDTO codePaysCodeRoutage) {
        this.codePaysCodeRoutage = codePaysCodeRoutage;
    }
}
