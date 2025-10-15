package com.generix.legalreferential.servicev2.validation;

import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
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
public class ExtentionFlux13ModificationValidator implements ExtentionFlux13OperationValidationStrategy {

    private final AddressLineService addressLineService;
    private final IGenericValidator validatorService;

    public ExtentionFlux13ModificationValidator(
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
        // 9.2.1 check if addressLine to update with given info exists
        validateAddressLineExistsForModification(index, addressLineDTO);

        if (addressLineDTO != null) {
            validateHasExistingEndDate(obj, index, addressLineDTO);
            // 9.2.3. Checks whether the `dateFin` is valid when updating an address line. It's after dateDebutEffet and today.
            validateAddressLineNewDateFin(obj, index, addressLineDTO);
        }



        // 9.2.4. Checks whether the platform can be updated based on the `dateDebutEffet`.
        LocalDate effectBeginDate = obj.getPeriodeEffet().getDateDebutEffet();
        if (effectBeginDate != null) {
            validateCanUpdatePlatform(info, index, effectBeginDate);
        }
    }

    private void validateAddressLineExistsForModification(int index, AddressLineDTO addressLineDTO) {
        if (Objects.isNull(addressLineDTO)) {
            Flux13AlertException.addAlert(
                "ADDRESS_LINE_NOT_EXIST_FOR_MODIFICATION",
                field(index, ""),
                "On ne peut pas modifier une ligne d'adresse qui n'existe pas."
            );
        }
    }

    private void validateHasExistingEndDate(LigneAnnuaireEtendueBody obj, int index, AddressLineDTO annuaireAddressLineDTO) {
        // Null checks for DTO and obj
        if (annuaireAddressLineDTO == null || obj == null || obj.getPeriodeEffet() == null) return;

        String endDate = getEndDateIfPresentFormatted(obj);
        if (validatorService.hasOldDateFinWhenUpdatingDateFin(annuaireAddressLineDTO, endDate)) {
            Flux13AlertException.addAlert(
                "END_DATE_ALREADY_EXISTS",
                field(index, "periodeEffet.dateFinEffet"),
                "Il n'est pas possible de modifier la date de fin d'une ligne d'adressage qui possède déjà une date de fin."
            );
        }
    }

    private void validateAddressLineNewDateFin(LigneAnnuaireEtendueBody obj, int index, AddressLineDTO annuaireAddressLineDTO) {
        if (annuaireAddressLineDTO == null || obj == null || obj.getPeriodeEffet() == null) return;

        String endDate = getEndDateIfPresentFormatted(obj);
        if (!validatorService.isNewDateFinValidWhenUpdating(annuaireAddressLineDTO, endDate)) {
            Flux13AlertException.addAlert(
                "INVALID_NEW_END_DATE",
                field(index, "periodeEffet.dateFinEffet"),
                "La nouvelle dateFinEffet doit être supérieure à dateDebutEffet et à la date du jour."
            );
        }
    }

    private void validateCanUpdatePlatform(CreateLigneAnnuaireBodyInformationAdressage info, int index, LocalDate effectBeginDate) {
        // Null checks for info and effectBeginDate
        if (info == null || effectBeginDate == null) return;

        if (!validatorService.isAbleToUpdatePlatform(effectBeginDate, info.getMatriculePlateforme())) {
            Flux13AlertException.addAlert(
                "CANNOT_UPDATE_PLATFORM_AFTER_EFFECT_BEGIN_DATE",
                field(index, "informationAdressage.matriculePlateforme"),
                "Il n'est pas possible de modifier la plateforme d'une ligne d'adressage dont la date de début est déjà passée."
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
