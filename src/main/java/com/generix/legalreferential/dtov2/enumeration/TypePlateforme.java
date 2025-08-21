package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

/**
 * Correspond au type de la plateforme de réception (PPF, PDP, AP(Autre Plateforme), NA(Non Adressable)).
 */

public enum TypePlateforme {
    PDP("PDP"),

    PPF("PPF"),

    AP("AP"),

    NA("NA"),

    CPRO("CPRO");

    private String value;

    TypePlateforme(String value) {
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
    public static TypePlateforme fromValue(String value) throws InvalidFormatException {
        for (TypePlateforme b : TypePlateforme.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null, "Unexpected value '", value, TypePlateforme.class);
    }
}
