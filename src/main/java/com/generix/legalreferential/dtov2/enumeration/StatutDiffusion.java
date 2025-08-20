package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Correspond au status de diffusion de la structure (Oui; Partiellement diffusible; Refus de prospection).
 */

@Schema(name = "Diffusible", description = "Correspond au status de diffusion de la structure (Oui; Partiellement diffusible; Refus de prospection).", enumAsRef = true)
public enum StatutDiffusion {
    O("O"),

    P("P"),

    M("M");

    private String value;

    StatutDiffusion(String value) {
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
    public static StatutDiffusion fromValue(String value) throws InvalidFormatException {
        for (StatutDiffusion b : StatutDiffusion.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null,"Unexpected value '" , value , StatutDiffusion.class);
    }
}
