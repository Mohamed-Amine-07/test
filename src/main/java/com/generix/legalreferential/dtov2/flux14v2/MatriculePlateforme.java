package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Correspond à l'immatriculation / matricule de la plateforme.
 */
@Schema(description = "Correspond à l'immatriculation / matricule de la plateforme.", example = "0145")
public class MatriculePlateforme {
    
    @Size(max = 4)
    @Pattern(regexp = "[0-9]*")
    @Schema(description = "Matricule de la plateforme", example = "0145")
    private String value;
    
    public MatriculePlateforme() {}
    
    public MatriculePlateforme(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    public void setValue(String value) {
        this.value = value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MatriculePlateforme that = (MatriculePlateforme) o;
        return value != null ? value.equals(that.value) : that.value == null;
    }
    
    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return value;
    }
}
