package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * DatesEffet
 */
@Schema(description = "Dates d'effet")
public class DatesEffet {
    
    @NotNull
    @Valid
    @Schema(description = "Date de début d'effet", required = true)
    private FormatDate dateDebutEffet;
    
    @Valid
    @Schema(description = "Date de fin d'effet")
    private FormatDate dateFinEffet;
    
    @Valid
    @Schema(description = "Date de fin effective")
    private FormatDate datefinEffective;
    
    public DatesEffet() {}
    
    public FormatDate getDateDebutEffet() {
        return dateDebutEffet;
    }
    
    public void setDateDebutEffet(FormatDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }
    
    public FormatDate getDateFinEffet() {
        return dateFinEffet;
    }
    
    public void setDateFinEffet(FormatDate dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }
    
    public FormatDate getDatefinEffective() {
        return datefinEffective;
    }
    
    public void setDatefinEffective(FormatDate datefinEffective) {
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
