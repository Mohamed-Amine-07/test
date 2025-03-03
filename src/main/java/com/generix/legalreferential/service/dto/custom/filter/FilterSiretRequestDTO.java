package com.generix.legalreferential.service.dto.custom.filter;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;
@JsonInclude(JsonInclude.Include.NON_NULL)

public class FilterSiretRequestDTO  implements Serializable {
    private static final long serialVersionUID = 4406980138269842988L;

    private FilterRequestDTO siret;
    private FilterRequestDTO denominationSiret;
    private FilterRequestDTO typeEtablissement;
    private FilterRequestDTO etatAdministratif ;
    private FilterRequestDTO lignesAdresseSiret;
    private FilterRequestDTO codePostalSiret;
    private FilterRequestDTO localiteSiret;



    public FilterRequestDTO getSiret() {
        return siret;
    }

    public void setSiret(FilterRequestDTO siret) {
        this.siret = siret;
    }

    public FilterRequestDTO getDenominationSiret() {
        return denominationSiret;
    }

    public void setDenominationSiret(FilterRequestDTO denominationSiret) {
        this.denominationSiret = denominationSiret;
    }

    public FilterRequestDTO getTypeEtablissement() {
        return typeEtablissement;
    }

    public void setTypeEtablissement(FilterRequestDTO typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public FilterRequestDTO getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(FilterRequestDTO etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public FilterRequestDTO getLignesAdresseSiret() {
        return lignesAdresseSiret;
    }

    public void setLignesAdresseSiret(FilterRequestDTO lignesAdresseSiret) {
        this.lignesAdresseSiret = lignesAdresseSiret;
    }

    public FilterRequestDTO getCodePostalSiret() {
        return codePostalSiret;
    }

    public void setCodePostalSiret(FilterRequestDTO codePostalSiret) {
        this.codePostalSiret = codePostalSiret;
    }

    public FilterRequestDTO getLocaliteSiret() {
        return localiteSiret;
    }

    public void setLocaliteSiret(FilterRequestDTO localiteSiret) {
        this.localiteSiret = localiteSiret;
    }
}
