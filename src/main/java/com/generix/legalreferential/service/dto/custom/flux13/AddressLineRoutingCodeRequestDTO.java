package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.List;

public class AddressLineRoutingCodeRequestDTO implements Serializable {

    private List<CodeRoutageRequestDTO> codesRoutage;
    private List<LigneAnnuaireRequestDTO> lignesAdressage;

    public List<CodeRoutageRequestDTO> getCodesRoutage() {
        return codesRoutage;
    }

    public void setCodesRoutage(List<CodeRoutageRequestDTO> codesRoutage) {
        this.codesRoutage = codesRoutage;
    }

    public List<LigneAnnuaireRequestDTO> getLignesAdressage() {
        return lignesAdressage;
    }

    public void setLignesAdressage(List<LigneAnnuaireRequestDTO> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
    }
}
