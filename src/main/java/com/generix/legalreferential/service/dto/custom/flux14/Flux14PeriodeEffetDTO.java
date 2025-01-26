package com.generix.legalreferential.service.dto.custom.flux14;

import java.io.Serializable;
import javax.validation.constraints.NotNull;

public class Flux14PeriodeEffetDTO implements Serializable {
    private static final long serialVersionUID = 1570828984716527492L;

    @NotNull
    private String dateDebutEffet;

    private String dateFinEffet;
    private String datefinEffective;

    public Flux14PeriodeEffetDTO() {
    }

    public Flux14PeriodeEffetDTO(String dateDebutEffet, String dateFinEffet, String datefinEffective) {
        this.dateDebutEffet = dateDebutEffet;
        this.dateFinEffet = dateFinEffet;
        this.datefinEffective = datefinEffective;
    }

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

    public String getDatefinEffective() {
        return datefinEffective;
    }

    public void setDatefinEffective(String datefinEffective) {
        this.datefinEffective = datefinEffective;
    }
}
