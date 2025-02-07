package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.UUID;

public class AnnuaireActualisationResponseDTO implements Serializable {

    private static final long serialVersionUID = 4116072958827051220L;

    private UUID idDemandeDepot;

    public UUID getIdDemandeDepot() {
        return idDemandeDepot;
    }

    public void setIdDemandeDepot(UUID idDemandeDepot) {
        this.idDemandeDepot = idDemandeDepot;
    }
}
