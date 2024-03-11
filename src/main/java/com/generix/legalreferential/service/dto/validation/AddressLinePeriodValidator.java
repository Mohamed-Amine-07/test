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
        if (obj != null) {
            AddressLineDTO addressLineDTO = (AddressLineDTO) obj;
            return (
                addressLineDTO.getPlatformPeriodStart() != null &&
                addressLineDTO.getPlatformPeriodEnd() != null &&
                addressLineDTO.getPlatformPeriodStart().compareTo(addressLineDTO.getPlatformPeriodEnd()) < 0
            );
        }

        return true;
    }
}
