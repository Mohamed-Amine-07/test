package com.generix.legalreferential.service.dto.validation;

import java.lang.annotation.*;
import javax.validation.Constraint;
import javax.validation.Payload;

@Documented
@Constraint(validatedBy = AddressLinePeriodValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AddressLinePeriodConstraint {
    String message() default "Platform period start must be before Platform period end";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
