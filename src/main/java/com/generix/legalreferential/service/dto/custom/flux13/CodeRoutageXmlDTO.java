package com.generix.legalreferential.service.dto.custom.flux13;

import java.io.Serializable;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class CodeRoutageXmlDTO implements Serializable {

    private static final long serialVersionUID = 27738002628574149L;

    @XmlElement(name = "Statut")
    private String statut;

    @XmlElement(name = "IdSIRET")
    private ElementWithQualifiantXmlDTO idSIRET;

    @XmlElement(name = "IdRoutage")
    private ElementWithQualifiantXmlDTO idRoutage;

    @XmlElement(name = "Nom")
    private String nom;

    @XmlElement(name = "LigneAdresse1")
    private String ligneAdresse1;

    @XmlElement(name = "LigneAdresse2")
    private String ligneAdresse2;

    @XmlElement(name = "LigneAdresse3")
    private String ligneAdresse3;

    @XmlElement(name = "Localite")
    private String localite;

    @XmlElement(name = "CP")
    private String cp;

    @XmlElement(name = "SubdivisionPays")
    private String subdivisionPays;

    @XmlElement(name = "CodePays")
    private String codePays;

    public CodeRoutageXmlDTO() {}

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public ElementWithQualifiantXmlDTO getIdSIRET() {
        return idSIRET;
    }

    public void setIdSIRET(ElementWithQualifiantXmlDTO idSIRET) {
        this.idSIRET = idSIRET;
    }

    public ElementWithQualifiantXmlDTO getIdRoutage() {
        return idRoutage;
    }

    public void setIdRoutage(ElementWithQualifiantXmlDTO idRoutage) {
        this.idRoutage = idRoutage;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getLigneAdresse1() {
        return ligneAdresse1;
    }

    public void setLigneAdresse1(String ligneAdresse1) {
        this.ligneAdresse1 = ligneAdresse1;
    }

    public String getLigneAdresse2() {
        return ligneAdresse2;
    }

    public void setLigneAdresse2(String ligneAdresse2) {
        this.ligneAdresse2 = ligneAdresse2;
    }

    public String getLigneAdresse3() {
        return ligneAdresse3;
    }

    public void setLigneAdresse3(String ligneAdresse3) {
        this.ligneAdresse3 = ligneAdresse3;
    }

    public String getLocalite() {
        return localite;
    }

    public void setLocalite(String localite) {
        this.localite = localite;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getSubdivisionPays() {
        return subdivisionPays;
    }

    public void setSubdivisionPays(String subdivisionPays) {
        this.subdivisionPays = subdivisionPays;
    }

    public String getCodePays() {
        return codePays;
    }

    public void setCodePays(String codePays) {
        this.codePays = codePays;
    }
}
