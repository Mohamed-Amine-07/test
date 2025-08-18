package com.generix.legalreferential.servicev2.validation;

import static java.lang.String.format;

import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import com.generix.legalreferential.service.version.SiretService;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Component;
import org.zalando.problem.Status;

@Component
public class ExtentionFlux13RoutingCodeValidator {

    private final SiretService siretService;

    public ExtentionFlux13RoutingCodeValidator(SiretService siretService) {
        this.siretService = siretService;
    }

    public void validate(CreateCodeRoutageBody obj, int index, List<CreateCodeRoutageBody> allCodes) {
        validateSiretExists(obj.getSiret(), index);
        validateDuplicateInList(obj, index, allCodes);
    }

    private void validateSiretExists(String siret, int index) {
        if (siretService.findLatestActiveSiret(siret).isEmpty()) {
            throwValidationException("codesRoutage[" + index + "].siret", "Il n'existe pas de Siret actif avec la valeur siret donnée.");
        }
    }

    private void validateDuplicateInList(CreateCodeRoutageBody obj, int index, List<CreateCodeRoutageBody> allCodes) {
        long count = allCodes
            .stream()
            .filter(
                code ->
                    Objects.equals(code.getSiret(), obj.getSiret()) &&
                    Objects.equals(code.getIdentifiantRoutage(), obj.getIdentifiantRoutage())
            )
            .count();
        if (count > 1) {
            throwValidationException(
                "codesRoutage[" + index + "]",
                "Il existe déjà un autre RoutingCode dans la liste fourni avec le même siret et identifiantRoutage."
            );
        }
    }

    /**
     * Throws a validation exception with a specific field and detail message.
     *
     * @param field  The name of the field that caused the validation error.
     * @param detail A detailed message describing the validation issue.
     * @throws AnnuaireException Always thrown with the specified validation error details.
     */
    private static void throwValidationException(String field, String detail) {
        throw new AnnuaireException(
            "Method argument not valid",
            Status.BAD_REQUEST,
            format("%s : %s", field, detail),
            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
        );
    }
}
