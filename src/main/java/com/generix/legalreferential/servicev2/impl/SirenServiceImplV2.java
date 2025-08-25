package com.generix.legalreferential.servicev2.impl;

import static com.generix.legalreferential.shared.Constants.DEFAULT_IGNORER;
import static com.generix.legalreferential.shared.Constants.DEFAULT_LIMITE;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.dtov2.annuaire.UniteLegalePayloadHisto;
import com.generix.legalreferential.dtov2.enumeration.ChampSiren;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.ISirenServiceV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireSirenMapperV2;
import com.generix.legalreferential.servicev2.specification.SirenSpecificationV2;
import com.generix.legalreferential.shared.Constants;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

@Service
@Transactional
public class SirenServiceImplV2 implements ISirenServiceV2 {

    private static final Logger log = LoggerFactory.getLogger(SirenServiceImplV2.class);
    protected static final String ENTITY_NAME = "siren";
    protected final SirenRepository sirenRepository;
    protected final AnnuaireSirenMapperV2 annuaireSirenMapperV2;

    public SirenServiceImplV2(SirenRepository sirenRepository, AnnuaireSirenMapperV2 annuaireSirenMapperV2) {
        this.sirenRepository = sirenRepository;
        this.annuaireSirenMapperV2 = annuaireSirenMapperV2;
    }

    @Override
    public SirenRecherchePost200Response searchByCriteria(SearchSiren searchSiren) {
        log.debug("Request to searchByCriteria : {}", searchSiren);
        if (searchSiren == null) {
            throw new AnnuaireException(
                "Le corps de la requête de recherche ne peut pas être nul.",
                ENTITY_NAME,
                "INVALID_SEARCH_REQUEST",
                Status.BAD_REQUEST
            );
        }

        Page<Siren> resultsPage = findSiren(searchSiren);

        if (resultsPage.isEmpty()) {
            SirenRecherchePost200Response response = new SirenRecherchePost200Response();
            response.setRecherche(searchSiren);
            response.setNombreTotalResultats(0);
            response.setResultats(Collections.emptyList());
            return response;
        }

        List<Siren> results = resultsPage.getContent();
        SirenRecherchePost200Response response = new SirenRecherchePost200Response();
        response.setRecherche(searchSiren);
        response.setResultats(
            results
                .stream()
                .map(el -> annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(el, searchSiren.getChamps()))
                .collect(Collectors.toList())
        );
        response.setNombreTotalResultats((int) resultsPage.getTotalElements());
        return response;
    }

    @Override
    public Optional<UniteLegalePayloadHisto> findByCodeInseeAndEnvigueur(String siren, Date dateObservation, List<ChampSiren> champs) {
        log.debug("Request to get Siren by siren : {},{},[{}]", siren, dateObservation, champs);
        LocalDate localDate = dateObservation.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return Optional.of(
            this.sirenRepository.findByCodeInseeAndEnvigueur(siren, localDate.atTime(23, 59, 59))
                .map(el -> this.annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(el, champs))
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Siren non trouvé pour le siren et la date donnés.",
                        ENTITY_NAME,
                        "SIREN_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                )
        );
    }

    @Override
    public Optional<UniteLegalePayloadHisto> findByIdInstance(Integer idInstance, List<ChampSiren> champs) {
        log.debug("Request to get Siren by idInstance : {},[{}]", idInstance, champs);
        return Optional.of(
            this.sirenRepository.findById(Long.valueOf(idInstance))
                .map(el -> this.annuaireSirenMapperV2.sirenToUniteLegalePayloadHisto(el, champs))
                .orElseThrow(() ->
                    new AnnuaireException("Siren non trouvé pour l'idInstance donné.", ENTITY_NAME, "SIREN_NOT_FOUND", Status.NOT_FOUND)
                )
        );
    }

    protected Page<Siren> findSiren(SearchSiren searchSiren) {
        int offset = searchSiren.getIgnorer() != null ? searchSiren.getIgnorer().intValue() : DEFAULT_IGNORER;
        int size = searchSiren.getLimite() != null && searchSiren.getLimite() > 0 ? searchSiren.getLimite().intValue() : DEFAULT_LIMITE;

        int page = size == 0 ? 0 : offset / size;

        Pageable pageable = PageRequest.of(page, size);

        Specification<Siren> specification = SirenSpecificationV2.buildSpecification(searchSiren);

        return sirenRepository.findAll(specification, pageable);
    }
}
