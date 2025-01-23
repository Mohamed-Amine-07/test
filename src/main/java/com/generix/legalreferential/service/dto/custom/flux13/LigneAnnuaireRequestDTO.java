package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.Nature;
import java.io.Serializable;
import javax.validation.Valid;

public class LigneAnnuaireRequestDTO implements Serializable {

    private Nature nature;
    private PeriodeEffetDTO periodeEffet;
    private InformationAnnuaireDTO informationAdressage;

    public Nature getNature() {
        return nature;
    }

    public void setNature(Nature nature) {
        this.nature = nature;
    }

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
