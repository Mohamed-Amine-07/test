package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.AddressLine;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AddressLine entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AddressLineRepository extends JpaRepository<AddressLine, Long>, JpaSpecificationExecutor<AddressLine> {
    @Query(
        value = "SELECT " +
        "adr.* FROM address_line adr " +
        "LEFT JOIN siren sr1 ON adr.fk_address_line_siren_id = sr1.id " +
        "LEFT JOIN siret st1 ON adr.fk_address_line_siret_id = st1.id " +
        "LEFT JOIN siren sr2 ON st1.fk_siret_siren_id = sr2.id " +
        "LEFT JOIN routing_code r ON adr.pk_routing_code_id = r.id " +
        "LEFT JOIN siret st2 ON r.fk_routing_code_siret_id = st2.id " +
        "LEFT JOIN siren sr3 ON st2.fk_siret_siren_id = sr3.id " +
        "WHERE " +
        "( (true = ?2) OR ( (sr1.siren_num = ?1) OR (sr2.siren_num = ?1) OR (sr3.siren_num = ?1) ) ) " +
        "AND ( (true = ?4) OR ( (upper(sr1.company_name) LIKE upper(?3)) OR (upper(sr2.company_name) LIKE upper(?3)) OR (upper(sr3.company_name) LIKE upper(?3)))) " +
        "AND ( (true = ?6) OR ( (upper(sr1.entity_type) = upper(?5)) OR (upper(sr2.entity_type) = upper(?5)) OR (upper(sr3.entity_type) = upper(?5)) ) ) " +
        "AND ( (true = ?8) OR ( (st1.siret_num = ?7) OR (st2.siret_num = ?7) ) ) " +
        "AND ( (true = ?10) OR ( ( (true = ?11) AND (r.routing_code = ?9) )  OR ( (false = ?11) AND (upper(r.routing_code) LIKE upper(?9) ) )  ) ) " +
        "AND ( (true = ?13) OR ( upper(r.label) = upper(?12)) ) " +
        "AND ( (true = ?15) OR ( (upper(st1.address_ligne_1) LIKE upper(?14)) OR (upper(st2.address_ligne_1) LIKE upper(?14)) ) ) " +
        "AND ( (true = ?15) OR ( (upper(st1.address_ligne_2) LIKE upper(?14)) OR (upper(st2.address_ligne_2) LIKE upper(?14)) ) ) " +
        "AND ( (true = ?15) OR ( (upper(st1.address_ligne_3) LIKE upper(?14)) OR (upper(st2.address_ligne_3) LIKE upper(?14)) ) ) " +
        "AND ( (true = ?17) OR ( (upper(CAST(st1.postal_code as varchar(255))) LIKE upper(?16)) OR (upper(CAST(st2.postal_code as varchar(255))) LIKE upper(?16)) ) ) " +
        "AND ( (true = ?19) OR ( (upper(st1.town) LIKE upper(?18)) OR (upper(st2.town) LIKE upper(?18)) ) ) " +
        "AND ( (true = ?21) OR ( (upper(st1.country) LIKE upper(?20)) OR (upper(st2.country) LIKE upper(?20)) ) ) ",
        nativeQuery = true
    )
    Page<AddressLine> findAllByCriteria(
        String sirenDestinataire,
        boolean sirenDestinataireEmpty,
        String raisonSocialeDestinataire,
        boolean raisonSocialeDestinataireEmpty,
        String typeEntiteDestinataire,
        boolean typeEntiteDestinataireEmpty,
        String siretDestinataire,
        boolean siretDestinataireEmpty,
        String codeRoutageDestinataire,
        boolean codeRoutageDestinataireEmpty,
        boolean stricteRoutingCode,
        String libelleCodeRoutageDestinataire,
        boolean libelleCodeRoutageDestinataireEmpty,
        String libelleAdresse,
        boolean libelleAdresseEmpty,
        String codePostal,
        boolean codePostalEmpty,
        String libelleCommune,
        boolean libelleCommuneEmpty,
        String libellePays,
        boolean libellePaysEmpty,
        Pageable pageable
    );

    Optional<AddressLine> findByAddressLineCode(String addressCode);
}
