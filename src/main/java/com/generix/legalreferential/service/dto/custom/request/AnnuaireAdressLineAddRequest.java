package com.generix.legalreferential.service.dto.custom.request;

import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;

public class AnnuaireAdressLineAddRequest {
    private PeriodeEffetDTO periodeEffet;
    private InformationAnnuaireDTO informationAnnuaire;

    public PeriodeEffetDTO getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(PeriodeEffetDTO periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public InformationAnnuaireDTO getInformationAnnuaire() {
        return informationAnnuaire;
    }

    public void setInformationAnnuaire(InformationAnnuaireDTO informationAnnuaire) {
        this.informationAnnuaire = informationAnnuaire;
    }
}
