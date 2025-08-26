package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Indique si l’établissement est référencé comme l’établissement principale ou non.
 */

public enum TypeEtablissement {
    P("P"),

    S("S");

    private String value;

    TypeEtablissement(String value) {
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
    public static TypeEtablissement fromValue(String value) {
        for (TypeEtablissement b : TypeEtablissement.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("TypeEtablissement", value, "ETABLISSEMENT");
    }
}
