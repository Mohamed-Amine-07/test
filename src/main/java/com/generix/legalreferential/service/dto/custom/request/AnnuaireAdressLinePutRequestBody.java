package com.generix.legalreferential.service.dto.custom.request;

import com.generix.legalreferential.domain.enumeration.Nature;

import java.io.Serializable;

public class AnnuaireAdressLinePutRequestBody  extends AnnuaireAdressLineRequestBody implements Serializable {
    private static final long serialVersionUID = 1837392748392837486L;
    private Nature nature;

    public Nature getNature() {
        return nature;
    }

    public void setNature(Nature nature) {
        this.nature = nature;
    }
}
