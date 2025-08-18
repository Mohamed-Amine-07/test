package com.generix.legalreferential.service.dto.validation.v1;

import jakarta.validation.*;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MatriculePlatformValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER, ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface MatriculePlatformConstraint {
    String fieldName() default "matriculePlateforme";

    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
