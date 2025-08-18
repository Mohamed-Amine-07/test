package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * CreateLigneAnnuaireBodyPeriodeEffet
 */

@JsonTypeName("createLigneAnnuaireBody_periodeEffet")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateLigneAnnuaireBodyPeriodeEffet {

    @JsonProperty("dateDebutEffet")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateDebutEffet;

    @JsonProperty("dateFinEffet")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private JsonNullable<LocalDate> dateFinEffet = JsonNullable.undefined();

    public CreateLigneAnnuaireBodyPeriodeEffet dateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
        return this;
    }

    /**
     * Correspond à la date de début d'effet de la ligne d’annuaire.
     * @return dateDebutEffet
     */
    @NotNull
    @Valid
    @Schema(
        name = "dateDebutEffet",
        example = "Sun Jan 01 01:00:00 CET 2023",
        description = "Correspond à la date de début d'effet de la ligne d’annuaire.",
        required = true
    )
    public LocalDate getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public CreateLigneAnnuaireBodyPeriodeEffet dateFinEffet(LocalDate dateFinEffet) {
        this.dateFinEffet = JsonNullable.of(dateFinEffet);
        return this;
    }

    /**
     * Correspond à la date de fin d'effet de la ligne d’annuaire.
     * @return dateFinEffet
     */
    @Valid
    @Schema(
        name = "dateFinEffet",
        example = "2027-07-20",
        description = "Correspond à la date de fin d'effet de la ligne d’annuaire.",
        required = false
    )
    public JsonNullable<LocalDate> getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(JsonNullable<LocalDate> dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateLigneAnnuaireBodyPeriodeEffet createLigneAnnuaireBodyPeriodeEffet = (CreateLigneAnnuaireBodyPeriodeEffet) o;
        return (
            Objects.equals(this.dateDebutEffet, createLigneAnnuaireBodyPeriodeEffet.dateDebutEffet) &&
            Objects.equals(this.dateFinEffet, createLigneAnnuaireBodyPeriodeEffet.dateFinEffet)
        );
    }

    private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
        return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(dateDebutEffet, dateFinEffet);
    }

    private static <T> int hashCodeNullable(JsonNullable<T> a) {
        if (a == null) {
            return 1;
        }
        return a.isPresent() ? Arrays.deepHashCode(new Object[] { a.get() }) : 31;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateLigneAnnuaireBodyPeriodeEffet {\n");
        sb.append("    dateDebutEffet: ").append(toIndentedString(dateDebutEffet)).append("\n");
        sb.append("    dateFinEffet: ").append(toIndentedString(dateFinEffet)).append("\n");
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
