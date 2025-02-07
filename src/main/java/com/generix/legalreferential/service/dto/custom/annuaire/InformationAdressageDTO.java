package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import java.io.Serializable;
import javax.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InformationAdressageDTO implements Serializable {

    private static final long serialVersionUID = 1297957682455532574L;

    @Size(max = 9, min = 9, message = "siren doit contenir exactement 9 chiffres")
    private String siren;

    @Size(max = 14, min = 14, message = "siret doit contenir exactement 14 chiffres")
    private String siret;

    @Size(max = 100, message = "identifiantRoutage doit contenir maximum 100 caractères")
    private String identifiantRoutage;

    @Size(max = 100, message = "suffixeAdressage doit contenir maximum 100 caractères")
    private String suffixeAdressage;

    @Size(max = 4, min = 4, message = "matriculePlateforme doit contenir exactement 4 chiffres")
    private String matriculePlateforme;

    // Getters and Setters
    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public String getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public String generateIdentifantAdressage(AnnuaireAdressLineRequestBody annuaireAdressLineRequestBody) {
        if (annuaireAdressLineRequestBody == null || annuaireAdressLineRequestBody.getInformationAdressage() == null) {
            throw new IllegalArgumentException("L'objet AnnuaireAdressLineRequestBody ou InformationAdressageDTO ne peut pas être null.");
        }

        InformationAdressageDTO info = annuaireAdressLineRequestBody.getInformationAdressage();
        StringBuilder identifiant = new StringBuilder();

        if (info.getSiren() == null) {
            throw new IllegalArgumentException("Le SIREN ne peut pas être null.");
        }
        identifiant.append(info.getSiren());
        if (info.getSuffixeAdressage() != null) {
            identifiant.append("_").append(info.getSuffixeAdressage());
        }
        if (info.getSiret() != null) {
            identifiant.append("_").append(info.getSiret());
        }

        if (info.getIdentifiantRoutage() != null) {
            identifiant.append("_").append(info.getIdentifiantRoutage());
        }

        return identifiant.toString();
    }
}
