package com.generix.legalreferential.domain.validation;

import com.generix.legalreferential.domain.AddressLine;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class AddressLineValidator implements ConstraintValidator<AddressLineConstraint, Object> {

    @Override
    public void initialize(AddressLineConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Object obj, ConstraintValidatorContext constraintValidatorContext) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AddressLine) {
            AddressLine adr = (AddressLine) obj;
            return adr.getFkAddressLineSiren() != null || adr.getFkAddressLineSiret() != null || adr.getFkAddressLineRoutingCode() != null
                ? true
                : false;
        } else {
            return false;
        }
    }
}
