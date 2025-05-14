package com.generix.legalreferential.domain.validation;

import com.generix.legalreferential.domain.AddressLine;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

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
            boolean hasSiren = adr.getFkAddressLineSiren() != null;
            boolean hasSiret = adr.getFkAddressLineSiret() != null;
            boolean hasRoutingCode = adr.getFkAddressLineRoutingCode() != null;

            return (hasSiren ^ hasSiret ^ hasRoutingCode) && !(hasSiren && hasSiret && hasRoutingCode);
        } else {
            return false;
        }
    }
    }

