package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.domain.enumeration.RequestStatus;
import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class UpdateStatusRequestDTO implements Serializable {

    private static final long serialVersionUID = 4389600028790365117L;

    @NotNull
    RequestStatus statut;

    @Size(max = 255)
    private String raison;

    public RequestStatus getStatut() {
        return statut;
    }

    public void setStatut(RequestStatus statut) {
        this.statut = statut;
    }

    public String getRaison() {
        return raison;
    }

    public void setRaison(String raison) {
        this.raison = raison;
    }
}
