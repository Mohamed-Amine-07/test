package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.validation.DateFormatConstraint;
import java.io.Serializable;
import javax.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PeriodeEffetDTO implements Serializable {

    private static final long serialVersionUID = 1570828984716527482L;

    @DateFormatConstraint
    @NotNull(message = "dateDebutEffet ne doit pas être null")
    private String dateDebutEffet;

    @DateFormatConstraint
    private String dateFinEffet;

    public String getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(String dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public String getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(String dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }
}
