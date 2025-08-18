package com.generix.legalreferential.service.dto.validation.v1;

import jakarta.validation.*;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DateFormatValidatorFlux14.class)
@Target({ ElementType.PARAMETER, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface DateFormatConstraintFlux14 {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
