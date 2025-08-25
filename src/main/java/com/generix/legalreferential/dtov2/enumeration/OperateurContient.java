package com.generix.legalreferential.dtov2.enumeration;

import static com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException.forEnum;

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
        throw forEnum("OperateurContient", value, "contient");
    }
}
