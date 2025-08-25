package com.generix.legalreferential.service.error;

import org.zalando.problem.Status;

/**
 * Generic exception thrown when an invalid value is provided for any enum's fromValue method.
 * This provides specific error handling for enum validation errors and extends AnnuaireException.
 */
public class IllegalArgumentAnnuaireException extends AnnuaireException {

    private static final long serialVersionUID = 1L;
    private static final String ENTITY_NAME = "EnumValidation";

    /**
     * Constructor for invalid enum value errors.
     *
     * @param enumName the name of the enum that failed validation
     * @param invalidValue the invalid value that was provided
     * @param validValues the list of valid values for the enum
     */
    public IllegalArgumentAnnuaireException(String enumName, String invalidValue, String validValues) {
        super(
            String.format(
                "La valeur '%s' n'est pas valide pour l'énumération '%s'. Les valeurs acceptées sont : %s",
                invalidValue,
                enumName,
                validValues
            ),
            ENTITY_NAME,
            "INVALID_ENUM_VALUE",
            Status.BAD_REQUEST
        );
    }

    /**
     * Constructor with custom error key.
     *
     * @param detail the detailed error message
     * @param errorKey the error key for categorization
     * @param enumName the name of the enum that failed validation
     * @param invalidValue the invalid value that was provided
     */
    public IllegalArgumentAnnuaireException(String detail, String errorKey, String enumName, String invalidValue) {
        super(detail, ENTITY_NAME, errorKey, Status.BAD_REQUEST);
    }

    /**
     * Static factory method for creating enum validation exceptions.
     * This is the recommended way to create this exception.
     *
     * @param enumName the name of the enum that failed validation
     * @param invalidValue the invalid value that was provided
     * @param validValues the list of valid values for the enum
     * @return IllegalArgumentAnnuaireException instance
     */
    public static IllegalArgumentAnnuaireException forEnum(String enumName, String invalidValue, String validValues) {
        return new IllegalArgumentAnnuaireException(enumName, invalidValue, validValues);
    }
}
