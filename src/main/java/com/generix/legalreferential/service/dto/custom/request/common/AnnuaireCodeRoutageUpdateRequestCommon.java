package com.generix.legalreferential.service.dto.custom.request.common;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAdresseDTO;
import jakarta.validation.constraints.NotNull;
import java.io.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnnuaireCodeRoutageUpdateRequestCommon implements Serializable {

    @Serial
    private static final long serialVersionUID = 8740239653975131469L;

    @NotNull(message = "libelleCodeRoutage cannot be null")
    private String libelleCodeRoutage;

    @NotNull(message = "etatAdministratif cannot be null")
    private Statut etatAdministratif;

    private AnnuaireAdresseDTO adresse;

    public AnnuaireCodeRoutageUpdateRequestCommon() {}

    public AnnuaireCodeRoutageUpdateRequestCommon(String libelleCodeRoutage, Statut etatAdministratif, AnnuaireAdresseDTO adresse) {
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
    }

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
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
            "AnnuaireCodeRoutageUpdateRequestCommon{" +
            "libelleCodeRoutage='" +
            libelleCodeRoutage +
            '\'' +
            ", etatAdministratif=" +
            etatAdministratif +
            ", adresse=" +
            adresse +
            '}'
        );
    }
}
