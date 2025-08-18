package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class FilterCodeRoutageRequestDTO implements Serializable {

    private static final long serialVersionUID = -4189479158684464247L;

    private FilterRequestDTO libelleCodeRoutage;
    private FilterRequestDTO identifiantRoutage;
    private FilterAdresseCodeRoutageRequestDTO adresseCodeRoutage;

    public FilterCodeRoutageRequestDTO() {}

    public FilterCodeRoutageRequestDTO(
        FilterRequestDTO libelleCodeRoutage,
        FilterRequestDTO identifiantRoutage,
        FilterAdresseCodeRoutageRequestDTO adresseCodeRoutage
    ) {
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.identifiantRoutage = identifiantRoutage;
        this.adresseCodeRoutage = adresseCodeRoutage;
    }

    public FilterRequestDTO getLibelleCodeRoutage() {
        return this.libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(FilterRequestDTO libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public FilterRequestDTO getIdentifiantRoutage() {
        return this.identifiantRoutage;
    }

    public void setIdentifiantRoutage(FilterRequestDTO identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public FilterAdresseCodeRoutageRequestDTO getAdresseCodeRoutage() {
        return this.adresseCodeRoutage;
    }

    public void setAdresseCodeRoutage(FilterAdresseCodeRoutageRequestDTO adresseCodeRoutage) {
        this.adresseCodeRoutage = adresseCodeRoutage;
    }
}
