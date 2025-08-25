package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Correspond à la raison sociale de l'entreprise.
 */
@Schema(description = "Correspond à la raison sociale de l'entreprise.", example = "Boulangerie Pascale")
public class RaisonSocialeDestinataire {

    @NotNull
    @NotBlank(message = "La raison sociale ne peut pas être vide")
    @Size(max = 150)
    private String value;
    
    public RaisonSocialeDestinataire() {}
    
    public RaisonSocialeDestinataire(String value) {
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
        RaisonSocialeDestinataire that = (RaisonSocialeDestinataire) o;
        return value != null ? value.equals(that.value) : that.value == null;
    }
    
    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "RaisonSocialeDestinataire{" +
                "value='" + value + '\'' +
                '}';
    }
}
