package com.generix.legalreferential.service.dto.validation.v1;

import jakarta.validation.*;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AddressLinePeriodValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AddressLinePeriodConstraint {
    String message() default "Platform period start must be before Platform period end";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
