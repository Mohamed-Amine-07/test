package com.generix.legalreferential.servicev2.impl;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.ChampSiret;
import com.generix.legalreferential.dtov2.response.SiretRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.SearchSiret;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.SiretMapper;
import com.generix.legalreferential.servicev2.ISiretServiceV2;
import com.generix.legalreferential.servicev2.mapper.AnnuaireSiretMapperV2;
import com.generix.legalreferential.servicev2.specification.SiretSpecificationV2;
import java.time.*;
import java.util.*;
import org.slf4j.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

@Service
@Transactional
public class SiretServiceImplV2 implements ISiretServiceV2 {

    private static final Logger log = LoggerFactory.getLogger(SiretServiceImplV2.class);

    protected static final String ENTITY_NAME = "siret";

    protected final SiretRepository siretRepository;
    protected final AnnuaireSiretMapperV2 annuaireSiretMapperV2;
    protected final SiretMapper siretMapper;

    public SiretServiceImplV2(SiretRepository siretRepository, AnnuaireSiretMapperV2 annuaireSiretMapperV2, SiretMapper siretMapper) {
        this.siretRepository = siretRepository;
        this.annuaireSiretMapperV2 = annuaireSiretMapperV2;
        this.siretMapper = siretMapper;
    }

    @Override
    public Optional<EtablissementPayloadHisto> findByIdInstance(Integer idInstance, List<ChampSiret> champs) {
        log.debug("Request to get Siret by idInstance : {},[{}]", idInstance, champs);
        return Optional.of(
            this.siretRepository.findById(idInstance.longValue())
                .map(el -> {
                    if (champs != null && !champs.isEmpty()) {
                        return this.annuaireSiretMapperV2.siretToEtablissementPayloadHisto(el, champs);
                    } else {
                        return this.annuaireSiretMapperV2.siretToEtablissementPayloadHisto(el);
                    }
                })
                .orElseThrow(() ->
                    new AnnuaireException("Siret non trouvé pour l'idInstance donné.", ENTITY_NAME, "SIRET_NOT_FOUND", Status.NOT_FOUND)
                )
        );
    }

    @Override
    public Optional<EtablissementPayloadHistoUle> findByCodeInseeAndEnvigueur(
        String siret,
        Date dateObservation,
        List<ChampSiret> champs,
        List<SearchSiret.InclureEnum> inclure
    ) {
        this.log.debug("Request to get Siret by codeInsee : {}, {}, [{}], [{}]", siret, dateObservation, champs, inclure);
        LocalDate localDate = dateObservation.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        return Optional.of(
            this.siretRepository.findByCodeInseeAndEnvigueur(siret, localDate.atTime(23, 59, 59))
                .map(el -> {
                    if (champs != null && !champs.isEmpty()) {
                        return this.annuaireSiretMapperV2.siretToEtablissementPayloadHistoUle(el, champs, inclure);
                    } else {
                        return this.annuaireSiretMapperV2.siretToEtablissementPayloadHistoUle(el);
                    }
                })
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Siret non trouvé pour le siret et la date donnés.",
                        ENTITY_NAME,
                        "SIRET_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                )
        );
    }

    @Override
    public SiretRecherchePost200Response searchByCriteria(SearchSiret searchSiret) {
        if (searchSiret == null) {
            throw new AnnuaireException(
                "Le corps de la requête de recherche ne peut pas être nul.",
                ENTITY_NAME,
                "INVALID_SEARCH_REQUEST",
                Status.BAD_REQUEST
            );
        }

        Page<Siret> resultsPage = findSiret(searchSiret);

        SiretRecherchePost200Response response = new SiretRecherchePost200Response();
        response.setRecherche(searchSiret);
        response.setNombreTotalResultats((int) resultsPage.getTotalElements());
        response.setResultats(
            resultsPage
                .getContent()
                .stream()
                .map(el ->
                    annuaireSiretMapperV2.siretToEtablissementPayloadHistoUleForSearch(
                        el,
                        searchSiret.getChamps(),
                        searchSiret.getInclure()
                    )
                )
                .collect(java.util.stream.Collectors.toList())
        );
        return response;
    }

    @Override
    public SiretDTO findBysiret(String siret) {
        this.log.debug("Request to get by Siret : {}", siret);
        return this.siretMapper.toDto(
                this.siretRepository.findBySiret(siret).orElseThrow(() ->
                        new AnnuaireException(
                            "Siret '" + siret + "' non trouvé.",
                            ENTITY_NAME,
                            "SIRET_NOT_FOUND",
                            Status.UNPROCESSABLE_ENTITY
                        )
                    )
            );
    }

    @Override
    public Optional<SiretDTO> findLatestActiveSiret(String siret) {
        log.debug("Request to get Siret : {}", siret);
        List<Siret> latestSiret = this.siretRepository.findLatestActiveSiret(siret);
        return latestSiret.isEmpty() ? Optional.empty() : Optional.of(this.siretMapper.toDto(latestSiret.get(0)));
    }

    protected Page<Siret> findSiret(SearchSiret searchSiret) {
        int offset = searchSiret.getIgnorer() != null ? searchSiret.getIgnorer() : 0;
        int size = (searchSiret.getLimite() != null && searchSiret.getLimite() > 0) ? searchSiret.getLimite() : Integer.MAX_VALUE;

        int page = size == 0 ? 0 : offset / size;
        Pageable pageable = PageRequest.of(page, size);

        Specification<Siret> specification = SiretSpecificationV2.buildSpecification(searchSiret);
        return siretRepository.findAll(specification, pageable);
    }
}
