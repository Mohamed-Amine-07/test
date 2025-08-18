package com.generix.legalreferential.servicev2.validation;

import static java.lang.String.format;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.zalando.problem.Status;

@Component
public class ExtentionFlux13CreationValidator implements ExtentionFlux13OperationValidationStrategy {

    private final IGenericValidator validatorService;

    public ExtentionFlux13CreationValidator(IGenericValidator validatorService) {
        this.validatorService = validatorService;
    }

    @Override
    public void validate(LigneAnnuaireEtendueBody obj, int index, BatchImportContent dto) {
        // 9.1.1 check if addressLine to update with given info exists
        validateAddressLineExistsForCreation(obj, index);
    }

    private void validateAddressLineExistsForCreation(LigneAnnuaireEtendueBody obj, int index) {
        CreateLigneAnnuaireBodyInformationAdressage info = obj.getInformationAdressage();

        boolean existsInDb = validatorService.isAddressLineExists(
            info.getSiren(),
            info.getSuffixeAdressage(),
            info.getSiret(),
            info.getIdentifiantRoutage(),
            info.getMatriculePlateforme(),
            getStartDateFormatted(obj),
            getEndDateIfPresentFormatted(obj)
        );
        if (existsInDb) {
            throwValidationException(
                field(index, "informationAdressage.identifiantRoutage"),
                "La ligne d'adresse doit être unique pour la période et la combinaison données."
            );
        }
    }

    private String field(int index, String field) {
        return String.format("lignesAdressage[%d]%s", index, StringUtils.isNotBlank(field) ? "." + field : "");
    }

    private static void throwValidationException(String field, String detail) {
        throw new AnnuaireException(
            "Method argument not valid",
            Status.BAD_REQUEST,
            format("%s : %s", field, detail),
            ErrorConstants.CONSTRAINT_VIOLATION_TYPE
        );
    }

    private static String getStartDateFormatted(LigneAnnuaireEtendueBody obj) {
        return obj.getPeriodeEffet().getDateDebutEffet().toString();
    }

    private static String getEndDateIfPresentFormatted(LigneAnnuaireEtendueBody obj) {
        return obj.getPeriodeEffet().getDateFinEffet().isPresent() ? obj.getPeriodeEffet().getDateFinEffet().get().toString() : null;
    }
}
