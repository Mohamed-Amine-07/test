package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * UniteLegalePayloadHisto
 */
@Schema(name = "uniteLegalePayloadHisto")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("uniteLegalePayloadHisto")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class UniteLegalePayloadHisto {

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

    @JsonProperty("historisation")
    private HistorisationRead historisation;

    public UniteLegalePayloadHisto siren(String siren) {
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

    public UniteLegalePayloadHisto raisonSociale(String raisonSociale) {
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

    public UniteLegalePayloadHisto typeEntite(TypeEntite typeEntite) {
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

    public UniteLegalePayloadHisto etatAdministratif(EtatAdministratifUniteLegale etatAdministratif) {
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

    public UniteLegalePayloadHisto diffusible(StatutDiffusion diffusible) {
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

    public UniteLegalePayloadHisto historisation(HistorisationRead historisation) {
        this.historisation = historisation;
        return this;
    }

    /**
     * Get historisation
     * @return historisation
     */
    @Valid
    @Schema(name = "historisation", required = false)
    public HistorisationRead getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationRead historisation) {
        this.historisation = historisation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UniteLegalePayloadHisto uniteLegalePayloadHisto = (UniteLegalePayloadHisto) o;
        return (
            Objects.equals(this.siren, uniteLegalePayloadHisto.siren) &&
            Objects.equals(this.raisonSociale, uniteLegalePayloadHisto.raisonSociale) &&
            Objects.equals(this.typeEntite, uniteLegalePayloadHisto.typeEntite) &&
            Objects.equals(this.etatAdministratif, uniteLegalePayloadHisto.etatAdministratif) &&
            Objects.equals(this.diffusible, uniteLegalePayloadHisto.diffusible) &&
            Objects.equals(this.historisation, uniteLegalePayloadHisto.historisation)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(siren, raisonSociale, typeEntite, etatAdministratif, diffusible, historisation);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UniteLegalePayloadHisto {\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    raisonSociale: ").append(toIndentedString(raisonSociale)).append("\n");
        sb.append("    typeEntite: ").append(toIndentedString(typeEntite)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    diffusible: ").append(toIndentedString(diffusible)).append("\n");
        sb.append("    historisation: ").append(toIndentedString(historisation)).append("\n");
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
