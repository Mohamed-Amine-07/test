package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.response.HistorisationResponse;

import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)

public class AnnuaireRoutingCodeDto implements Serializable {
    private static final long serialVersionUID = -6530840110026618592L;

    private String identifiantRoutage;
    private String siret;
    private String typeIdentifiantRoutage;
    private String libelleCodeRoutage;
    private Boolean gestionEngagementJuridique;
    private Statut etatAdministratif;
    private String natureEtablissement;
    private AnnuaireAdresseDTO adresse;
    private HistorisationResponse historisation;



    public AnnuaireRoutingCodeDto() {
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getTypeIdentifiantRoutage() {
        return typeIdentifiantRoutage;
    }

    public void setTypeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
    }

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public Statut getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public String getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(String natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public HistorisationResponse getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationResponse historisation) {
        this.historisation = historisation;
    }
}
