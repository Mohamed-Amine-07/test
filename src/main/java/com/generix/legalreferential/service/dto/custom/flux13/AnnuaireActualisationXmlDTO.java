package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "AnnuaireActualisation")
@XmlAccessorType(XmlAccessType.FIELD)
public class AnnuaireActualisationXmlDTO implements Serializable {

    @XmlElement(name = "BlocCodesRoutage")
    private BlocCodesRoutageXmlDTO blocCodesRoutage;

    @XmlElement(name = "BlocLignesAnnuaire")
    private BlocLignesAnnuaireXmlDTO blocLignesAnnuaire;

    public BlocCodesRoutageXmlDTO getBlocCodesRoutage() {
        return blocCodesRoutage;
    }

    public void setBlocCodesRoutage(BlocCodesRoutageXmlDTO blocCodesRoutage) {
        this.blocCodesRoutage = blocCodesRoutage;
    }

    public BlocLignesAnnuaireXmlDTO getBlocLignesAnnuaire() {
        return blocLignesAnnuaire;
    }

    public void setBlocLignesAnnuaire(BlocLignesAnnuaireXmlDTO blocLignesAnnuaire) {
        this.blocLignesAnnuaire = blocLignesAnnuaire;
    }
}
