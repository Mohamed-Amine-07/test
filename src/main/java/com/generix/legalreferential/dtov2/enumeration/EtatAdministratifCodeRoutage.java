package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.*;

/**
 * Correspond à l’état administratif du code routage.
 */

public enum EtatAdministratifCodeRoutage {
    A("A"),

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
    public static EtatAdministratifCodeRoutage fromValue(String value) {
        for (EtatAdministratifCodeRoutage b : EtatAdministratifCodeRoutage.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
