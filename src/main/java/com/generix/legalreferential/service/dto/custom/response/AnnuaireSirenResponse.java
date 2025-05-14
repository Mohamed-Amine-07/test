package com.generix.legalreferential.service.dto.custom.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@JsonInclude(Include.NON_NULL)
public class AnnuaireSirenResponse implements Serializable {

    private static final long serialVersionUID = -3255827277564943958L;

    @NotNull
    @Size(max = 9)
    private String siren;

    @NotNull
    @Size(max = 100)
    private String raisonSociale;

    @NotNull
    private TypeEntiteDestinataire typeEntite;

    @NotNull
    private Statut etatAdministratif;

    private HistorisationResponse historisation;


    public AnnuaireSirenResponse() {}

    public AnnuaireSirenResponse(String siren, String raisonSociale, TypeEntiteDestinataire typeEntite, Statut etatAdministratif, HistorisationResponse historisation) {
        this.siren = siren;
        this.raisonSociale = raisonSociale;
        this.typeEntite = typeEntite;
        this.etatAdministratif = etatAdministratif;
        this.historisation = historisation;
    }

    public HistorisationResponse getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationResponse historisation) {
        this.historisation = historisation;
    }

    public String getSiren() {
        return this.siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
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
