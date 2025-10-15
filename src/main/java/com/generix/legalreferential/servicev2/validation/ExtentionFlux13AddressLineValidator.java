package com.generix.legalreferential.servicev2.validation;

import static java.lang.String.format;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBodyInformationAdressage;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuaireEtendueBody;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireRequestDTO;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.service.version.RoutingCodeService;
import com.generix.legalreferential.service.version.SirenService;
import com.generix.legalreferential.service.version.SiretService;
import com.generix.legalreferential.web.rest.errors.Flux13AlertException;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

@Component
public class ExtentionFlux13AddressLineValidator {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    private final IGenericValidator validatorService;
    private final AddressLineService addressLineService;
    private final SirenService sirenService;
    private final SiretService siretService;
    private final RoutingCodeService routingCodeService;
    private final ExtentionFlux13OperationValidatorFactory operationValidatorFactory;

    public ExtentionFlux13AddressLineValidator(
        IGenericValidator validatorService,
        @Qualifier("addressLineServiceImpl") AddressLineService addressLineService,
        @Qualifier("sirenServiceImpl") SirenService sirenService,
        @Qualifier("siretServiceImpl") SiretService siretService,
        @Qualifier("routingCodeServiceImpl") RoutingCodeService routingCodeService,
        ExtentionFlux13OperationValidatorFactory operationValidatorFactory
    ) {
        this.validatorService = validatorService;
        this.addressLineService = addressLineService;
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.routingCodeService = routingCodeService;
        this.operationValidatorFactory = operationValidatorFactory;
    }

    public void validate(LigneAnnuaireEtendueBody obj, int index, BatchImportContent dto) {
        var info = obj.getInformationAdressage();

        validateSiretAndSuffixeCoexist(info, index);
        validateSiretStartsWithSiren(info, index);
        validateSiretRoutingCodeCoexist(info, index);
        validateGivenDatesRange(obj, index);
        validateAddressLineDuplicatedInList(obj, dto, index);
        validatePlatformPresent(index, info);
        SirenDTO sirenDTO = validateSirenPresentAndActif(index, info);
        validateSiretPresentAndActif(index, info, sirenDTO);
        validateRoutingCodePresentAndActif(obj, index, dto);

        ExtentionFlux13OperationValidationStrategy strategy = operationValidatorFactory.getValidator(obj.getOperation());
        strategy.validate(obj, index, dto);
    }

    private void validateSiretAndSuffixeCoexist(CreateLigneAnnuaireBodyInformationAdressage info, int index) {
        if(info == null) return;

        if (validatorService.isSiretAndSuffixeCoexist(info.getSiret(), info.getSuffixeAdressage())) {
            Flux13AlertException.addAlert(
                "ADDRESS_SUFFIX_NOT_ALLOWED_WITH_SIRET",
                field(index, "informationAdressage"),
                "Un Suffixe d'addressage ne peut être indiqué lorsque le champ Siret est renseigné"
            );
        }
    }

    private void validateSiretStartsWithSiren(CreateLigneAnnuaireBodyInformationAdressage info, int index) {
        if(info == null) return;

        if (StringUtils.isNotBlank(info.getSiret()) && !validatorService.isSiretStartsWithSiren(info.getSiren(), info.getSiret())) {
            Flux13AlertException.addAlert(
                "SIRET_DOES_NOT_START_WITH_SIREN",
                field(index, "informationAdressage.siret"),
                "Le numéro Siret doit commencer par le Siren spécifié."
            );
        }
    }

    private void validateSiretRoutingCodeCoexist(CreateLigneAnnuaireBodyInformationAdressage info, int index) {
        if(info == null) return;

        if (validatorService.isRoutingCodeExistWithoutSiret(info.getSiret(), info.getIdentifiantRoutage())) {
            Flux13AlertException.addAlert(
                "ROUTING_CODE_NOT_ALLOWED_WITHOUT_SIRET",
                field(index, "informationAdressage"),
                "Le Code Routage ne doit pas exister sans un Siret."
            );
        }
    }

    private void validateGivenDatesRange(LigneAnnuaireEtendueBody obj, int index) {
        if (obj == null || obj.getPeriodeEffet() == null) return;

        switch (obj.getOperation()) {
            case CREATION -> {
                // 4.1.1 On Creation Aujourd'hui <= dateDebutEffet < dateFinEffet
                if (
                    !validatorService.isDateRangeValidAndGreaterOrEqualToday(getStartDateFormatted(obj), getEndDateIfPresentFormatted(obj))
                ) {
                    Flux13AlertException.addAlert(
                        "INVALID_DATE_RANGE_CREATION",
                        field(index, "periodeEffet"),
                        "En cas de création la période d'effet doit vérifier la condition Aujourd'hui <= dateDebutEffet < dateFinEffet."
                    );
                }
            }
            case ANNULATION -> {
                // 4.2.1 On Annulation Aujourd'hui < dateFinEffet
                if (!validatorService.isDateRangeValidAndGreaterThenToday(null, getEndDateIfPresentFormatted(obj))) {
                    Flux13AlertException.addAlert(
                        "INVALID_DATE_RANGE_ANNULATION",
                        field(index, "periodeEffet"),
                        "En cas d'annulation la période d'effet doit vérifier la condition Aujourd'hui < dateDebutEffet."
                    );
                }
            }
        }
    }

    private void validateAddressLineDuplicatedInList(LigneAnnuaireEtendueBody obj, BatchImportContent dto, int index) {
        if (obj == null || dto == null || CollectionUtils.isEmpty(dto.getLignesAdressage())) return;

        boolean isDuplicate = dto.getLignesAdressage().stream().filter(add -> compareTwoLigneAnnuaireRequestDTO(obj, add)).count() > 1;

        if (isDuplicate) {
            Flux13AlertException.addAlert(
                "ADDRESS_LINE_DUPLICATE_IN_LIST",
                field(index, ""),
                "Il existe déjà un autre adresse line dans la liste fournie pour la période et la combinaison de celle-ci."
            );
        }
    }

    private void validatePlatformPresent(int index, CreateLigneAnnuaireBodyInformationAdressage info) {
        if(info == null) return;

        if (!validatorService.isPlatformPresent(info.getMatriculePlateforme())) {
            Flux13AlertException.addAlert(
                "PLATFORM_NOT_FOUND",
                field(index, "informationAdressage.matriculePlateforme"),
                "Il n'existe pas de plateforme avec la valeur matriculePlateforme donnée."
            );
        }
    }

    private SirenDTO validateSirenPresentAndActif(int index, CreateLigneAnnuaireBodyInformationAdressage info) {
        if (info == null || StringUtils.isBlank(info.getSiren())) return null;

        Optional<SirenDTO> sirenDTOOptional = sirenService.findLatestActiveSiren(info.getSiren());
        if (sirenDTOOptional.isEmpty()) {
            Flux13AlertException.addAlert(
                "SIREN_NOT_FOUND",
                field(index, "informationAdressage.siren"),
                "Il n'existe pas de Siren actif avec la valeur siren donnée."
            );
        }
        return sirenDTOOptional.orElse(null);
    }

    private void validateSiretPresentAndActif(int index, CreateLigneAnnuaireBodyInformationAdressage info, SirenDTO sirenDTO) {
        if (info == null || StringUtils.isBlank(info.getSiret()) || sirenDTO == null) return;

        if (StringUtils.isNotBlank(info.getSiret())) {
            siretService
                .findLatestActiveSiret(info.getSiret())
                .ifPresentOrElse(
                    siretDTO -> {
                        if (!Objects.equals(siretDTO.getFkSiretSiren().getInstanceID(), sirenDTO.getInstanceID())) {
                            Flux13AlertException.addAlert(
                                "SIRET_DOES_NOT_MATCH_SIREN",
                                field(index, "informationAdressage.siret"),
                                "Le SIRET fourni ne correspond pas au SIREN indiqué."
                            );
                        }
                    },
                    () ->
                        Flux13AlertException.addAlert(
                            "SIRET_NOT_FOUND",
                            field(index, "informationAdressage.siret"),
                            "Il n'existe pas de Siret actif avec la valeur siret donnée."
                        )
                );
        }
    }

    /**
     * Validates whether the routing code specified in the given object is present and active. Ensures that the routing code exists either
     * in the database or in the provided list, and that it is associated with the correct SIRET. Throws a validation exception if the
     * routing code is invalid or does not match the specified criteria.
     *
     * @param obj   The object containing the address information and routing code to validate.
     * @param index The index of the object being validated, used for error reporting.
     * @param dto   The batch import content containing a supplementary list of routing codes.
     */
    private void validateRoutingCodePresentAndActif(LigneAnnuaireEtendueBody obj, int index, BatchImportContent dto) {
        if (obj == null || obj.getInformationAdressage() == null) return;

        String siret = obj.getInformationAdressage().getSiret();
        String code = obj.getInformationAdressage().getIdentifiantRoutage();

        if (StringUtils.isBlank(code)) return;

        routingCodeService
            .findLatestActiveRoutingCodeAndSiret(code, siret)
            .ifPresentOrElse(
                inDb -> {
                    if (!Objects.equals(inDb.getFkRoutingCodeSiret().getSiret(), siret)) {
                        Flux13AlertException.addAlert(
                            "ROUTING_CODE_NOT_MATCHING_SIRET",
                            field(index, "informationAdressage.identifiantRoutage"),
                            "identifiantRoutage fourni ne correspond pas au Siret indiqué."
                        );
                    }
                },
                () -> {
                    boolean foundInDto = Optional.ofNullable(dto.getCodesRoutage())
                        .orElse(List.of())
                        .stream()
                        .anyMatch(r -> r != null &&
                            code.equals(r.getIdentifiantRoutage()) &&
                            siret.equals(r.getSiret()) &&
                            r.getEtatAdministratif() == EtatAdministratifCodeRoutage.A
                        );
                    if (!foundInDto) {
                        Flux13AlertException.addAlert(
                            "ROUTING_CODE_NOT_FOUND_ACTIVE",
                            field(index, "informationAdressage.identifiantRoutage"),
                            "Il n'existe pas de RoutingCode actif ni dans la base ni dans la liste fournie."
                        );
                    }
                }
            );
    }

    /**
     * Compares two {@link LigneAnnuaireRequestDTO} objects to determine if they overlap in date range and share specific address
     * information.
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
     * @return {@code true} if the objects overlap in date range and match according to business rules, {@code false} otherwise.
     */
    public boolean compareTwoLigneAnnuaireRequestDTO(LigneAnnuaireEtendueBody add1, LigneAnnuaireEtendueBody add2) {
        if (add1 == null || add2 == null) {
            return true;
        }

        String dateDebutEffetStr1 = getStartDateFormatted(add1);
        String dateFinEffetStr1 = getEndDateIfPresentFormatted(add1);

        LocalDate dateDebutEffet1 = LocalDate.parse(dateDebutEffetStr1, formatter);
        LocalDate dateFinEffet1 = StringUtils.isNotBlank(dateFinEffetStr1) ? LocalDate.parse(dateFinEffetStr1, formatter) : LocalDate.MAX;

        String dateDebutEffetStr2 = getStartDateFormatted(add2);
        String dateFinEffetStr2 = getEndDateIfPresentFormatted(add2);

        LocalDate dateDebutEffet2 = LocalDate.parse(dateDebutEffetStr2, formatter);
        LocalDate dateFinEffet2 = StringUtils.isNotBlank(dateFinEffetStr2) ? LocalDate.parse(dateFinEffetStr2, formatter) : LocalDate.MAX;

        boolean secondStartsAfterFirstEnd = dateDebutEffet2.isAfter(dateFinEffet1);
        boolean secondDateRangeBeforeFirst = dateDebutEffet2.isBefore(dateDebutEffet1) && dateFinEffet2.isBefore(dateDebutEffet1);
        boolean dateRangesOverlap = !(secondStartsAfterFirstEnd || secondDateRangeBeforeFirst);
        if (hasMatchingIdentifiers(add1.getInformationAdressage(), add2.getInformationAdressage())) {
            return dateRangesOverlap;
        }
        return false;
    }

    private boolean hasMatchingIdentifiers(
        @Valid CreateLigneAnnuaireBodyInformationAdressage info1,
        @Valid CreateLigneAnnuaireBodyInformationAdressage info2
    ) {
        return checkIdentifierMatch(info1, info2) && checkIdentifierMatch(info2, info1);
    }

    /**
     * Compares the identifiers in two {@code CreateLigneAnnuaireBodyInformationAdressage} objects to determine if they match based on
     * specific business rules. The method checks for matching fields including routing code, SIRET, SIREN, or suffix, while ensuring
     * appropriate combinations of fields are considered.
     *
     * @param source the source object containing the identifier information to compare.
     * @param target the target object containing the identifier information to compare.
     * @return {@code true} if the identifiers match according to the predefined business rules, {@code false} otherwise.
     */
    private boolean checkIdentifierMatch(
        @Valid CreateLigneAnnuaireBodyInformationAdressage source,
        @Valid CreateLigneAnnuaireBodyInformationAdressage target
    ) {
        boolean suffixEmpty = StringUtils.isBlank(source.getSuffixeAdressage());
        boolean identifiantRoutageEmpty = StringUtils.isBlank(source.getIdentifiantRoutage());
        boolean siretEmpty = StringUtils.isBlank(source.getSiret());
        boolean sirenEmpty = StringUtils.isBlank(source.getSiren());

        boolean routingMatches =
            suffixEmpty &&
            !identifiantRoutageEmpty &&
            !siretEmpty &&
            !sirenEmpty &&
            source.getIdentifiantRoutage().equals(target.getIdentifiantRoutage());
        boolean siretMatches =
            suffixEmpty && identifiantRoutageEmpty && !siretEmpty && !sirenEmpty && source.getSiret().equals(target.getSiret());
        boolean sirenMatches =
            suffixEmpty && identifiantRoutageEmpty && siretEmpty && !sirenEmpty && source.getSiren().equals(target.getSiren());
        boolean suffixMatches =
            !suffixEmpty &&
            identifiantRoutageEmpty &&
            siretEmpty &&
            !sirenEmpty &&
            source.getSuffixeAdressage().equals(target.getSuffixeAdressage());

        return routingMatches || siretMatches || sirenMatches || suffixMatches;
    }

    private String field(int index, String field) {
        return String.format("lignesAdressage[%d]%s", index, StringUtils.isNotBlank(field) ? "." + field : "");
    }

    private static String getStartDateFormatted(LigneAnnuaireEtendueBody obj) {
        return obj.getPeriodeEffet().getDateDebutEffet().toString();
    }

    private static String getEndDateIfPresentFormatted(LigneAnnuaireEtendueBody obj) {
        return obj.getPeriodeEffet().getDateFinEffet().isPresent() ? obj.getPeriodeEffet().getDateFinEffet().get().toString() : null;
    }
}
