package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class FilterUniteLegaleRequestDTO implements Serializable {

    private static final long serialVersionUID = -1108410294946726555L;

    private FilterRequestDTO siren;
    private FilterRequestDTO typeEntiteSiren;

    public FilterUniteLegaleRequestDTO() {}

    public FilterUniteLegaleRequestDTO(FilterRequestDTO siren, FilterRequestDTO typeEntiteSiren) {
        this.siren = siren;
        this.typeEntiteSiren = typeEntiteSiren;
    }

    public FilterRequestDTO getSiren() {
        return this.siren;
    }

    public void setSiren(FilterRequestDTO siren) {
        this.siren = siren;
    }

    public FilterRequestDTO getTypeEntiteSiren() {
        return this.typeEntiteSiren;
    }

    public void setTypeEntiteSiren(FilterRequestDTO typeEntiteSiren) {
        this.typeEntiteSiren = typeEntiteSiren;
    }
}
