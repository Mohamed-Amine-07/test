package com.generix.legalreferential.service.dto.validation;

import com.generix.legalreferential.service.dto.custom.filter.FilterRequestDTO;
import jakarta.validation.*;

import java.util.*;
import java.util.stream.Collectors;

public class EnumValidator implements ConstraintValidator<ValidEnum, Object> {

    private Set<String> allowedValues;
    private Class<? extends Enum<?>> enumClass;

    @Override
    public void initialize(ValidEnum constraintAnnotation) {
        enumClass = constraintAnnotation.enumClass();
        allowedValues = Arrays.stream(enumClass.getEnumConstants())
            .map(Enum::name)
            .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        String valueToValidate = null;

        if (value instanceof FilterRequestDTO) {
            valueToValidate = ((FilterRequestDTO) value).getValeur();
        } else if (value instanceof String) {
            valueToValidate = (String) value;
        }

        if (valueToValidate == null) {
            return true; // Let @NotNull handle null checks if needed
        }

        boolean valid = allowedValues.contains(valueToValidate);

        if (!valid) {
            // Override default error message to include allowed values
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                String.format("Invalid value '%s'. Allowed values: %s", valueToValidate, allowedValues)
            ).addConstraintViolation();
        }

        return valid;
    }
}
