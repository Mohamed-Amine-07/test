package com.generix.legalreferential.servicev2;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.ChampSiret;
import com.generix.legalreferential.dtov2.response.SiretRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.SearchSiret;
import com.generix.legalreferential.service.dto.SiretDTO;
import java.util.*;

public interface ISiretServiceV2 {
    Optional<EtablissementPayloadHisto> findByIdInstance(Integer idInstance, List<ChampSiret> champs);

    Optional<EtablissementPayloadHistoUle> findByCodeInseeAndEnvigueur(
        String siret,
        Date dateObservation,
        List<ChampSiret> champs,
        List<SearchSiret.InclureEnum> inclure
    );

    SiretRecherchePost200Response searchByCriteria(SearchSiret searchSiret);

    SiretDTO findBysiret(String siret);

    Optional<SiretDTO> findLatestActiveSiret(String siret);
}
