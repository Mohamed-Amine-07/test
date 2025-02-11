package com.generix.legalreferential.service.dto.custom.flux13.validation;

import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireRequestDTO;
import java.lang.annotation.*;
import javax.validation.Constraint;
import javax.validation.Payload;

/**
 * Custom constraint annotation for validating {@link LigneAnnuaireRequestDTO}.
 */
@Documented
@Constraint(validatedBy = LigneAnnuaireRequestDTOValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface LigneAnnuaireRequestDTOConstraint {
    String message() default "LigneAnnuaire n'est pas valide";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
