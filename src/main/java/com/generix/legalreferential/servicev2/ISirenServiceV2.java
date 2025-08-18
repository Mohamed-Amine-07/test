package com.generix.legalreferential.servicev2;

import com.generix.legalreferential.dtov2.annuaire.UniteLegalePayloadHisto;
import com.generix.legalreferential.dtov2.enumeration.ChampSiren;
import com.generix.legalreferential.dtov2.search.*;
import java.util.*;

public interface ISirenServiceV2 {

  SirenRecherchePost200Response searchByCriteria(SearchSiren searchSiren);

  Optional<UniteLegalePayloadHisto> findByCodeInseeAndEnvigueur(String siren, Date dateObservation, List<ChampSiren> champs);

  Optional<UniteLegalePayloadHisto> findByIdInstance(Integer idInstance, List<ChampSiren> champs);
}
