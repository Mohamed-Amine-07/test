package com.generix.legalreferential.servicev2.mapper;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuairePayloadHistoUleEtaRouPlateforme;
import com.generix.legalreferential.dtov2.enumeration.*;
import org.springframework.stereotype.Service;

@Service
public class AnnuairePlatformMapperV2 {

    public LigneAnnuairePayloadHistoUleEtaRouPlateforme mapPlatformToLigneAnnuairePayloadHistoUleEtaRouPlateforme(Platform platform) {
        if (platform == null) return null;
        LigneAnnuairePayloadHistoUleEtaRouPlateforme dto = new LigneAnnuairePayloadHistoUleEtaRouPlateforme();

        try {
            dto.setTypePlateforme(TypePlateforme.fromValue(platform.getPlatformType()));
        } catch (InvalidFormatException e) {
            throw new RuntimeException(e);
        }
        dto.setMatriculePlateforme(platform.getPlatformMatricule());
        dto.setRaisonSocialePlateforme(platform.getPlatformCompanyName());
        dto.setNomCommercialPlateforme(platform.getPlatformCommercialName());
        dto.setContactOuUrlPlateforme(platform.getPlatformContactOrUrl());
        // Map Statut enum to StatutPlateforme enum
        if (platform.getPlatformStatus() == Statut.A) {
            dto.setStatutPlateforme(StatutPlateforme.ACTIF);
        } else {
            dto.setStatutPlateforme(StatutPlateforme.INACTIF);
        }

        return dto;
    }
}
