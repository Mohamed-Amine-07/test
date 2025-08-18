package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TypeEtablissement enum
 */
@Schema(description = "TypeEtablissement", enumAsRef = true)
public enum TypeEtablissement {

    P("P"),  // Principal
    S("S");  // Secondaire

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
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
