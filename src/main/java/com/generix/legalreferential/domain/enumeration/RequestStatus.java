package com.generix.legalreferential.domain.enumeration;

/**
 * The Statut enumeration.
 */
public enum RequestStatus {
    PENDING, // en attente retour PPF
    REJECTED, // rejeté par le PPF
    ACCEPTED, // intégrée par le PPF
}
