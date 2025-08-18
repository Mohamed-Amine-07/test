package com.generix.legalreferential.service.dto.validation.v2;

import jakarta.validation.*;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DateFormatValidatorV2.class)
@Target({ ElementType.PARAMETER, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface DateFormatConstraintV2 {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
