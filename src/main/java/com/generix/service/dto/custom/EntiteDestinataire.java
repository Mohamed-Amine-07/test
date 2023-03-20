package com.generix.service.dto.custom;

import com.generix.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;

public class EntiteDestinataire implements Serializable {

    private static final long serialVersionUID = 5L;

    private String codeLigneAdressage;

    private NumeroSiren numeroSiren;

    private String denomination;

    private TypeEntiteDestinataire typeEntite;

    private NumeroSiret numeroSiret;

    private CodeRoutage codeRoutage;

    private String statutLigneFacturation;

    public EntiteDestinataire() {}

    public String getCodeLigneAdressage() {
        return codeLigneAdressage;
    }

    public void setCodeLigneAdressage(String codeLigneAdressage) {
        this.codeLigneAdressage = codeLigneAdressage;
    }

    public NumeroSiren getNumeroSiren() {
        return numeroSiren;
    }

    public void setNumeroSiren(NumeroSiren numeroSiren) {
        this.numeroSiren = numeroSiren;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public TypeEntiteDestinataire getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntiteDestinataire typeEntite) {
        this.typeEntite = typeEntite;
    }

    public NumeroSiret getNumeroSiret() {
        return numeroSiret;
    }

    public void setNumeroSiret(NumeroSiret numeroSiret) {
        this.numeroSiret = numeroSiret;
    }

    public CodeRoutage getCodeRoutage() {
        return codeRoutage;
    }

    public void setCodeRoutage(CodeRoutage codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public String getStatutLigneFacturation() {
        return statutLigneFacturation;
    }

    public void setStatutLigneFacturation(String statutLigneFacturation) {
        this.statutLigneFacturation = statutLigneFacturation;
    }

    public EntiteDestinataire(
        String codeLigneAdressage,
        NumeroSiren numeroSiren,
        String denomination,
        TypeEntiteDestinataire typeEntite,
        NumeroSiret numeroSiret,
        CodeRoutage codeRoutage,
        String statutLigneFacturation
    ) {
        this.codeLigneAdressage = codeLigneAdressage;
        this.numeroSiren = numeroSiren;
        this.denomination = denomination;
        this.typeEntite = typeEntite;
        this.numeroSiret = numeroSiret;
        this.codeRoutage = codeRoutage;
        this.statutLigneFacturation = statutLigneFacturation;
    }
}
