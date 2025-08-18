package com.generix.legalreferential.service.dto.custom.flux14.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Flux14AdresseDTO implements Serializable {

    private static final long serialVersionUID = -299249642200264990L;

    @Size(max = 255, message = "ligneAdresse1 doit contenir maximum 255 caractères")
    private String ligneAdresse1;

    @Size(max = 255, message = "ligneAdresse2 doit contenir maximum 255 caractères")
    private String ligneAdresse2;

    @Size(max = 255, message = "ligneAdresse3 doit contenir maximum 255 caractères")
    private String ligneAdresse3;

    @Size(max = 10, message = "codePostal doit contenir maximum 10 chiffres")
    private String codePostal;

    @Size(max = 255, message = "subDivisionPays doit contenir maximum 255 caractères")
    private String subDivisionPays;

    @Size(max = 255, message = "localite doit contenir maximum 255 caractères")
    private String localite;

    @Size(min = 2, max = 2, message = "codePays doit contenir 2 caractères")
    private String codePays;

    public Flux14AdresseDTO() {}

    public String getLigneAdresse1() {
        return this.ligneAdresse1;
    }

    public void setLigneAdresse1(String ligneAdresse1) {
        this.ligneAdresse1 = ligneAdresse1;
    }

    public String getLigneAdresse2() {
        return this.ligneAdresse2;
    }

    public void setLigneAdresse2(String ligneAdresse2) {
        this.ligneAdresse2 = ligneAdresse2;
    }

    public String getLigneAdresse3() {
        return this.ligneAdresse3;
    }

    public void setLigneAdresse3(String ligneAdresse3) {
        this.ligneAdresse3 = ligneAdresse3;
    }

    public String getCodePostal() {
        return this.codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getSubDivisionPays() {
        return this.subDivisionPays;
    }

    public void setSubDivisionPays(String subDivisionPays) {
        this.subDivisionPays = subDivisionPays;
    }

    public String getLocalite() {
        return this.localite;
    }

    public void setLocalite(String localite) {
        this.localite = localite;
    }

    public String getCodePays() {
        return this.codePays;
    }

    public void setCodePays(String codePays) {
        this.codePays = codePays;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireAdresseDTO{" +
            "ligneAdresse1='" +
            ligneAdresse1 +
            '\'' +
            ", ligneAdresse2='" +
            ligneAdresse2 +
            '\'' +
            ", ligneAdresse3='" +
            ligneAdresse3 +
            '\'' +
            ", codePostal='" +
            codePostal +
            '\'' +
            ", subDivisionPays='" +
            subDivisionPays +
            '\'' +
            ", localite='" +
            localite +
            '\'' +
            ", codePays='" +
            codePays +
            '\'' +
            '}'
        );
    }
}
