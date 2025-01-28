package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.Nature;
import com.generix.legalreferential.service.dto.custom.enumeration.Operation;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import java.io.Serializable;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

public class LigneAnnuaireRequestDTO extends AnnuaireAdressLineRequestBody implements Serializable {

    @NotNull
    private Operation operation;

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }
}
