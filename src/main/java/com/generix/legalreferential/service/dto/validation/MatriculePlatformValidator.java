package com.generix.legalreferential.service.dto.validation;

import static java.lang.String.format;

import com.generix.legalreferential.config.Patterns;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MatriculePlatformValidator implements ConstraintValidator<MatriculePlatformConstraint, String> {

    private String fieldName;
    private String message;

    @Override
    public void initialize(MatriculePlatformConstraint constraintAnnotation) {
        this.fieldName = constraintAnnotation.fieldName();
        this.message = constraintAnnotation.message();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }

        if (!value.matches(Patterns.REGEX_MATRICULE_PLATEFORME)) {
            formatMessage("% doit être composé exactement de 4 chiffres et ne peut pas avoir la valeur 9999 ou 0000.", fieldName);
            return false;
        }

        return true;
    }

    private String formatMessage(String defaultMessage, Object... args) {
        return message.trim().isEmpty() ? format(defaultMessage, args) : message;
    }
}
