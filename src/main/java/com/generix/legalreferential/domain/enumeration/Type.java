package com.generix.legalreferential.domain.enumeration;

/**
 * The Type enumeration.
 */
public enum Type {
    DUNS("0060"),
    GLN("0088"),
    ODETTE("0177"),
    CODESERVICE("0224");

    private final String value;

    Type(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
