package com.generix.legalreferential.service.dto.custom.request;

import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import java.io.Serializable;

public class AnnuaireAdressLinePutRequestBody implements Serializable {

    private static final long serialVersionUID = 1837392748392837486L;

    @DateFormatConstraint
    private String dateFinEffet;

    private String matriculePlateforme;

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
