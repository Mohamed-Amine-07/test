package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

/**
 * DatesEffet
 */
@Schema(description = "Dates d'effet")
public class DatesEffet {

    @NotNull
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La date doit être au format yyyy-MM-dd")
    @Schema(description = "Date de début d'effet", format = "date", example = "2024-01-01", required = true)
    private String dateDebutEffet;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La date doit être au format yyyy-MM-dd")
    @Schema(description = "Date de fin d'effet", format = "date", example = "2024-12-31")
    private String dateFinEffet;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La date doit être au format yyyy-MM-dd")
    @Schema(description = "Date de fin effective", format = "date", example = "2024-12-31")
    private String datefinEffective;

    public DatesEffet() {}

    public String getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(String dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public String getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(String dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public String getDatefinEffective() {
        return datefinEffective;
    }

    public void setDatefinEffective(String datefinEffective) {
        this.datefinEffective = datefinEffective;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DatesEffet that = (DatesEffet) o;
        return dateDebutEffet != null ? dateDebutEffet.equals(that.dateDebutEffet) : that.dateDebutEffet == null &&
               dateFinEffet != null ? dateFinEffet.equals(that.dateFinEffet) : that.dateFinEffet == null &&
               datefinEffective != null ? datefinEffective.equals(that.datefinEffective) : that.datefinEffective == null;
    }

    @Override
    public int hashCode() {
        int result = dateDebutEffet != null ? dateDebutEffet.hashCode() : 0;
        result = 31 * result + (dateFinEffet != null ? dateFinEffet.hashCode() : 0);
        result = 31 * result + (datefinEffective != null ? datefinEffective.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "DatesEffet{" +
                "dateDebutEffet=" + dateDebutEffet +
                ", dateFinEffet=" + dateFinEffet +
                ", datefinEffective=" + datefinEffective +
                '}';
    }
}
