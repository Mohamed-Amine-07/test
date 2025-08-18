package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Correspond au libellé de la structure.
 */
@Schema(description = "Correspond au libellé de la structure.", example = "Boulangerie Pascale")
public class Denomination {
    
    @NotNull
    @Size(max = 100)
    private String value;
    
    public Denomination() {}
    
    public Denomination(String value) {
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
        Denomination that = (Denomination) o;
        return value != null ? value.equals(that.value) : that.value == null;
    }
    
    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Denomination{" +
                "value='" + value + '\'' +
                '}';
    }
}
