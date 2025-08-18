package com.generix.legalreferential.service.dto.custom.request.v1;

import com.generix.legalreferential.service.dto.validation.v1.DateFormatConstraint;
import java.io.Serializable;

public class AnnuaireAdressLinePutRequestBody implements Serializable {

    private static final long serialVersionUID = 1837392748392837486L;

    @DateFormatConstraint
    private String dateFinEffet;

    private String matriculePlateforme;

    public AnnuaireAdressLinePutRequestBody(String dateFinEffet, String matriculePlateforme) {
        this.dateFinEffet = dateFinEffet;
        this.matriculePlateforme = matriculePlateforme;
    }

    public AnnuaireAdressLinePutRequestBody() {}

    public String getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(String dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }
}
