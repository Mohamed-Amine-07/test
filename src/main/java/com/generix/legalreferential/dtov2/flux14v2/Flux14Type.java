package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Flux 14 Type enumeration for DTO
 */
@Schema(name = "Flux14Type", description = "Type du flux 14", enumAsRef = true)
public enum Flux14Type {
    FULL("Full"),
    DIFFERENTIEL("Différentiel");

    private String value;

    Flux14Type(String value) {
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
    public static Flux14Type fromValue(String value) {
        for (Flux14Type b : Flux14Type.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("Flux14Type", value, "Full,Différentiel");
    }
}
