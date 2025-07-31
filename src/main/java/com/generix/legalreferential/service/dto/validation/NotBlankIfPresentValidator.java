package com.generix.legalreferential.service.dto.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

public class NotBlankIfPresentValidator implements ConstraintValidator<NotBlankIfPresent, String> {

    private String fieldName;

    @Override
    public void initialize(NotBlankIfPresent constraintAnnotation) {
        this.fieldName = constraintAnnotation.fieldName();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // null est accepté
        if (value == null) return true;

        // doit contenir autre chose que des espaces
        if (StringUtils.isBlank(value)) {
            String message = fieldName + " ne doit pas être vide ou contenir uniquement des espaces si il n'est pas null.";
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
            return false;
        }

        return true;
    }
}
