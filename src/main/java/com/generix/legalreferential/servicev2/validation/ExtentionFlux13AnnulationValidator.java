package com.generix.legalreferential.servicev2.validation;

import static java.lang.String.format;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import java.time.LocalDate;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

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
        if (obj == null || obj.getInformationAdressage() == null || obj.getPeriodeEffet() == null) return;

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
        LocalDate effectBeginDate = obj.getPeriodeEffet().getDateDebutEffet();
        if (effectBeginDate != null) {
            validateCanDeleteAdressLine(index, obj.getPeriodeEffet().getDateDebutEffet());
        }
    }

    private void validateAddressLineExistsForAnnulation(int index, AddressLineDTO addressLineDTO) {
        if (Objects.isNull(addressLineDTO)) {
            Flux13AlertException.addAlert(
                "ADDRESS_LINE_NOT_EXIST_FOR_ANNULATION",
                field(index, ""),
                "On ne peut pas supprimer une ligne d'adresse qui n'existe pas."
            );
        }
    }

    private void validateCanDeleteAdressLine(int index, LocalDate effectBeginDate) {
        // Null check for effectBeginDate before calling service
        if (effectBeginDate == null) return;

        if (!validatorService.isAbleToDeleteAddressLine(effectBeginDate)) {
            Flux13AlertException.addAlert(
                "CANNOT_DELETE_ADDRESS_LINE_WITH_PAST_START_DATE",
                field(index, "periodeEffet.dateDebutEffet"),
                "Il n'est pas possible de supprimer une ligne d'adressage dont la DateDebut est antérieure à aujourd'hui."
            );
        }
    }

    private String field(int index, String field) {
        return String.format("lignesAdressage[%d]%s", index, StringUtils.isNotBlank(field) ? "." + field : "");
    }

    private static String getStartDateFormatted(LigneAnnuaireEtendueBody obj) {
        // Null checks for obj, periodeEffet, and dateDebutEffet
        if (obj == null || obj.getPeriodeEffet() == null || obj.getPeriodeEffet().getDateDebutEffet() == null) return null;

        return obj.getPeriodeEffet().getDateDebutEffet().toString();
    }
}
