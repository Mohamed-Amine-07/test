package com.generix.legalreferential.service.dto.custom.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import java.io.Serializable;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnuaireCodeRoutageRequest implements Serializable {

    private static final long serialVersionUID = 4240029952710935602L;

    @NotNull(message = "natureEtablissement cannot be null")
    private String natureEtablissement;

    @NotNull(message = "identifiantRoutage cannot be null")
    private String identifiantRoutage;

    @NotNull(message = "siret cannot be null")
    private String siret;

    @NotNull(message = "typeIdentifiantRoutage cannot be null")
    private String typeIdentifiantRoutage;

    @NotNull(message = "libelleCodeRoutage cannot be null")
    private String libelleCodeRoutage;

    private Boolean gestionEngagementJuridique;

    @NotNull(message = "etatAdministratif cannot be null")
    private Statut etatAdministratif;

    @NotNull(message = "adresse cannot be null")
    @Valid
    private AnnuaireAdresseDTO adresse;

    public AnnuaireCodeRoutageRequest() {}

    public AnnuaireCodeRoutageRequest(
        String natureEtablissement,
        String identifiantRoutage,
        String siret,
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse
    ) {
        this.natureEtablissement = natureEtablissement;
        this.identifiantRoutage = identifiantRoutage;
        this.siret = siret;
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return this.adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public Statut getEtatAdministratif() {
        return this.etatAdministratif;
    }

    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public Boolean getGestionEngagementJuridique() {
        return this.gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public String getIdentifiantRoutage() {
        return this.identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public String getLibelleCodeRoutage() {
        return this.libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public String getTypeIdentifiantRoutage() {
        return this.typeIdentifiantRoutage;
    }

    public void setTypeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
    }

    public String getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(String natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }
}
