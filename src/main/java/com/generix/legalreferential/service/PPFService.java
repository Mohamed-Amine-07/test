package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineAddResponse;

import java.util.List;

public interface PPFService {
    AnnuaireAddressLineAddResponse addAnnuaireAdresseLine(AnnuaireAdressLineRequestBody request , List<String> rattachements);

    Boolean deleteAnnuaireAdresseLine(Long instanceId);

    AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs);

    AnnuaireAddressLineAddResponse patchLigneAnnuaireAdresseLine(Long idInstance, AnnuaireAdressLineRequestBody updateBody);



    }
