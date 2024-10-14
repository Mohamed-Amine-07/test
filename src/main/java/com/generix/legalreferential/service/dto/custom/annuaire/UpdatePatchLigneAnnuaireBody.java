package com.generix.legalreferential.service.dto.custom.annuaire;

import java.util.HashMap;
import java.util.Map;

public class UpdatePatchLigneAnnuaireBody {

    private String identifiantAdressage;
    private String siren;
    private String siret;
    private String suffixeAdressage;
    private String dateCreation;
    private String dateDebutEffet;
    private String dateFinEffet;
    private String creePar;
    private String modifieePar;
    private String dateDerniereModification;


    private String identifiantRoutage;
    private String typeIdentifiantRoutage;
    private String libelleCodeRoutage;
    private boolean gestionEngagementJuridique;
    private String etatAdministratif;

    private String adresseLigneAdresse1;
    private String ligneAdresse2;
    private String ligneAdresse3;
    private String codePostal;
    private String subDivisionPays;
    private String localite;
    private String codePays;
    private String libellePays;

    private String typePlateforme;
    private String matriculePlateforme;
    private String raisonSocialePlateforme;
    private String nomCommercialPlateforme;
    private String contactOuUrlPlateforme;
    private String statutPlateforme;

    private String raisonSociale;
    private String typeEntite;

    private String denomination;
    private String typeEtablissement;
    private String diffusible;

    private boolean moa;
    private boolean uniquement;
    private boolean gestionStatutMiseEnPaiement;
    private boolean gestionEngagementJuridiqueOuService;
    private boolean gestionCodeService;

    public String getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public String getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(String dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public String getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(String dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public String getCreePar() {
        return creePar;
    }

    public void setCreePar(String creePar) {
        this.creePar = creePar;
    }

    public String getModifieePar() {
        return modifieePar;
    }

    public void setModifieePar(String modifieePar) {
        this.modifieePar = modifieePar;
    }

    public String getDateDerniereModification() {
        return dateDerniereModification;
    }

    public void setDateDerniereModification(String dateDerniereModification) {
        this.dateDerniereModification = dateDerniereModification;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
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

    public boolean isGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public String getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(String etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public String getAdresseLigneAdresse1() {
        return adresseLigneAdresse1;
    }

    public void setAdresseLigneAdresse1(String adresseLigneAdresse1) {
        this.adresseLigneAdresse1 = adresseLigneAdresse1;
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

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getSubDivisionPays() {
        return subDivisionPays;
    }

    public void setSubDivisionPays(String subDivisionPays) {
        this.subDivisionPays = subDivisionPays;
    }

    public String getLocalite() {
        return localite;
    }

    public void setLocalite(String localite) {
        this.localite = localite;
    }

    public String getCodePays() {
        return codePays;
    }

    public void setCodePays(String codePays) {
        this.codePays = codePays;
    }

    public String getLibellePays() {
        return libellePays;
    }

    public void setLibellePays(String libellePays) {
        this.libellePays = libellePays;
    }

    public String getTypePlateforme() {
        return typePlateforme;
    }

    public void setTypePlateforme(String typePlateforme) {
        this.typePlateforme = typePlateforme;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public String getRaisonSocialePlateforme() {
        return raisonSocialePlateforme;
    }

    public void setRaisonSocialePlateforme(String raisonSocialePlateforme) {
        this.raisonSocialePlateforme = raisonSocialePlateforme;
    }

    public String getNomCommercialPlateforme() {
        return nomCommercialPlateforme;
    }

    public void setNomCommercialPlateforme(String nomCommercialPlateforme) {
        this.nomCommercialPlateforme = nomCommercialPlateforme;
    }

    public String getContactOuUrlPlateforme() {
        return contactOuUrlPlateforme;
    }

    public void setContactOuUrlPlateforme(String contactOuUrlPlateforme) {
        this.contactOuUrlPlateforme = contactOuUrlPlateforme;
    }

    public String getStatutPlateforme() {
        return statutPlateforme;
    }

    public void setStatutPlateforme(String statutPlateforme) {
        this.statutPlateforme = statutPlateforme;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public String getTypeEtablissement() {
        return typeEtablissement;
    }

    public void setTypeEtablissement(String typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public String getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(String diffusible) {
        this.diffusible = diffusible;
    }

    public boolean isMoa() {
        return moa;
    }

    public void setMoa(boolean moa) {
        this.moa = moa;
    }

    public boolean isUniquement() {
        return uniquement;
    }

    public void setUniquement(boolean uniquement) {
        this.uniquement = uniquement;
    }

    public boolean isGestionStatutMiseEnPaiement() {
        return gestionStatutMiseEnPaiement;
    }

    public void setGestionStatutMiseEnPaiement(boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public boolean isGestionEngagementJuridiqueOuService() {
        return gestionEngagementJuridiqueOuService;
    }

    public void setGestionEngagementJuridiqueOuService(boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public boolean isGestionCodeService() {
        return gestionCodeService;
    }

    public void setGestionCodeService(boolean gestionCodeService) {
        this.gestionCodeService = gestionCodeService;
    }


    public Map<String, Object> filterNonNullFields(UpdatePatchLigneAnnuaireBody updateBody) {
        Map<String, Object> fieldsToUpdate = new HashMap<>();

        // Address Line fields
        if (updateBody.getIdentifiantAdressage() != null) {
            fieldsToUpdate.put("identifiantAdressage", updateBody.getIdentifiantAdressage());
        }
        if (updateBody.getSiren() != null) {
            fieldsToUpdate.put("siren", updateBody.getSiren());
        }
        if (updateBody.getSiret() != null) {
            fieldsToUpdate.put("siret", updateBody.getSiret());
        }
        if (updateBody.getSuffixeAdressage() != null) {
            fieldsToUpdate.put("suffixeAdressage", updateBody.getSuffixeAdressage());
        }
        if (updateBody.getDateCreation() != null) {
            fieldsToUpdate.put("dateCreation", updateBody.getDateCreation());
        }
        if (updateBody.getDateDebutEffet() != null) {
            fieldsToUpdate.put("dateDebutEffet", updateBody.getDateDebutEffet());
        }
        if (updateBody.getDateFinEffet() != null) {
            fieldsToUpdate.put("dateFinEffet", updateBody.getDateFinEffet());
        }
        if (updateBody.getCreePar() != null) {
            fieldsToUpdate.put("creePar", updateBody.getCreePar());
        }
        if (updateBody.getModifieePar() != null) {
            fieldsToUpdate.put("modifieePar", updateBody.getModifieePar());
        }
        if (updateBody.getDateDerniereModification() != null) {
            fieldsToUpdate.put("dateDerniereModification", updateBody.getDateDerniereModification());
        }

        // Routing Code fields
        if (updateBody.getIdentifiantRoutage() != null) {
            fieldsToUpdate.put("identifiantRoutage", updateBody.getIdentifiantRoutage());
        }
        if (updateBody.getTypeIdentifiantRoutage() != null) {
            fieldsToUpdate.put("typeIdentifiantRoutage", updateBody.getTypeIdentifiantRoutage());
        }
        if (updateBody.getLibelleCodeRoutage() != null) {
            fieldsToUpdate.put("libelleCodeRoutage", updateBody.getLibelleCodeRoutage());
        }
        if (updateBody.isGestionEngagementJuridique()) {
            fieldsToUpdate.put("gestionEngagementJuridique", updateBody.isGestionEngagementJuridique());
        }
        if (updateBody.getEtatAdministratif() != null) {
            fieldsToUpdate.put("etatAdministratif", updateBody.getEtatAdministratif());
        }

        // Address fields
        if (updateBody.getAdresseLigneAdresse1() != null) {
            fieldsToUpdate.put("adresseLigneAdresse1", updateBody.getAdresseLigneAdresse1());
        }
        if (updateBody.getLigneAdresse2() != null) {
            fieldsToUpdate.put("ligneAdresse2", updateBody.getLigneAdresse2());
        }
        if (updateBody.getLigneAdresse3() != null) {
            fieldsToUpdate.put("ligneAdresse3", updateBody.getLigneAdresse3());
        }
        if (updateBody.getCodePostal() != null) {
            fieldsToUpdate.put("codePostal", updateBody.getCodePostal());
        }
        if (updateBody.getSubDivisionPays() != null) {
            fieldsToUpdate.put("subDivisionPays", updateBody.getSubDivisionPays());
        }
        if (updateBody.getLocalite() != null) {
            fieldsToUpdate.put("localite", updateBody.getLocalite());
        }
        if (updateBody.getCodePays() != null) {
            fieldsToUpdate.put("codePays", updateBody.getCodePays());
        }
        if (updateBody.getLibellePays() != null) {
            fieldsToUpdate.put("libellePays", updateBody.getLibellePays());
        }

        // Platform fields
        if (updateBody.getTypePlateforme() != null) {
            fieldsToUpdate.put("typePlateforme", updateBody.getTypePlateforme());
        }
        if (updateBody.getMatriculePlateforme() != null) {
            fieldsToUpdate.put("matriculePlateforme", updateBody.getMatriculePlateforme());
        }
        if (updateBody.getRaisonSocialePlateforme() != null) {
            fieldsToUpdate.put("raisonSocialePlateforme", updateBody.getRaisonSocialePlateforme());
        }
        if (updateBody.getNomCommercialPlateforme() != null) {
            fieldsToUpdate.put("nomCommercialPlateforme", updateBody.getNomCommercialPlateforme());
        }
        if (updateBody.getContactOuUrlPlateforme() != null) {
            fieldsToUpdate.put("contactOuUrlPlateforme", updateBody.getContactOuUrlPlateforme());
        }
        if (updateBody.getStatutPlateforme() != null) {
            fieldsToUpdate.put("statutPlateforme", updateBody.getStatutPlateforme());
        }

        // Legal Unit fields
        if (updateBody.getRaisonSociale() != null) {
            fieldsToUpdate.put("raisonSociale", updateBody.getRaisonSociale());
        }
        if (updateBody.getTypeEntite() != null) {
            fieldsToUpdate.put("typeEntite", updateBody.getTypeEntite());
        }

        // Establishment fields
        if (updateBody.getDenomination() != null) {
            fieldsToUpdate.put("denomination", updateBody.getDenomination());
        }
        if (updateBody.getTypeEtablissement() != null) {
            fieldsToUpdate.put("typeEtablissement", updateBody.getTypeEtablissement());
        }
        if (updateBody.getDiffusible() != null) {
            fieldsToUpdate.put("diffusible", updateBody.getDiffusible());
        }

        // Miscellaneous fields
        if (updateBody.isMoa()) {
            fieldsToUpdate.put("moa", updateBody.isMoa());
        }
        if (updateBody.isUniquement()) {
            fieldsToUpdate.put("uniquement", updateBody.isUniquement());
        }
        if (updateBody.isGestionStatutMiseEnPaiement()) {
            fieldsToUpdate.put("gestionStatutMiseEnPaiement", updateBody.isGestionStatutMiseEnPaiement());
        }
        if (updateBody.isGestionEngagementJuridiqueOuService()) {
            fieldsToUpdate.put("gestionEngagementJuridiqueOuService", updateBody.isGestionEngagementJuridiqueOuService());
        }
        if (updateBody.isGestionCodeService()) {
            fieldsToUpdate.put("gestionCodeService", updateBody.isGestionCodeService());
        }

        return fieldsToUpdate;
    }

}
