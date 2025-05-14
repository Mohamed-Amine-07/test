package com.generix.legalreferential.service.dto.custom.flux13;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
public class DateEffetXmlDTO implements Serializable {

    private static final long serialVersionUID = 2484045406636174667L;

    @XmlElement(name = "DateDebut")
    private String dateDebut;

    @XmlElement(name = "DateFin")
    private String dateFin;

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }
}
