package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;

/**
 * Champs de la ressource ligne-annuaire.
 */

public enum ChampLigneAnnuaire {
    identifiantAdressage("identifiantAdressage"),

    siren("siren"),

    siret("siret"),

    identifiantRoutage("identifiantRoutage"),

    suffixeAdressage("suffixeAdressage"),

    matriculePlateforme("matriculePlateforme"),

    dateFinEffet("dateFinEffet"),

    dateFinEffective("dateFinEffective"),

    dateDefinition("dateDefinition"),

    dateDebutEffet("dateDebutEffet"),

    masque("masque"),

    idInstance("idInstance"),

    creePar("creePar");

    private String value;

    ChampLigneAnnuaire(String value) {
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
    public static ChampLigneAnnuaire fromValue(String value) {
        for (ChampLigneAnnuaire b : ChampLigneAnnuaire.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum(
            "ChampLigneAnnuaire",
            value,
            "identifiantAdressage, siren, siret, identifiantRoutage, suffixeAdressage, matriculePlateforme, dateFinEffet, dateFinEffective, dateDefinition, dateDebutEffet, masque, idInstance, creePar"
        );
    }
}
