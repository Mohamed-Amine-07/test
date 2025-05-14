package com.generix.legalreferential.service.dto.validation;

import com.generix.legalreferential.service.dto.AddressLineDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AddressLineDTOValidator implements ConstraintValidator<AddressLineDTOConstraint, Object> {

    @Override
    public void initialize(AddressLineDTOConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Object obj, ConstraintValidatorContext constraintValidatorContext) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AddressLineDTO) {
            AddressLineDTO adr = (AddressLineDTO) obj;
            return adr.getFkAddressLineSiren() != null || adr.getFkAddressLineSiret() != null || adr.getFkAddressLineRoutingCode() != null
                ? true
                : false;
        } else {
            return false;
        }
    }
}
