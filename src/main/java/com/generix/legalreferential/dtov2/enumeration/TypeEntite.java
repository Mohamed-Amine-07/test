package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Correspond au type de la structure.
 */

public enum TypeEntite {
    PUBLIQUE("Publique"),

    PRIV_E_ASSUJETTIE("Privée assujettie");

    private String value;

    TypeEntite(String value) {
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
    public static TypeEntite fromValue(String value) {
        for (TypeEntite b : TypeEntite.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("TypeEntite", value, "PUBLIQUE, PRIV_E_ASSUJETTIE");
    }
}
