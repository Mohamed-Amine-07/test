package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.FormatFile;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import org.springdoc.api.annotations.ParameterObject;

@ParameterObject
public class CustomAddressLineCriteria implements Serializable {

    private static final long serialVersionUID = -5259855971522294227L;
    private FormatFile formatFile;
    private String sirenDestinataire;
    private String raisonSocialeDestinataire;
    private TypeEntiteDestinataire typeEntiteDestinataire;
    private String siretDestinataire;
    private String codeRoutageDestinataire;
    private boolean stricteRecherche;
    private String libelleCodeRoutageDestinataire;
    private String libelleAdresse;
    private String codePostal;
    private String libelleCommune;
    private String libellePays;

    public CustomAddressLineCriteria() {}

    public CustomAddressLineCriteria(
        FormatFile formatFile,
        String sirenDestinataire,
        String raisonSocialeDestinataire,
        TypeEntiteDestinataire typeEntiteDestinataire,
        String siretDestinataire,
        String codeRoutageDestinataire,
        boolean stricteRecherche,
        String libelleCodeRoutageDestinataire,
        String libelleAdresse,
        String codePostal,
        String libelleCommune,
        String libellePays
    ) {
        this.formatFile = formatFile;
        this.sirenDestinataire = sirenDestinataire;
        this.raisonSocialeDestinataire = raisonSocialeDestinataire;
        this.typeEntiteDestinataire = typeEntiteDestinataire;
        this.siretDestinataire = siretDestinataire;
        this.codeRoutageDestinataire = codeRoutageDestinataire;
        this.stricteRecherche = stricteRecherche;
        this.libelleCodeRoutageDestinataire = libelleCodeRoutageDestinataire;
        this.libelleAdresse = libelleAdresse;
        this.codePostal = codePostal;
        this.libelleCommune = libelleCommune;
        this.libellePays = libellePays;
    }

    public FormatFile getFormatFile() {
        return formatFile;
    }

    public void setFormatFile(FormatFile formatFile) {
        this.formatFile = formatFile;
    }

    public String getSirenDestinataire() {
        return sirenDestinataire;
    }

    public void setSirenDestinataire(String sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    public String getRaisonSocialeDestinataire() {
        return raisonSocialeDestinataire;
    }

    public void setRaisonSocialeDestinataire(String raisonSocialeDestinataire) {
        this.raisonSocialeDestinataire = raisonSocialeDestinataire;
    }

    public TypeEntiteDestinataire getTypeEntiteDestinataire() {
        return typeEntiteDestinataire;
    }

    public String getTypeEntiteDestinataireString() {
        if (typeEntiteDestinataire != null) {
            return typeEntiteDestinataire.toString().toUpperCase();
        } else {
            return null;
        }
    }

    public void setTypeEntiteDestinataire(TypeEntiteDestinataire typeEntiteDestinataire) {
        this.typeEntiteDestinataire = typeEntiteDestinataire;
    }

    public String getSiretDestinataire() {
        return siretDestinataire;
    }

    public void setSiretDestinataire(String siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public String getCodeRoutageDestinataire() {
        return codeRoutageDestinataire;
    }

    public void setCodeRoutageDestinataire(String codeRoutageDestinataire) {
        this.codeRoutageDestinataire = codeRoutageDestinataire;
    }

    public boolean isStricteRecherche() {
        return stricteRecherche;
    }

    public void setStricteRecherche(boolean stricteRecherche) {
        this.stricteRecherche = stricteRecherche;
    }

    public String getLibelleCodeRoutageDestinataire() {
        return libelleCodeRoutageDestinataire;
    }

    public void setLibelleCodeRoutageDestinataire(String libelleCodeRoutageDestinataire) {
        this.libelleCodeRoutageDestinataire = libelleCodeRoutageDestinataire;
    }

    public String getLibelleAdresse() {
        return libelleAdresse;
    }

    public void setLibelleAdresse(String libelleAdresse) {
        this.libelleAdresse = libelleAdresse;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getLibelleCommune() {
        return libelleCommune;
    }

    public void setLibelleCommune(String libelleCommune) {
        this.libelleCommune = libelleCommune;
    }

    public String getLibellePays() {
        return libellePays;
    }

    public void setLibellePays(String libellePays) {
        this.libellePays = libellePays;
    }
}
