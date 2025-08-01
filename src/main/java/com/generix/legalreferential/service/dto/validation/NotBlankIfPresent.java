package com.generix.legalreferential.service.dto.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Valide qu'une chaîne de caractères, si elle est présente (non {@code null}),
 * ne soit ni vide ni composée uniquement d'espaces blancs.
 * <p>
 **/

@Documented
@Constraint(validatedBy = NotBlankIfPresentValidator.class)
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface NotBlankIfPresent {
    String fieldName() default "Le champ";

    String message() default "Le champ ne doit pas être vide ou contenir uniquement des espaces.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
