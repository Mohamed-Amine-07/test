package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Ordre de tri (ascendant ou descendant)
 */

public enum Ordre {
    ASCENDANT("ascendant"),

    DESCENDANT("descendant");

    private String value;

    Ordre(String value) {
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
    public static Ordre fromValue(String value) {
        for (Ordre b : Ordre.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("Ordre", value, "ascendant, descendant");
    }
}
