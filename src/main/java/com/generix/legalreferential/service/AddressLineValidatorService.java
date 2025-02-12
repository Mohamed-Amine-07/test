package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import org.springframework.stereotype.Service;

public interface AddressLineValidatorService {
    /**
     * Checks if only the SIREN value is provided, without suffixe, SIRET, or routing code.
     *
     * <p>This method returns {@code true} if {@code sirenValue} is non-null while
     * {@code suffixe}, {@code siretValue}, and {@code routingCodeValue} are all null.
     * It ensures that only the SIREN is present in the input combination.
     *
     * @param sirenValue      the SIREN number (may be null or non-null)
     * @param suffixe         the suffix value (should be null for a valid match)
     * @param siretValue      the SIRET number (should be null for a valid match)
     * @param routingCodeValue the routing code (should be null for a valid match)
     * @return {@code true} if only the SIREN is present, {@code false} otherwise
     */
    boolean isSirenOnly(String sirenValue, String suffixe, String siretValue, String routingCodeValue);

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
    boolean isSiretAndSuffixeCoexist(String siret, String suffixe);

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
    boolean isSiretStartsWithSiren(String siren, String siret);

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
    boolean isRoutingCodeExistWithoutSiret(String siret, String routingCode);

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
    boolean isDateRangeValid(String dateDebutEffetStr, String dateFinEffetStr);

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
    boolean isDateRangeValidStrict(String dateDebutEffetStr, String dateFinEffetStr);

    /**
     * Checks if the SIREN record is present and active for the given SIREN value.
     *
     * <p>This method checks whether a SIREN record exists and active by calling {@code sirenService.findBySirenLatest(sirenValue)}.
     * It returns {@code true} if the record is found and active, and {@code false} otherwise.
     *
     * @param sirenValue the SIREN number to search for
     * @return {@code true} if a SIREN record is found and active, {@code false} otherwise
     */
    boolean isSirenPresent(String sirenValue);

    /**
     * Checks if the platform record is present for the given matricule.
     *
     * <p>This method checks whether a platform record exists by calling {@code platformService.findByMatricule(matriculePlateforme)}.
     * It returns {@code true} if the record is found, and {@code false} otherwise.
     *
     * @param matriculePlateforme the matricule number to search for
     * @return {@code true} if a platform record is found, {@code false} otherwise
     */
    boolean isPlatformPresent(String matriculePlateforme);

    /**
     * Checks if the SIRET record is present and active for the given SIRET value.
     *
     * <p>This method checks whether a SIRET record exists and active by calling {@code siretService.findBySiretLatest(siretValue)}.
     * It returns {@code true} if the record is found and active, and {@code false} otherwise.
     *
     * @param siretValue the SIRET number to search for
     * @return {@code true} if a SIRET record is found and active, {@code false} otherwise
     */
    boolean isSiretPresent(String siretValue);

    /**
     * Checks if the routing code record is present for the given routing code value.
     *
     * <p>This method checks whether a routing code record exists by calling {@code routingCodeService.findByRoutingCodeID(routingCodeValue)}.
     * It returns {@code true} if the record is found, and {@code false} otherwise.
     *
     * @param routingCodeValue the routing code value to search for
     * @return {@code true} if a routing code record is found, {@code false} otherwise
     */
    boolean isRoutingCodePresent(String routingCodeValue);

    /**
     * Checks on add if an address line already exists for the given combination of parameters.
     *
     * <p>This method queries the database to determine whether an address line record exists for the specified
     * period and combination of SIREN, suffix, SIRET, routing code, and platform matricule.
     *
     * @param siren                the SIREN number (nullable)
     * @param suffixe              the address suffix (nullable)
     * @param siret                the SIRET number (nullable)
     * @param routingCode          the routing code (nullable)
     * @param startDate            the start date of the validity period (nullable)
     * @param endDate              the end date of the validity period (nullable)
     * @param matriculePlateforme  the platform matricule (nullable)
     * @return {@code true} if an address line already exists, {@code false} otherwise
     */
    boolean isAddressLineExists(
        String siren,
        String suffixe,
        String siret,
        String routingCode,
        String matriculePlateforme,
        String startDate,
        String endDate
    );

    /**
     * Checks whether an address line has a non-null `dateFinEffet` when updating `dateFin`.
     *
     * <p>If `dateFin` is provided (not null), this method verifies whether the existing
     * address line (`annuaireAddressLineDTO`) already has a `dateFinEffet` set.
     *
     * @param annuaireAddressLineDTO the address line DTO containing the current `dateFinEffet` (must not be null)
     * @param dateFin                the new `dateFin` being updated (nullable)
     * @return {@code true} if `dateFin` is not null and `annuaireAddressLineDTO` has a `dateFinEffet`, {@code false} otherwise.
     */
    boolean hasOldDateFinWhenUpdatingDateFin(AnnuaireAddressLineDTO annuaireAddressLineDTO, String dateFin);

    /**
     * Checks whether the `dateFin` is valid when updating an address line. It's after dateDebutEffet and today.
     *
     * <p>If `dateFinStr` is provided (not null) and `dateDebutEffet` in the given address line DTO is also not null,
     * this method verifies that `dateDebutEffet` is before `dateFinStr`, and that `dateFinStr` is after today's date.
     *
     * @param annuaireAddressLineDTO the address line DTO containing the `dateDebutEffet` (must not be null)
     * @param dateFinStr                the new `dateFinStr` being updated (nullable)
     * @return {@code true} if the date range is valid (i.e., `dateDebutEffet` is before `dateFinStr`, and `dateFinStr` is in the future),
     *         {@code false} otherwise.
     */
    boolean isNewDateFinValidWhenUpdating(AnnuaireAddressLineDTO annuaireAddressLineDTO, String dateFinStr);

    /**
     * Checks whether the platform can be updated based on the `dateDebutEffet`.
     *
     * <p>If `platform` is provided (not null) and `dateDebutEffet` in the given address line DTO is also not null,
     * this method verifies that `dateDebutEffet` is after today's date.
     *
     * @param annuaireAddressLineDTO the address line DTO containing the `dateDebutEffet` (must not be null)
     * @param platform               the platform being updated (nullable)
     * @return {@code true} if the platform can be updated, {@code false} otherwise.
     */
    boolean isAbleToUpdatePlatform(AnnuaireAddressLineDTO annuaireAddressLineDTO, String platform);

    /**
     * Checks whether an address line is able to be deleted based on the `dateDebutEffet`.
     *
     * <p>If the address line is provided, this method verifies that `dateDebutEffet` is after today's date.
     *
     * @param annuaireAddressLineDTO the address line DTO containing the `dateDebutEffet` (must not be null)
     * @return {@code true} if the address line is able to be deleted (i.e., `dateDebutEffet` is after today), {@code false} otherwise.
     */
    boolean isAbleToDelete(AnnuaireAddressLineDTO annuaireAddressLineDTO);
}
