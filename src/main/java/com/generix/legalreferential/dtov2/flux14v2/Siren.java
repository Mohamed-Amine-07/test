package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Correspond au numéro SIREN.
 */
@Schema(description = "Correspond au numéro SIREN.", example = "702042755")
public class Siren {
    
    @NotNull
    @Size(max = 9)
    @Pattern(regexp = "^([0-9]{9})$")
    private String value;
    
    public Siren() {}
    
    public Siren(String value) {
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
        Siren siren = (Siren) o;
        return value != null ? value.equals(siren.value) : siren.value == null;
    }
    
    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Siren{" +
                "value='" + value + '\'' +
                '}';
    }
}
