package com.generix.service.dto.custom;

import java.io.Serializable;

public class CodeRoutage {

    private String identifiant;

    private String type;

    private String Libelle;

    public CodeRoutage() {}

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

    public String getLibelle() {
        return Libelle;
    }

    public void setLibelle(String libelle) {
        Libelle = libelle;
    }

    public CodeRoutage(String identifiant, String type, String libelle) {
        this.identifiant = identifiant;
        this.type = type;
        Libelle = libelle;
    }
}
