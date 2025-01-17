package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class LigneAnnuaireXmlDTO implements Serializable {

    @XmlElement(name = "Nature")
    private String nature;

    @XmlElement(name = "DateEffet")
    private DateEffetXmlDTO dateEffet;

    @XmlElement(name = "InfoAdressage")
    private InfoAdressageXmlDTO infoAdressage;

    @XmlElement(name = "IdPlateforme")
    private String idPlateforme;

    public String getNature() {
        return nature;
    }

    public void setNature(String nature) {
        this.nature = nature;
    }

    public DateEffetXmlDTO getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(DateEffetXmlDTO dateEffet) {
        this.dateEffet = dateEffet;
    }

    public InfoAdressageXmlDTO getInfoAdressage() {
        return infoAdressage;
    }

    public void setInfoAdressage(InfoAdressageXmlDTO infoAdressage) {
        this.infoAdressage = infoAdressage;
    }

    public String getIdPlateforme() {
        return idPlateforme;
    }

    public void setIdPlateforme(String idPlateforme) {
        this.idPlateforme = idPlateforme;
    }
}
