package com.generix.legalreferential.service.dto.custom.annuaire.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireAdresseDTO;
import java.io.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnuaireRoutingCodeWithSirenAndSiretCommon implements Serializable {

    @Serial
    private static final long serialVersionUID = 72773031533558251L;

    private String identifiantRoutage;
    private String siret;
    private String typeIdentifiantRoutage;
    private String libelleCodeRoutage;
    private Boolean gestionEngagementJuridique;
    private Statut etatAdministratif;
    private AnnuaireAdresseDTO adresse;

    public AnnuaireRoutingCodeWithSirenAndSiretCommon() {}

    public AnnuaireRoutingCodeWithSirenAndSiretCommon(
        String identifiantRoutage,
        String siret,
        String typeIdentifiantRoutage,
        String libelleCodeRoutage,
        Boolean gestionEngagementJuridique,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse
    ) {
        this.identifiantRoutage = identifiantRoutage;
        this.siret = siret;
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getTypeIdentifiantRoutage() {
        return typeIdentifiantRoutage;
    }

    public void setTypeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
    }

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public Statut getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return (
            "AnnuaireRoutingCodeWithSirenAndSiretCommon{" +
            "identifiantRoutage='" +
            identifiantRoutage +
            '\'' +
            ", siret='" +
            siret +
            '\'' +
            ", typeIdentifiantRoutage='" +
            typeIdentifiantRoutage +
            '\'' +
            ", libelleCodeRoutage='" +
            libelleCodeRoutage +
            '\'' +
            ", gestionEngagementJuridique=" +
            gestionEngagementJuridique +
            ", etatAdministratif=" +
            etatAdministratif +
            ", adresse=" +
            adresse +
            '}'
        );
    }
}
