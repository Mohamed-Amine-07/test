package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Correspond à l'identifiant routage d'un code-routage.
 */
@Schema(name = "IdentifiantRoutage", type = "string", description = "Correspond à l'identifiant routage d'un code-routage.", example = "dcsc456sdcsdcs556", pattern = "^$|^(?!\\s*$).+", maxLength = 100)
public class IdentifiantRoutage {
    @Size(max = 100)
    @Pattern(regexp = "^$|^(?!\\s*$).+")
    @Schema(description = "Identifiant routage", example = "dcsc456sdcsdcs556")
    private String value;
    public IdentifiantRoutage() {}
    @JsonCreator
    public IdentifiantRoutage(String value) {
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
        IdentifiantRoutage that = (IdentifiantRoutage) o;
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
