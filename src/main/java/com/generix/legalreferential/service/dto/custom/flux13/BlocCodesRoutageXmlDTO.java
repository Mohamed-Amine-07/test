package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class BlocCodesRoutageXmlDTO implements Serializable {

    private static final long serialVersionUID = 2039228520287425339L;

    @XmlElement(name = "CodesRoutage")
    private List<CodeRoutageXmlDTO> codesRoutage;

    public BlocCodesRoutageXmlDTO() {}

    public BlocCodesRoutageXmlDTO(List<CodeRoutageXmlDTO> codesRoutage) {
        this.codesRoutage = codesRoutage;
    }

    public List<CodeRoutageXmlDTO> getCodesRoutage() {
        return codesRoutage;
    }

    public void setCodesRoutage(List<CodeRoutageXmlDTO> codesRoutage) {
        this.codesRoutage = codesRoutage;
    }
}
