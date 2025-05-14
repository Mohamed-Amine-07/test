package com.generix.legalreferential.service.dto.custom.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnnuaireCodeRoutageUpdateRequest implements Serializable {

    private static final long serialVersionUID = 4240029952710935682L;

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

    public AnnuaireCodeRoutageUpdateRequest() {}

    public AnnuaireCodeRoutageUpdateRequest(
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse
    ) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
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

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireCodeRoutageUpdateRequest{" +
            "typeIdentifiantRoutage='" +
            typeIdentifiantRoutage +
            '\'' +
            ", libelleCodeRoutage='" +
            libelleCodeRoutage +
            '\'' +
            ", gestionEngagementJuridique=" +
            gestionEngagementJuridique +
            ", etatAdministratif=" +
            etatAdministratif +
            ", adresse=" +
            adresse +
            '}'
        );
    }
}
