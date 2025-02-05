package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.validation.AnnuaireActualisationRequestDTOConstraint;
import java.io.Serializable;
import java.util.List;
import javax.validation.Valid;

@AnnuaireActualisationRequestDTOConstraint
public class AnnuaireActualisationRequestDTO implements Serializable {

    @Valid
    private List<CodeRoutageRequestDTO> codesRoutage;

    @Valid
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
