package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Opérateur de comparaison contient
 */

public enum OperateurContient {
    CONTIENT("contient");

    private String value;

    OperateurContient(String value) {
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
    public static OperateurContient fromValue(String value) {
        for (OperateurContient b : OperateurContient.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("OperateurContient", value, "contient");
    }
}
