package com.generix.legalreferential.service.dto.custom.flux14;

import java.util.HashMap;
import java.util.Map;

/**
 * The TypeEntiteDestinataire enumeration.
 */
public enum TypeEntiteDestinataireFlux14DTO {
    P("Publique"),
    A("Privée assujettie");

    private static final Map<String, TypeEntiteDestinataireFlux14DTO> lookup = new HashMap<String, TypeEntiteDestinataireFlux14DTO>();

    static {
        for (TypeEntiteDestinataireFlux14DTO d : TypeEntiteDestinataireFlux14DTO.values()) {
            lookup.put(d.toString().toUpperCase(), d);
        }
    }

    private final String text;

    /**
     * @param text
     */
    TypeEntiteDestinataireFlux14DTO(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text == null ? null : text.toUpperCase();
    }

    public static TypeEntiteDestinataireFlux14DTO get(String value) {
        if (value == null) {
            return null;
        } else {
            return lookup.get(value.toUpperCase());
        }
    }
}
