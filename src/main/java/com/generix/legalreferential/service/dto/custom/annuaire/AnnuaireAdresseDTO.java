package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.generix.legalreferential.config.Patterns;
import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnuaireAdresseDTO implements Serializable {

    private static final long serialVersionUID = 4991097065818259035L;

    @Size(max = 255, message = "ligneAdresse1 doit contenir maximum 255 caractères")
    private String ligneAdresse1;

    @Size(max = 255, message = "ligneAdresse2 doit contenir maximum 255 caractères")
    private String ligneAdresse2;

    @Size(max = 255, message = "ligneAdresse3 doit contenir maximum 255 caractères")
    private String ligneAdresse3;

    @Size(max = 10, message = "codePostal doit contenir maximum 10 chiffres")
    @Pattern(regexp = Patterns.DIGITS_ONLY_REGEX, message = "codePostal doit contenir maximum 10 chiffres")
    private String codePostal;

    @Size(max = 255, message = "subDivisionPays doit contenir maximum 255 caractères")
    private String subDivisionPays;

    @Size(max = 255, message = "localite doit contenir maximum 255 caractères")
    private String localite;

    @Pattern(regexp = Patterns.CODE_PAYS, message = "Le code doit être FR, NC, WF ou PF.")
    private String codePays;

    @Size(max = 255, message = "localite doit contenir maximum 255 caractères")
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
