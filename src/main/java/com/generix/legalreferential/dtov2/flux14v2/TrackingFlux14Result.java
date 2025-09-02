package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Result DTO for Flux 14 Integration tracking
 */
@Schema(description = "Result of Flux 14 integration")
public class TrackingFlux14Result {

    @NotNull
    @JsonProperty("statut")
    @Schema(description = "Statut de l'intégration (Total, Partiel)", required = true)
    private TrackingFlux14Status statut;

    @Min(0)
    @JsonProperty("siren")
    @Schema(description = "Nombre de SIREN intégrés", required = true)
    private Integer siren = 0;

    @Min(0)
    @JsonProperty("siret")
    @Schema(description = "Nombre de SIRET intégrés", required = true)
    private Integer siret = 0;

    @Min(0)
    @JsonProperty("codeRoutage")
    @Schema(description = "Nombre de Code routage intégrés", required = true)
    private Integer codeRoutage = 0;

    @Min(0)
    @JsonProperty("ligneAdressage")
    @Schema(description = "Nombre de ligne d'adressages intégrées", required = true)
    private Integer ligneAdressage = 0;

    @Min(0)
    @JsonProperty("pdp")
    @Schema(description = "Nombre de PDP intégrés", required = true)
    private Integer pdp = 0;

    @Min(0)
    @JsonProperty("total")
    @Schema(description = "Nombre Total des lignes", required = true)
    private Integer total = 0;

    @Min(0)
    @JsonProperty("errors")
    @Schema(description = "Nombre des lignes non intégrées (0 si Statut = Total)", required = true)
    private Integer errors = 0;

    public TrackingFlux14Status getStatut() {
        return statut;
    }

    public void setStatut(TrackingFlux14Status statut) {
        this.statut = statut;
    }

    public Integer getSiren() {
        return siren;
    }

    public void setSiren(Integer siren) {
        this.siren = siren;
    }

    public Integer getSiret() {
        return siret;
    }

    public void setSiret(Integer siret) {
        this.siret = siret;
    }

    public Integer getCodeRoutage() {
        return codeRoutage;
    }

    public void setCodeRoutage(Integer codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public Integer getLigneAdressage() {
        return ligneAdressage;
    }

    public void setLigneAdressage(Integer ligneAdressage) {
        this.ligneAdressage = ligneAdressage;
    }

    public Integer getPdp() {
        return pdp;
    }

    public void setPdp(Integer pdp) {
        this.pdp = pdp;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getErrors() {
        return errors;
    }

    public void setErrors(Integer errors) {
        this.errors = errors;
    }

    @Override
    public String toString() {
        return (
            "TrackingFlux14Result{" +
            "statut=" +
            statut +
            ", siren=" +
            siren +
            ", siret=" +
            siret +
            ", codeRoutage=" +
            codeRoutage +
            ", ligneAdressage=" +
            ligneAdressage +
            ", pdp=" +
            pdp +
            ", total=" +
            total +
            ", errors=" +
            errors +
            '}'
        );
    }
}
