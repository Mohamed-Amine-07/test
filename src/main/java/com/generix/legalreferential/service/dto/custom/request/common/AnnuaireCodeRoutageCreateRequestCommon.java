package com.generix.legalreferential.service.dto.custom.request.common;

import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;
import com.generix.legalreferential.dtov2.enumeration.Statut;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.validation.NotBlankIfPresent;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnnuaireCodeRoutageCreateRequestCommon implements Serializable {

    private static final long serialVersionUID = 4240029952710935602L;

    @NotNull(message = "siret ne doit pas être null")
    @Pattern(regexp = Patterns.SIRET, message = "siret doit contenir exactement 14 chiffres")
    private String siret;

    @Pattern(regexp = TYPE_IDENTIFIANT_ROUTAGE_CODE, message = "typeIdentifiantRoutage doit être toujours " + TYPE_IDENTIFIANT_ROUTAGE_CODE)
    private String typeIdentifiantRoutage;

    @NotBlankIfPresent(fieldName = "libelleCodeRoutage")
    @NotNull(message = "libelleCodeRoutage ne doit pas être null")
    @Size(max = 100, message = "libelleCodeRoutage doit contenir maximum 100 caractères.")
    private String libelleCodeRoutage;

    private Boolean gestionEngagementJuridique;

    @NotNull(message = "etatAdministratif ne doit pas être null")
    private Statut etatAdministratif;

    @Valid
    private AnnuaireAdresseDTO adresse;

    public AnnuaireCodeRoutageCreateRequestCommon() {}

    public AnnuaireCodeRoutageCreateRequestCommon(
        String siret,
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse
    ) {
        this.siret = siret;
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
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

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireCodeRoutageRequestCommon{" +
            "siret='" +
            siret +
            '\'' +
            ", typeIdentifiantRoutage='" +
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
