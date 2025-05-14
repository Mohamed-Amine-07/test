package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class UpdateStatusRequestDTO implements Serializable {

    private static final long serialVersionUID = 4389600028790365117L;

    @NotNull
    Flux13RequestStatus statut;

    @Size(max = 255)
    private String raison;

    public Flux13RequestStatus getStatut() {
        return statut;
    }

    public void setStatut(Flux13RequestStatus statut) {
        this.statut = statut;
    }

    public String getRaison() {
        return raison;
    }

    public void setRaison(String raison) {
        this.raison = raison;
    }
}
