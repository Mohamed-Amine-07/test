package com.generix.legalreferential.service.dto.custom.flux13;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import java.io.Serializable;
@XmlAccessorType(XmlAccessType.FIELD)
public class IdentifiantXmlDTO implements Serializable {

    private static final long serialVersionUID = 5312518757626687337L;

    @XmlElement(name = "IdLinSIREN")
    private ElementWithQualifiantXmlDTO idLinSIREN;

    @XmlElement(name = "IdLinSIRET")
    private ElementWithQualifiantXmlDTO idLinSIRET;

    @XmlElement(name = "IdLinRoutage")
    private ElementWithQualifiantXmlDTO idLinRoutage;

    @XmlElement(name = "Suffixe")
    private String suffixe;

    public ElementWithQualifiantXmlDTO getIdLinSIREN() {
        return idLinSIREN;
    }

    public void setIdLinSIREN(ElementWithQualifiantXmlDTO idLinSIREN) {
        this.idLinSIREN = idLinSIREN;
    }

    public ElementWithQualifiantXmlDTO getIdLinSIRET() {
        return idLinSIRET;
    }

    public void setIdLinSIRET(ElementWithQualifiantXmlDTO idLinSIRET) {
        this.idLinSIRET = idLinSIRET;
    }

    public ElementWithQualifiantXmlDTO getIdLinRoutage() {
        return idLinRoutage;
    }

    public void setIdLinRoutage(ElementWithQualifiantXmlDTO idLinRoutage) {
        this.idLinRoutage = idLinRoutage;
    }

    public String getSuffixe() {
        return suffixe;
    }

    public void setSuffixe(String suffixe) {
        this.suffixe = suffixe;
    }
}
