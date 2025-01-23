package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class AddressLineRoutingCodeResponseDTO implements Serializable {

    private UUID idDemandeDepot;

    public UUID getIdDemandeDepot() {
        return idDemandeDepot;
    }

    public void setIdDemandeDepot(UUID idDemandeDepot) {
        this.idDemandeDepot = idDemandeDepot;
    }
}
