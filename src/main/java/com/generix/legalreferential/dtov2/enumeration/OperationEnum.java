package com.generix.legalreferential.dtov2.enumeration;

import com.generix.legalreferential.dtov2.exception.InvalidEnumValueException;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets operation
 */
public enum OperationEnum {
    CREATION("Creation"),

    MODIFICATION("Modification"),

    ANNULATION("Annulation");

    private String value;

    OperationEnum(String value) {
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
    public static OperationEnum fromValue(String value) {
        for (OperationEnum b : OperationEnum.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw InvalidEnumValueException.forEnum("OperationEnum", value, "CREATION, MODIFICATION, SUPPRESSION");
    }
}
