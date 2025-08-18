package com.generix.legalreferential.servicev2.validation;

import static java.lang.String.format;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import com.generix.legalreferential.service.version.AddressLineService;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.zalando.problem.Status;

@Component
public class ExtentionFlux13AnnulationValidator implements ExtentionFlux13OperationValidationStrategy {

    private final AddressLineService addressLineService;
    private final IGenericValidator validatorService;

    public ExtentionFlux13AnnulationValidator(
        @Qualifier("addressLineServiceImpl") AddressLineService addressLineService,
        IGenericValidator validatorService
    ) {
        this.addressLineService = addressLineService;
        this.validatorService = validatorService;
    }

    @Override
    public void validate(LigneAnnuaireEtendueBody obj, int index, BatchImportContent dto) {
        var info = obj.getInformationAdressage();

        AddressLineDTO addressLineDTO =
            this.addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                    info.getSiren(),
                    getStartDateFormatted(obj),
                    info.getSiret(),
                    info.getIdentifiantRoutage(),
                    info.getSuffixeAdressage()
                ).orElse(null);
        // 9.3.1 check if addressLine to delete with given info exists
        validateAddressLineExistsForAnnulation(index, addressLineDTO);

        // 9.3.2. Checks whether an address line is able to be deleted based on the `dateDebutEffet`.
        validateCanDeleteAdressLine(index, addressLineDTO);
    }

    private void validateAddressLineExistsForAnnulation(int index, AddressLineDTO addressLineDTO) {
        if (Objects.isNull(addressLineDTO)) {
            throwValidationException(field(index, ""), "On ne peut pas supprimer une ligne d'adresse qui n'existe pas.");
        }
    }

    private void validateCanDeleteAdressLine(int index, AddressLineDTO addressLineDTO) {
        if (!validatorService.isAbleToDeleteAddressLine(addressLineDTO.getEffectBeginDate())) {
            throwValidationException(
                field(index, "periodeEffet.dateDebutEffet"),
                "Il n'est pas possible de supprimer une ligne d'adressage dont la DateDebut est antérieure à aujourd'hui."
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
