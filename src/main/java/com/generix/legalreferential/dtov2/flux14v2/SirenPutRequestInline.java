package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

/**
 * SirenPutRequestInline DTO for Flux14v2 - matches original contract structure
 * This represents the inline schema structure from the original contract where each field
 * directly references its schema type instead of being nested in wrapper objects.
 */
@Schema(description = "Siren update request with direct schema references")
public class SirenPutRequestInline implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonProperty("idInstance")
    @Schema(ref = "#/components/schemas/IdInstance", description = "Instance identifier", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private IdInstance idInstance;

    @JsonProperty("motif")
    @Schema(ref = "#/components/schemas/Motif", description = "Reason for the update", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private Motif motif;

    @JsonProperty("statut")
    @Schema(ref = "#/components/schemas/Statut", description = "Status", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private Statut statut;

    @JsonProperty("siren")
    @Schema(ref = "#/components/schemas/Siren", description = "Siren number", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private Siren siren;

    @JsonProperty("raisonSociale")
    @Schema(ref = "#/components/schemas/RaisonSocialeDestinataire", description = "Company name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private RaisonSocialeDestinataire raisonSociale;

    @JsonProperty("typeEntite")
    @Schema(ref = "#/components/schemas/TypeEntite", description = "Entity type", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private TypeEntite typeEntite;

    @JsonProperty("diffusible")
    @Schema(ref = "#/components/schemas/Diffusible", description = "Diffusible flag", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    @Valid
    private Diffusible diffusible;

    public SirenPutRequestInline() {}

    public SirenPutRequestInline idInstance(IdInstance idInstance) {
        this.idInstance = idInstance;
        return this;
    }

    public IdInstance getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(IdInstance idInstance) {
        this.idInstance = idInstance;
    }

    public SirenPutRequestInline motif(Motif motif) {
        this.motif = motif;
        return this;
    }

    public Motif getMotif() {
        return motif;
    }

    public void setMotif(Motif motif) {
        this.motif = motif;
    }

    public SirenPutRequestInline statut(Statut statut) {
        this.statut = statut;
        return this;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public SirenPutRequestInline siren(Siren siren) {
        this.siren = siren;
        return this;
    }

    public Siren getSiren() {
        return siren;
    }

    public void setSiren(Siren siren) {
        this.siren = siren;
    }

    public SirenPutRequestInline raisonSociale(RaisonSocialeDestinataire raisonSociale) {
        this.raisonSociale = raisonSociale;
        return this;
    }

    public RaisonSocialeDestinataire getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(RaisonSocialeDestinataire raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public SirenPutRequestInline typeEntite(TypeEntite typeEntite) {
        this.typeEntite = typeEntite;
        return this;
    }

    public TypeEntite getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntite typeEntite) {
        this.typeEntite = typeEntite;
    }

    public SirenPutRequestInline diffusible(Diffusible diffusible) {
        this.diffusible = diffusible;
        return this;
    }

    public Diffusible getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(Diffusible diffusible) {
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
        SirenPutRequestInline sirenPutRequest = (SirenPutRequestInline) o;
        return Objects.equals(this.idInstance, sirenPutRequest.idInstance) &&
            Objects.equals(this.motif, sirenPutRequest.motif) &&
            Objects.equals(this.statut, sirenPutRequest.statut) &&
            Objects.equals(this.siren, sirenPutRequest.siren) &&
            Objects.equals(this.raisonSociale, sirenPutRequest.raisonSociale) &&
            Objects.equals(this.typeEntite, sirenPutRequest.typeEntite) &&
            Objects.equals(this.diffusible, sirenPutRequest.diffusible);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, motif, statut, siren, raisonSociale, typeEntite, diffusible);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SirenPutRequestInline {\n");
        sb.append("    idInstance: ").append(toIndentedString(idInstance)).append("\n");
        sb.append("    motif: ").append(toIndentedString(motif)).append("\n");
        sb.append("    statut: ").append(toIndentedString(statut)).append("\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    raisonSociale: ").append(toIndentedString(raisonSociale)).append("\n");
        sb.append("    typeEntite: ").append(toIndentedString(typeEntite)).append("\n");
        sb.append("    diffusible: ").append(toIndentedString(diffusible)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
