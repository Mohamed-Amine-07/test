package com.generix.legalreferential.service.dto.custom.flux13;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
public class IdentifiantElementXmlDTO {

    @XmlAttribute(name = "qualifiant")
    private String qualifiant;

    @XmlValue
    private String value;

    public IdentifiantElementXmlDTO(String value, String qualifiant) {
        this.value = value;
        this.qualifiant = qualifiant;
    }

    public String getQualifiant() {
        return qualifiant;
    }

    public void setQualifiant(String qualifiant) {
        this.qualifiant = qualifiant;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
