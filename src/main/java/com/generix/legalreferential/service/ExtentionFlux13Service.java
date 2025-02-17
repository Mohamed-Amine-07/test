package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.TrackingDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import java.util.UUID;
import javax.validation.Valid;

public interface ExtentionFlux13Service {
    AnnuaireActualisationServiceResponseDTO actualisationAnnuaire(
        AnnuaireActualisationRequestDTO annuaireActualisationRequestDTO,
        String sirenDemandeur
    ) throws Exception;
}
