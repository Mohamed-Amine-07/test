package com.generix.legalreferential.service.dto.custom.response;

import java.io.Serializable;

public class AnnuaireCodeRoutageResponse implements Serializable {

    private Long idInstance;
    private String  siret;
    private String identifiantRoutage;

    public AnnuaireCodeRoutageResponse() {
    }

    public AnnuaireCodeRoutageResponse(Long idInstance, String siret, String identifiantRoutage) {
        this.idInstance = idInstance;
        this.siret = siret;
        this.identifiantRoutage = identifiantRoutage;
    }

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }
}
