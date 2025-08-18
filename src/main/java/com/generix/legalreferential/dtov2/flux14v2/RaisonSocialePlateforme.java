package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

/**
 * Correspond à la raison sociale de la plateforme de la ligne d'annuaire.
 */
@Schema(description = "Correspond à la raison sociale de la plateforme de la ligne d'annuaire.", example = "Raison sociale plateforme")
public class RaisonSocialePlateforme {
    
    @Size(max = 100)
    @Schema(description = "Raison sociale de la plateforme", example = "Raison sociale plateforme")
    private String value;
    
    public RaisonSocialePlateforme() {}
    
    public RaisonSocialePlateforme(String value) {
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
        RaisonSocialePlateforme that = (RaisonSocialePlateforme) o;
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
