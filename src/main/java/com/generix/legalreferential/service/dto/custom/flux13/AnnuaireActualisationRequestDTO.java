package com.generix.legalreferential.service.dto.custom.flux13;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.flux13.validation.AnnuaireActualisationRequestDTOConstraint;
import jakarta.validation.Valid;
import java.io.Serializable;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@AnnuaireActualisationRequestDTOConstraint
public class AnnuaireActualisationRequestDTO implements Serializable {

    private static final long serialVersionUID = 1132679978809096537L;

    @Valid
    private List<CodeRoutageCreateRequestDTO> codesRoutage;

    @Valid
    private List<LigneAnnuaireRequestDTO> lignesAdressage;

    public List<CodeRoutageCreateRequestDTO> getCodesRoutage() {
        return codesRoutage;
    }

    public void setCodesRoutage(List<CodeRoutageCreateRequestDTO> codesRoutage) {
        this.codesRoutage = codesRoutage;
    }

    public List<LigneAnnuaireRequestDTO> getLignesAdressage() {
        return lignesAdressage;
    }

    public void setLignesAdressage(List<LigneAnnuaireRequestDTO> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
    }
}
