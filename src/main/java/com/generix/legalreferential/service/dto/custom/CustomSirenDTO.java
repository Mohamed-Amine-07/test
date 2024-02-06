package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;

/**
 * A DTO for the AnnuaireSirenResource
 */
public class CustomSirenDTO implements Serializable {

    private static final long serialVersionUID = 2101229835948536658L;
    private String siren;

    private String raisonSociale;

    private String typeEntite;

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
    }

    @Override
    public String toString() {
        return (
            "CustomSirenDTO{" +
            "siren='" +
            siren +
            '\'' +
            ", raisonSociale='" +
            raisonSociale +
            '\'' +
            ", typeEntite='" +
            typeEntite +
            '\'' +
            '}'
        );
    }
}
