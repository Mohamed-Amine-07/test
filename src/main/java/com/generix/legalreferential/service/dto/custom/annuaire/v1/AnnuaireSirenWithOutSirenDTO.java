package com.generix.legalreferential.service.dto.custom.annuaire.v1;

import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import jakarta.validation.constraints.*;
import java.io.Serializable;

public class AnnuaireSirenWithOutSirenDTO implements Serializable {

    private static final long serialVersionUID = -6256810503723997191L;

    @NotNull
    @Size(max = 100)
    private String raisonSociale;

    @NotNull
    private TypeEntiteDestinataire typeEntite;

    @NotNull
    private Statut etatAdministratif;

    public AnnuaireSirenWithOutSirenDTO() {}

    public AnnuaireSirenWithOutSirenDTO(String siren, String raisonSociale, TypeEntiteDestinataire typeEntite, Statut etatAdministratif) {
        this.raisonSociale = raisonSociale;
        this.typeEntite = typeEntite;
        this.etatAdministratif = etatAdministratif;
    }

    public String getRaisonSociale() {
        return this.raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public TypeEntiteDestinataire getTypeEntite() {
        return this.typeEntite;
    }

    public void setTypeEntite(TypeEntiteDestinataire typeEntite) {
        this.typeEntite = typeEntite;
    }

    public Statut getEtatAdministratif() {
        return this.etatAdministratif;
    }

    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }
}
