package com.generix.service.dto.custom;

import java.io.Serializable;

public class NumeroSiret implements Serializable {

    private static final long serialVersionUID = 1L;

    private String identifiant;

    private String type;

    public NumeroSiret() {}

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public NumeroSiret(String identifiant, String type) {
        this.identifiant = identifiant;
        this.type = type;
    }
}
