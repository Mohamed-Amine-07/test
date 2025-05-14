package com.generix.legalreferential.service.dto.custom.flux13;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

@XmlRootElement(name = "AnnuaireActualisation")
@XmlAccessorType(XmlAccessType.FIELD)
public class AnnuaireActualisationXmlDTO implements Serializable {

    private static final long serialVersionUID = 5432684377037156855L;

    @XmlElement(name = "BlocCodesRoutage")
    private BlocCodesRoutageXmlDTO blocCodesRoutage;

    @XmlElement(name = "BlocLignesAnnuaire")
    private BlocLignesAnnuaireXmlDTO blocLignesAnnuaire;

    @XmlAttribute(name = "xmlns:ac")
    private String xmlnsAc = "annuaire-common";

    @XmlAttribute(name = "xmlns:xsi")
    private String xmlnsXsi = "http://www.w3.org/2001/XMLSchema-instance";

    public BlocCodesRoutageXmlDTO getBlocCodesRoutage() {
        return blocCodesRoutage;
    }

    public void setBlocCodesRoutage(BlocCodesRoutageXmlDTO blocCodesRoutage) {
        this.blocCodesRoutage = blocCodesRoutage;
    }

    public BlocLignesAnnuaireXmlDTO getBlocLignesAnnuaire() {
        return blocLignesAnnuaire;
    }

    public void setBlocLignesAnnuaire(BlocLignesAnnuaireXmlDTO blocLignesAnnuaire) {
        this.blocLignesAnnuaire = blocLignesAnnuaire;
    }

    public String getXmlnsAc() {
        return xmlnsAc;
    }

    public void setXmlnsAc(String xmlnsAc) {
        this.xmlnsAc = xmlnsAc;
    }

    public String getXmlnsXsi() {
        return xmlnsXsi;
    }

    public void setXmlnsXsi(String xmlnsXsi) {
        this.xmlnsXsi = xmlnsXsi;
    }
}
