package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.config.Patterns;
import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InformationAdressageDTO implements Serializable {

    private static final long serialVersionUID = 1297957682455532574L;

    @Pattern(regexp = Patterns.SIREN, message = "siren doit contenir exactement 9 chiffres")
    @NotNull(message = "siren ne doit pas être null")
    private String siren;

    @Pattern(regexp = Patterns.SIRET, message = "siret doit contenir exactement 14 chiffres")
    private String siret;

    @Size(max = 100, message = "identifiantRoutage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = Patterns.REGEX_ALPHANUMERIC_EXTENDED,
        message = "identifiantRoutage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_)."
    )
    private String identifiantRoutage;

    @Size(max = 100, message = "suffixeAdressage doit contenir maximum 100 caractères")
    @Pattern(
        regexp = Patterns.REGEX_ALPHANUMERIC_EXTENDED,
        message = "suffixeAdressage ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_)."
    )
    private String suffixeAdressage;

    @Pattern(
        regexp = Patterns.REGEX_MATRICULE_PLATEFORME,
        message = "matriculePlateforme doit être composé exactement de 4 chiffres et ne peut pas avoir la valeur 9999 ou 0000."
    )
    @NotNull(message = "matriculePlateforme ne doit pas être null")
    private String matriculePlateforme;

    // Getters and Setters
    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public String getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public String generateIdentifantAdressage() {
        StringBuilder identifiant = new StringBuilder();

        if (this.getSiren() == null) {
            throw new IllegalArgumentException("Le SIREN ne peut pas être null.");
        }
        identifiant.append(this.getSiren());
        if (this.getSuffixeAdressage() != null) {
            identifiant.append("_").append(this.getSuffixeAdressage());
        }
        if (this.getSiret() != null) {
            identifiant.append("_").append(this.getSiret());
        }

        if (this.getIdentifiantRoutage() != null) {
            identifiant.append("_").append(this.getIdentifiantRoutage());
        }

        return identifiant.toString();
    }
}
