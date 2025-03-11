package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.domain.enumeration.Nature;
import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class LigneAnnuaireXmlDTO implements Serializable {

    private static final long serialVersionUID = 4344345713146588964L;

    @XmlElement(name = "Nature")
    private Nature nature;

    @XmlElement(name = "DateEffet")
    private DateEffetXmlDTO dateEffet;

    @XmlElement(name = "InfoAdressage")
    private InfoAdressageXmlDTO infoAdressage;

    @XmlElement(name = "IdPlateforme")
    private String idPlateforme;

    public LigneAnnuaireXmlDTO() {}

    public Nature getNature() {
        return nature;
    }

    public void setNature(Nature nature) {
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
