package com.generix.legalreferential.service.dto.custom.flux13;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import java.io.Serializable;


@XmlAccessorType(XmlAccessType.FIELD)
public class ElementWithQualifiantXmlDTO implements Serializable {

    private static final long serialVersionUID = 1763606010805662018L;

    @XmlAttribute(name = "qualifiant")
    private String qualifiant;

    @XmlValue
    private String value;

    public ElementWithQualifiantXmlDTO(String value, String qualifiant) {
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
