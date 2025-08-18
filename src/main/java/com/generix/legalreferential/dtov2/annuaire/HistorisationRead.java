package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import java.time.*;
import java.util.Objects;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * Objet encapsulant l&#39;historisation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "historisationRead", description = "Objet encapsulant l'historisation.")
@JsonTypeName("historisationRead")
public class HistorisationRead {

    @JsonProperty("dateDefinition")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime dateDefinition;

    @JsonProperty("dateDebutEffet")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateDebutEffet;

    @JsonProperty("creePar")
    private String creePar;

    @JsonProperty("masque")
    private Boolean masque;

    @JsonProperty("idInstance")
    private Integer idInstance;

    public HistorisationRead dateDefinition(OffsetDateTime dateDefinition) {
        this.dateDefinition = dateDefinition;
        return this;
    }

    /**
     * Correspond à la date de création de la donnée.
     * @return dateDefinition
     */
    @Valid
    @Schema(name = "dateDefinition", description = "Correspond à la date de création de la donnée.", required = false)
    public OffsetDateTime getDateDefinition() {
        return dateDefinition;
    }

    public void setDateDefinition(OffsetDateTime dateDefinition) {
        this.dateDefinition = dateDefinition;
    }

    public HistorisationRead dateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
        return this;
    }

    /**
     * Correspond à la date de début d'effet de la ligne d’annuaire.
     * @return dateDebutEffet
     */
    @Valid
    @Schema(
        name = "dateDebutEffet",
        example = "Sun Jan 01 01:00:00 CET 2023",
        description = "Correspond à la date de début d'effet de la ligne d’annuaire.",
        required = false
    )
    public LocalDate getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public HistorisationRead creePar(String creePar) {
        this.creePar = creePar;
        return this;
    }

    /**
     * Correspond au créateur de la ligne d’annuaire.
     * @return creePar
     */
    @Size(max = 100)
    @Schema(name = "creePar", example = "duponta", description = "Correspond au créateur de la ligne d’annuaire.", required = false)
    public String getCreePar() {
        return creePar;
    }

    public void setCreePar(String creePar) {
        this.creePar = creePar;
    }

    public HistorisationRead masque(Boolean masque) {
        this.masque = masque;
        return this;
    }

    /**
     * Correspond à l'état de la donnée. O = la donnée est masquée et ne peut pas être exploitée. N = la donnée n'est pas masquée.
     * @return masque
     */

    @Schema(
        name = "masque",
        example = "true",
        description = "Correspond à l'état de la donnée. O = la donnée est masquée et ne peut pas être exploitée. N = la donnée n'est pas masquée.",
        required = false
    )
    public Boolean getMasque() {
        return masque;
    }

    public void setMasque(Boolean masque) {
        this.masque = masque;
    }

    public HistorisationRead idInstance(Integer idInstance) {
        this.idInstance = idInstance;
        return this;
    }

    /**
     * Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire
     * @return idInstance
     */

    @Schema(
        name = "idInstance",
        example = "120",
        description = "Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire",
        required = false
    )
    public Integer getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Integer idInstance) {
        this.idInstance = idInstance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        HistorisationRead historisationRead = (HistorisationRead) o;
        return (
            Objects.equals(this.dateDefinition, historisationRead.dateDefinition) &&
            Objects.equals(this.dateDebutEffet, historisationRead.dateDebutEffet) &&
            Objects.equals(this.creePar, historisationRead.creePar) &&
            Objects.equals(this.masque, historisationRead.masque) &&
            Objects.equals(this.idInstance, historisationRead.idInstance)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(dateDefinition, dateDebutEffet, creePar, masque, idInstance);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class HistorisationRead {\n");
        sb.append("    dateDefinition: ").append(toIndentedString(dateDefinition)).append("\n");
        sb.append("    dateDebutEffet: ").append(toIndentedString(dateDebutEffet)).append("\n");
        sb.append("    creePar: ").append(toIndentedString(creePar)).append("\n");
        sb.append("    masque: ").append(toIndentedString(masque)).append("\n");
        sb.append("    idInstance: ").append(toIndentedString(idInstance)).append("\n");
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
