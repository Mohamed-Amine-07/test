package com.generix.legalreferential.service.version;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.v1.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PPFServiceImpl implements PPFService {

    @Autowired
    AddressLineRepository addressLineRepository;

    @Override
    public AnnuaireAddressLineRequestResponse addAnnuaireAdresseLine(AnnuaireAdressLineRequestBody request, List<String> rattachements) {
        AnnuaireAddressLineRequestResponse response = new AnnuaireAddressLineRequestResponse();
        response.setIdInstance(addressLineRepository.getMaxInstanceId() + (long) 1);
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
    public AnnuaireAddressLineRequestResponse patchLigneAnnuaireAdresseLine(
        Long idInstance,
        AnnuaireAdressLineRequestBody updateBody,
        AddressLine addressLine
    ) {
        AnnuaireAddressLineRequestResponse response = new AnnuaireAddressLineRequestResponse();
        response.setIdInstance(addressLine.getInstanceID());
        response.setIdentifiantAdressage(addressLine.getAddressLineID());
        String dateDebut = (updateBody.getPeriodeEffet() != null && updateBody.getPeriodeEffet().getDateDebutEffet() != null)
            ? updateBody.getPeriodeEffet().getDateDebutEffet()
            : addressLine.getEffectBeginDate().toString();
        response.setDateDebutEffet(dateDebut);
        return response;
    }
}
