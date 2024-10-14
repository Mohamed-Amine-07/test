package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.UpdatePatchLigneAnnuaireBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineAddRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineAddResponse;

import java.util.List;

public interface PPFService {
    AnnuaireAddressLineAddResponse addAnnuaireAdresseLine(AnnuaireAdressLineAddRequest request , List<String> rattachements);

    String deleteAnnuaireAdresseLine(Long instanceId);

    AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs);

    AnnuaireAddressLineAddResponse patchLigneAnnuaireAdresseLine(Long idInstance, UpdatePatchLigneAnnuaireBody updateBody);



    }
