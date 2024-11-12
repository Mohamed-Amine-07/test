package com.generix.legalreferential.service;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;

import java.util.List;

public interface PPFService {
    AnnuaireAddressLineRequestResponse addAnnuaireAdresseLine(AnnuaireAdressLineRequestBody request , List<String> rattachements);

    Boolean deleteAnnuaireAdresseLine(Long instanceId);

    AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs);

    AnnuaireAddressLineRequestResponse patchLigneAnnuaireAdresseLine(Long idInstance, AnnuaireAdressLineRequestBody updateBody , AddressLine addressLine);



    }
