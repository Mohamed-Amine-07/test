package com.generix.legalreferential.service.impl;

import static java.lang.String.format;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.ExtentionFlux13ValidatorService;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.ValidatorService;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.CodeRoutageRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.error.ErrorConstants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.zalando.problem.Status;

@Service
public class ExtentionFlux13ValidatorServiceImpl implements ExtentionFlux13ValidatorService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    private final ValidatorService validatorService;

    private final AddressLineService addressLineService;

    private final SirenService sirenService;

    private final SiretService siretService;

    private final RoutingCodeService routingCodeService;

    public ExtentionFlux13ValidatorServiceImpl(
        ValidatorService validatorService,
        AddressLineService addressLineService,
        SirenService sirenService,
        SiretService siretService,
        RoutingCodeService routingCodeService
    ) {
        this.validatorService = validatorService;
        this.addressLineService = addressLineService;
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.routingCodeService = routingCodeService;
    }

    /**
     * Validates the given {@link AnnuaireActualisationRequestDTO} request DTO.
     *
     * <ul>
     *     <li>
     *     Ensures that each address line adheres to business rules such as:</li>
     *     <ol>
     *              <li>Validation of SIRET and suffixe coexistence</li>
     *              <li>Ensuring SIRET starts with the given SIREN</li>
     *              <li>Routing code should not exist without a SIRET</li>
     *              <li>Date range validation based on today's date</li>
     *              <li>Checks existing addressLine with same combination in the provided list</li>
     *              <li>Checking the existence of platform, SIREN and siret if given records</li>
     *              <li>Ensuring uniqueness of address lines based on given criteria</li>
     *              <li>Validating modification and deletion constraints</li>
     *     </ol>
     *     </li>
     *     <li>
     *           Ensures that each Routing Code adheres to business rules such as:</li>
     *           <ol>
     *                    <li>Checks if this RoutingCode exists by identifiantRoutag and siret already in the given list</li>
     *                    <li>Checks if the SIRET record is present and active for the given SIRET value.</li>
     *           </ol>
     *           </li>
     * </ul>
     *
     * @param dto the request DTO containing address lines to validate
     * @throws AnnuaireException if any validation rule is violated
     */
    @Override
    public void validateAnnuaireActualisationRequestDTO(AnnuaireActualisationRequestDTO dto) {
        if (dto != null) {
            if (dto.getCodesRoutage() != null && !dto.getCodesRoutage().isEmpty()) {
                IntStream
                    .range(0, dto.getCodesRoutage().size())
                    .forEach(i -> validateCodeRoutageRequestDTO(dto.getCodesRoutage().get(i), i, dto.getCodesRoutage()));
            }

            if (dto.getLignesAdressage() != null && !dto.getLignesAdressage().isEmpty()) {
                IntStream
                    .range(0, dto.getLignesAdressage().size())
                    .forEach(i -> validateLigneAnnuaireRequestDTO(dto.getLignesAdressage().get(i), i, dto));
            }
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

    /**
     * Validates a {@link CodeRoutageRequestDTO} instance within a list of routing codes.
     *
     * <p>Validation includes:
     * <ul>
     *   <li>Checking if the provided SIRET value exists and is active.</li>
     *   <li>Ensuring that the given routing code (identified by SIRET and identifiantRoutage)
     *       does not already exist in the provided list.</li>
     * </ul>
     *
     * @param obj          The {@link CodeRoutageRequestDTO} to validate.
     * @param index        The index position of the object in the list.
     * @param codesRoutage The list of routing codes for duplicate validation.
     * @throws AnnuaireException If validation fails due to an inactive SIRET or duplicate routing code.
     */

    private void validateCodeRoutageRequestDTO(CodeRoutageRequestDTO obj, int index, List<CodeRoutageRequestDTO> codesRoutage) {
        String field = "";
        String detail = "";

        // 1. Checks if the SIRET record is present and active for the given SIRET value.
        Optional<SiretDTO> siretDTOOptional = siretService.findLatestActiveSiret(obj.getSiret());
        if (siretDTOOptional.isEmpty()) {
            field = format("codesRoutage[%s].siret", index);
            detail = "Il n'existe pas de Siret actif avec la valeur siret donnée.";

            throwValidationException(field, detail);
        }

        // 2. Checks if this RoutingCode exists by identifiantRoutag and siret already in the given list.
        List<CodeRoutageRequestDTO> filtredCodeRoutageRequestDTOList = codesRoutage
            .parallelStream()
            .filter(code -> code.getSiret().equals(obj.getSiret()) && code.getIdentifiantRoutage().equals(obj.getIdentifiantRoutage()))
            .collect(Collectors.toList());
        if (filtredCodeRoutageRequestDTOList.size() > 1) {
            field = format("codesRoutage[%s]", index);
            detail = "Il existe déjà un autre RoutingCode dans la liste fourni avec le même siret et identifiantRoutage.";

            throwValidationException(field, detail);
        }
    }

    /**
     * Compares two {@link LigneAnnuaireRequestDTO} objects to determine if they overlap in date range
     * and share specific address information.
     *
     * <p>Comparison includes:</p>
     * <ul>
     *     <li>Comparing address information fields based on business rules, ensuring that at least one
     *         of the following matches:
     *         <ul>
     *             <li>Ensuring there is an overlap between the date ranges of both objects.</li>
     *             <li>Identifiant Routage matches, while Suffixe, SIRET, and SIREN exist.</li>
     *             <li>SIRET matches, while Suffixe, Identifiant Routage, and SIREN exist.</li>
     *             <li>SIREN matches, while Suffixe, Identifiant Routage, and SIRET exist.</li>
     *             <li>Suffixe matches, while Identifiant Routage and SIRET exist, but SIREN does not.</li>
     *         </ul>
     *     </li>
     * </ul>
     *
     * @param add1 The first {@link LigneAnnuaireRequestDTO} object.
     * @param add2 The second {@link LigneAnnuaireRequestDTO} object.
     * @return {@code true} if the objects overlap in date range and match according to business rules,
     *         {@code false} otherwise.
     */
    public boolean compareTwoLigneAnnuaireRequestDTO(LigneAnnuaireRequestDTO add1, LigneAnnuaireRequestDTO add2) {
        if (add1 == null || add2 == null) {
            return true;
        }

        String dateDebutEffetStr1 = add1.getPeriodeEffet().getDateDebutEffet();
        String dateFinEffetStr1 = add1.getPeriodeEffet().getDateFinEffet();

        LocalDate dateDebutEffet1 = LocalDate.parse(dateDebutEffetStr1, formatter);
        LocalDate dateFinEffet1 = StringUtils.isNotBlank(dateFinEffetStr1) ? LocalDate.parse(dateFinEffetStr1, formatter) : LocalDate.MAX;

        String dateDebutEffetStr2 = add2.getPeriodeEffet().getDateDebutEffet();
        String dateFinEffetStr2 = add2.getPeriodeEffet().getDateFinEffet();

        LocalDate dateDebutEffet2 = LocalDate.parse(dateDebutEffetStr2, formatter);
        LocalDate dateFinEffet2 = StringUtils.isNotBlank(dateFinEffetStr2) ? LocalDate.parse(dateFinEffetStr2, formatter) : LocalDate.MAX;

        boolean datesOverlapOrSameStart =
            !(
                dateDebutEffet2.isAfter(dateFinEffet1) ||
                (dateDebutEffet2.isBefore(dateDebutEffet1) && dateFinEffet2.isBefore(dateDebutEffet1))
            );
        if (hasMatchingIdentifiers(add1.getInformationAdressage(), add2.getInformationAdressage())) {
            return datesOverlapOrSameStart;
        }
        return false;
    }

    private boolean hasMatchingIdentifiers(InformationAdressageDTO info1, InformationAdressageDTO info2) {
        return checkIdentifierMatch(info1, info2) && checkIdentifierMatch(info2, info1);
    }

    private boolean checkIdentifierMatch(InformationAdressageDTO source, InformationAdressageDTO target) {
        boolean suffixEmpty = StringUtils.isBlank(source.getSuffixeAdressage());
        boolean identifiantRoutageEmpty = StringUtils.isBlank(source.getIdentifiantRoutage());
        boolean siretEmpty = StringUtils.isBlank(source.getSiret());
        boolean sirenEmpty = StringUtils.isBlank(source.getSiren());

        return (
            (
                suffixEmpty &&
                !identifiantRoutageEmpty &&
                !siretEmpty &&
                !sirenEmpty &&
                source.getIdentifiantRoutage().equals(target.getIdentifiantRoutage())
            ) ||
            (suffixEmpty && identifiantRoutageEmpty && !siretEmpty && !sirenEmpty && source.getSiret().equals(target.getSiret())) ||
            (suffixEmpty && identifiantRoutageEmpty && siretEmpty && !sirenEmpty && source.getSiren().equals(target.getSiren())) ||
            (
                !suffixEmpty &&
                identifiantRoutageEmpty &&
                siretEmpty &&
                !sirenEmpty &&
                source.getSuffixeAdressage().equals(target.getSuffixeAdressage())
            )
        );
    }

    /**
     * Validates a single {@link LigneAnnuaireRequestDTO} address line.
     * Performs several business rule validations such as:
     * <ul>
     *   <li>SIRET and suffixe coexistence validation</li>
     *   <li>SIRET must start with the provided SIREN</li>
     *   <li>Routing code must not exist without a SIRET</li>
     *   <li>Date range validation based on the operation type</li>
     *   <li>Platform and SIREN record existence validation</li>
     *   <li>Ensuring SIRET belongs to the specified SIREN</li>
     *   <li>Address line uniqueness check during creation</li>
     *   <li>Modification constraints for existing address lines</li>
     *   <li>Deletion constraints based on start date</li>
     * </ul>
     *
     * @param obj   the address line DTO to validate
     * @param index the index of the address line in the list (used for error messages)
     * @param dto   the whole provided dto AnnuaireActualisationRequestDTO
     * @throws AnnuaireException if any validation rule is violated
     */
    private void validateLigneAnnuaireRequestDTO(LigneAnnuaireRequestDTO obj, int index, AnnuaireActualisationRequestDTO dto) {
        String field = "";
        String detail = "";

        // 1. Checks if both SIRET and suffixe values coexist.
        if (
            validatorService.isSiretAndSuffixeCoexist(
                obj.getInformationAdressage().getSiret(),
                obj.getInformationAdressage().getSuffixeAdressage()
            )
        ) {
            field = format("lignesAdressage[%s].informationAdressage", index);
            detail = "Un Suffixe d'addressage ne peut être indiqué dans une maille d'adressage lorsque le champ Siret est renseigné";
            throwValidationException(field, detail);
        }

        // 2. Checks if the given SIRET number starts with the specified SIREN.
        if (
            StringUtils.isNotBlank(obj.getInformationAdressage().getSiret()) &&
            !validatorService.isSiretStartsWithSiren(obj.getInformationAdressage().getSiren(), obj.getInformationAdressage().getSiret())
        ) {
            field = format("lignesAdressage[%s].informationAdressage.siret", index);
            detail = "Le numéro Siret doit commencer par le Siren spécifié.";

            throwValidationException(field, detail);
        }

        // 3. Checks if the routingCode is invalid because it exists without a SIRET.
        if (
            validatorService.isRoutingCodeExistWithoutSiret(
                obj.getInformationAdressage().getSiret(),
                obj.getInformationAdressage().getIdentifiantRoutage()
            )
        ) {
            field = format("lignesAdressage[%s].informationAdressage", index);
            detail = "Le Code Routage ne doit pas exister sans un Siret.";

            throwValidationException(field, detail);
        }

        // 4. Checks whether the given date range is valid based on today's date
        switch (obj.getOperation()) {
            case Creation:
                {
                    // 4.1.1 On Creation Aujourd'hui <= dateDebutEffet < dateFinEffet
                    if (
                        !validatorService.isDateRangeValidAndGreaterOrEqualToday(
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        field = format("lignesAdressage[%s].periodeEffet", index);
                        detail =
                            "En cas de création la période d'effet doit vérifier la condition Aujourd'hui <= dateDebutEffet < dateFinEffet.";

                        throwValidationException(field, detail);
                    }
                    break;
                }
            case Annulation:
                {
                    // 4.2.1 On Creation Aujourd'hui < dateDebutEffet < dateFinEffet
                    if (
                        !validatorService.isDateRangeValidAndGreaterThenToday(
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        field = format("lignesAdressage[%s].periodeEffet", index);
                        detail = "En cas d'annulation la période d'effet doit vérifier la condition Aujourd'hui < dateDebutEffet.";

                        throwValidationException(field, detail);
                    }
                }
        }

        // 5. Checks if this addressLine exists already in the given list
        if (dto.getLignesAdressage().stream().filter(add -> this.compareTwoLigneAnnuaireRequestDTO(obj, add)).count() > 1) {
            field = format("lignesAdressage[%s]", index);
            detail = "Il existe déjà un autre adresse line dans la liste fourni pour la période et la combinaison de celle ci.";

            throwValidationException(field, detail);
        }

        // 6.Checks if the platform record is present for the given matricule.
        if (!validatorService.isPlatformPresent(obj.getInformationAdressage().getMatriculePlateforme())) {
            field = format("lignesAdressage[%s].informationAdressage.matriculePlateforme", index);
            detail = "Il n'existe pas de plateforme avec la valeur matriculePlateforme donnée.";

            throwValidationException(field, detail);
        }

        // 7.Checks if the SIREN record is present and active for the given SIREN value.
        SirenDTO sirenDTO = sirenService.findLatestActiveSiren(obj.getInformationAdressage().getSiren())
            .orElseGet(() -> {
                String fieldTmp = format("lignesAdressage[%s].informationAdressage.siren", index);
                String detailTmp = "Il n'existe pas de Siren actif avec la valeur siren donnée.";
                throwValidationException(fieldTmp, detailTmp);
                return null; // Unreachable, mais nécessaire pour le compilateur
            });

        // 8. Validate the siret in DB
        if (StringUtils.isNotBlank(obj.getInformationAdressage().getSiret())) {
            // 7.1. Checks if the SIRET record is present and active for the given SIRET value.
            SiretDTO siretDTO = siretService.findLatestActiveSiret(obj.getInformationAdressage().getSiret())
                .orElseGet(() -> {
                    String fieldTmp = format("lignesAdressage[%s].informationAdressage.siret", index);
                    String detailTmp = "Il n'existe pas de Siret actif avec la valeur siret donnée.";
                    throwValidationException(fieldTmp, detailTmp);
                    return null; // unreachable, pour satisfaire le compilateur
                });

            // 7.1. Checks if the given SIRET is really related to an existing SIREN
            if (siretDTO.getFkSiretSiren() != null && !siretDTO.getFkSiretSiren().getInstanceID().equals(sirenDTO.getInstanceID())) {
                 field = format("lignesAdressage[%s].informationAdressage.siret", index);
                 detail = "Le SIRET fourni ne correspond pas au SIREN indiqué.";
                throwValidationException(field, detail);
            }

        }

        // 9. Validate the given RoutingCode in DB
        if (StringUtils.isNotBlank(obj.getInformationAdressage().getIdentifiantRoutage())) {
            // 7.1. Checks if the RoutingCode record is present and active for the given identifiantRoutage value in DB or in the given codesRoutage list.
            RoutingCodeDTO routingCodeDTOOptional = routingCodeService.findByRoutingCodeIDAndSiret(
                obj.getInformationAdressage().getIdentifiantRoutage(),
                obj.getInformationAdressage().getSiret()
            ).orElse(null);
            List<CodeRoutageRequestDTO> listCodesRoutagesOptional = new ArrayList<>();
            if (Objects.isNull(routingCodeDTOOptional)) {
                listCodesRoutagesOptional =
                    Optional
                        .ofNullable(dto.getCodesRoutage())
                        .map(list ->
                            list
                                .parallelStream()
                                .filter(code ->
                                    code.getSiret().equals(obj.getInformationAdressage().getSiret()) &&
                                    code.getIdentifiantRoutage().equals(obj.getInformationAdressage().getIdentifiantRoutage()) &&
                                    code.getEtatAdministratif().equals(Statut.A)
                                )
                                .collect(Collectors.toList())
                        )
                        .orElseGet(ArrayList::new);

                if (listCodesRoutagesOptional.isEmpty()) {
                    field = format("lignesAdressage[%s].informationAdressage.identifiantRoutage", index);
                    detail =
                        "Il n'existe pas de RoutingCode actif ni dans la base de donnée ni dans la liste codesRoutage fournie avec la valeur identifiantRoutage donnée.";

                    throwValidationException(field, detail);
                }
            }

            // 7.2. Checks if the RoutingCode record is related to the given siret
            boolean routingCodeMismatch = Objects.isNull(routingCodeDTOOptional)
                ? listCodesRoutagesOptional.stream().anyMatch(code -> code.getSiret().equals(obj.getInformationAdressage().getSiret()))
                : routingCodeDTOOptional.getFkRoutingCodeSiret().getSiret().equals(obj.getInformationAdressage().getSiret());

            if (!routingCodeMismatch) {
                field = format("lignesAdressage[%s].informationAdressage.identifiantRoutage", index);
                detail = "Le identifiantRoutage fourni ne correspond pas au Siret indiqué.";
                throwValidationException(field, detail);
            }
        }

        // 9. check payload with DB data switch Operation case
        switch (obj.getOperation()) {
            case Creation:
                {
                    // 9.1.1 check if addressLine to update with given info exists
                    if (
                        validatorService.isAddressLineExists(
                            obj.getInformationAdressage().getSiren(),
                            obj.getInformationAdressage().getSuffixeAdressage(),
                            obj.getInformationAdressage().getSiret(),
                            obj.getInformationAdressage().getIdentifiantRoutage(),
                            obj.getInformationAdressage().getMatriculePlateforme(),
                            obj.getPeriodeEffet().getDateDebutEffet(),
                            obj.getPeriodeEffet().getDateFinEffet()
                        )
                    ) {
                        field = format("lignesAdressage[%s].informationAdressage.identifiantRoutage", index);
                        detail = "La ligne d'adresse doit être unique pour la période et la combinaison données.";

                        throwValidationException(field, detail);
                    }
                    break;
                }
            case Modification:
                {
                    AddressLineDTO addressLineDTOOptional =
                        this.addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                                obj.getInformationAdressage().getSiren(),
                                obj.getPeriodeEffet().getDateDebutEffet(),
                                obj.getInformationAdressage().getSiret(),
                                obj.getInformationAdressage().getIdentifiantRoutage(),
                                obj.getInformationAdressage().getSuffixeAdressage()
                            ).orElse(null);
                    // 9.2.1 check if addressLine to update with given info exists
                    if (Objects.isNull(addressLineDTOOptional)) {
                        field = format("lignesAdressage[%s]", index); // Utilisez l'index si la ligne d'adresse est dans une liste
                        detail = "On ne peut pas modifier une ligne d'adresse qui n'existe pas.";

                        throwValidationException(field, detail);
                    }

                    AddressLineDTO addressLineDTO = addressLineDTOOptional;

                    // 9.2.2 Checks whether an address line has a non-null `dateFinEffet` when updating `dateFin`.
                    if (validatorService.hasOldDateFinWhenUpdatingDateFin(addressLineDTO, obj.getPeriodeEffet().getDateFinEffet())) {
                        field = format("lignesAdressage[%s].periodeEffet.dateFinEffet", index);
                        detail =
                            "Il n'est pas possible de modifier la date de fin d'une ligne d'adressage qui possède déjà une date de fin.";

                        throwValidationException(field, detail);
                    }

                    // 9.2.3. Checks whether the `dateFin` is valid when updating an address line. It's after dateDebutEffet and today.
                    if (!validatorService.isNewDateFinValidWhenUpdating(addressLineDTO, obj.getPeriodeEffet().getDateFinEffet())) {
                        field = format("lignesAdressage[%s].periodeEffet.dateFinEffet", index);
                        detail = "La nouvelle dateFinEffet doit être supérieure à dateDebutEffet et à la date du jour.";

                        throwValidationException(field, detail);
                    }

                    // 9.2.4. Checks whether the platform can be updated based on the `dateDebutEffet`.
                    if (
                        !validatorService.isAbleToUpdatePlatform(
                            addressLineDTO.getEffectBeginDate(),
                            obj.getInformationAdressage().getMatriculePlateforme()
                        )
                    ) {
                        field = format("lignesAdressage[%s].informationAdressage.matriculePlateforme", index);
                        detail =
                            "Il n'est pas possible de modifier la plateforme d'une ligne d'adressage dont la date de début est déjà passée.";

                        throwValidationException(field, detail);
                    }

                    break;
                }
            case Annulation:
                {
                    AddressLineDTO addressLineDTOOptional =
                        this.addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                                obj.getInformationAdressage().getSiren(),
                                obj.getPeriodeEffet().getDateDebutEffet(),
                                obj.getInformationAdressage().getSiret(),
                                obj.getInformationAdressage().getIdentifiantRoutage(),
                                obj.getInformationAdressage().getSuffixeAdressage()
                            ).orElse(null);
                    // 9.3.1 check if addressLine to delete with given info exists
                    if (Objects.isNull(addressLineDTOOptional)) {
                        field = format("lignesAdressage[%s]", index); // Utilisez l'index si la ligne d'adresse est dans une liste
                        detail = "On ne peut pas supprimer une ligne d'adresse qui n'existe pas.";

                        throwValidationException(field, detail);
                    }

                    AddressLineDTO addressLineDTO = addressLineDTOOptional;

                    // 9.3.2. Checks whether an address line is able to be deleted based on the `dateDebutEffet`.
                    if (!validatorService.isAbleToDeleteAddressLine(addressLineDTO.getEffectBeginDate())) {
                        field = format("lignesAdressage[%s].periodeEffet.dateDebutEffet", index); // Utilisez l'index si la ligne d'adresse est dans une liste
                        detail = "Il n'est pas possible de supprimer une ligne d'adressage dont la DateDebut est antérieure à aujourd'hui.";

                        throwValidationException(field, detail);
                    }
                    break;
                }
        }
    }
}
