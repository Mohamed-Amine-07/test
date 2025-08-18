package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * LigneAnnuairePayloadHistoUleEtaRouPlateforme
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("ligneAnnuairePayloadHistoUleEtaRou_plateforme")
public class LigneAnnuairePayloadHistoUleEtaRouPlateforme {

    @JsonProperty("typePlateforme")
    private TypePlateforme typePlateforme;

    @JsonProperty("matriculePlateforme")
    private String matriculePlateforme;

    @JsonProperty("raisonSocialePlateforme")
    private String raisonSocialePlateforme;

    @JsonProperty("nomCommercialPlateforme")
    private String nomCommercialPlateforme;

    @JsonProperty("contactOuUrlPlateforme")
    private String contactOuUrlPlateforme;

    @JsonProperty("statutPlateforme")
    private StatutPlateforme statutPlateforme;

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme typePlateforme(TypePlateforme typePlateforme) {
        this.typePlateforme = typePlateforme;
        return this;
    }

    /**
     * Get typePlateforme
     * @return typePlateforme
     */
    @Valid
    @Schema(name = "typePlateforme", required = false)
    public TypePlateforme getTypePlateforme() {
        return typePlateforme;
    }

    public void setTypePlateforme(TypePlateforme typePlateforme) {
        this.typePlateforme = typePlateforme;
    }

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme matriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
        return this;
    }

    /**
     * Correspond à l’immatriculation / matricule de la plateforme.
     * @return matriculePlateforme
     */
    @Pattern(regexp = "^\\d{4}$")
    @Size(max = 4)
    @Schema(
        name = "matriculePlateforme",
        example = "0145",
        description = "Correspond à l’immatriculation / matricule de la plateforme.",
        required = false
    )
    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme raisonSocialePlateforme(String raisonSocialePlateforme) {
        this.raisonSocialePlateforme = raisonSocialePlateforme;
        return this;
    }

    /**
     * Correspond à la raison sociale de la plateforme de la ligne d’annuaire.
     * @return raisonSocialePlateforme
     */
    @Size(max = 100)
    @Schema(
        name = "raisonSocialePlateforme",
        example = "Raison sociale plateforme",
        description = "Correspond à la raison sociale de la plateforme de la ligne d’annuaire.",
        required = false
    )
    public String getRaisonSocialePlateforme() {
        return raisonSocialePlateforme;
    }

    public void setRaisonSocialePlateforme(String raisonSocialePlateforme) {
        this.raisonSocialePlateforme = raisonSocialePlateforme;
    }

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme nomCommercialPlateforme(String nomCommercialPlateforme) {
        this.nomCommercialPlateforme = nomCommercialPlateforme;
        return this;
    }

    /**
     * Correspond au nom commercial de la plateforme de la ligne d’annuaire.
     * @return nomCommercialPlateforme
     */
    @Size(max = 100)
    @Schema(
        name = "nomCommercialPlateforme",
        example = "Nom plateforme",
        description = "Correspond au nom commercial de la plateforme de la ligne d’annuaire.",
        required = false
    )
    public String getNomCommercialPlateforme() {
        return nomCommercialPlateforme;
    }

    public void setNomCommercialPlateforme(String nomCommercialPlateforme) {
        this.nomCommercialPlateforme = nomCommercialPlateforme;
    }

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme contactOuUrlPlateforme(String contactOuUrlPlateforme) {
        this.contactOuUrlPlateforme = contactOuUrlPlateforme;
        return this;
    }

    /**
     * Correspond à l’adresse de contact de la plateforme.
     * @return contactOuUrlPlateforme
     */
    @Size(max = 100)
    @Schema(
        name = "contactOuUrlPlateforme",
        example = "Adresse de contact",
        description = "Correspond à l’adresse de contact de la plateforme.",
        required = false
    )
    public String getContactOuUrlPlateforme() {
        return contactOuUrlPlateforme;
    }

    public void setContactOuUrlPlateforme(String contactOuUrlPlateforme) {
        this.contactOuUrlPlateforme = contactOuUrlPlateforme;
    }

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme statutPlateforme(StatutPlateforme statutPlateforme) {
        this.statutPlateforme = statutPlateforme;
        return this;
    }

    /**
     * Get statutPlateforme
     * @return statutPlateforme
     */
    @Valid
    @Schema(name = "statutPlateforme", required = false)
    public StatutPlateforme getStatutPlateforme() {
        return statutPlateforme;
    }

    public void setStatutPlateforme(StatutPlateforme statutPlateforme) {
        this.statutPlateforme = statutPlateforme;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LigneAnnuairePayloadHistoUleEtaRouPlateforme ligneAnnuairePayloadHistoUleEtaRouPlateforme =
            (LigneAnnuairePayloadHistoUleEtaRouPlateforme) o;
        return (
            Objects.equals(this.typePlateforme, ligneAnnuairePayloadHistoUleEtaRouPlateforme.typePlateforme) &&
            Objects.equals(this.matriculePlateforme, ligneAnnuairePayloadHistoUleEtaRouPlateforme.matriculePlateforme) &&
            Objects.equals(this.raisonSocialePlateforme, ligneAnnuairePayloadHistoUleEtaRouPlateforme.raisonSocialePlateforme) &&
            Objects.equals(this.nomCommercialPlateforme, ligneAnnuairePayloadHistoUleEtaRouPlateforme.nomCommercialPlateforme) &&
            Objects.equals(this.contactOuUrlPlateforme, ligneAnnuairePayloadHistoUleEtaRouPlateforme.contactOuUrlPlateforme) &&
            Objects.equals(this.statutPlateforme, ligneAnnuairePayloadHistoUleEtaRouPlateforme.statutPlateforme)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            typePlateforme,
            matriculePlateforme,
            raisonSocialePlateforme,
            nomCommercialPlateforme,
            contactOuUrlPlateforme,
            statutPlateforme
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LigneAnnuairePayloadHistoUleEtaRouPlateforme {\n");
        sb.append("    typePlateforme: ").append(toIndentedString(typePlateforme)).append("\n");
        sb.append("    matriculePlateforme: ").append(toIndentedString(matriculePlateforme)).append("\n");
        sb.append("    raisonSocialePlateforme: ").append(toIndentedString(raisonSocialePlateforme)).append("\n");
        sb.append("    nomCommercialPlateforme: ").append(toIndentedString(nomCommercialPlateforme)).append("\n");
        sb.append("    contactOuUrlPlateforme: ").append(toIndentedString(contactOuUrlPlateforme)).append("\n");
        sb.append("    statutPlateforme: ").append(toIndentedString(statutPlateforme)).append("\n");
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
