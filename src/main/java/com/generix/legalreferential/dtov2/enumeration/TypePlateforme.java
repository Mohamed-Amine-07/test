package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.*;

/**
 * Correspond au type de la plateforme de réception (PPF, PDP, AP(Autre Plateforme), NA(Non Adressable)).
 */

public enum TypePlateforme {
    PDP("PDP"),

    PPF("PPF"),

    AP("AP"),

    NA("NA");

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
    public static TypePlateforme fromValue(String value) {
        for (TypePlateforme b : TypePlateforme.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
