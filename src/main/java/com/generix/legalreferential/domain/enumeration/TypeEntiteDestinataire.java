package com.generix.legalreferential.domain.enumeration;

import java.util.HashMap;
import java.util.Map;

/**
 * The TypeEntiteDestinataire enumeration.
 */
public enum TypeEntiteDestinataire {
    PUBLIQUE("Publique"),
    ASSUJETTI("Privée assujettie"),
    P("Publique"),
    A("Privée assujettie");

    private static final Map<String, TypeEntiteDestinataire> lookup = new HashMap<String, TypeEntiteDestinataire>();

    static {
        for (TypeEntiteDestinataire d : TypeEntiteDestinataire.values()) {
            lookup.put(d.toString().toUpperCase(), d);
        }
    }

    private final String text;

    /**
     * @param text
     */
    TypeEntiteDestinataire(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text == null ? null : text.toUpperCase();
    }

    public static TypeEntiteDestinataire get(String value) {
        if (value == null) {
            return null;
        } else {
            return lookup.get(value.toUpperCase());
        }
    }
}
