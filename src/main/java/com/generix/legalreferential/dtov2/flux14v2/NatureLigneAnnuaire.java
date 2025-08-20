package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * NatureLigneAnnuaire enum
 */
@Schema(description = "NatureLigneAnnuaire", enumAsRef = true)
public enum NatureLigneAnnuaire {

    D("D"),  // Definition
    M("M");  // Masquage

    private String value;

    NatureLigneAnnuaire(String value) {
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
    public static NatureLigneAnnuaire fromValue(String value) throws InvalidFormatException {
        for (NatureLigneAnnuaire b : NatureLigneAnnuaire.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null,"Unexpected value '", value,NatureLigneAnnuaire.class );
    }
}
