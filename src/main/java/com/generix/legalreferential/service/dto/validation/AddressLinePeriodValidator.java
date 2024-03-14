package com.generix.legalreferential.service.dto.validation;

import com.generix.legalreferential.service.dto.AddressLineDTO;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class AddressLinePeriodValidator implements ConstraintValidator<AddressLinePeriodConstraint, Object> {

    @Override
    public void initialize(AddressLinePeriodConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Object obj, ConstraintValidatorContext constraintValidatorContext) {
        if (obj instanceof AddressLineDTO) {
            AddressLineDTO addressLineDTO = (AddressLineDTO) obj;
            if (addressLineDTO.getPlatformPeriodEnd() != null) {
                return addressLineDTO.getPlatformPeriodStart().compareTo(addressLineDTO.getPlatformPeriodEnd()) < 0;
            }
            return true;
        }
        return true;
    }
}
