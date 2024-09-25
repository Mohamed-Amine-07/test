package com.generix.legalreferential.domain.enumeration;

/**
 * The Statut enumeration.
 */
public enum Statut {
    A("ACTIF"),
    I("INACTIF");

    private final String value;

    Statut(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
