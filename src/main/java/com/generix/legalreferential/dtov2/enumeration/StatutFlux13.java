package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets StatutFlux13
 */

public enum StatutFlux13 {
    PENDING("Pending"),

    ACCEPTED("Accepted"),

    REJECTED("Rejected");

    private String value;

    StatutFlux13(String value) {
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
    public static StatutFlux13 fromValue(String value) {
        for (StatutFlux13 b : StatutFlux13.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("StatutFlux13", value, "EN_COURS, TERMINE, ERREUR");
    }
}
