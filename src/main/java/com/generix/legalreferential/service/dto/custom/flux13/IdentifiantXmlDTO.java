package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class IdentifiantXmlDTO implements Serializable {

    @XmlElement(name = "IdLinSIREN")
    private String idLinSIREN;

    @XmlElement(name = "IdLinSIRET")
    private String idLinSIRET;

    @XmlElement(name = "IdLinRoutage")
    private String idLinRoutage;

    @XmlElement(name = "Suffixe")
    private String suffixe;

    public String getIdLinSIREN() {
        return idLinSIREN;
    }

    public void setIdLinSIREN(String idLinSIREN) {
        this.idLinSIREN = idLinSIREN;
    }

    public String getIdLinSIRET() {
        return idLinSIRET;
    }

    public void setIdLinSIRET(String idLinSIRET) {
        this.idLinSIRET = idLinSIRET;
    }

    public String getIdLinRoutage() {
        return idLinRoutage;
    }

    public void setIdLinRoutage(String idLinRoutage) {
        this.idLinRoutage = idLinRoutage;
    }

    public String getSuffixe() {
        return suffixe;
    }

    public void setSuffixe(String suffixe) {
        this.suffixe = suffixe;
    }
}
