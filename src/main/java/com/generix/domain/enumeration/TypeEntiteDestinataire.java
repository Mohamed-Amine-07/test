package com.generix.domain.enumeration;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * The TypeEntiteDestinataire enumeration.
 */
public enum TypeEntiteDestinataire {
    PUBLIQUE("PUBLIQUE"),
    ASSUJETTI("ASSUJETTI"),
    ALL("PUBLIQUE,ASSUJETTI");

    private final String typeEntiteDestinataire;

    TypeEntiteDestinataire(String type) {
        typeEntiteDestinataire = type;
    }

    public String getName() {
        return this.typeEntiteDestinataire;
    }
}
