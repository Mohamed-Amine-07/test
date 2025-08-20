package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Correspond à l’état administratif du code routage.
 */
@Schema(name = "EtatAdministratifCodeRoutage", description = "État administratif du code de routage", enumAsRef = true)
public enum EtatAdministratifCodeRoutage {
    A("A"),
    ACTIF("ACTIF"),
    F("F");

    private String value;

    EtatAdministratifCodeRoutage(String value) {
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
    public static EtatAdministratifCodeRoutage fromValue(String value) throws InvalidFormatException {
        if (value == null) {
            return null;
        }
        for (EtatAdministratifCodeRoutage b : EtatAdministratifCodeRoutage.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null, "Unexpected value '" + value + "'", value, EtatAdministratifCodeRoutage.class);
    }
}
