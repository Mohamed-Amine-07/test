package com.generix.legalreferential.service.dto.custom.flux13.validation;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom constraint annotation for validating {@link AnnuaireActualisationRequestDTO}.
 * Ensures that at least one of the fields {@code codesRoutage} or {@code lignesAdressage} is present and not empty.
 */
@Documented
@Constraint(validatedBy = AnnuaireActualisationRequestDTOValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AnnuaireActualisationRequestDTOConstraint {
    String message() default "Le corps de la requête doit contenir soit: \n" +
    "* Plusieurs lignes d'adressage et plusieurs codes routage\n" +
    "* Des codes routage seulement\n" +
    "* Des lignes d'adressage seulement";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
