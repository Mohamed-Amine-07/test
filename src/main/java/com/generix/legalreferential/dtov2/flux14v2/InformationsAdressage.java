package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * InformationsAdressage
 */
@Schema(description = "Informations d'adressage")
public class InformationsAdressage {

    @NotNull
    @Size(max = 125)
    @Schema(description = "Identifiant d'adressage", required = true)
    private String identifiantAdressage;

    @NotNull
    @Size(max = 9)
    @Pattern(regexp = "^([0-9]{9})$", message = "Le SIREN doit contenir exactement 9 chiffres")
    @Schema(description = "Correspond au numéro SIREN.", example = "702042755", required = true)
    private String sirenDestinataire;

    @Size(max = 14)
    @Pattern(regexp = "^([0-9]{14})$", message = "Le SIRET doit contenir exactement 14 chiffres")
    @Schema(description = "Correspond au numéro SIRET (SIREN + extension).", example = "70204275500240")
    private String siretDestinataire;

    @Size(max = 100)
    @Pattern(regexp = "^$|^(?!\\s*$).+")
    @Schema(description = "Correspond à l'identifiant routage d'un code-routage.", example = "dcsc456sdcsdcs556")
    private String identifiantRoutageDestinataire;

    @Size(max = 100)
    @Schema(description = "Suffixe")
    private String suffixe;

    public InformationsAdressage() {}

    public String getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public String getSirenDestinataire() {
        return sirenDestinataire;
    }

    public void setSirenDestinataire(String sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    public String getSiretDestinataire() {
        return siretDestinataire;
    }

    public void setSiretDestinataire(String siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public String getIdentifiantRoutageDestinataire() {
        return identifiantRoutageDestinataire;
    }

    public void setIdentifiantRoutageDestinataire(String identifiantRoutageDestinataire) {
        this.identifiantRoutageDestinataire = identifiantRoutageDestinataire;
    }

    public String getSuffixe() {
        return suffixe;
    }

    public void setSuffixe(String suffixe) {
        this.suffixe = suffixe;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InformationsAdressage that = (InformationsAdressage) o;
        return identifiantAdressage != null
            ? identifiantAdressage.equals(that.identifiantAdressage)
            : that.identifiantAdressage == null && sirenDestinataire != null
                ? sirenDestinataire.equals(that.sirenDestinataire)
                : that.sirenDestinataire == null && siretDestinataire != null
                    ? siretDestinataire.equals(that.siretDestinataire)
                    : that.siretDestinataire == null && identifiantRoutageDestinataire != null
                        ? identifiantRoutageDestinataire.equals(that.identifiantRoutageDestinataire)
                        : that.identifiantRoutageDestinataire == null && suffixe != null
                            ? suffixe.equals(that.suffixe)
                            : that.suffixe == null;
    }

    @Override
    public int hashCode() {
        int result = identifiantAdressage != null ? identifiantAdressage.hashCode() : 0;
        result = 31 * result + (sirenDestinataire != null ? sirenDestinataire.hashCode() : 0);
        result = 31 * result + (siretDestinataire != null ? siretDestinataire.hashCode() : 0);
        result = 31 * result + (identifiantRoutageDestinataire != null ? identifiantRoutageDestinataire.hashCode() : 0);
        result = 31 * result + (suffixe != null ? suffixe.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return (
            "InformationsAdressage{" +
            "identifiantAdressage='" +
            identifiantAdressage +
            '\'' +
            ", sirenDestinataire=" +
            sirenDestinataire +
            ", siretDestinataire=" +
            siretDestinataire +
            ", identifiantRoutageDestinataire=" +
            identifiantRoutageDestinataire +
            ", suffixe='" +
            suffixe +
            '\'' +
            '}'
        );
    }
}
