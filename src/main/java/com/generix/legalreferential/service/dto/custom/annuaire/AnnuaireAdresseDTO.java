package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnuaireAdresseDTO implements Serializable {

    private static final long serialVersionUID = 4991097065818259035L;

    @NotNull(message = "ligneAdresse1 cannot be null")
    private String ligneAdresse1;

    @NotNull(message = "ligneAdresse2 cannot be null")
    private String ligneAdresse2;

    @NotNull(message = "ligneAdresse3 cannot be null")
    private String ligneAdresse3;

    @NotNull(message = "codePostal cannot be null")
    private String codePostal;

    private String subDivisionPays;

    @NotNull(message = "localite cannot be null")
    private String localite;

    @NotNull(message = "codePays cannot be null")
    private String codePays;

    @NotNull(message = "libellePays cannot be null")
    private String libellePays;

    public AnnuaireAdresseDTO() {}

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

    public String getLibellePays() {
        return this.libellePays;
    }

    public void setLibellePays(String libellePays) {
        this.libellePays = libellePays;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireAdresseDTO{" +
            "ligneAdresse1='" +
            this.ligneAdresse1 +
            '\'' +
            ", ligneAdresse2='" +
            this.ligneAdresse2 +
            '\'' +
            ", ligneAdresse3='" +
            this.ligneAdresse3 +
            '\'' +
            ", codePostal='" +
            this.codePostal +
            '\'' +
            ", subDivisionPays='" +
            this.subDivisionPays +
            '\'' +
            ", localite='" +
            this.localite +
            '\'' +
            ", codePays='" +
            this.codePays +
            '\'' +
            ", libellePays='" +
            this.libellePays +
            '\'' +
            '}'
        );
    }
}
