package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.*;
import jakarta.annotation.Generated;

/**
 * Champs de la ressource Siret.
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public enum ChampSiret {
    SIRET("siret"),

    SIREN("siren"),

    DENOMINATION("denomination"),

    TYPEETABLISSEMENT("typeEtablissement"),

    ADRESSE("adresse"),

    DIFFUSIBLE("diffusible"),

    ETATADMINISTRATIF("etatAdministratif"),

    MOA("moa"),

    MOAUNIQUEMENT("moaUniquement"),

    GESTIONSTATUTMISEENPAIEMENT("gestionStatutMiseEnPaiement"),

    GESTIONENGAGEMENTJURIDIQUE("gestionEngagementJuridique"),

    GESTIONENGAGEMENTJURIDIQUEOUSERVICE("gestionEngagementJuridiqueOuService"),

    GESTIONCODESERVICE("gestionCodeService"),

    DATEDEFINITION("dateDefinition"),

    DATEDEBUTEFFET("dateDebutEffet"),

    MASQUE("masque"),

    IDINSTANCE("idInstance"),

    CREEPAR("creePar");

    private String value;

    ChampSiret(String value) {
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
    public static ChampSiret fromValue(String value) {
        for (ChampSiret b : ChampSiret.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum(
            "ChampSiret",
            value,
            "SIRET, SIREN, DENOMINATION, TYPEETABLISSEMENT, ADRESSE, DIFFUSIBLE, ETATADMINISTRATIF, MOA, MOAUNIQUEMENT, GESTIONSTATUTMISEENPAIEMENT, GESTIONENGAGEMENTJURIDIQUE, GESTIONENGAGEMENTJURIDIQUEOUSERVICE, GESTIONCODESERVICE, DATEDEFINITION, DATEDEBUTEFFET, MASQUE, IDINSTANCE, CREEPAR"
        );
    }
}
