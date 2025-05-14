package com.generix.legalreferential.service.dto.custom.flux13;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import java.io.Serializable;
@XmlAccessorType(XmlAccessType.FIELD)
public class InfoAdressageXmlDTO implements Serializable {

    private static final long serialVersionUID = 3558024338517900192L;

    @XmlElement(name = "Identifiant")
    private IdentifiantXmlDTO identifiant;

    public IdentifiantXmlDTO getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(IdentifiantXmlDTO identifiant) {
        this.identifiant = identifiant;
    }
}
