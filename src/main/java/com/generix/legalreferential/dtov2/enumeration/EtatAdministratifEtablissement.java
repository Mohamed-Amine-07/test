package com.generix.legalreferential.dtov2.enumeration;

import static com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException.forEnum;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException;

/**
 * Correspond à l’état administratif de l'établissement (Actif; Fermé).
 */

public enum EtatAdministratifEtablissement {
    A("A"),

    F("F");

    private String value;

    EtatAdministratifEtablissement(String value) {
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
    public static EtatAdministratifEtablissement fromValue(String value) {
        for (EtatAdministratifEtablissement b : EtatAdministratifEtablissement.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw forEnum("EtatAdministratifEtablissement", value, "A (Actif) et F (Fermé)");
    }
}
