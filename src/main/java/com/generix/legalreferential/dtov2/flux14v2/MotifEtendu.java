package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * MotifEtendu enum
 */
@Schema(description = "MotifEtendu", enumAsRef = true)
public enum MotifEtendu {

    C("C"),  // en Cours
    V("V"),  // a Venir
    P("P"),  // Prise d'effet
    S("S"),  // Fin d'effet
    N("N");  // Nouveau

    private String value;

    MotifEtendu(String value) {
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
    public static MotifEtendu fromValue(String value) throws InvalidFormatException {
        for (MotifEtendu b : MotifEtendu.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new InvalidFormatException(null,"Unexpected value '",value, MotifEtendu.class);
    }
}
