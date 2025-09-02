package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;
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
    public static NatureEtablissement fromValue(String value) {
        if (value == null) return null;
        if ("Privé".equals(value) || "Privée".equals(value)) {
            return NatureEtablissement.PRIV_;
        } else if ("Public".equals(value)) {
            return NatureEtablissement.PUBLIC;
        }
        throw InvalidEnumValueException.forEnum("NatureEtablissement", value, "Privé, Privée, Public");
    }
}
