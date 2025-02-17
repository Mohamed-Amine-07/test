package com.generix.legalreferential.service.dto.custom.flux13.validation;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import java.lang.annotation.*;
import javax.validation.Constraint;
import javax.validation.Payload;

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
