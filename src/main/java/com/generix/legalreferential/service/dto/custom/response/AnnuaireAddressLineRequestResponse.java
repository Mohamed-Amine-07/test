package com.generix.legalreferential.service.dto.custom.response;

import java.io.Serializable;

public class AnnuaireAddressLineRequestResponse implements Serializable {
    private static final long serialVersionUID = 1475856515428832110L;

    private Long idInstance;
    private String identifiantAdressage;
    private String dateDebutEffet;

    public AnnuaireAddressLineRequestResponse() {
    }

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public String getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public String getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(String dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }
}
