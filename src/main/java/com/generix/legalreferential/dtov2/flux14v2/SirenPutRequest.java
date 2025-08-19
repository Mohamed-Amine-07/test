package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * SirenPutRequest
 */
@Schema(description = "Request for updating siren")
public class SirenPutRequest {

    @JsonProperty("idInstance")
    @NotNull
    @Max(value = 9999999999L, message = "idInstance ne peut pas dépasser 10 chiffres")
    @Schema(description = "Identifiant de l'instance", example = "120", required = true)
    private Integer idInstance;

    @JsonProperty("motif")
    @NotNull
    @Schema(description = "Motif", example = "C", required = true)
    private String motif;

    @JsonProperty("statut")
    @NotNull
    @Schema(description = "Statut", example = "A", required = true)
    private String statut;

    @JsonProperty("siren")
    @NotNull
    @Pattern(regexp = "^([0-9]{9})$")
    @Size(max = 9)
    @Schema(description = "Numéro SIREN", example = "702042755", required = true)
    private String siren;

    @JsonProperty("raisonSociale")
    @NotNull
    @Size(max = 150)
    @Schema(description = "Raison sociale", example = "Boulangerie Pascale", required = true)
    private String raisonSociale;

    @JsonProperty("typeEntite")
    @NotNull
    @Schema(description = "Type d'entité", example = "P", required = true)
    private String typeEntite;

    @JsonProperty("diffusible")
    @Schema(description = "Statut de diffusion", example = "O", required = false)
    private String diffusible;

    public SirenPutRequest() {}

    public Integer getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Integer idInstance) {
        this.idInstance = idInstance;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
    }

    public String getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(String diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SirenPutRequest that = (SirenPutRequest) o;
        return idInstance != null ? idInstance.equals(that.idInstance) : that.idInstance == null &&
               motif == that.motif &&
               statut == that.statut &&
               siren != null ? siren.equals(that.siren) : that.siren == null &&
               raisonSociale != null ? raisonSociale.equals(that.raisonSociale) : that.raisonSociale == null &&
               typeEntite == that.typeEntite &&
               diffusible == that.diffusible;
    }

    @Override
    public int hashCode() {
        int result = idInstance != null ? idInstance.hashCode() : 0;
        result = 31 * result + (motif != null ? motif.hashCode() : 0);
        result = 31 * result + (statut != null ? statut.hashCode() : 0);
        result = 31 * result + (siren != null ? siren.hashCode() : 0);
        result = 31 * result + (raisonSociale != null ? raisonSociale.hashCode() : 0);
        result = 31 * result + (typeEntite != null ? typeEntite.hashCode() : 0);
        result = 31 * result + (diffusible != null ? diffusible.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "SirenPutRequest{" +
                "idInstance=" + idInstance +
                ", motif=" + motif +
                ", statut=" + statut +
                ", siren='" + siren + '\'' +
                ", raisonSociale='" + raisonSociale + '\'' +
                ", typeEntite=" + typeEntite +
                ", diffusible=" + diffusible +
                '}';
    }
}
