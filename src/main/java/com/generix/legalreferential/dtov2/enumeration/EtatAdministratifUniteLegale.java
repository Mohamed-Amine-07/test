package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Correspond à l’état administratif de l'unité légale (Actif; Cessé).
 */

public enum EtatAdministratifUniteLegale {
    A("A"),

    C("C");

    private String value;

    EtatAdministratifUniteLegale(String value) {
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
    public static EtatAdministratifUniteLegale fromValue(String value) {
        for (EtatAdministratifUniteLegale b : EtatAdministratifUniteLegale.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("EtatAdministratifUniteLegale", value, "A (Actif) et C (Cessé)");
    }
}
