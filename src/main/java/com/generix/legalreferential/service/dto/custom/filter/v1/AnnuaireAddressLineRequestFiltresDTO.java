package com.generix.legalreferential.service.dto.custom.filter.v1;

import java.io.Serializable;

public class AnnuaireAddressLineRequestFiltresDTO implements Serializable {

    private static final long serialVersionUID = -7443068009479900256L;

    private FilterRequestDTO suffixeAdressage;
    private FilterUniteLegaleRequestDTO uniteLegale;
    private FilterEtablissementRequestDTO etablissement;
    private FilterCodeRoutageRequestDTO codeRoutage;
    private FilterPlateformeRequestDTO plateforme;

    public AnnuaireAddressLineRequestFiltresDTO() {}

    public AnnuaireAddressLineRequestFiltresDTO(
        FilterRequestDTO suffixeAdressage,
        FilterUniteLegaleRequestDTO uniteLegale,
        FilterEtablissementRequestDTO etablissement,
        FilterCodeRoutageRequestDTO codeRoutage,
        FilterPlateformeRequestDTO plateforme
    ) {
        this.suffixeAdressage = suffixeAdressage;
        this.uniteLegale = uniteLegale;
        this.etablissement = etablissement;
        this.codeRoutage = codeRoutage;
        this.plateforme = plateforme;
    }

    public FilterRequestDTO getSuffixeAdressage() {
        return this.suffixeAdressage;
    }

    public void setSuffixeAdressage(FilterRequestDTO suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public FilterUniteLegaleRequestDTO getUniteLegale() {
        return this.uniteLegale;
    }

    public void setUniteLegale(FilterUniteLegaleRequestDTO uniteLegale) {
        this.uniteLegale = uniteLegale;
    }

    public FilterEtablissementRequestDTO getEtablissement() {
        return this.etablissement;
    }

    public void setEtablissement(FilterEtablissementRequestDTO etablissement) {
        this.etablissement = etablissement;
    }

    public FilterCodeRoutageRequestDTO getCodeRoutage() {
        return this.codeRoutage;
    }

    public void setCodeRoutage(FilterCodeRoutageRequestDTO codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public FilterPlateformeRequestDTO getPlateforme() {
        return this.plateforme;
    }

    public void setPlateforme(FilterPlateformeRequestDTO plateforme) {
        this.plateforme = plateforme;
    }
}
