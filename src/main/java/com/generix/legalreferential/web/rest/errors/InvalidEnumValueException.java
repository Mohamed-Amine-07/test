package com.generix.legalreferential.web.rest.errors;

/**
 * Exception thrown when an invalid enum value is provided.
 * This exception is specific to the dtov2 layer to respect architectural boundaries.
 */
public class InvalidEnumValueException extends IllegalArgumentException {

    private final String enumType;
    private final String invalidValue;
    private final String validValues;

    public InvalidEnumValueException(String enumType, String invalidValue, String validValues) {
        super(String.format("Invalid value '%s' for enum %s. Valid values are: %s", invalidValue, enumType, validValues));
        this.enumType = enumType;
        this.invalidValue = invalidValue;
        this.validValues = validValues;
    }

    public String getEnumType() {
        return enumType;
    }

    public String getInvalidValue() {
        return invalidValue;
    }

    public String getValidValues() {
        return validValues;
    }

    /**
     * Factory method to create an InvalidEnumValueException for enum validation.
     *
     * @param enumType the enum type name
     * @param invalidValue the invalid value provided
     * @param validValues comma-separated string of valid values
     * @return a new InvalidEnumValueException
     */
    public static InvalidEnumValueException forEnum(String enumType, String invalidValue, String validValues) {
        return new InvalidEnumValueException(enumType, invalidValue, validValues);
    }
}
