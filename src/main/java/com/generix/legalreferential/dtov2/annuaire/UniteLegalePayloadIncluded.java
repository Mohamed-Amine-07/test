package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * UniteLegalePayloadIncluded
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("uniteLegalePayloadIncluded")
public class UniteLegalePayloadIncluded {

    @JsonProperty("siren")
    private String siren;

    @JsonProperty("raisonSociale")
    private String raisonSociale;

    @JsonProperty("typeEntite")
    private TypeEntite typeEntite;

    @JsonProperty("etatAdministratif")
    private EtatAdministratifUniteLegale etatAdministratif;

    @JsonProperty("diffusible")
    private StatutDiffusion diffusible;

    public UniteLegalePayloadIncluded siren(String siren) {
        this.siren = siren;
        return this;
    }

    /**
     * Correspond au numéro SIREN.
     * @return siren
     */
    @Pattern(regexp = "^\\d{9}$")
    @Size(max = 9)
    @Schema(name = "siren", example = "702042755", description = "Correspond au numéro SIREN.", required = false)
    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public UniteLegalePayloadIncluded raisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
        return this;
    }

    /**
     * Correspond à la raison sociale de l'entreprise.
     * @return raisonSociale
     */
    @Size(max = 150)
    @Schema(
        name = "raisonSociale",
        example = "Boulangerie Pascale",
        description = "Correspond à la raison sociale de l'entreprise.",
        required = false
    )
    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public UniteLegalePayloadIncluded typeEntite(TypeEntite typeEntite) {
        this.typeEntite = typeEntite;
        return this;
    }

    /**
     * Get typeEntite
     * @return typeEntite
     */
    @Valid
    @Schema(name = "typeEntite", required = false)
    public TypeEntite getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntite typeEntite) {
        this.typeEntite = typeEntite;
    }

    public UniteLegalePayloadIncluded etatAdministratif(EtatAdministratifUniteLegale etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
        return this;
    }

    /**
     * Get etatAdministratif
     * @return etatAdministratif
     */
    @Valid
    @Schema(name = "etatAdministratif", required = false)
    public EtatAdministratifUniteLegale getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(EtatAdministratifUniteLegale etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public UniteLegalePayloadIncluded diffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
        return this;
    }

    /**
     * Get diffusible
     * @return diffusible
     */
    @Valid
    @Schema(name = "diffusible", required = false)
    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UniteLegalePayloadIncluded uniteLegalePayloadIncluded = (UniteLegalePayloadIncluded) o;
        return (
            Objects.equals(this.siren, uniteLegalePayloadIncluded.siren) &&
            Objects.equals(this.raisonSociale, uniteLegalePayloadIncluded.raisonSociale) &&
            Objects.equals(this.typeEntite, uniteLegalePayloadIncluded.typeEntite) &&
            Objects.equals(this.etatAdministratif, uniteLegalePayloadIncluded.etatAdministratif) &&
            Objects.equals(this.diffusible, uniteLegalePayloadIncluded.diffusible)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(siren, raisonSociale, typeEntite, etatAdministratif, diffusible);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UniteLegalePayloadIncluded {\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    raisonSociale: ").append(toIndentedString(raisonSociale)).append("\n");
        sb.append("    typeEntite: ").append(toIndentedString(typeEntite)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    diffusible: ").append(toIndentedString(diffusible)).append("\n");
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
