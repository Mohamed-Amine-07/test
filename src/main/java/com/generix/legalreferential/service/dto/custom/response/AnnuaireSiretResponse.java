package com.generix.legalreferential.service.dto.custom.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;

@JsonInclude(Include.NON_NULL)
public class AnnuaireSiretResponse implements Serializable {

    private static final long serialVersionUID = -4533094714911856364L;

    @NotNull
    @Size(max = 14)
    private String siret;

    @NotNull
    @Size(max = 9)
    private String siren;

    @NotNull
    @Size(max = 100)
    private String denomination;

    @NotNull
    @Enumerated(EnumType.STRING)
    private EstablishmentType typeEtablissement;

    //@NotNull
    @Size(max = 1)
    private StatutDiffusion diffusible;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Statut etatAdministratif;

    private AnnuaireAdresseDTO adresse;
    private HistorisationResponse historisation;
    private AnnuaireDonneesB2gDTO donneesB2gComplementaires;

    public AnnuaireSiretResponse() {}

    public String getSiret() {
        return this.siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getSiren() {
        return this.siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getDenomination() {
        return this.denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public EstablishmentType getTypeEtablissement() {
        return this.typeEtablissement;
    }

    public void setTypeEtablissement(EstablishmentType typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public StatutDiffusion getDiffusible() {
        return this.diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    public Statut getEtatAdministratif() {
        return this.etatAdministratif;
    }

    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return this.adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public AnnuaireDonneesB2gDTO getDonneesB2gComplementaires() {
        return this.donneesB2gComplementaires;
    }

    public void setDonneesB2gComplementaires(AnnuaireDonneesB2gDTO donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }

    public HistorisationResponse getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationResponse historisation) {
        this.historisation = historisation;
    }
}
