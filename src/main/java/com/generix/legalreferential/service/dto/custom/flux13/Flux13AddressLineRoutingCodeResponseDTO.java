package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.Objects;

public class Flux13AddressLineRoutingCodeResponseDTO implements Serializable {

    private String idDemandeDepot;

    public String getIdDemandeDepot() {
        return idDemandeDepot;
    }

    public void setIdDemandeDepot(String idDemandeDepot) {
        this.idDemandeDepot = idDemandeDepot;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flux13AddressLineRoutingCodeResponseDTO that = (Flux13AddressLineRoutingCodeResponseDTO) o;
        return Objects.equals(idDemandeDepot, that.idDemandeDepot);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDemandeDepot);
    }

    @Override
    public String toString() {
        return "Flux13AddressLineRoutingCodeResponseDTO{" + "idDemandeDepot='" + idDemandeDepot + '\'' + '}';
    }
}
