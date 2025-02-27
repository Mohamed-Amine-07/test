package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class BlocLignesAnnuaireXmlDTO implements Serializable {

    private static final long serialVersionUID = 1453359966882797730L;

    @XmlElement(name = "LigneAnnuaire")
    private List<LigneAnnuaireXmlDTO> lignesAdressage;

    public BlocLignesAnnuaireXmlDTO() {}

    public BlocLignesAnnuaireXmlDTO(List<LigneAnnuaireXmlDTO> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
    }

    public List<LigneAnnuaireXmlDTO> getLignesAdressage() {
        return lignesAdressage;
    }

    public void setLignesAdressage(List<LigneAnnuaireXmlDTO> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
    }
}
