package com.generix.legalreferential.service.dto.custom.filter.v2;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.filter.v1.FilterRequestDTO;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchAnnuaireAddressLineRequestFiltresDTOV2 implements Serializable {

    private static final long serialVersionUID = -7443068009479900256L;

    private FilterRequestDTO identifiantAdressage;
    private FilterRequestDTO matriculePlateforme;
    private FilterRequestDTO siren;
    private FilterRequestDTO siret;
    private FilterRequestDTO identifiantRoutage;
    private FilterRequestDTO suffixeAdressage;

    public SearchAnnuaireAddressLineRequestFiltresDTOV2() {}

    public SearchAnnuaireAddressLineRequestFiltresDTOV2(
        FilterRequestDTO identifiantAdressage,
        FilterRequestDTO matriculePlateforme,
        FilterRequestDTO siren,
        FilterRequestDTO siret,
        FilterRequestDTO identifiantRoutage,
        FilterRequestDTO suffixeAdressage
    ) {
        this.identifiantAdressage = identifiantAdressage;
        this.matriculePlateforme = matriculePlateforme;
        this.siren = siren;
        this.siret = siret;
        this.identifiantRoutage = identifiantRoutage;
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

    public FilterRequestDTO getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(FilterRequestDTO identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public FilterRequestDTO getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(FilterRequestDTO suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }
}
