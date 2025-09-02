package com.generix.legalreferential.servicev2.mapper;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSirenResponse;
import com.generix.legalreferential.servicev2.impl.AddressLineResolver;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Mapper for the entity {@link Siren} and its DTO called {@link AnnuaireSirenResponse}.
 * <p>
 * Normal mappers are generated using MapStruct, this one is hand-coded as MapStruct support is
 * still in beta, and requires a manual step with an IDE.
 */

@Service
public class AnnuaireSirenMapperV2 {

    private final AddressLineResolver addressLineResolver;

    public AnnuaireSirenMapperV2(AddressLineResolver addressLineResolver) {
        this.addressLineResolver = addressLineResolver;
    }

    public UniteLegalePayloadIncluded mapSirenToUniteLegalePayloadIncluded(Siren siren) {
        if (siren == null) {
            return null;
        }

        UniteLegalePayloadIncluded dto = new UniteLegalePayloadIncluded();

        dto.setSiren(siren.getSiren());
        dto.setRaisonSociale(siren.getCompanyName());
        dto.setTypeEntite(TypeEntite.fromValue(siren.getEntityType().getText()));
        dto.setEtatAdministratif(EtatAdministratifUniteLegale.fromValue(siren.getStatus().name()));
        dto.setDiffusible(StatutDiffusion.O);

        return dto;
    }

    public UniteLegalePayloadHisto sirenToUniteLegalePayloadHisto(Siren siren, List<ChampSiren> champs) {
        if (siren == null) {
            return null;
        }

        UniteLegalePayloadHisto dto = new UniteLegalePayloadHisto();

        boolean filterActive = champs != null && !champs.isEmpty();

        if (!filterActive || champs.contains(ChampSiren.SIREN)) {
            dto.setSiren(siren.getSiren());
        }

        if (!filterActive || champs.contains(ChampSiren.RAISONSOCIALE)) {
            dto.setRaisonSociale(siren.getCompanyName());
        }

        if (!filterActive || champs.contains(ChampSiren.TYPEENTITE)) {
            if (siren.getEntityType() != null) {
                dto.setTypeEntite(TypeEntite.fromValue(siren.getEntityType().getText()));
            }
        }

        if (!filterActive || champs.contains(ChampSiren.ETATADMINISTRATIF)) {
            if (siren.getStatus() != null) {
                dto.setEtatAdministratif(EtatAdministratifUniteLegale.fromValue(siren.getStatus().name()));
            }
        }

        if (!filterActive || champs.contains(ChampSiren.DIFFUSIBLE)) {
            dto.setDiffusible(siren.getDiffusible());
        }

        if (!filterActive || champs.contains(ChampSiren.IDINSTANCE) || champs.contains(ChampSiren.DATEDEBUTEFFET)) {
            HistorisationRead historisation = new HistorisationRead();

            if (!filterActive || champs.contains(ChampSiren.IDINSTANCE)) {
                historisation.setIdInstance(siren.getInstanceID() != null ? siren.getInstanceID().intValue() : null);
            }

            if (!filterActive || champs.contains(ChampSiren.DATEDEBUTEFFET)) {
                //LocalDate dateDebutEffet = addressLineResolver.resolveMinEffectBeginDate(siren);
                //always null for the moment
                historisation.setDateDebutEffet(null);
            }

            dto.setHistorisation(historisation);
        }

        return dto;
    }
}
