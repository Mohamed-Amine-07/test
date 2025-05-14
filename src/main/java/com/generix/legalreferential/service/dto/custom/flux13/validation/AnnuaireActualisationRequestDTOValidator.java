package com.generix.legalreferential.service.dto.custom.flux13.validation;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator for {@link AnnuaireActualisationRequestDTOConstraint}.
 * Ensures that at least one of the fields {@code codesRoutage} or {@code lignesAdressage} is non-null and non-empty.
 */
public class AnnuaireActualisationRequestDTOValidator
    implements ConstraintValidator<AnnuaireActualisationRequestDTOConstraint, AnnuaireActualisationRequestDTO> {

    @Override
    public void initialize(AnnuaireActualisationRequestDTOConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    /**
     * Validates the given object.
     *
     * @param obj The object to validate
     * @param constraintValidatorContext The validation context
     * @return {@code true} if valid, {@code false} otherwise
     */
    @Override
    public boolean isValid(AnnuaireActualisationRequestDTO obj, ConstraintValidatorContext constraintValidatorContext) {
        if (obj == null) {
            return false;
        }
        return (
            (obj.getCodesRoutage() != null && !obj.getCodesRoutage().isEmpty()) ||
            (obj.getLignesAdressage() != null && !obj.getLignesAdressage().isEmpty())
        );
    }
}
