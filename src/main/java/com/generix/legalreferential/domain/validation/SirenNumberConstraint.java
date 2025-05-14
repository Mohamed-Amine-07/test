package com.generix.legalreferential.domain.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = SirenNumberValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER, ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface SirenNumberConstraint {
    String message() default "Le numéro de siren doint contenir exactement 9 chiffres";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
