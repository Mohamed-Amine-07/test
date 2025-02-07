package com.generix.legalreferential.service.dto.custom.flux13;

import static com.generix.legalreferential.config.Constants.*;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class IdentifiantXmlDTO implements Serializable {

    private static final long serialVersionUID = 5312518757626687337L;

    @XmlElement(name = "IdLinSIREN")
    private IdentifiantElementXmlDTO idLinSIREN;

    @XmlElement(name = "IdLinSIRET")
    private IdentifiantElementXmlDTO idLinSIRET;

    @XmlElement(name = "IdLinRoutage")
    private IdentifiantElementXmlDTO idLinRoutage;

    @XmlElement(name = "Suffixe")
    private String suffixe;

    public IdentifiantElementXmlDTO getIdLinSIREN() {
        return idLinSIREN;
    }

    public void setIdLinSIREN(IdentifiantElementXmlDTO idLinSIREN) {
        this.idLinSIREN = idLinSIREN;
    }

    public IdentifiantElementXmlDTO getIdLinSIRET() {
        return idLinSIRET;
    }

    public void setIdLinSIRET(IdentifiantElementXmlDTO idLinSIRET) {
        this.idLinSIRET = idLinSIRET;
    }

    public IdentifiantElementXmlDTO getIdLinRoutage() {
        return idLinRoutage;
    }

    public void setIdLinRoutage(IdentifiantElementXmlDTO idLinRoutage) {
        this.idLinRoutage = idLinRoutage;
    }

    public String getSuffixe() {
        return suffixe;
    }

    public void setSuffixe(String suffixe) {
        this.suffixe = suffixe;
    }
}
