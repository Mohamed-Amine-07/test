package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AddressLine entity.
 */
@Repository
public interface AddressLineRepository extends JpaRepository<AddressLine, Long>, JpaSpecificationExecutor<AddressLine> {
    @Query(
        value = "SELECT adr1.instance_id " +
        "FROM address_line adr1 " +
        "WHERE " +
        "adr1.nature = 'D' AND " +
        "( (true = ?1 ) OR ( (true = ?2) AND ( adr1.address_suffix = ?3)) OR ( (false = ?2) AND (upper(adr1.address_suffix) LIKE upper(?3) ) ) ) AND " +
        "CURRENT_DATE >= adr1.effect_begin_date AND " +
        "( " +
        "   (adr1.effective_end_date IS NOT NULL AND CURRENT_DATE < adr1.effective_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NOT NULL AND CURRENT_DATE < adr1.effect_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NULL) " +
        ") " +
        "ORDER BY adr1.instance_id LIMIT ?4 OFFSET ?5",
        nativeQuery = true
    )
    List<Long> findAllIdByJustFields(
        boolean emptySuffixeAdressage,
        boolean suffixeAdressageOperator,
        String suffixeAdressage,
        Long limite,
        Long ignorer
    );

    @Query(
        value = "SELECT count(adr1.instance_id) " +
        "FROM address_line adr1 " +
        "WHERE " +
        "adr1.nature = 'D' AND " +
        "( (true = ?1 ) OR ( (true = ?2) AND ( adr1.address_suffix = ?3)) OR ( (false = ?2) AND (upper(adr1.address_suffix) LIKE upper(?3) ) ) ) AND " +
        "CURRENT_DATE >= adr1.effect_begin_date AND " +
        "( " +
        "   (adr1.effective_end_date IS NOT NULL AND CURRENT_DATE < adr1.effective_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NOT NULL AND CURRENT_DATE < adr1.effect_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NULL) " +
        ")",
        nativeQuery = true
    )
    Long findAllIdByJustFieldsCount(boolean emptySuffixeAdressage, boolean suffixeAdressageOperator, String suffixeAdressage);

    @Query(
        value = "SELECT adr1.instance_id " +
        "FROM address_line adr1 " +
        "LEFT JOIN siren sn1 ON sn1.instance_id = adr1.fk_address_line_siren_instance_id " +
        "LEFT JOIN platform pl ON pl.instance_id = adr1.fk_address_line_platform_instance_id " +
        "LEFT JOIN siret st1 ON st1.instance_id = adr1.fk_address_line_siret_instance_id " +
        "LEFT JOIN siren sn2 ON sn2.instance_id = st1.fk_siret_siren_instance_id " +
        "LEFT JOIN routing_code rt ON rt.instance_id = adr1.fk_address_line_routing_code_instance_id " +
        "LEFT JOIN siret st2 ON st2.instance_id = rt.fk_routing_code_siret_instance_id " +
        "LEFT JOIN siren sn3 ON sn3.instance_id = st2.fk_siret_siren_instance_id " +
        "WHERE " +
        "adr1.nature = 'D' AND " +
        "( (true = ?1 ) OR ( (true = ?2) AND ( adr1.address_suffix = ?3)) OR ( (false = ?2) AND (upper(adr1.address_suffix) LIKE upper(?3) ) ) ) " +
        "AND " +
        "( (true = ?4 ) OR ( (true = ?5) AND (pl.platform_type = ?6)) OR ( (false = ?5) AND ( upper(pl.platform_type) LIKE upper(?6) ) ) ) " +
        "AND " +
        "( (true = ?7 ) OR ( (true = ?8) AND (pl.platform_id = ?9)) OR ( (false = ?8) AND ( upper(pl.platform_id) LIKE upper(?9) ) ) ) " +
        "AND " +
        "( (true = ?10 ) OR ( (true = ?11) AND (pl.platform_company_name = ?12)) OR ( (false = ?11) AND ( upper(pl.platform_company_name) LIKE upper(?12) ) ) ) " +
        "AND " +
        "( (true = ?13 ) OR ( (true = ?14) AND (pl.platform_commercial_name = ?15)) OR ( (false = ?14) AND ( upper(pl.platform_commercial_name) LIKE upper(?15) ) ) ) " +
        "AND " +
        "( (true = ?16 ) OR ( (true = ?17) AND (rt.routing_code_label = ?18)) OR ( (false = ?17) AND ( upper(rt.routing_code_label) LIKE upper(?18) ) ) ) " +
        "AND " +
        "( (true = ?19 ) OR ( (true = ?20) AND (rt.routing_code_id = ?21)) OR ( (false = ?20) AND ( upper(rt.routing_code_id) LIKE upper(?21) ) ) ) " +
        "AND " +
        "( " +
        "( (true = ?22 ) OR ( (true = ?23) AND (rt.address_line_1 = ?24)) OR ( (false = ?23) AND ( upper(rt.address_line_1) LIKE upper(?24) ) ) ) " +
        "OR " +
        "( (true = ?22 ) OR ( (true = ?23) AND (rt.address_line_2 = ?24)) OR ( (false = ?23) AND ( upper(rt.address_line_2) LIKE upper(?24) ) ) ) " +
        "OR " +
        "( (true = ?22 ) OR ( (true = ?23) AND (rt.address_line_3 = ?24)) OR ( (false = ?23) AND ( upper(rt.address_line_3) LIKE upper(?24) ) ) ) " +
        ") " +
        "AND " +
        "( (true = ?25 ) OR ( (true = ?26) AND (rt.address_postal_code = ?27)) OR ( (false = ?26) AND ( upper(rt.address_postal_code) LIKE upper(?27) ) ) ) " +
        "AND " +
        "( (true = ?28 ) OR ( (true = ?29) AND (rt.address_city = ?30)) OR ( (false = ?29) AND ( upper(rt.address_city) LIKE upper(?30) ) ) ) " +
        "AND " +
        "( (true = ?31 ) OR ( (true = ?32) AND (rt.address_country_code = ?33)) OR ( (false = ?32) AND ( upper(rt.address_country_code) LIKE upper(?33) ) ) ) " +
        "AND " +
        "( " +
        "( (true = ?34 ) OR ( (true = ?35) AND (st1.siret = ?36)) OR ( (false = ?35) AND ( upper(st1.siret) LIKE upper(?36) ) ) ) " +
        "OR " +
        "( (true = ?34 ) OR ( (true = ?35) AND (st2.siret = ?36)) OR ( (false = ?35) AND ( upper(st2.siret) LIKE upper(?36) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?37 ) OR ( (true = ?38) AND (st1.denomination = ?39)) OR ( (false = ?38) AND ( upper(st1.denomination) LIKE upper(?39) ) ) ) " +
        "OR " +
        "( (true = ?37 ) OR ( (true = ?38) AND (st2.denomination = ?39)) OR ( (false = ?38) AND ( upper(st2.denomination) LIKE upper(?39) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( " +
        "( " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st1.address_line_1 = ?42)) OR ( (false = ?41) AND ( upper(st1.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st1.address_line_2 = ?42)) OR ( (false = ?41) AND ( upper(st1.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st1.address_line_3 = ?42)) OR ( (false = ?41) AND ( upper(st1.address_line_1) LIKE upper(?42) ) ) ) " +
        ") " +
        ") " +
        "OR " +
        "( " +
        "( " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st2.address_line_1 = ?42)) OR ( (false = ?41) AND ( upper(st2.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st2.address_line_2 = ?42)) OR ( (false = ?41) AND ( upper(st2.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st2.address_line_3 = ?42)) OR ( (false = ?41) AND ( upper(st2.address_line_1) LIKE upper(?42) ) ) ) " +
        ") " +
        ") " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?43 ) OR ( (true = ?44) AND (st1.address_postal_code = ?45)) OR ( (false = ?44) AND ( upper(st1.address_postal_code) LIKE upper(?45) ) ) ) " +
        "OR " +
        "( (true = ?43 ) OR ( (true = ?44) AND (st2.address_postal_code = ?45)) OR ( (false = ?44) AND ( upper(st2.address_postal_code) LIKE upper(?45) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?46 ) OR ( (true = ?47) AND (st1.address_city = ?48)) OR ( (false = ?47) AND ( upper(st1.address_city) LIKE upper(?48) ) ) ) " +
        "OR " +
        "( (true = ?46 ) OR ( (true = ?47) AND (st2.address_city = ?48)) OR ( (false = ?47) AND ( upper(st2.address_city) LIKE upper(?48) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?49 ) OR ( (true = ?50) AND (st1.address_country_code = ?51)) OR ( (false = ?50) AND ( upper(st1.address_country_code) LIKE upper(?51) ) ) ) " +
        "OR " +
        "( (true = ?49 ) OR ( (true = ?50) AND (st2.address_country_code = ?51)) OR ( (false = ?50) AND ( upper(st2.address_country_code) LIKE upper(?51) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?52 ) OR ( (true = ?53) AND (sn1.siren = ?54)) OR ( (false = ?53) AND ( upper(sn1.siren) LIKE upper(?54) ) ) ) " +
        "OR " +
        "( (true = ?52 ) OR ( (true = ?53) AND (sn2.siren = ?54)) OR ( (false = ?53) AND ( upper(sn2.siren) LIKE upper(?54) ) ) ) " +
        "OR " +
        "( (true = ?52 ) OR ( (true = ?53) AND (sn3.siren = ?54)) OR ( (false = ?53) AND ( upper(sn3.siren) LIKE upper(?54) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?55 ) OR ( (true = ?56) AND (sn1.entity_type = ?57)) OR ( (false = ?56) AND ( upper(sn1.entity_type) LIKE upper(?57) ) ) ) " +
        "OR " +
        "( (true = ?55 ) OR ( (true = ?56) AND (sn2.entity_type = ?57)) OR ( (false = ?56) AND ( upper(sn2.entity_type) LIKE upper(?57) ) ) ) " +
        "OR " +
        "( (true = ?55 ) OR ( (true = ?56) AND (sn3.entity_type = ?57)) OR ( (false = ?56) AND ( upper(sn3.entity_type) LIKE upper(?57) ) ) ) " +
        ") " +
        "AND " +
        "CURRENT_DATE >= adr1.effect_begin_date AND " +
        "( " +
        "   (adr1.effective_end_date IS NOT NULL AND CURRENT_DATE < adr1.effective_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NOT NULL AND CURRENT_DATE < adr1.effect_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NULL) " +
        ")",
        nativeQuery = true
    )
    List<Long> findAllIdsByAllFilters(
        boolean suffixeAdressageEmpty,
        boolean suffixeAdressageOperatorStrict,
        String suffixeAdressageValue,
        boolean typePlateformeEmpty,
        boolean typePlateformeOperatorStrict,
        String typePlateformeValue,
        boolean matriculePlateformeEmpty,
        boolean matriculePlateformeOperatorStrict,
        String matriculePlateformeValue,
        boolean raisonSocialeEmpty,
        boolean raisonSocialeOperatorStrict,
        String raisonSocialeValue,
        boolean nomCommercialEmpty,
        boolean nomCommercialOperatorStrict,
        String nomCommercialValue,
        boolean codeRoutageLibelleEmpty,
        boolean codeRoutageLibelleOperatorStrict,
        String codeRoutageLibelleValue,
        boolean codeRoutageIdentEmpty,
        boolean codeRoutageIdentOperatorStrict,
        String codeRoutageIdentValue,
        boolean codeRoutageAdrEmpty,
        boolean codeRoutageAdrOperatorStrict,
        String codeRoutageAdrValue,
        boolean codeRoutagePostCodeEmpty,
        boolean codeRoutagePostCodeOperatorStrict,
        String codeRoutagePostCodeValue,
        boolean codeRoutageLocaliteEmpty,
        boolean codeRoutageLocaliteOperatorStrict,
        String codeRoutageLocaliteValue,
        boolean codeRoutageCodePaysEmpty,
        boolean codeRoutageCodePaysOperatorStrict,
        String codeRoutageCodePaysValue,
        boolean etablissementSiretEmpty,
        boolean etablissementSiretOperatorStrict,
        String etablissementSiretValue,
        boolean etablissementDenomEmpty,
        boolean etablissementDenomOperatorStrict,
        String etablissementDenomValue,
        boolean etablissementAdrEmpty,
        boolean etablissementAdrOperatorStrict,
        String etablissementAdrValue,
        boolean etablissementPostCodeEmpty,
        boolean etablissementPostCodeOperatorStrict,
        String etablissementPostCodeValue,
        boolean etablissementLocaliteEmpty,
        boolean etablissementLocaliteOperatorStrict,
        String etablissementLocaliteValue,
        boolean etablissementCodePaysEmpty,
        boolean etablissementCodePaysOperatorStrict,
        String etablissementCodePaysValue,
        boolean uniteLegaleSirenEmpty,
        boolean uniteLegaleSirenOperatorStrict,
        String uniteLegaleSirenValue,
        boolean uniteLegaleTypeEntiteEmpty,
        boolean uniteLegaleTypeEntiteOperatorStrict,
        String uniteLegaleTypeEntiteValue,
        Pageable pageable
    );

    @Query(
        value = "SELECT count(adr1.instance_id) " +
        "FROM address_line adr1 " +
        "LEFT JOIN siren sn1 ON sn1.instance_id = adr1.fk_address_line_siren_instance_id " +
        "LEFT JOIN platform pl ON pl.instance_id = adr1.fk_address_line_platform_instance_id " +
        "LEFT JOIN siret st1 ON st1.instance_id = adr1.fk_address_line_siret_instance_id " +
        "LEFT JOIN siren sn2 ON sn2.instance_id = st1.fk_siret_siren_instance_id " +
        "LEFT JOIN routing_code rt ON rt.instance_id = adr1.fk_address_line_routing_code_instance_id " +
        "LEFT JOIN siret st2 ON st2.instance_id = rt.fk_routing_code_siret_instance_id " +
        "LEFT JOIN siren sn3 ON sn3.instance_id = st2.fk_siret_siren_instance_id " +
        "WHERE " +
        "adr1.nature = 'D' AND " +
        "( (true = ?1 ) OR ( (true = ?2) AND ( adr1.address_suffix = ?3)) OR ( (false = ?2) AND (upper(adr1.address_suffix) LIKE upper(?3) ) ) ) " +
        "AND " +
        "( (true = ?4 ) OR ( (true = ?5) AND (pl.platform_type = ?6)) OR ( (false = ?5) AND ( upper(pl.platform_type) LIKE upper(?6) ) ) ) " +
        "AND " +
        "( (true = ?7 ) OR ( (true = ?8) AND (pl.platform_id = ?9)) OR ( (false = ?8) AND ( upper(pl.platform_id) LIKE upper(?9) ) ) ) " +
        "AND " +
        "( (true = ?10 ) OR ( (true = ?11) AND (pl.platform_company_name = ?12)) OR ( (false = ?11) AND ( upper(pl.platform_company_name) LIKE upper(?12) ) ) ) " +
        "AND " +
        "( (true = ?13 ) OR ( (true = ?14) AND (pl.platform_commercial_name = ?15)) OR ( (false = ?14) AND ( upper(pl.platform_commercial_name) LIKE upper(?15) ) ) ) " +
        "AND " +
        "( (true = ?16 ) OR ( (true = ?17) AND (rt.routing_code_label = ?18)) OR ( (false = ?17) AND ( upper(rt.routing_code_label) LIKE upper(?18) ) ) ) " +
        "AND " +
        "( (true = ?19 ) OR ( (true = ?20) AND (rt.routing_code_id = ?21)) OR ( (false = ?20) AND ( upper(rt.routing_code_id) LIKE upper(?21) ) ) ) " +
        "AND " +
        "( " +
        "( (true = ?22 ) OR ( (true = ?23) AND (rt.address_line_1 = ?24)) OR ( (false = ?23) AND ( upper(rt.address_line_1) LIKE upper(?24) ) ) ) " +
        "OR " +
        "( (true = ?22 ) OR ( (true = ?23) AND (rt.address_line_2 = ?24)) OR ( (false = ?23) AND ( upper(rt.address_line_2) LIKE upper(?24) ) ) ) " +
        "OR " +
        "( (true = ?22 ) OR ( (true = ?23) AND (rt.address_line_3 = ?24)) OR ( (false = ?23) AND ( upper(rt.address_line_3) LIKE upper(?24) ) ) ) " +
        ") " +
        "AND " +
        "( (true = ?25 ) OR ( (true = ?26) AND (rt.address_postal_code = ?27)) OR ( (false = ?26) AND ( upper(rt.address_postal_code) LIKE upper(?27) ) ) ) " +
        "AND " +
        "( (true = ?28 ) OR ( (true = ?29) AND (rt.address_city = ?30)) OR ( (false = ?29) AND ( upper(rt.address_city) LIKE upper(?30) ) ) ) " +
        "AND " +
        "( (true = ?31 ) OR ( (true = ?32) AND (rt.address_country_code = ?33)) OR ( (false = ?32) AND ( upper(rt.address_country_code) LIKE upper(?33) ) ) ) " +
        "AND " +
        "( " +
        "( (true = ?34 ) OR ( (true = ?35) AND (st1.siret = ?36)) OR ( (false = ?35) AND ( upper(st1.siret) LIKE upper(?36) ) ) ) " +
        "OR " +
        "( (true = ?34 ) OR ( (true = ?35) AND (st2.siret = ?36)) OR ( (false = ?35) AND ( upper(st2.siret) LIKE upper(?36) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?37 ) OR ( (true = ?38) AND (st1.denomination = ?39)) OR ( (false = ?38) AND ( upper(st1.denomination) LIKE upper(?39) ) ) ) " +
        "OR " +
        "( (true = ?37 ) OR ( (true = ?38) AND (st2.denomination = ?39)) OR ( (false = ?38) AND ( upper(st2.denomination) LIKE upper(?39) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( " +
        "( " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st1.address_line_1 = ?42)) OR ( (false = ?41) AND ( upper(st1.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st1.address_line_2 = ?42)) OR ( (false = ?41) AND ( upper(st1.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st1.address_line_3 = ?42)) OR ( (false = ?41) AND ( upper(st1.address_line_1) LIKE upper(?42) ) ) ) " +
        ") " +
        ") " +
        "OR " +
        "( " +
        "( " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st2.address_line_1 = ?42)) OR ( (false = ?41) AND ( upper(st2.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st2.address_line_2 = ?42)) OR ( (false = ?41) AND ( upper(st2.address_line_1) LIKE upper(?42) ) ) ) " +
        "OR " +
        "( (true = ?40 ) OR ( (true = ?41) AND (st2.address_line_3 = ?42)) OR ( (false = ?41) AND ( upper(st2.address_line_1) LIKE upper(?42) ) ) ) " +
        ") " +
        ") " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?43 ) OR ( (true = ?44) AND (st1.address_postal_code = ?45)) OR ( (false = ?44) AND ( upper(st1.address_postal_code) LIKE upper(?45) ) ) ) " +
        "OR " +
        "( (true = ?43 ) OR ( (true = ?44) AND (st2.address_postal_code = ?45)) OR ( (false = ?44) AND ( upper(st2.address_postal_code) LIKE upper(?45) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?46 ) OR ( (true = ?47) AND (st1.address_city = ?48)) OR ( (false = ?47) AND ( upper(st1.address_city) LIKE upper(?48) ) ) ) " +
        "OR " +
        "( (true = ?46 ) OR ( (true = ?47) AND (st2.address_city = ?48)) OR ( (false = ?47) AND ( upper(st2.address_city) LIKE upper(?48) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?49 ) OR ( (true = ?50) AND (st1.address_country_code = ?51)) OR ( (false = ?50) AND ( upper(st1.address_country_code) LIKE upper(?51) ) ) ) " +
        "OR " +
        "( (true = ?49 ) OR ( (true = ?50) AND (st2.address_country_code = ?51)) OR ( (false = ?50) AND ( upper(st2.address_country_code) LIKE upper(?51) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?52 ) OR ( (true = ?53) AND (sn1.siren = ?54)) OR ( (false = ?53) AND ( upper(sn1.siren) LIKE upper(?54) ) ) ) " +
        "OR " +
        "( (true = ?52 ) OR ( (true = ?53) AND (sn2.siren = ?54)) OR ( (false = ?53) AND ( upper(sn2.siren) LIKE upper(?54) ) ) ) " +
        "OR " +
        "( (true = ?52 ) OR ( (true = ?53) AND (sn3.siren = ?54)) OR ( (false = ?53) AND ( upper(sn3.siren) LIKE upper(?54) ) ) ) " +
        ") " +
        "AND " +
        "( " +
        "( (true = ?55 ) OR ( (true = ?56) AND (sn1.entity_type = ?57)) OR ( (false = ?56) AND ( upper(sn1.entity_type) LIKE upper(?57) ) ) ) " +
        "OR " +
        "( (true = ?55 ) OR ( (true = ?56) AND (sn2.entity_type = ?57)) OR ( (false = ?56) AND ( upper(sn2.entity_type) LIKE upper(?57) ) ) ) " +
        "OR " +
        "( (true = ?55 ) OR ( (true = ?56) AND (sn3.entity_type = ?57)) OR ( (false = ?56) AND ( upper(sn3.entity_type) LIKE upper(?57) ) ) ) " +
        ") " +
        "AND " +
        "CURRENT_DATE >= adr1.effect_begin_date AND " +
        "( " +
        "   (adr1.effective_end_date IS NOT NULL AND CURRENT_DATE < adr1.effective_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NOT NULL AND CURRENT_DATE < adr1.effect_end_date) OR " +
        "   (adr1.effective_end_date IS NULL AND adr1.effect_end_date IS NULL) " +
        ")",
        nativeQuery = true
    )
    Long findAllIdsByAllFiltersCount(
        boolean suffixeAdressageEmpty,
        boolean suffixeAdressageOperatorStrict,
        String suffixeAdressageValue,
        boolean typePlateformeEmpty,
        boolean typePlateformeOperatorStrict,
        String typePlateformeValue,
        boolean matriculePlateformeEmpty,
        boolean matriculePlateformeOperatorStrict,
        String matriculePlateformeValue,
        boolean raisonSocialeEmpty,
        boolean raisonSocialeOperatorStrict,
        String raisonSocialeValue,
        boolean nomCommercialEmpty,
        boolean nomCommercialOperatorStrict,
        String nomCommercialValue,
        boolean codeRoutageLibelleEmpty,
        boolean codeRoutageLibelleOperatorStrict,
        String codeRoutageLibelleValue,
        boolean codeRoutageIdentEmpty,
        boolean codeRoutageIdentOperatorStrict,
        String codeRoutageIdentValue,
        boolean codeRoutageAdrEmpty,
        boolean codeRoutageAdrOperatorStrict,
        String codeRoutageAdrValue,
        boolean codeRoutagePostCodeEmpty,
        boolean codeRoutagePostCodeOperatorStrict,
        String codeRoutagePostCodeValue,
        boolean codeRoutageLocaliteEmpty,
        boolean codeRoutageLocaliteOperatorStrict,
        String codeRoutageLocaliteValue,
        boolean codeRoutageCodePaysEmpty,
        boolean codeRoutageCodePaysOperatorStrict,
        String codeRoutageCodePaysValue,
        boolean etablissementSiretEmpty,
        boolean etablissementSiretOperatorStrict,
        String etablissementSiretValue,
        boolean etablissementDenomEmpty,
        boolean etablissementDenomOperatorStrict,
        String etablissementDenomValue,
        boolean etablissementAdrEmpty,
        boolean etablissementAdrOperatorStrict,
        String etablissementAdrValue,
        boolean etablissementPostCodeEmpty,
        boolean etablissementPostCodeOperatorStrict,
        String etablissementPostCodeValue,
        boolean etablissementLocaliteEmpty,
        boolean etablissementLocaliteOperatorStrict,
        String etablissementLocaliteValue,
        boolean etablissementCodePaysEmpty,
        boolean etablissementCodePaysOperatorStrict,
        String etablissementCodePaysValue,
        boolean uniteLegaleSirenEmpty,
        boolean uniteLegaleSirenOperatorStrict,
        String uniteLegaleSirenValue,
        boolean uniteLegaleTypeEntiteEmpty,
        boolean uniteLegaleTypeEntiteOperatorStrict,
        String uniteLegaleTypeEntiteValue
    );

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

    @Query(value = "SELECT MAX(adr1.instance_id) " + "FROM address_line adr1", nativeQuery = true)
    Long getMaxInstanceId();

    @Query(
        "SELECT al.instanceID " +
        "FROM AddressLine al " +
        "LEFT JOIN al.fkAddressLineSiren siren " +
        "LEFT JOIN al.fkAddressLineSiret siret " +
        "LEFT JOIN al.fkAddressLineRoutingCode routingCode " +
        "WHERE (?1 IS NULL OR siren.siren = ?1) " +
        "AND al.fkAddressLinePlatform.platformMatricule = ?7 " +
        "AND (( ?2 IS NULL AND al.addressSuffix IS NULL ) OR ( ?2 IS NOT NULL AND al.addressSuffix = ?2 ))" +
        "AND (?3 IS NULL OR siret.siret = ?3) " +
        "AND (?4 IS NULL OR routingCode.routingCodeID = ?4) " +
        "AND al.nature = 'D' " +
        "AND (" +
        "   ?5 >= al.effectBeginDate AND " +
        "   (" +
        "       (al.effectiveEndDate IS NOT NULL AND ?6 <= al.effectiveEndDate) OR " +
        "       (al.effectiveEndDate IS NULL AND al.effectEndDate IS NOT NULL AND ?6 <= al.effectEndDate) OR " +
        "       (al.effectiveEndDate IS NULL AND al.effectEndDate IS NULL) " +
        "   )" +
        ")"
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
}
