package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Correspond au numéro SIRET (SIREN + extension).
 */
@Schema(name = "Siret", type = "string", description = "Correspond au numéro SIRET (SIREN + extension).", example = "70204275500240", pattern = "^([0-9]{14})$", maxLength = 14)
public class Siret {

    @NotNull
    @Size(max = 14)
    @Pattern(regexp = "^([0-9]{14})$")
    private String value;

    public Siret() {}

    @JsonCreator
    public Siret(String value) {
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
        Siret siret = (Siret) o;
        return value != null ? value.equals(siret.value) : siret.value == null;
    }

    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Siret{" +
                "value='" + value + '\'' +
                '}';
    }
}
