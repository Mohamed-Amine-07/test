package com.generix.legalreferential.servicev2.validation;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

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
        if (obj == null || obj.getInformationAdressage() == null || obj.getPeriodeEffet() == null) return;

        CreateLigneAnnuaireBodyInformationAdressage info = obj.getInformationAdressage();

        if (info.getSiren() == null && info.getSiret() == null && info.getIdentifiantRoutage() == null) return;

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
            Flux13AlertException.addAlert(
                "ADDRESS_LINE_NOT_UNIQUE_FOR_CREATION",
                field(index, "informationAdressage.identifiantRoutage"),
                "La ligne d'adresse doit être unique pour la période et la combinaison données."
            );
        }
    }

    private String field(int index, String field) {
        return String.format("lignesAdressage[%d]%s", index, StringUtils.isNotBlank(field) ? "." + field : "");
    }

    private static String getStartDateFormatted(LigneAnnuaireEtendueBody obj) {
        if (obj == null || obj.getPeriodeEffet() == null || obj.getPeriodeEffet().getDateDebutEffet() == null) return null;

        return obj.getPeriodeEffet().getDateDebutEffet().toString();
    }

    private static String getEndDateIfPresentFormatted(LigneAnnuaireEtendueBody obj) {
        if (obj == null || obj.getPeriodeEffet() == null || obj.getPeriodeEffet().getDateFinEffet() == null) return null;

        return obj.getPeriodeEffet().getDateFinEffet().isPresent() ? obj.getPeriodeEffet().getDateFinEffet().get().toString() : null;
    }
}
