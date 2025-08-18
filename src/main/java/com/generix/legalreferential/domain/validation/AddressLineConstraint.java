package com.generix.legalreferential.domain.validation;

import jakarta.validation.*;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AddressLineValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AddressLineConstraint {
    String message() default "Invalid Address Line";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
