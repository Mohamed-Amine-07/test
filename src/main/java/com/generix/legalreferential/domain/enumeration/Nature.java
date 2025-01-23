package com.generix.legalreferential.domain.enumeration;

/**
 * The Statut enumeration.
 */
public enum Nature {
    M("MASQUAGE"),
    D("DEFINITION");

    private final String value;

    Nature(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
