package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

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
