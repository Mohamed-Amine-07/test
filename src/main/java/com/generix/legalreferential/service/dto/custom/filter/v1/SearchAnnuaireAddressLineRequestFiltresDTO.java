package com.generix.legalreferential.service.dto.custom.filter.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.io.Serializable;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchAnnuaireAddressLineRequestFiltresDTO implements Serializable {

    private static final long serialVersionUID = -7443068009479900256L;

    private FilterRequestDTO identifiantAdressage;
    private FilterRequestDTO matriculePlateforme;
    private FilterRequestDTO siren;
    private FilterRequestDTO siret;
    private FilterRequestDTO codeRoutage;
    private FilterRequestDTO suffixeAdressage;


    public SearchAnnuaireAddressLineRequestFiltresDTO() {}

    public SearchAnnuaireAddressLineRequestFiltresDTO(FilterRequestDTO identifiantAdressage, FilterRequestDTO matriculePlateforme, FilterRequestDTO siren, FilterRequestDTO siret, FilterRequestDTO codeRoutage, FilterRequestDTO suffixeAdressage) {
        this.identifiantAdressage = identifiantAdressage;
        this.matriculePlateforme = matriculePlateforme;
        this.siren = siren;
        this.siret = siret;
        this.codeRoutage = codeRoutage;
        this.suffixeAdressage = suffixeAdressage;
    }

    public FilterRequestDTO getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(FilterRequestDTO identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public FilterRequestDTO getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(FilterRequestDTO matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public FilterRequestDTO getSiren() {
        return siren;
    }

    public void setSiren(FilterRequestDTO siren) {
        this.siren = siren;
    }

    public FilterRequestDTO getSiret() {
        return siret;
    }

    public void setSiret(FilterRequestDTO siret) {
        this.siret = siret;
    }

    public FilterRequestDTO getCodeRoutage() {
        return codeRoutage;
    }

    public void setCodeRoutage(FilterRequestDTO codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public FilterRequestDTO getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(FilterRequestDTO suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }
}
