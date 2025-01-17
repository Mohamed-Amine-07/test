package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.Objects;

public class AddressLineRoutingCodeResponseDTO implements Serializable {

    private Long idDemandeDepot;

    public Long getIdDemandeDepot() {
        return idDemandeDepot;
    }

    public void setIdDemandeDepot(Long idDemandeDepot) {
        this.idDemandeDepot = idDemandeDepot;
    }
}
