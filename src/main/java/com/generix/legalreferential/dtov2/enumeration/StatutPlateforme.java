package com.generix.legalreferential.dtov2.enumeration;

import static com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException.forEnum;

import com.fasterxml.jackson.annotation.*;

/**
 * Correspond au statut de la plateforme.
 */

public enum StatutPlateforme {
    ACTIF("Actif"),

    INACTIF("Inactif");

    private String value;

    StatutPlateforme(String value) {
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
    public static StatutPlateforme fromValue(String value) {
        for (StatutPlateforme b : StatutPlateforme.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw forEnum("StatutPlateforme", value, "ACTIF, INACTIF");
    }
}
