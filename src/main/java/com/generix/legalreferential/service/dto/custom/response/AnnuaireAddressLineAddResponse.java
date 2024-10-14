package com.generix.legalreferential.service.dto.custom.response;

public class AnnuaireAddressLineAddResponse {

    private Long idInstance;
    private String identifiantAdressage;
    private String dateDebutEffet;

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
