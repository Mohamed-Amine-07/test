package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import java.io.Serializable;
import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

public class CodeRoutageRequestDTO implements Serializable {

    private String statut;

    private String siret;

    private String libelleCodeRoutage;
    private String identifiantRoutage;

    @Valid
    private AnnuaireAdresseDTO adresse;

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }
}
