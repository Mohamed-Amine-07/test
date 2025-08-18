package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * CreateLigneAnnuaireBodyInformationAdressage
 */

@JsonTypeName("createLigneAnnuaireBody_informationAdressage")
public class CreateLigneAnnuaireBodyInformationAdressage {

    @JsonProperty("siren")
    private String siren;

    @JsonProperty("siret")
    private String siret;

    @JsonProperty("identifiantRoutage")
    private String identifiantRoutage;

    @JsonProperty("suffixeAdressage")
    private String suffixeAdressage;

    @JsonProperty("matriculePlateforme")
    private String matriculePlateforme;

    public CreateLigneAnnuaireBodyInformationAdressage siren(String siren) {
        this.siren = siren;
        return this;
    }

    /**
     * Correspond au numéro SIREN.
     * @return siren
     */
    @NotNull
    @Pattern(regexp = "^\\d{9}$")
    @Size(max = 9)
    @Schema(name = "siren", example = "702042755", description = "Correspond au numéro SIREN.", required = true)
    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public CreateLigneAnnuaireBodyInformationAdressage siret(String siret) {
        this.siret = siret;
        return this;
    }

    /**
     * Correspond au numéro SIRET.
     * @return siret
     */
    @Pattern(regexp = "^\\d{14}$")
    @Size(max = 14)
    @Schema(name = "siret", example = "70204275500240", description = "Correspond au numéro SIRET.", required = false)
    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public CreateLigneAnnuaireBodyInformationAdressage identifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
        return this;
    }

    /**
     * Correspond à l'identifiant routage d'un code-routage.
     * @return identifiantRoutage
     */
    @Pattern(regexp = "^(?!\\s+$)[-_/@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "identifiantRoutage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant routage d'un code-routage.",
        required = false
    )
    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public CreateLigneAnnuaireBodyInformationAdressage suffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
        return this;
    }

    /**
     * Correspond au suffixe de la ligne d’annuaire qui définit une maille d'adressage non rattachée à un établissement
     * @return suffixeAdressage
     */
    @Pattern(regexp = "^(?!\\s+$)[-_.@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "suffixeAdressage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond au suffixe de la ligne d’annuaire qui définit une maille d'adressage non rattachée à un établissement",
        required = false
    )
    public String getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public CreateLigneAnnuaireBodyInformationAdressage matriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
        return this;
    }

    /**
     * Correspond à l’immatriculation / matricule de la plateforme.
     * @return matriculePlateforme
     */
    @NotNull
    @Pattern(regexp = "^\\d{4}$")
    @Size(max = 4)
    @Schema(
        name = "matriculePlateforme",
        example = "0145",
        description = "Correspond à l’immatriculation / matricule de la plateforme.",
        required = true
    )
    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateLigneAnnuaireBodyInformationAdressage createLigneAnnuaireBodyInformationAdressage =
            (CreateLigneAnnuaireBodyInformationAdressage) o;
        return (
            Objects.equals(this.siren, createLigneAnnuaireBodyInformationAdressage.siren) &&
            Objects.equals(this.siret, createLigneAnnuaireBodyInformationAdressage.siret) &&
            Objects.equals(this.identifiantRoutage, createLigneAnnuaireBodyInformationAdressage.identifiantRoutage) &&
            Objects.equals(this.suffixeAdressage, createLigneAnnuaireBodyInformationAdressage.suffixeAdressage) &&
            Objects.equals(this.matriculePlateforme, createLigneAnnuaireBodyInformationAdressage.matriculePlateforme)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(siren, siret, identifiantRoutage, suffixeAdressage, matriculePlateforme);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateLigneAnnuaireBodyInformationAdressage {\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
        sb.append("    suffixeAdressage: ").append(toIndentedString(suffixeAdressage)).append("\n");
        sb.append("    matriculePlateforme: ").append(toIndentedString(matriculePlateforme)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
