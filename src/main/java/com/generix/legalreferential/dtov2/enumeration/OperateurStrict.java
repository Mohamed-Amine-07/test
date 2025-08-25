package com.generix.legalreferential.dtov2.enumeration;

import static com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException.forEnum;

import com.fasterxml.jackson.annotation.*;

/**
 * Opérateur de comparaison strict
 */

public enum OperateurStrict {
    STRICT("strict");

    private String value;

    OperateurStrict(String value) {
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
    public static OperateurStrict fromValue(String value) {
        for (OperateurStrict b : OperateurStrict.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw forEnum("OperateurStrict", value, "strict");
    }
}
