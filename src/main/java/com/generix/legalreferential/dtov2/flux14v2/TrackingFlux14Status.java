package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Flux 14 Integration Status enumeration for DTO
 */
@Schema(name = "TrackingFlux14Status", description = "Statut de l'intégration", enumAsRef = true)
public enum TrackingFlux14Status {
    TOTAL("Total"),
    PARTIEL("Partiel");

    private String value;

    TrackingFlux14Status(String value) {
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
    public static TrackingFlux14Status fromValue(String value) {
        for (TrackingFlux14Status b : TrackingFlux14Status.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("TrackingFlux14Status", value, "Total,Partiel");
    }
}
