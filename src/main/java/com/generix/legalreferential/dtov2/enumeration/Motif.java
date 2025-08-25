package com.generix.legalreferential.dtov2.enumeration;

import static com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException.forEnum;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Motif enum
 */
@Schema(description = "Motif", enumAsRef = true)
public enum Motif {
    C("C"),
    P("P"),
    S("S");

    private String value;

    Motif(String value) {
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
    public static Motif fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (Motif b : Motif.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw forEnum("Motif", value, "C, P, S");
    }
}
