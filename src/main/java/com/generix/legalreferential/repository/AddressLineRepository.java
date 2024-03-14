package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import feign.Param;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AddressLine entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AddressLineRepository extends JpaRepository<AddressLine, Long>, JpaSpecificationExecutor<AddressLine> {
    @Query(
        value = "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "WHERE " +
        "( (true = ?2) OR ( ( (true = ?3) AND (r.routing_code = ?1) )  OR ( (false = ?3) AND (upper(r.routing_code) LIKE upper(?1) ) )  ) ) " +
        "AND ( (true = ?5) OR ( upper(r.label) = upper(?4)) ) " +
        "ORDER BY adr.id LIMIT ?6 OFFSET ?7",
        nativeQuery = true
    )
    List<Long> findAllByCriteriaRoutingCode(
        String codeRoutageDestinataire,
        boolean codeRoutageDestinataireEmpty,
        boolean stricteRoutingCode,
        String libelleCodeRoutageDestinataire,
        boolean libelleCodeRoutageDestinataireEmpty,
        int limit,
        long offset
    );

    @Query(
        value = "SELECT COUNT(adr.id) " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "WHERE " +
        "( (true = ?2) OR ( ( (true = ?3) AND (r.routing_code = ?1) )  OR ( (false = ?3) AND (upper(r.routing_code) LIKE upper(?1) ) )  ) ) " +
        "AND ( (true = ?5) OR ( upper(r.label) = upper(?4)) ) ",
        nativeQuery = true
    )
    Long findAllByCriteriaRoutingCodeCount(
        String codeRoutageDestinataire,
        boolean codeRoutageDestinataireEmpty,
        boolean stricteRoutingCode,
        String libelleCodeRoutageDestinataire,
        boolean libelleCodeRoutageDestinataireEmpty
    );

    @Query(
        value = "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id  " +
        "WHERE " +
        "( (true = ?2) OR ( ( (true = ?3) AND (r.routing_code = ?1) )  OR ( (false = ?3) AND (upper(r.routing_code) LIKE upper(?1) ) )  ) ) " +
        "AND ( (true = ?5) OR ( upper(r.label) = upper(?4)) ) " +
        "AND ( (true = ?7) OR ( st2.siret_num = ?6 ) ) " +
        "AND ( (true = ?9) OR ( (upper(st2.address_ligne_1) LIKE upper(?8)) OR (upper(st2.address_ligne_2) LIKE upper(?8)) OR (upper(st2.address_ligne_3) LIKE upper(?8)) ) ) " +
        "AND ( (true = ?11) OR ( upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?10)) ) " +
        "AND ( (true = ?13) OR ( upper(st2.town) LIKE upper(?12)) ) " +
        "AND ( (true = ?15) OR ( upper(st2.country) LIKE upper(?14)) ) " +
        "AND ( (true = ?17) OR ( sr3.siren_num = ?16) ) " +
        "AND ( (true = ?19) OR ( upper(sr3.company_name) LIKE upper(?18) ) ) " +
        "AND ( (true = ?21) OR ( upper(sr3.entity_type) = upper(?20)) ) " +
        "ORDER BY adr.id LIMIT ?22 OFFSET ?23",
        nativeQuery = true
    )
    List<Long> findAllByCriteriaRoutingCodeAndOther(
        String codeRoutageDestinataire,
        boolean codeRoutageDestinataireEmpty,
        boolean stricteRoutingCode,
        String libelleCodeRoutageDestinataire,
        boolean libelleCodeRoutageDestinataireEmpty,
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty,
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty,
        int limit,
        long offset
    );

    @Query(
        value = "SELECT COUNT(adr.id) " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id  " +
        "WHERE " +
        "( (true = ?2) OR ( ( (true = ?3) AND (r.routing_code = ?1) )  OR ( (false = ?3) AND (upper(r.routing_code) LIKE upper(?1) ) )  ) ) " +
        "AND ( (true = ?5) OR ( upper(r.label) = upper(?4)) ) " +
        "AND ( (true = ?7) OR ( st2.siret_num = ?6 ) ) " +
        "AND ( (true = ?9) OR ( (upper(st2.address_ligne_1) LIKE upper(?8)) OR (upper(st2.address_ligne_2) LIKE upper(?8)) OR (upper(st2.address_ligne_3) LIKE upper(?8)) ) ) " +
        "AND ( (true = ?11) OR ( upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?10)) ) " +
        "AND ( (true = ?13) OR ( upper(st2.town) LIKE upper(?12)) ) " +
        "AND ( (true = ?15) OR ( upper(st2.country) LIKE upper(?14)) ) " +
        "AND ( (true = ?17) OR ( sr3.siren_num = ?16) ) " +
        "AND ( (true = ?19) OR ( upper(sr3.company_name) LIKE upper(?18) ) ) " +
        "AND ( (true = ?21) OR ( upper(sr3.entity_type) = upper(?20)) ) ",
        nativeQuery = true
    )
    Long findAllByCriteriaRoutingCodeAndOtherCount(
        String codeRoutageDestinataire,
        boolean codeRoutageDestinataireEmpty,
        boolean stricteRoutingCode,
        String libelleCodeRoutageDestinataire,
        boolean libelleCodeRoutageDestinataireEmpty,
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty,
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty
    );

    @Query(
        value = "SELECT res.id FROM " +
        "( " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "WHERE " +
        "( (true = ?2) OR  (st1.siret_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_1) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_2) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_3) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st1.postal_code as varchar(255))) LIKE upper(?5) ) ) " +
        "AND ( (true = ?8) OR ( upper(st1.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st1.country) LIKE upper(?9)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "WHERE " +
        "( (true = ?2) OR ( st2.siret_num = ?1 ) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_1) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_2) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_3) LIKE upper(?3)) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?5)) ) " +
        "AND ( (true = ?8) OR ( upper(st2.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st2.country) LIKE upper(?9)) ) " +
        ") AS res ORDER BY res.id LIMIT ?11 OFFSET ?12",
        nativeQuery = true
    )
    List<Long> findAllByCriteriaSiret(
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty,
        int limit,
        long offset
    );

    @Query(
        value = "SELECT COUNT(res.id) FROM " +
        "( " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "WHERE " +
        "( (true = ?2) OR  (st1.siret_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_1) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_2) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_3) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st1.postal_code as varchar(255))) LIKE upper(?5) ) ) " +
        "AND ( (true = ?8) OR ( upper(st1.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st1.country) LIKE upper(?9)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "WHERE " +
        "( (true = ?2) OR ( st2.siret_num = ?1 ) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_1) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_2) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_3) LIKE upper(?3)) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?5)) ) " +
        "AND ( (true = ?8) OR ( upper(st2.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st2.country) LIKE upper(?9)) ) " +
        ") AS res ",
        nativeQuery = true
    )
    Long findAllByCriteriaSiretCount(
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty
    );

    @Query(
        value = "SELECT res.id FROM " +
        "( " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "LEFT JOIN siren sr2 ON st1.fk_siret_siren_id = sr2.id " +
        "WHERE " +
        "( (true = ?2) OR  (st1.siret_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_1) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_2) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_3) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st1.postal_code as varchar(255))) LIKE upper(?5) ) ) " +
        "AND ( (true = ?8) OR ( upper(st1.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st1.country) LIKE upper(?9)) ) " +
        "AND ( (true = ?12) OR ( sr2.siren_num = ?11) ) " +
        "AND ( (true = ?14) OR ( upper(sr2.company_name) LIKE upper(?13) ) ) " +
        "AND ( (true = ?16) OR ( upper(sr2.entity_type) = upper(?15)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id  " +
        "WHERE " +
        "( (true = ?2) OR ( st2.siret_num = ?1 ) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_1) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_2) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_3) LIKE upper(?3)) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?5)) ) " +
        "AND ( (true = ?8) OR ( upper(st2.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st2.country) LIKE upper(?9)) ) " +
        "AND ( (true = ?12) OR ( sr3.siren_num = ?11) ) " +
        "AND ( (true = ?14) OR ( upper(sr3.company_name) LIKE upper(?13) ) ) " +
        "AND ( (true = ?16) OR ( upper(sr3.entity_type) = upper(?15)) ) " +
        ") AS res ORDER BY res.id LIMIT ?17 OFFSET ?18",
        nativeQuery = true
    )
    List<Long> findAllByCriteriaSiretAndOther(
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty,
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty,
        int limit,
        long offset
    );

    @Query(
        value = "SELECT COUNT(res.id) FROM " +
        "( " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "LEFT JOIN siren sr2 ON st1.fk_siret_siren_id = sr2.id " +
        "WHERE " +
        "( (true = ?2) OR  (st1.siret_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_1) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_2) LIKE upper(?3) ) ) " +
        "AND ( (true = ?4) OR ( upper(st1.address_ligne_3) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st1.postal_code as varchar(255))) LIKE upper(?5) ) ) " +
        "AND ( (true = ?8) OR ( upper(st1.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st1.country) LIKE upper(?9)) ) " +
        "AND ( (true = ?12) OR ( sr2.siren_num = ?11) ) " +
        "AND ( (true = ?14) OR ( upper(sr2.company_name) LIKE upper(?13) ) ) " +
        "AND ( (true = ?16) OR ( upper(sr2.entity_type) = upper(?15)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id  " +
        "WHERE " +
        "( (true = ?2) OR ( st2.siret_num = ?1 ) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_1) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_2) LIKE upper(?3)) ) " +
        "AND ( (true = ?4) OR ( upper(st2.address_ligne_3) LIKE upper(?3)) ) " +
        "AND ( (true = ?6) OR ( upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?5)) ) " +
        "AND ( (true = ?8) OR ( upper(st2.town) LIKE upper(?7)) ) " +
        "AND ( (true = ?10) OR ( upper(st2.country) LIKE upper(?9)) ) " +
        "AND ( (true = ?12) OR ( sr3.siren_num = ?11) ) " +
        "AND ( (true = ?14) OR ( upper(sr3.company_name) LIKE upper(?13) ) ) " +
        "AND ( (true = ?16) OR ( upper(sr3.entity_type) = upper(?15)) ) " +
        ") AS res ",
        nativeQuery = true
    )
    Long findAllByCriteriaSiretAndOtherCount(
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty,
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty
    );

    @Query(
        value = "SELECT res.id FROM " +
        "( " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siren sr1 ON adr.fk_address_line_siren_id = sr1.id " +
        "WHERE " +
        "( (true = ?2) OR ( sr1.siren_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(sr1.company_name) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(sr1.entity_type) = upper(?5)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "LEFT JOIN siren sr2 ON st1.fk_siret_siren_id = sr2.id " +
        "WHERE " +
        "( (true = ?2) OR ( sr2.siren_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(sr2.company_name) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(sr2.entity_type) = upper(?5)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id  " +
        "WHERE " +
        "( (true = ?2) OR ( sr3.siren_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(sr3.company_name) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(sr3.entity_type) = upper(?5)) ) " +
        ") AS res ORDER BY res.id LIMIT ?7 OFFSET ?8",
        nativeQuery = true
    )
    List<Long> findAllByCriteriaOnlySiren(
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty,
        int limit,
        long offset
    );

    @Query(
        value = "SELECT COUNT(res.id) FROM " +
        "( " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siren sr1 ON adr.fk_address_line_siren_id = sr1.id " +
        "WHERE " +
        "( (true = ?2) OR ( sr1.siren_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(sr1.company_name) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(sr1.entity_type) = upper(?5)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "LEFT JOIN siren sr2 ON st1.fk_siret_siren_id = sr2.id " +
        "WHERE " +
        "( (true = ?2) OR ( sr2.siren_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(sr2.company_name) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(sr2.entity_type) = upper(?5)) ) " +
        "UNION " +
        "SELECT adr.id " +
        "FROM address_line adr " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id  " +
        "WHERE " +
        "( (true = ?2) OR ( sr3.siren_num = ?1) ) " +
        "AND ( (true = ?4) OR ( upper(sr3.company_name) LIKE upper(?3) ) ) " +
        "AND ( (true = ?6) OR ( upper(sr3.entity_type) = upper(?5)) ) " +
        ") AS res ",
        nativeQuery = true
    )
    Long findAllByCriteriaOnlySirenCount(
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty
    );

    Optional<AddressLine> findByAddressLineCode(String addressCode);

    @Query(value = "select adr.id FROM address_line adr WHERE adr.origin_insert = 'fake'", nativeQuery = true)
    List<Long> findAllFakeData();

    @Modifying
    @Query(value = "DELETE FROM AddressLine adr WHERE adr.id in ?1")
    void dropAllFakeData(List<Long> ids);


    @Query(value = "SELECT adr FROM AddressLine adr " +
        "ORDER BY adr.id")
    Slice<AddressLine> findAllAdresseLine(Pageable pageable);



}
