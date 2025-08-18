package com.generix.legalreferential.service.dto.validation.v1;

import jakarta.validation.*;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AddressLineDTOValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AddressLineDTOConstraint {
    String message() default "Invalid Address Line";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
