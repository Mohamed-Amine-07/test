package com.generix.legalreferential.service.dto.custom.flux13;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.Operation;
import com.generix.legalreferential.service.dto.custom.flux13.validation.LigneAnnuaireRequestDTOConstraint;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import java.io.Serializable;
import javax.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
@LigneAnnuaireRequestDTOConstraint
public class LigneAnnuaireRequestDTO extends AnnuaireAdressLineRequestBody implements Serializable {

    private static final long serialVersionUID = 3231954657666631528L;

    @NotNull
    private Operation operation;

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }
}
