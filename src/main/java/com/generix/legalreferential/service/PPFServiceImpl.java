package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.UpdatePatchLigneAnnuaireBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineAddRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineAddResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PPFServiceImpl implements PPFService {
    @Override
    public AnnuaireAddressLineAddResponse addAnnuaireAdresseLine(AnnuaireAdressLineAddRequest request , List<String> rattachements) {
        AnnuaireAddressLineAddResponse response = new AnnuaireAddressLineAddResponse();
        response.setIdInstance((long) (Math.random() * 1000));
        response.setIdentifiantAdressage("id-" + (int) (Math.random() * 10000));
        response.setDateDebutEffet(request.getPeriodeEffet().getDateDebutEffet());
        return response;
    }

    @Override
    public String deleteAnnuaireAdresseLine(Long instanceId) {
        return "deleted";
    }

    @Override
    public AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs) {

        AnnuaireAddressLineDTO annuaireAddressLineDTO = new AnnuaireAddressLineDTO();
        return annuaireAddressLineDTO;
    }

    @Override
    public AnnuaireAddressLineAddResponse patchLigneAnnuaireAdresseLine(Long idInstance, UpdatePatchLigneAnnuaireBody updateBody) {
        AnnuaireAddressLineAddResponse response = new AnnuaireAddressLineAddResponse();
        response.setIdInstance((long) idInstance);
        response.setIdentifiantAdressage("id-" + (int) (Math.random() * 10000));
        response.setDateDebutEffet("");
        return response;
    }
}
