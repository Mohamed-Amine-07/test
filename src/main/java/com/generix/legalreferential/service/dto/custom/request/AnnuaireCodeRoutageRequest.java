package com.generix.legalreferential.service.dto.custom.request;

import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.domain.enumeration.NatureEtablissement;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.validation.NotBlankIfPresent;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnnuaireCodeRoutageRequest implements Serializable {

    private static final long serialVersionUID = 4240029952710935602L;

    @NotNull(message = "natureEtablissement ne doit pas être null")
    private NatureEtablissement natureEtablissement;

    @NotBlankIfPresent(fieldName = "identifiantRoutage")
    @NotNull(message = "identifiantRoutage ne doit pas être null")
    @Size(max = 100, message = "identifiantRoutage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = "^[0-9A-Za-z \\-_]+$",
        message = "identifiantRoutage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_)."
    )
    private String identifiantRoutage;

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

    public NatureEtablissement getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(NatureEtablissement natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireCodeRoutageRequest{" +
            "natureEtablissement=" +
            natureEtablissement +
            ", identifiantRoutage='" +
            identifiantRoutage +
            '\'' +
            ", siret='" +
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
