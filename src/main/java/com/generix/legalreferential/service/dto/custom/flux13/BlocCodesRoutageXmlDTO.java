package com.generix.legalreferential.service.dto.custom.flux13;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import java.io.Serializable;
import java.util.List;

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
