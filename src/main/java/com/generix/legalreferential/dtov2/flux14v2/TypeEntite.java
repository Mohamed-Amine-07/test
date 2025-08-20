package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TypeEntite enum
 */
@Schema(name = "TypeEntite", description = "Type d'entité destinataire", enumAsRef = true)
public enum TypeEntite {

    P("P"),  // Publique
    A("A");  // Assujettie

    private String value;

    TypeEntite(String value) {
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
    public static TypeEntite fromValue(String value) throws InvalidFormatException {
        if (value == null) {
            return null;
        }
        for (TypeEntite b : TypeEntite.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null, "Unexpected value '" + value + "'", value, TypeEntite.class);
    }
}
