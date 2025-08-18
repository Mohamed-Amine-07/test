package com.generix.legalreferential.service.dto.custom.filter.v1;

import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.validation.v1.ValidEnum;
import jakarta.validation.Valid;
import java.io.Serializable;

public class FilterSirenRequestDTO implements Serializable {
    private static final long serialVersionUID = 4406980138269842988L;

    private FilterRequestDTO siren;
    private FilterRequestDTO raisonSociale;
    @Valid
    @ValidEnum(enumClass = TypeEntiteDestinataire.class)
    private FilterRequestDTO typeEntite;
    @Valid
    @ValidEnum(enumClass = Statut.class)
    private FilterRequestDTO etatAdministratif ;


    public FilterRequestDTO getSiren() {
        return siren;
    }

    public void setSiren(FilterRequestDTO siren) {
        this.siren = siren;
    }

    public FilterRequestDTO getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(FilterRequestDTO raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public FilterRequestDTO getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(FilterRequestDTO typeEntite) {
        this.typeEntite = typeEntite;
    }

    public FilterRequestDTO getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(FilterRequestDTO etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }
}
