package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;
import jakarta.annotation.Generated;

/**
 * Champs de la ressource Siren.
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public enum ChampSiren {
    SIREN("siren"),

    RAISONSOCIALE("raisonSociale"),

    TYPEENTITE("typeEntite"),

    DIFFUSIBLE("diffusible"),

    ETATADMINISTRATIF("etatAdministratif"),

    DATEDEFINITION("dateDefinition"),

    DATEDEBUTEFFET("dateDebutEffet"),

    MASQUE("masque"),

    IDINSTANCE("idInstance"),

    CREEPAR("creePar");

    private String value;

    ChampSiren(String value) {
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
    public static ChampSiren fromValue(String value) {
        for (ChampSiren b : ChampSiren.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum(
            "ChampSiren",
            value,
            "SIREN, RAISONSOCIALE, TYPEENTITE, DIFFUSIBLE, ETATADMINISTRATIF, DATEDEFINITION, DATEDEBUTEFFET, MASQUE, IDINSTANCE, CREEPAR"
        );
    }
}
