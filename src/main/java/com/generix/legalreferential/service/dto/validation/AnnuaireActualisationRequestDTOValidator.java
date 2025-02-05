package com.generix.legalreferential.service.dto.validation;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.validation.AnnuaireActualisationRequestDTOConstraint;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * Validator for {@link AnnuaireActualisationRequestDTOConstraint}.
 * Ensures that at least one of the fields {@code codesRoutage} or {@code lignesAdressage} is non-null and non-empty.
 */
public class AnnuaireActualisationRequestDTOValidator implements ConstraintValidator<AnnuaireActualisationRequestDTOConstraint, Object> {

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
    public boolean isValid(Object obj, ConstraintValidatorContext constraintValidatorContext) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AnnuaireActualisationRequestDTO) {
            AnnuaireActualisationRequestDTO annuaireActualisationRequestDTO = (AnnuaireActualisationRequestDTO) obj;
            return (
                (
                    annuaireActualisationRequestDTO.getCodesRoutage() != null &&
                    !annuaireActualisationRequestDTO.getCodesRoutage().isEmpty()
                ) ||
                (
                    annuaireActualisationRequestDTO.getLignesAdressage() != null &&
                    !annuaireActualisationRequestDTO.getLignesAdressage().isEmpty()
                )
            );
        } else {
            return false;
        }
    }
}
