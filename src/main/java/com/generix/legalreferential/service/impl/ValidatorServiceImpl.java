package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.PlatformService;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.ValidatorService;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.validation.AlphanumericExtendedConstraint;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import com.generix.legalreferential.service.dto.validation.MatriculePlatformConstraint;
import com.generix.legalreferential.service.dto.validation.OnlyDigitsConstraint;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@Service
public class ValidatorServiceImpl implements ValidatorService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    private final SirenService sirenService;

    private final SiretService siretService;
    private final PlatformService platformService;
    private final RoutingCodeService routingCodeService;
    private final AddressLineService addressLineService;

    public ValidatorServiceImpl(
        SirenService sirenService,
        SiretService siretService,
        PlatformService platformService,
        RoutingCodeService routingCodeService,
        AddressLineService addressLineService
    ) {
        this.sirenService = sirenService;
        this.siretService = siretService;
        this.platformService = platformService;
        this.routingCodeService = routingCodeService;
        this.addressLineService = addressLineService;
    }

    /**
     * Checks if both SIRET and suffixe values coexist.
     *
     * <p>This method returns {@code true} if both {@code siret} and {@code suffixe}
     * are non-null and not empty, indicating that they coexist. Otherwise, it returns {@code false}.
     *
     * @param siret   the SIRET number (may be null or empty)
     * @param suffixe the suffix value (may be null or empty)
     * @return {@code true} if both {@code siret} and {@code suffixe} are present, {@code false} otherwise
     */
    @Override
    public boolean isSiretAndSuffixeCoexist(
        @OnlyDigitsConstraint(fieldName = "siret", length = 14) String siret,
        @AlphanumericExtendedConstraint(fieldName = "suffixeAdressage", maxLength = 100) String suffixe
    ) {
        return StringUtils.isNotBlank(siret) && StringUtils.isNotBlank(suffixe);
    }

    /**
     * Checks if the given SIRET number starts with the specified SIREN.
     *
     * <p>A SIRET number consists of 14 digits, where the first 9 digits represent the SIREN.
     * This method verifies if the SIRET starts with the provided SIREN.
     *
     * @param siren the SIREN number (must be 9 digits long)
     * @param siret the SIRET number (must be 14 digits long)
     * @return {@code true} if the SIRET starts with the SIREN, {@code false} otherwise
     */
    @Override
    public boolean isSiretStartsWithSiren(
        @OnlyDigitsConstraint(fieldName = "siren", length = 9) String siren,
        @OnlyDigitsConstraint(fieldName = "siret", length = 14) String siret
    ) {
        if (StringUtils.isNotBlank(siren) && siren.trim().length() == 9 && StringUtils.isNotBlank(siret) && siret.trim().length() == 14) {
            return siret.startsWith(siren);
        }
        return false;
    }

    /**
     * Checks if the routingCode is invalid because it exists without a SIRET.
     *
     * <p>This method returns {@code true} if {@code routingCode} is provided but {@code siret} is missing or empty.
     * If {@code siret} is present, the method returns {@code false}, meaning the routingCode is valid.
     *
     * @param siret       the SIRET number (may be null or empty)
     * @param routingCode the routing code (may be null or empty)
     * @return {@code true} if routingCode is present without SIRET, {@code false} otherwise
     */
    @Override
    public boolean isRoutingCodeExistWithoutSiret(
        @OnlyDigitsConstraint(fieldName = "siret", length = 14) String siret,
        @AlphanumericExtendedConstraint(fieldName = "identifiantRoutage", maxLength = 100) String routingCode
    ) {
        return StringUtils.isNotBlank(routingCode) && StringUtils.isBlank(siret);
    }

    /**
     * Validates whether the given date range is valid.
     * <p>
     * The method checks if both start (`dateDebutEffetStr`) and end (`dateFinEffetStr`) dates are
     * non-null, non-empty, and if the start date is strictly before the end date.
     * </p>
     *
     * @param dateDebutEffetStr The start date as a string, expected to be in a valid date format.
     * @param dateFinEffetStr   The end date as a string, expected to be in a valid date format.
     * @return {@code true} if both dates are provided and the start date is before the end date, otherwise {@code false}.
     */
    @Override
    public boolean isDateRangeValid(@DateFormatConstraint String dateDebutEffetStr, @DateFormatConstraint String dateFinEffetStr) {
        if (StringUtils.isNotBlank(dateDebutEffetStr) && StringUtils.isNotBlank(dateFinEffetStr)) {
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            LocalDate dateFinEffet = LocalDate.parse(dateFinEffetStr);
            return dateDebutEffet.isBefore(dateFinEffet);
        }
        return true;
    }

    /**
     * Validates whether the given date range is valid based on today's date. Aujourd'hui <= dateDebutEffet < dateFinEffet.
     *
     * <p>This method checks the following conditions:
     * <ul>
     *   <li>If both `dateDebutEffetStr` (start date) and `dateFinEffetStr` (end date) are provided:
     *     <ul>
     *       <li>The `dateDebutEffet` must be after today's date.</li>
     *       <li>The `dateDebutEffet` must be before `dateFinEffet`.</li>
     *     </ul>
     *   </li>
     *   <li>If only `dateDebutEffetStr` is provided, it checks that `dateDebutEffet` is after today's date.</li>
     *   <li>If `dateFinEffetStr` is not provided, the method returns {@code true} by default.</li>
     * </ul>
     *
     * @param dateDebutEffetStr the start date of the validity period (as a String, in the format "yyyy-MM-dd")
     * @param dateFinEffetStr   the end date of the validity period (as a String, in the format "yyyy-MM-dd")
     * @return {@code true} if the date range is valid, {@code false} otherwise.
     */
    @Override
    public boolean isDateRangeValidAndGreaterOrEqualToday(
        @DateFormatConstraint String dateDebutEffetStr,
        @DateFormatConstraint String dateFinEffetStr
    ) {
        if (StringUtils.isNotBlank(dateDebutEffetStr) && StringUtils.isNotBlank(dateFinEffetStr)) {
            LocalDate today = LocalDate.now();
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            LocalDate dateFinEffet = LocalDate.parse(dateFinEffetStr);

            return !dateDebutEffet.isBefore(today) && dateDebutEffet.isBefore(dateFinEffet);
        }

        if (StringUtils.isNotBlank(dateDebutEffetStr)) {
            LocalDate today = LocalDate.now();
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            return !dateDebutEffet.isBefore(today);
        }

        return false;
    }

    /**
     * Validates whether the given date range is valid based on today's date. Aujourd'hui < dateDebutEffet < dateFinEffet.
     *
     * <p>This method checks the following conditions:
     * <ul>
     *   <li>If both `dateDebutEffetStr` (start date) and `dateFinEffetStr` (end date) are provided:
     *     <ul>
     *       <li>The `dateDebutEffet` must be after today's date.</li>
     *       <li>The `dateDebutEffet` must be before `dateFinEffet`.</li>
     *     </ul>
     *   </li>
     *   <li>If only `dateDebutEffetStr` is provided, it checks that `dateDebutEffet` is after today's date.</li>
     *   <li>If `dateFinEffetStr` is not provided, the method returns {@code true} by default.</li>
     * </ul>
     *
     * @param dateDebutEffetStr the start date of the validity period (as a String, in the format "yyyy-MM-dd")
     * @param dateFinEffetStr   the end date of the validity period (as a String, in the format "yyyy-MM-dd")
     * @return {@code true} if the date range is valid, {@code false} otherwise.
     */
    @Override
    public boolean isDateRangeValidAndGreaterThenToday(
        @DateFormatConstraint String dateDebutEffetStr,
        @DateFormatConstraint String dateFinEffetStr
    ) {
        if (StringUtils.isNotBlank(dateDebutEffetStr) && StringUtils.isNotBlank(dateFinEffetStr)) {
            LocalDate today = LocalDate.now();
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            LocalDate dateFinEffet = LocalDate.parse(dateFinEffetStr);

            return dateDebutEffet.isAfter(today) && dateDebutEffet.isBefore(dateFinEffet);
        }

        if (StringUtils.isNotBlank(dateDebutEffetStr)) {
            LocalDate today = LocalDate.now();
            LocalDate dateDebutEffet = LocalDate.parse(dateDebutEffetStr);
            return dateDebutEffet.isAfter(today);
        }

        return false;
    }

    /**
     * Checks if the SIREN record is present and active for the given SIREN value.
     *
     * <p>This method checks whether a SIREN record exists and active by calling {@code sirenService.findBySirenLatest(sirenValue)}.
     * It returns {@code true} if the record is found and active, and {@code false} otherwise.
     *
     * @param sirenValue the SIREN number to search for
     * @return {@code true} if a SIREN record is found and active, {@code false} otherwise
     */
    @Override
    public boolean isSirenPresent(@OnlyDigitsConstraint(fieldName = "siren", length = 9) String sirenValue) {
        return sirenService.findLatestActiveSiren(sirenValue).isPresent();
    }

    /**
     * Checks if the platform record is present for the given matricule.
     *
     * <p>This method checks whether a platform record exists by calling {@code platformService.findByMatricule(matriculePlateforme)}.
     * It returns {@code true} if the record is found, and {@code false} otherwise.
     *
     * @param matriculePlateforme the matricule number to search for
     * @return {@code true} if a platform record is found, {@code false} otherwise
     */
    @Override
    public boolean isPlatformPresent(@MatriculePlatformConstraint String matriculePlateforme) {
        return platformService.findByMatricule(matriculePlateforme).isPresent();
    }

    /**
     * Checks if the SIRET record is present and active for the given SIRET value.
     *
     * <p>This method checks whether a SIRET record exists and active by calling {@code siretService.findBySiretLatest(siretValue)}.
     * It returns {@code true} if the record is found and active, and {@code false} otherwise.
     *
     * @param siretValue the SIRET number to search for
     * @return {@code true} if a SIRET record is found and active, {@code false} otherwise
     */
    @Override
    public boolean isSiretPresent(@OnlyDigitsConstraint(fieldName = "siret", length = 14) String siretValue) {
        return siretService.findLatestActiveSiret(siretValue).isPresent();
    }

    /**
     * Checks if the routing code record is present for the given routing code value.
     *
     * <p>This method checks whether a routing code record exists by calling {@code routingCodeService.findByRoutingCodeID(routingCodeValue)}.
     * It returns {@code true} if the record is found, and {@code false} otherwise.
     *
     * @param routingCodeValue the routing code value to search for
     * @return {@code true} if a routing code record is found, {@code false} otherwise
     */
    @Override
    public boolean isRoutingCodePresent(
        @AlphanumericExtendedConstraint(fieldName = "identifiantRoutage", maxLength = 100) String routingCodeValue
    ) {
        return routingCodeService.findByRoutingCodeID(routingCodeValue).isPresent();
    }

    /**
     * Checks on add if an address line already exists for the given combination of parameters.
     *
     * <p>This method queries the database to determine whether an address line record exists for the specified
     * period and combination of SIREN, suffix, SIRET, routing code, and platform matricule.
     *
     * @param siren               the SIREN number (nullable)
     * @param suffixe             the address suffix (nullable)
     * @param siret               the SIRET number (nullable)
     * @param routingCode         the routing code (nullable)
     * @param startDate           the start date of the validity period (nullable)
     * @param endDate             the end date of the validity period (nullable)
     * @param matriculePlateforme the platform matricule (nullable)
     * @return {@code true} if an address line already exists, {@code false} otherwise
     */
    @Override
    public boolean isAddressLineExists(
        @OnlyDigitsConstraint(fieldName = "siren", length = 9) String siren,
        @AlphanumericExtendedConstraint(fieldName = "suffixeAdressage", maxLength = 100) String suffixe,
        @OnlyDigitsConstraint(fieldName = "siret", length = 14) String siret,
        @AlphanumericExtendedConstraint(fieldName = "identifiantRoutage", maxLength = 100) String routingCode,
        @MatriculePlatformConstraint String matriculePlateforme,
        @DateFormatConstraint String startDate,
        @DateFormatConstraint String endDate
    ) {
        // Parse dates using the formatter
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = Objects.isNull(endDate) ? null : LocalDate.parse(endDate, formatter);

        // Determine which values should be used based on null conditions
        String sirenOrNull = Objects.isNull(siret) ? siren : null;
        String siretOrNull = Objects.isNull(routingCode) ? siret : null;

        // Query the database to check if a matching address line exists
        return !addressLineService.isUniqueForPeriod(sirenOrNull, suffixe, siretOrNull, routingCode, start, end, matriculePlateforme);
    }

    /**
     * Checks whether an address line has a non-null `dateFinEffet` when updating `dateFin`.
     *
     * <p>If `dateFin` is provided (not null), this method verifies whether the existing
     * address line (`annuaireAddressLineDTO`) already has a `dateFinEffet` set.
     *
     * @param addressLineDTO the address line DTO containing the current `dateFinEffet` (must not be null)
     * @param dateFin        the new `dateFin` being updated (nullable)
     * @return {@code true} if `dateFin` is not null and `annuaireAddressLineDTO` has a `dateFinEffet`, {@code false} otherwise.
     */
    @Override
    public boolean hasOldDateFinWhenUpdatingDateFin(AddressLineDTO addressLineDTO, @DateFormatConstraint String dateFin) {
        return StringUtils.isNotBlank(dateFin) && addressLineDTO != null && addressLineDTO.getEffectEndDate() != null;
    }

    /**
     * Checks whether the `dateFinStr` is valid when updating an address line.
     *
     * <p>If `dateFinStr` is provided (not null) and `dateDebutEffet` in the given address line DTO is also not null,
     * this method verifies that `dateDebutEffet` is before `dateFinStr`, and that `dateFinStr` is after today's date.
     *
     * @param addressLineDTO the address line DTO containing the `dateDebutEffet` (must not be null)
     * @param dateFinStr     the new `dateFinStr` being updated (nullable)
     * @return {@code true} if the date range is valid (i.e., `dateDebutEffet` is before `dateFinStr`, and `dateFinStr` is in the future),
     * {@code false} otherwise.
     */
    @Override
    public boolean isNewDateFinValidWhenUpdating(AddressLineDTO addressLineDTO, @DateFormatConstraint String dateFinStr) {
        if (StringUtils.isNotBlank(dateFinStr) && addressLineDTO != null && addressLineDTO.getEffectBeginDate() != null) {
            LocalDate today = LocalDate.now();
            LocalDate dateFin = LocalDate.parse(dateFinStr);
            return addressLineDTO.getEffectBeginDate().isBefore(dateFin) && dateFin.isAfter(today);
        }
        return true;
    }

    /**
     * Checks whether the platform can be updated based on the `dateDebutEffet`.
     *
     * <p>If `platform` is provided (not null) and `dateDebutEffet` in the given address line DTO is also not null,
     * this method verifies that `dateDebutEffet` is after today's date.
     *
     * @param dateDebut the address line DTO containing the `dateDebutEffet` (must not be null)
     * @param platform  the platform being updated (nullable)
     * @return {@code true} if the platform can be updated, {@code false} otherwise.
     */
    @Override
    public boolean isAbleToUpdatePlatform(LocalDate dateDebut, @MatriculePlatformConstraint String platform) {
        if (platform != null && dateDebut != null) {
            LocalDate today = LocalDate.now();
            return dateDebut.isAfter(today);
        }
        return true;
    }

    /**
     * Checks whether an address line is able to be deleted based on the `dateDebutEffet`.
     *
     * <p>If the address line is provided, this method verifies that `dateDebutEffet` is after today's date.
     *
     * @param dateDebut the address line DTO containing the `dateDebutEffet` (must not be null)
     * @return {@code true} if the address line is able to be deleted (i.e., `dateDebutEffet` is after today), {@code false} otherwise.
     */
    @Override
    public boolean isAbleToDeleteAddressLine(LocalDate dateDebut) {
        if (dateDebut != null) {
            LocalDate today = LocalDate.now();
            return dateDebut.isAfter(today);
        }
        return false;
    }
}
