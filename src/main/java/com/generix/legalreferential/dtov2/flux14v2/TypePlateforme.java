package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TypePlateforme enum
 */
@Schema(description = "TypePlateforme", enumAsRef = true)
public enum TypePlateforme {

    PPF("PPF"),
    PDP("PDP"),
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
    public static TypePlateforme fromValue(String value) throws InvalidFormatException {
        for (TypePlateforme b : TypePlateforme.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null,"Unexpected value '",value, TypePlateforme.class);
    }
}
