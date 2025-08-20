package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.service.dto.custom.flux14.v1.TypeEntiteDestinataireFlux14DTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * SirenPutRequest
 */
@Schema(name = "SirenPutRequest", description = "Requête de mise à jour d'un SIREN")
public class SirenPutRequest {

    @JsonProperty("idInstance")
    @NotNull
    @Valid
    @Schema(implementation = IdInstance.class, required = true)
    private IdInstance idInstance;

    @JsonProperty("motif")
    @NotNull
    @Valid
    @Schema(implementation = Motif.class, required = true)
    private Motif motif;

    @JsonProperty("statut")
    @NotNull
    @Valid
    @Schema(implementation = Statut.class, required = true)
    private Statut statut;

    @JsonProperty("siren")
    @NotNull
    @Valid
    @Schema(implementation = Siren.class, required = true)
    private Siren siren;

    @JsonProperty("raisonSociale")
    @NotNull
    @Valid
    @Schema(implementation = RaisonSocialeDestinataire.class, required = true)
    private RaisonSocialeDestinataire raisonSociale;

    @JsonProperty("typeEntite")
    @NotNull
    @Valid
    @Schema(implementation = TypeEntite.class, required = true)
    private TypeEntite typeEntite;

    @JsonProperty("diffusible")
    @NotNull
    @Valid
    @Schema(implementation = StatutDiffusion.class, required = true)
    private StatutDiffusion diffusible;

    public SirenPutRequest() {}

    public IdInstance getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(IdInstance idInstance) {
        this.idInstance = idInstance;
    }

    public Motif getMotif() {
        return motif;
    }

    public void setMotif(Motif motif) {
        this.motif = motif;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public Siren getSiren() {
        return siren;
    }

    public void setSiren(Siren siren) {
        this.siren = siren;
    }

    public RaisonSocialeDestinataire getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(RaisonSocialeDestinataire raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public TypeEntite getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntite typeEntite) {
        this.typeEntite = typeEntite;
    }

    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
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
