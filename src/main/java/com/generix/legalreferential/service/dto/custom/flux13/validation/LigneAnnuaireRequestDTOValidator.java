package com.generix.legalreferential.service.dto.custom.flux13.validation;

import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.AddressLineValidatorService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireRequestDTO;
import java.time.LocalDate;
import java.util.Optional;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Validator for {@link LigneAnnuaireRequestDTOConstraint}.
 */
@Component
public class LigneAnnuaireRequestDTOValidator implements ConstraintValidator<LigneAnnuaireRequestDTOConstraint, LigneAnnuaireRequestDTO> {

    private final AddressLineValidatorService addressLineValidatorService;

    private final AddressLineService addressLineService;

    private final SirenService sirenService;

    private final SiretService siretService;

    public LigneAnnuaireRequestDTOValidator(
        AddressLineValidatorService addressLineValidatorService,
        AddressLineService addressLineService,
        SirenService sirenService,
        SiretService siretService
    ) {
        this.addressLineValidatorService = addressLineValidatorService;
        this.addressLineService = addressLineService;
        this.sirenService = sirenService;
        this.siretService = siretService;
    }

    /**
     * Validates the given object.
     *
     * @param obj     The object to validate
     * @param context The validation context
     * @return {@code true} if valid, {@code false} otherwise
     */
    @Override
    public boolean isValid(LigneAnnuaireRequestDTO obj, ConstraintValidatorContext context) {
        if (obj == null) {
            return true;
        }

        // 1. Checks if only the SIREN value is provided, without suffixe, SIRET, or routing code
        if (
            addressLineValidatorService.isSirenOnly(
                obj.getInformationAdressage().getSiren(),
                obj.getInformationAdressage().getSuffixeAdressage(),
                obj.getInformationAdressage().getSiret(),
                obj.getInformationAdressage().getIdentifiantRoutage()
            )
        ) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate("Combinaison incorrecte de Siren, Siret, Suffixe et Code Routage.")
                .addPropertyNode("informationAdressage")
                .addConstraintViolation();
            return false;
        }

        // 2. Checks if both SIRET and suffixe values coexist.
        if (
            addressLineValidatorService.isSiretAndSuffixeCoexist(
                obj.getInformationAdressage().getSiret(),
                obj.getInformationAdressage().getSuffixeAdressage()
            )
        ) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate(
                    "Un Suffixe d'addressage ne peut être indiqué dans une maille d'adressage lorsque le champ Siret est renseigné"
                )
                .addPropertyNode("informationAdressage")
                .addConstraintViolation();
            return false;
        }

        // 3. Checks if the given SIRET number starts with the specified SIREN.
        if (
            addressLineValidatorService.isSiretStartsWithSiren(
                obj.getInformationAdressage().getSiren(),
                obj.getInformationAdressage().getSiret()
            )
        ) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate("Le numéro Siret doit commencer par le Siren spécifié.")
                .addPropertyNode("informationAdressage")
                .addConstraintViolation();
            return false;
        }

        // 4. Checks if the routingCode is invalid because it exists without a SIRET.
        if (
            !addressLineValidatorService.isRoutingCodeExistWithoutSiret(
                obj.getInformationAdressage().getSiren(),
                obj.getInformationAdressage().getSiret()
            )
        ) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate("Le Code Routage ne doit pas exister sans un Siret.")
                .addPropertyNode("informationAdressage")
                .addConstraintViolation();
            return false;
        }

        // 4. Checks whether the given date range is valid based on today's date.
        if (
            !addressLineValidatorService.isDateRangeValid(
                obj.getPeriodeEffet().getDateDebutEffet(),
                obj.getPeriodeEffet().getDateFinEffet()
            )
        ) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate(
                    "La periode d'effet doit vérifer cette condition: Aujourd'hui < dateDebutEffet < dateFinEffet ."
                )
                .addPropertyNode("periodeEffet")
                .addConstraintViolation();
            return false;
        }

        // 5.Checks if the platform record is present for the given matricule.
        if (!addressLineValidatorService.isPlatformPresent(obj.getInformationAdressage().getMatriculePlateforme())) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate("Il n'existe pas de Platforme avec la valeur matriculePlateforme donnée.")
                .addPropertyNode("informationAdressage")
                .addPropertyNode("matriculePlateforme")
                .addConstraintViolation();
            return false;
        }

        // 6.Checks if the SIREN record is present and active for the given SIREN value.
        Optional<SirenDTO> sirenDTOOptional = sirenService.findBySiren(obj.getInformationAdressage().getSiren());
        if (sirenDTOOptional.isEmpty()) {
            context.disableDefaultConstraintViolation();
            context
                .buildConstraintViolationWithTemplate("Il n'existe pas de Siren actif avec la valeur siren donnée.")
                .addPropertyNode("informationAdressage")
                .addPropertyNode("siren")
                .addConstraintViolation();
            return false;
        }
        SirenDTO sirenDTO = sirenDTOOptional.get();

        // 7. Validate the siret
        if (obj.getInformationAdressage().getSiret() != null) {
            // 7.1. Checks if the SIRET record is present and active for the given SIRET value.
            Optional<SiretDTO> siretDTOOptional = siretService.findBySiret(obj.getInformationAdressage().getSiret());
            if (siretDTOOptional.isEmpty()) {
                context.disableDefaultConstraintViolation();
                context
                    .buildConstraintViolationWithTemplate("Il n'existe pas de Siret actif avec la valeur siret donnée.")
                    .addPropertyNode("informationAdressage")
                    .addPropertyNode("siret")
                    .addConstraintViolation();
                return false;
            }
            SiretDTO siretDTO = siretDTOOptional.get();

            // 7.1. Checks if the given SIRET is really related to an existing SIREN
            if (!siretDTO.getFkSiretSiren().equals(sirenDTO.getInstanceID())) {
                context.disableDefaultConstraintViolation();
                context
                    .buildConstraintViolationWithTemplate("Le SIRET fourni ne correspond pas au SIREN indiqué.")
                    .addPropertyNode("informationAdressage")
                    .addPropertyNode("siret")
                    .addConstraintViolation();
                return false;
            }
        }

        //        // 7. Checks if the routing code record is present for the given routing code value.
        //        if (obj.getInformationAdressage().getIdentifiantRoutage() != null && !addressLineValidatorService.isRoutingCodePresent(obj.getInformationAdressage().getIdentifiantRoutage())) {
        //            context.disableDefaultConstraintViolation();
        //            context.buildConstraintViolationWithTemplate("Il n'existe pas de Code Routage avec la valeur identifiantRoutage donnée.")
        //                .addPropertyNode("informationAdressage").addPropertyNode("identifiantRoutage").addConstraintViolation();
        //            return false;
        //        }

        // 8.
        switch (obj.getOperation()) {
            case Creation:
                {
                    // 8.1.1 check if addressLine to update with given info exists
                    if (
                        addressLineValidatorService.isAddressLineExists(
                            obj.getInformationAdressage().getSiren(),
                            obj.getInformationAdressage().getSuffixeAdressage(),
                            obj.getInformationAdressage().getSiret(),
                            obj.getInformationAdressage().getIdentifiantRoutage(),
                            obj.getInformationAdressage().getMatriculePlateforme(),
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate(
                                "La ligne d'adresse doit être unique pour la période et la combinaison données"
                            )
                            .addPropertyNode("informationAdressage")
                            .addPropertyNode("identifiantRoutage")
                            .addConstraintViolation();
                        return false;
                    }
                    break;
                }
            case Modification:
                {
                    String identifiantAdressage = obj.getInformationAdressage().generateIdentifantAdressage();
                    Optional<AnnuaireAddressLineDTO> annuaireAddressLineDTOOptional =
                        this.addressLineService.findByIdentifiantAdressage(identifiantAdressage, LocalDate.now(), null, null);
                    // 8.2.1 check if addressLine to update with given info exists
                    if (annuaireAddressLineDTOOptional.isEmpty()) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate("On ne peut pas modifier une ligne d'adresse qui n'existe pas")
                            .addConstraintViolation();
                        return false;
                    }

                    AnnuaireAddressLineDTO annuaireAddressLineDTO = annuaireAddressLineDTOOptional.get();

                    // 8.2.2 Checks whether an address line has a non-null `dateFinEffet` when updating `dateFin`.
                    if (
                        !addressLineValidatorService.hasOldDateFinWhenUpdatingDateFin(
                            annuaireAddressLineDTO,
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate(
                                "Il n'est pas possible de modifier la date de fin d'une ligne d'adressage qui possède déjà une date de fin."
                            )
                            .addPropertyNode("periodeEffet")
                            .addPropertyNode("dateFinEffet")
                            .addConstraintViolation();
                        return false;
                    }

                    // 8.2.3. Checks whether the `dateFin` is valid when updating an address line. It's after dateDebutEffet and today.
                    if (
                        !addressLineValidatorService.isNewDateFinValidWhenUpdating(
                            annuaireAddressLineDTO,
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate(
                                "La nouvelle dateFinEffet doit être supérieure à dateDebutEffet et à la date du jour"
                            )
                            .addPropertyNode("periodeEffet")
                            .addPropertyNode("dateFinEffet")
                            .addConstraintViolation();
                        return false;
                    }

                    // 8.2.4. Checks whether the platform can be updated based on the `dateDebutEffet`.
                    if (
                        !addressLineValidatorService.isAbleToUpdatePlatform(
                            annuaireAddressLineDTO,
                            obj.getInformationAdressage().getMatriculePlateforme()
                        )
                    ) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate(
                                "Il n'est pas possible de modifier la plateforme d'une ligne d'adressage dont la date de début est déjà passée."
                            )
                            .addPropertyNode("informationAdressage")
                            .addPropertyNode("matriculePlateforme")
                            .addConstraintViolation();
                        return false;
                    }

                    break;
                }
            case Annulation:
                {
                    String identifiantAdressage = obj.getInformationAdressage().generateIdentifantAdressage();
                    Optional<AnnuaireAddressLineDTO> annuaireAddressLineDTOOptional =
                        this.addressLineService.findByIdentifiantAdressage(identifiantAdressage, LocalDate.now(), null, null);
                    // 8.3.1 check if addressLine to delete with given info exists
                    if (annuaireAddressLineDTOOptional.isEmpty()) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate("On ne peut pas supprimer une ligne d'adresse qui n'existe pas")
                            .addConstraintViolation();
                        return false;
                    }

                    AnnuaireAddressLineDTO annuaireAddressLineDTO = annuaireAddressLineDTOOptional.get();

                    // 8.3.2. Checks whether an address line is able to be deleted based on the `dateDebutEffet`.
                    if (!addressLineValidatorService.isAbleToDelete(annuaireAddressLineDTO)) {
                        context.disableDefaultConstraintViolation();
                        context
                            .buildConstraintViolationWithTemplate(
                                "Il n'est pas possible de supprimer une ligne d'adressage dont la DateDebut est antérieure à aujourd'hui."
                            )
                            .addConstraintViolation();
                        return false;
                    }
                    break;
                }
        }

        return true;
    }
}
