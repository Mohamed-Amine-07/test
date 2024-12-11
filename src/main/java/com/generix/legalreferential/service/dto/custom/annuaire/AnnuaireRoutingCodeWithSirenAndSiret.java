package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AnnuaireRoutingCodeWithSirenAndSiret {
    private static final long serialVersionUID = 6353750652191955589L;

    private String identifiantRoutage;
    private String siret;
    private String typeIdentifiantRoutage;
    private String libelleCodeRoutage;
    private Boolean gestionEngagementJuridique;
    private Statut etatAdministratif;
    private String natureEtablissement;
    private AnnuaireAdresseDTO adresse;
    private AnnuaireSirenWithOutSirenDTO uniteLegale;
    private AnnuaireSiretWithSirenDTO etablissement;

    public AnnuaireRoutingCodeWithSirenAndSiret(String identifiantRoutage, String siret, String typeIdentifiantRoutage, String libelleCodeRoutage, Boolean gestionEngagementJuridique, Statut etatAdministratif, String natureEtablissement, AnnuaireAdresseDTO adresse, AnnuaireSiretWithSirenDTO etablissement, AnnuaireSirenWithOutSirenDTO uniteLegale) {
        this.identifiantRoutage = identifiantRoutage;
        this.siret = siret;
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        this.libelleCodeRoutage = libelleCodeRoutage;
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        this.etatAdministratif = etatAdministratif;
        this.natureEtablissement = natureEtablissement;
        this.adresse = adresse;
        this.etablissement = etablissement;
        this.uniteLegale = uniteLegale;
    }

    public AnnuaireRoutingCodeWithSirenAndSiret() {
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

    public AnnuaireSiretWithSirenDTO getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(AnnuaireSiretWithSirenDTO etablissement) {
        this.etablissement = etablissement;
    }

    public String getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(String natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public AnnuaireSirenWithOutSirenDTO getUniteLegale() {
        return uniteLegale;
    }

    public void setUniteLegale(AnnuaireSirenWithOutSirenDTO uniteLegale) {
        this.uniteLegale = uniteLegale;
    }
}
