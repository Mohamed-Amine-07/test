package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.*;
import java.time.LocalDate;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Spring Data JPA repository for the AddressLine entity.
 */
@Repository
public interface AddressLineRepository extends JpaRepository<AddressLine, Long>, JpaSpecificationExecutor<AddressLine> {

    @Query(
        value = "SELECT adr1.* " +
        "FROM address_line adr1 " +
        "WHERE " +
        "adr1.nature = 'D' AND " +
        "adr1.address_line_id = ?1 AND " +
        "?2 >= adr1.effect_begin_date AND " +
        "( " +
        "   (adr1.effective_end_date IS NOT NULL AND ?2 < adr1.effective_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NOT NULL AND ?2 < adr1.effect_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NULL) " +
        ")",
        nativeQuery = true
    )
    Optional<AddressLine> findByIdentifiantAdressage(String identifiantAdressage, LocalDate dateObservation);

    Optional<AddressLine> findByInstanceID(Long instanceId);

    @EntityGraph(attributePaths = {"fkAddressLineSiren", "fkAddressLineSiret", "fkAddressLineRoutingCode", "fkAddressLinePlatform"})
    @Query("SELECT a FROM AddressLine a WHERE a.instanceID = :instanceId")
    Optional<AddressLine> findByInstanceIDWithRelations(@Param("instanceId") Long instanceId);

    @Query(value = "SELECT MAX(adr1.instance_id) " + "FROM address_line adr1", nativeQuery = true)
    Long getMaxInstanceId();

    @Query(
        "SELECT al.instanceID " +
            "FROM AddressLine al " +
            "LEFT JOIN al.fkAddressLineSiren siren " +
            "LEFT JOIN al.fkAddressLineSiret siret " +
            "LEFT JOIN al.fkAddressLineRoutingCode routingCode " +
            "WHERE " +
            "    (?1 IS NULL OR siren.siren = ?1) " +
            "    AND ((?2 IS NULL AND al.addressSuffix IS NULL) OR (?2 IS NOT NULL AND al.addressSuffix = ?2)) " +
            "    AND (?3 IS NULL OR siret.siret = ?3) " +
            "    AND (?4 IS NULL OR routingCode.routingCodeID = ?4) " +
            "    AND al.nature = 'D' " +
            "    AND ( " +
            "        ( " +
            "            al.effectiveEndDate IS NULL AND al.effectEndDate IS NULL " +
            "            AND ( " +
            "                ?5 >= al.effectBeginDate " +
            "                OR ?6 >= al.effectBeginDate " +
            "                OR (al.effectBeginDate BETWEEN ?5 AND ?6) " +
            "            ) " +
            "        ) " +
            "        OR " +
            "        ( " +
            "            ?5 BETWEEN al.effectBeginDate AND COALESCE(al.effectiveEndDate, al.effectEndDate) " +
            "            OR ?6 BETWEEN al.effectBeginDate AND COALESCE(al.effectiveEndDate, al.effectEndDate) " +
            "            OR al.effectBeginDate BETWEEN ?5 AND ?6 " +
            "        ) " +
            "    )"
    )
    List<Long> findMatchingInstanceIds(
        String siren,
        String suffixe,
        String siret,
        String routingCode,
        LocalDate startDate,
        LocalDate endDate,
        String matriculePlatform
    );


    Optional<AddressLine> findByAddressLineIDAndEffectBeginDate(String addressLineID, LocalDate effectBeginDate);

    List<AddressLine> findByFkAddressLineRoutingCodeInstanceID(Long instanceId);

    List<AddressLine> findByFkAddressLinePlatformInstanceID(Long instanceId);

    List<AddressLine> findByFkAddressLineSirenInstanceID(Long instanceId);

    List<AddressLine> findByFkAddressLineSiretInstanceID(Long instanceId);

    /**
     * Finds an {@link AddressLine} by the provided criteria including Siren, effect begin date, Siret, routing identifier,
     * and address suffix. The method applies different conditions based on the non-null values of the parameters.
     *
     * @param siren The Siren number associated with the address line.
     * @param dateDebutEffet The effect begin date of the address line.
     * @param siret The Siret number associated with the address line (optional).
     * @param identifiantRoutage The routing code identifier associated with the address line (optional).
     * @param suffix The suffix of the address line (optional).
     * @return The {@link Optional<AddressLine>} matching the criteria, or null if no matching address line is found.
     */
    @Query(
        "SELECT a FROM AddressLine a " +
        "LEFT JOIN a.fkAddressLineSiren s " +
        "LEFT JOIN a.fkAddressLineSiret si " +
        "LEFT JOIN a.fkAddressLineRoutingCode r " +
        "WHERE (" +
        "   (a.fkAddressLineSiren IS NOT NULL AND a.fkAddressLineSiret IS NULL AND a.fkAddressLineRoutingCode IS NULL AND :suffix IS NULL AND :siren IS NOT NULL AND s.siren = :siren) " +
        "   OR (a.fkAddressLineSiren IS NOT NULL AND a.fkAddressLineSiret IS NULL AND a.fkAddressLineRoutingCode IS NULL AND :suffix IS NOT NULL AND :siren IS NOT NULL AND s.siren = :siren AND a.addressSuffix = :suffix) " +
        "   OR (a.fkAddressLineSiren IS NULL AND a.fkAddressLineSiret IS NOT NULL AND a.fkAddressLineRoutingCode IS NULL AND :suffix IS NULL AND :siret IS NOT NULL AND si.siret = :siret) " +
        "   OR (a.fkAddressLineSiren IS NULL AND a.fkAddressLineSiret IS NULL AND a.fkAddressLineRoutingCode IS NOT NULL AND :suffix IS NULL AND :identifiantRoutage IS NOT NULL AND r.routingCodeID = :identifiantRoutage) " +
        ") " +
        "AND a.nature = 'D' " +
        "AND a.effectBeginDate = :dateDebutEffet"
    )
    Optional<AddressLine> findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
        @Param("siren") String siren,
        @Param("dateDebutEffet") LocalDate dateDebutEffet,
        @Param("siret") String siret,
        @Param("identifiantRoutage") String identifiantRoutage,
        @Param("suffix") String suffix
    );

    @Query("SELECT MIN(a.effectBeginDate) FROM AddressLine a WHERE a.fkAddressLineSiren = :siren")
    LocalDate findMinByFkAddressLineSiren(@Param("siren") Siren siren);

    @Query("SELECT MIN(a.effectBeginDate) FROM AddressLine a WHERE a.fkAddressLineSiret.instanceID IN :siretIds")
    LocalDate findMinByFkAddressLineSiretIn(@Param("siretIds") List<Long> siretIds);

    @Query("SELECT MIN(a.effectBeginDate) FROM AddressLine a WHERE a.fkAddressLineRoutingCode.instanceID IN :routingCodeIds")
    LocalDate findMinByFkAddressLineRoutingCodeIn(@Param("routingCodeIds") List<Long> routingCodeIds);

    @Modifying
    @Transactional
    @Query("UPDATE AddressLine a SET a.effectEndDate = :endDate, a.lastModificationDate = CURRENT_TIMESTAMP WHERE a.instanceID = :instanceId")
    int updateEffectEndDate(@Param("instanceId") Long instanceId, @Param("endDate") LocalDate endDate);

    @Modifying
    @Transactional
    @Query("UPDATE AddressLine a SET a.effectiveEndDate = :effectiveEndDate, a.lastModificationDate = CURRENT_TIMESTAMP WHERE a.instanceID = :instanceId")
    int updateEffectiveEndDate(@Param("instanceId") Long instanceId, @Param("effectiveEndDate") LocalDate effectiveEndDate);

}
