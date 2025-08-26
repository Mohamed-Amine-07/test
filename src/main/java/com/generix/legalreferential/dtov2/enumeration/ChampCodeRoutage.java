package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;
import jakarta.annotation.Generated;

/**
 * Champs de la ressource code-routage.
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public enum ChampCodeRoutage {
    SIRET("siret"),

    TYPEIDENTIFIANTROUTAGE("typeIdentifiantRoutage"),

    LIBELLECODEROUTAGE("libelleCodeRoutage"),

    IDENTIFIANTROUTAGE("identifiantRoutage"),

    GESTIONENGAGEMENTJURIDIQUE("gestionEngagementJuridique"),

    ETATADMINISTRATIF("etatAdministratif"),

    ADRESSE("adresse"),

    DATEDEFINITION("dateDefinition"),

    DATEDEBUTEFFET("dateDebutEffet"),

    MASQUE("masque"),

    IDINSTANCE("idInstance"),

    CREEPAR("creePar");

    private String value;

    ChampCodeRoutage(String value) {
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
    public static ChampCodeRoutage fromValue(String value) {
        for (ChampCodeRoutage b : ChampCodeRoutage.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum(
            "ChampCodeRoutage",
            value,
            "SIRET, TYPEIDENTIFIANTROUTAGE, LIBELLECODEROUTAGE, IDENTIFIANTROUTAGE, GESTIONENGAGEMENTJURIDIQUE, ETATADMINISTRATIF, ADRESSE, DATEDEFINITION, DATEDEBUTEFFET, MASQUE, IDINSTANCE, CREEPAR"
        );
    }
}
