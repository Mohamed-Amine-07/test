package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Request DTO for Flux 14 Integration tracking
 */
@Schema(description = "Request for tracking Flux 14 integration")
public class TrackingFlux14Request {

    @NotNull
    @JsonProperty("horodateProduction")
    @Schema(description = "Horodate de production du flux", required = true)
    private LocalDate horodateProduction;

    @NotNull
    @JsonProperty("dateDebutIntegration")
    @Schema(description = "Date et Heure de début d'intégration", required = true)
    private LocalDateTime dateDebutIntegration;

    @NotNull
    @JsonProperty("dateFinIntegration")
    @Schema(description = "Date et Heure de fin d'intégration", required = true)
    private LocalDateTime dateFinIntegration;

    @NotNull
    @JsonProperty("typeFlux")
    @Schema(description = "Type du flux 14 (Full, Différentiel)", required = true)
    private Flux14Type typeFlux;

    @NotNull
    @JsonProperty("result")
    @Schema(description = "Résultat de l'intégration", required = true)
    private TrackingFlux14Result result;

    public LocalDate getHorodateProduction() {
        return horodateProduction;
    }

    public void setHorodateProduction(LocalDate horodateProduction) {
        this.horodateProduction = horodateProduction;
    }

    public LocalDateTime getDateDebutIntegration() {
        return dateDebutIntegration;
    }

    public void setDateDebutIntegration(LocalDateTime dateDebutIntegration) {
        this.dateDebutIntegration = dateDebutIntegration;
    }

    public LocalDateTime getDateFinIntegration() {
        return dateFinIntegration;
    }

    public void setDateFinIntegration(LocalDateTime dateFinIntegration) {
        this.dateFinIntegration = dateFinIntegration;
    }

    public Flux14Type getTypeFlux() {
        return typeFlux;
    }

    public void setTypeFlux(Flux14Type typeFlux) {
        this.typeFlux = typeFlux;
    }

    public TrackingFlux14Result getResult() {
        return result;
    }

    public void setResult(TrackingFlux14Result result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return (
            "TrackingFlux14Request{" +
            "horodateProduction=" +
            horodateProduction +
            ", dateDebutIntegration=" +
            dateDebutIntegration +
            ", dateFinIntegration=" +
            dateFinIntegration +
            ", typeFlux=" +
            typeFlux +
            ", result=" +
            result +
            '}'
        );
    }
}
