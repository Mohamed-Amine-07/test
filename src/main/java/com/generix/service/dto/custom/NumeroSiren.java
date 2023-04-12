package com.generix.service.dto.custom;

import java.io.Serializable;

public class NumeroSiren {

    private String identifiant;

    public NumeroSiren() {}

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public NumeroSiren(String identifiant) {
        this.identifiant = identifiant;
    }
}
