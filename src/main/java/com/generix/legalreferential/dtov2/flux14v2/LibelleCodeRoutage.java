package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Correspond au libellé du code routage de la ligne d'annuaire.
 */
@Schema(name = "LibelleCodeRoutage", type = "string", description = "Correspond au libellé du code routage de la ligne d'annuaire. Cet attribut n'est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.", example = "Libellé Code routage", pattern = "^(?!\\s*$).+", maxLength = 100)
public class LibelleCodeRoutage {
    @Size(max = 100)
    @Pattern(regexp = "^(?!\\s*$).+")
    @Schema(description = "Libellé du code routage", example = "Libellé Code routage")
    private String value;
    public LibelleCodeRoutage() {}
    @JsonCreator
    public LibelleCodeRoutage(String value) {
        this.value = value;
    }
    @JsonValue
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
        LibelleCodeRoutage that = (LibelleCodeRoutage) o;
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
