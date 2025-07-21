package com.generix.legalreferential.domain.enumeration;

/**
 * The Statut enumeration.
 */
public enum StatutFlux14 {
    A("ACTIF"),
    I("INACTIF");

    private final String value;

    StatutFlux14(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
