package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;

public class CustomSiretDTO implements Serializable {

    private static final long serialVersionUID = -1948935352603161895L;

    private String siret;
    private String libelleAdresse1;
    private String libelleAdresse2;
    private String libelleAdresse3;
    private String codePostal;
    private String libelleCommune;
    private String libellePays;

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getLibelleAdresse1() {
        return libelleAdresse1;
    }

    public void setLibelleAdresse1(String libelleAdresse1) {
        this.libelleAdresse1 = libelleAdresse1;
    }

    public String getLibelleAdresse2() {
        return libelleAdresse2;
    }

    public void setLibelleAdresse2(String libelleAdresse2) {
        this.libelleAdresse2 = libelleAdresse2;
    }

    public String getLibelleAdresse3() {
        return libelleAdresse3;
    }

    public void setLibelleAdresse3(String libelleAdresse3) {
        this.libelleAdresse3 = libelleAdresse3;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getLibelleCommune() {
        return libelleCommune;
    }

    public void setLibelleCommune(String libelleCommune) {
        this.libelleCommune = libelleCommune;
    }

    public String getLibellePays() {
        return libellePays;
    }

    public void setLibellePays(String libellePays) {
        this.libellePays = libellePays;
    }

    @Override
    public String toString() {
        return (
            "CustomSiretDTO{" +
            "siret='" +
            siret +
            '\'' +
            ", libelleAdresse1='" +
            libelleAdresse1 +
            '\'' +
            ", libelleAdresse2='" +
            libelleAdresse2 +
            '\'' +
            ", libelleAdresse3='" +
            libelleAdresse3 +
            '\'' +
            ", codePostal='" +
            codePostal +
            '\'' +
            ", libelleCommune='" +
            libelleCommune +
            '\'' +
            ", libellePays='" +
            libellePays +
            '\'' +
            '}'
        );
    }
}
