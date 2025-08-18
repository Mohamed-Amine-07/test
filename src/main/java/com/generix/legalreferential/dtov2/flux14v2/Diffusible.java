package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Correspond au status de diffusion de la structure (Oui; Partiellement diffusible; Refus de prospection).
 */
@Schema(description = "Correspond au status de diffusion de la structure (Oui; Partiellement diffusible; Refus de prospection).", example = "O", enumAsRef = true)
public enum Diffusible {

    O("O"),
    P("P"),
    M("M");

    private String value;

    Diffusible(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @JsonCreator
    public static Diffusible fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (Diffusible b : Diffusible.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
