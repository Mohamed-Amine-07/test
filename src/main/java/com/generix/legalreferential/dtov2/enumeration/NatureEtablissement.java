package com.generix.legalreferential.dtov2.enumeration;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import jakarta.annotation.Generated;

/**
 * Correspond à la nature de l'etablissement (privé ou public).
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public enum NatureEtablissement {
    PRIV_("Privé"),

    PUBLIC("Public");

    private String value;

    NatureEtablissement(String value) {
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
    public static NatureEtablissement fromValue(String value) throws InvalidFormatException {
        if (value == null) return null;
        return switch (value) {
            case "Privé", "Privée" -> PRIV_;
            case "Public" -> PUBLIC;
            default -> throw new InvalidFormatException(null, "Valeur inconnu de NatureEtablissement:", value, NatureEtablissement.class);
        };
    }
}
