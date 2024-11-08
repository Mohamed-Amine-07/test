package com.generix.legalreferential.service;

import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineAddResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PPFServiceImpl implements PPFService {
    @Autowired
    AddressLineRepository addressLineRepository;

    @Override
    public AnnuaireAddressLineAddResponse addAnnuaireAdresseLine(AnnuaireAdressLineRequestBody request , List<String> rattachements) {

        AnnuaireAddressLineAddResponse response = new AnnuaireAddressLineAddResponse();
        response.setIdInstance(addressLineRepository.getMaxInstanceId()+(long)1);
        response.setIdentifiantAdressage("adr" + response.getIdInstance());
        response.setDateDebutEffet(request.getPeriodeEffet().getDateDebutEffet());
        return response;
    }

    @Override
    public Boolean deleteAnnuaireAdresseLine(Long instanceId) {
        return true;
    }

    @Override
    public AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs) {

        AnnuaireAddressLineDTO annuaireAddressLineDTO = new AnnuaireAddressLineDTO();
        return annuaireAddressLineDTO;
    }

    @Override
    public AnnuaireAddressLineAddResponse patchLigneAnnuaireAdresseLine(Long idInstance, AnnuaireAdressLineRequestBody updateBody) {
        AnnuaireAddressLineAddResponse response = new AnnuaireAddressLineAddResponse();
        response.setIdInstance((long) idInstance);
        response.setIdentifiantAdressage("id-" + (int) (Math.random() * 10000));
        response.setDateDebutEffet("");
        return response;
    }
}
