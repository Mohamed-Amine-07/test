package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.Objects;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * LigneAnnuairePost201Response
 */

@JsonTypeName("_ligne_annuaire_post_201_response")
public class LigneAnnuairePost201Response {

    @JsonProperty("idInstance")
    private Integer idInstance;

    @JsonProperty("identifiantAdressage")
    private String identifiantAdressage;

    @JsonProperty("dateDebutEffet")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateDebutEffet;

    public LigneAnnuairePost201Response idInstance(Integer idInstance) {
        this.idInstance = idInstance;
        return this;
    }

    public LigneAnnuairePost201Response(Integer idInstance, String identifiantAdressage, LocalDate dateDebutEffet) {
        this.idInstance = idInstance;
        this.identifiantAdressage = identifiantAdressage;
        this.dateDebutEffet = dateDebutEffet;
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

    public LigneAnnuairePost201Response identifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
        return this;
    }

    /**
     * Correspond à l'identifiant adressage de la ligne d'annuaire.
     * @return identifiantAdressage
     */
    @Size(max = 125)
    @Schema(
        name = "identifiantAdressage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant adressage de la ligne d'annuaire.",
        required = false
    )
    public String getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public LigneAnnuairePost201Response dateDebutEffet(LocalDate dateDebutEffet) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LigneAnnuairePost201Response ligneAnnuairePost201Response = (LigneAnnuairePost201Response) o;
        return (
            Objects.equals(this.idInstance, ligneAnnuairePost201Response.idInstance) &&
            Objects.equals(this.identifiantAdressage, ligneAnnuairePost201Response.identifiantAdressage) &&
            Objects.equals(this.dateDebutEffet, ligneAnnuairePost201Response.dateDebutEffet)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, identifiantAdressage, dateDebutEffet);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LigneAnnuairePost201Response {\n");
        sb.append("    idInstance: ").append(toIndentedString(idInstance)).append("\n");
        sb.append("    identifiantAdressage: ").append(toIndentedString(identifiantAdressage)).append("\n");
        sb.append("    dateDebutEffet: ").append(toIndentedString(dateDebutEffet)).append("\n");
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
