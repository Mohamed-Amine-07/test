package com.generix.legalreferential.service.dto.custom.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import java.io.Serializable;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = false)
public class AnnuaireAdressLineRequestBody implements Serializable {

    private static final long serialVersionUID = 1837392748392837483L;

    @NotNull(message = "periodeEffet ne doit pas être null")
    @Valid
    private PeriodeEffetDTO periodeEffet;

    @NotNull(message = "informationAdressage ne doit pas être null")
    @Valid
    private InformationAdressageDTO informationAdressage;

    public PeriodeEffetDTO getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(PeriodeEffetDTO periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public InformationAdressageDTO getInformationAdressage() {
        return informationAdressage;
    }

    public void setInformationAdressage(InformationAdressageDTO informationAdressage) {
        this.informationAdressage = informationAdressage;
    }
}
