package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Champs à inclure dans la ressource ligne d'adresse.
 */
public enum AddressLineInclureFields {
    SIREN("siren"),
    SIRET("siret"),
    CODEROUTAGE("codeRoutage"),
    PLATEFORME("plateforme");

    private String value;

    AddressLineInclureFields(String value) {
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
    public static AddressLineInclureFields fromValue(String value) {
        for (AddressLineInclureFields b : AddressLineInclureFields.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("AddressLineInclureFields", value, "ADDRESS_LINE, SIREN, SIRET, ROUTING_CODE, PLATFORM");
    }
}
