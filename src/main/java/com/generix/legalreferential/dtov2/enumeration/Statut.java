package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Statut enum
 */
@Schema(description = "Statut", enumAsRef = true)
public enum Statut {

    A("A"),  // Actif
    I("I"),  // Inactif
    F("F"),  // Fermé (pour compatibilité flux13)
    C("C");  // Cessé (pour compatibilité flux13)

    private String value;

    Statut(String value) {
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
    public static Statut fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (Statut b : Statut.values()) {
            if (b.value.equals(value.toUpperCase())) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
