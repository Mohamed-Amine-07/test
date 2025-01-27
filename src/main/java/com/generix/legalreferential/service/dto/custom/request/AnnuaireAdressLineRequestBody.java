package com.generix.legalreferential.service.dto.custom.request;

import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import java.io.Serializable;

public class AnnuaireAdressLineRequestBody implements Serializable {

    private static final long serialVersionUID = 1837392748392837483L;

    private PeriodeEffetDTO periodeEffet;
    private InformationAnnuaireDTO informationAdressage;

    public PeriodeEffetDTO getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(PeriodeEffetDTO periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public InformationAnnuaireDTO getInformationAdressage() {
        return informationAdressage;
    }

    public void setInformationAdressage(InformationAnnuaireDTO informationAdressage) {
        this.informationAdressage = informationAdressage;
    }
}
