package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CustomAddressLineDTO implements Serializable {

    private static final long serialVersionUID = -8235588346505052302L;

    private String codeLigneAdressage; // from AdresseLine
    private String sirenDestinataire; // from siren
    private String raisonSocialeDestinataire; // from siren
    private String typeEntiteDestinataire; // from siren
    private String siretDestinataire; // from siret
    private String libelleAdresse1Destinataire; // from siret
    private String libelleAdresse2Destinataire; // from siret
    private String libelleAdresse3Destinataire; // from siret
    private String codePostalDestinataire; // from siret
    private String libelleCommuneDestinataire; // from siret
    private String libellePaysDestinataire; // from siret
    private String codeRoutageDestinataire; // from routing code
    private String libelleCodeRoutageDestinataire; // from routing code
    private String typeCodeRoutageDestinataire; // from routing code
    private String typeDestinatairePlateforme; // from adresse line
    private String identifiantDestinatairePlateforme; // from adresse line
    private String raisonSocialePlateforme; // from adresse line
    private String dateDebutUtilisationPlateforme; // from adresse line
    private String dateFinUtilisationPlateforme; // from adresse line
    private Boolean statutEngagement;
    private Boolean statutService;
    private Boolean gestionEngagementService;
    private Boolean statutMoa;
    private Boolean statutMoaUnique;
    private Boolean gestionStatutMisePaiement;

    public CustomAddressLineDTO() {
        //
    }

    public String getCodeLigneAdressage() {
        return codeLigneAdressage;
    }

    public void setCodeLigneAdressage(String codeLigneAdressage) {
        this.codeLigneAdressage = codeLigneAdressage;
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

    public String getTypeEntiteDestinataire() {
        return typeEntiteDestinataire;
    }

    public void setTypeEntiteDestinataire(String typeEntiteDestinataire) {
        this.typeEntiteDestinataire = typeEntiteDestinataire;
    }

    public String getSiretDestinataire() {
        return siretDestinataire;
    }

    public void setSiretDestinataire(String siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public String getLibelleAdresse1Destinataire() {
        return libelleAdresse1Destinataire;
    }

    public void setLibelleAdresse1Destinataire(String libelleAdresse1Destinataire) {
        this.libelleAdresse1Destinataire = libelleAdresse1Destinataire;
    }

    public String getLibelleAdresse2Destinataire() {
        return libelleAdresse2Destinataire;
    }

    public void setLibelleAdresse2Destinataire(String libelleAdresse2Destinataire) {
        this.libelleAdresse2Destinataire = libelleAdresse2Destinataire;
    }

    public String getLibelleAdresse3Destinataire() {
        return libelleAdresse3Destinataire;
    }

    public void setLibelleAdresse3Destinataire(String libelleAdresse3Destinataire) {
        this.libelleAdresse3Destinataire = libelleAdresse3Destinataire;
    }

    public String getCodePostalDestinataire() {
        return codePostalDestinataire;
    }

    public void setCodePostalDestinataire(String codePostalDestinataire) {
        this.codePostalDestinataire = codePostalDestinataire;
    }

    public String getLibelleCommuneDestinataire() {
        return libelleCommuneDestinataire;
    }

    public void setLibelleCommuneDestinataire(String libelleCommuneDestinataire) {
        this.libelleCommuneDestinataire = libelleCommuneDestinataire;
    }

    public String getLibellePaysDestinataire() {
        return libellePaysDestinataire;
    }

    public void setLibellePaysDestinataire(String libellePaysDestinataire) {
        this.libellePaysDestinataire = libellePaysDestinataire;
    }

    public String getCodeRoutageDestinataire() {
        return codeRoutageDestinataire;
    }

    public void setCodeRoutageDestinataire(String codeRoutageDestinataire) {
        this.codeRoutageDestinataire = codeRoutageDestinataire;
    }

    public String getLibelleCodeRoutageDestinataire() {
        return libelleCodeRoutageDestinataire;
    }

    public void setLibelleCodeRoutageDestinataire(String libelleCodeRoutageDestinataire) {
        this.libelleCodeRoutageDestinataire = libelleCodeRoutageDestinataire;
    }

    public String getTypeCodeRoutageDestinataire() {
        return typeCodeRoutageDestinataire;
    }

    public void setTypeCodeRoutageDestinataire(String typeCodeRoutageDestinataire) {
        this.typeCodeRoutageDestinataire = typeCodeRoutageDestinataire;
    }

    public String getTypeDestinatairePlateforme() {
        return typeDestinatairePlateforme;
    }

    public void setTypeDestinatairePlateforme(String typeDestinatairePlateforme) {
        this.typeDestinatairePlateforme = typeDestinatairePlateforme;
    }

    public String getIdentifiantDestinatairePlateforme() {
        return identifiantDestinatairePlateforme;
    }

    public void setIdentifiantDestinatairePlateforme(String identifiantDestinatairePlateforme) {
        this.identifiantDestinatairePlateforme = identifiantDestinatairePlateforme;
    }

    public String getRaisonSocialePlateforme() {
        return raisonSocialePlateforme;
    }

    public void setRaisonSocialePlateforme(String raisonSocialePlateforme) {
        this.raisonSocialePlateforme = raisonSocialePlateforme;
    }

    public String getDateDebutUtilisationPlateforme() {
        return dateDebutUtilisationPlateforme;
    }

    public void setDateDebutUtilisationPlateforme(String dateDebutUtilisationPlateforme) {
        this.dateDebutUtilisationPlateforme = dateDebutUtilisationPlateforme;
    }

    public String getDateFinUtilisationPlateforme() {
        return dateFinUtilisationPlateforme;
    }

    public void setDateFinUtilisationPlateforme(String dateFinUtilisationPlateforme) {
        this.dateFinUtilisationPlateforme = dateFinUtilisationPlateforme;
    }

    public Boolean getStatutEngagement() {
        return statutEngagement;
    }

    public void setStatutEngagement(Boolean statutEngagement) {
        this.statutEngagement = statutEngagement;
    }

    public Boolean getStatutService() {
        return statutService;
    }

    public void setStatutService(Boolean statutService) {
        this.statutService = statutService;
    }

    public Boolean getGestionEngagementService() {
        return gestionEngagementService;
    }

    public void setGestionEngagementService(Boolean gestionEngagementService) {
        this.gestionEngagementService = gestionEngagementService;
    }

    public Boolean getStatutMoa() {
        return statutMoa;
    }

    public void setStatutMoa(Boolean statutMoa) {
        this.statutMoa = statutMoa;
    }

    public Boolean getStatutMoaUnique() {
        return statutMoaUnique;
    }

    public void setStatutMoaUnique(Boolean statutMoaUnique) {
        this.statutMoaUnique = statutMoaUnique;
    }

    public Boolean getGestionStatutMisePaiement() {
        return gestionStatutMisePaiement;
    }

    public void setGestionStatutMisePaiement(Boolean gestionStatutMisePaiement) {
        this.gestionStatutMisePaiement = gestionStatutMisePaiement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CustomAddressLineDTO that = (CustomAddressLineDTO) o;
        return Objects.equals(codeLigneAdressage, that.codeLigneAdressage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codeLigneAdressage);
    }

    @Override
    public String toString() {
        return (
            "CustomAddressLineDTO{" +
            "codeLigneAdressage='" +
            codeLigneAdressage +
            '\'' +
            ", sirenDestinataire='" +
            sirenDestinataire +
            '\'' +
            ", raisonSocialeDestinataire='" +
            raisonSocialeDestinataire +
            '\'' +
            ", typeEntiteDestinataire='" +
            typeEntiteDestinataire +
            '\'' +
            ", siretDestinataire='" +
            siretDestinataire +
            '\'' +
            ", libelleAdresse1Destinataire='" +
            libelleAdresse1Destinataire +
            '\'' +
            ", libelleAdresse2Destinataire='" +
            libelleAdresse2Destinataire +
            '\'' +
            ", libelleAdresse3Destinataire='" +
            libelleAdresse3Destinataire +
            '\'' +
            ", codePostalDestinataire='" +
            codePostalDestinataire +
            '\'' +
            ", libelleCommuneDestinataire='" +
            libelleCommuneDestinataire +
            '\'' +
            ", libellePaysDestinataire='" +
            libellePaysDestinataire +
            '\'' +
            ", codeRoutageDestinataire='" +
            codeRoutageDestinataire +
            '\'' +
            ", libelleCodeRoutageDestinataire='" +
            libelleCodeRoutageDestinataire +
            '\'' +
            ", typeCodeRoutageDestinataire='" +
            typeCodeRoutageDestinataire +
            '\'' +
            ", typeDestinatairePlateforme='" +
            typeDestinatairePlateforme +
            '\'' +
            ", identifiantDestinatairePlateforme='" +
            identifiantDestinatairePlateforme +
            '\'' +
            ", raisonSocialePlateforme='" +
            raisonSocialePlateforme +
            '\'' +
            ", dateDebutUtilisationPlateforme='" +
            dateDebutUtilisationPlateforme +
            '\'' +
            ", dateFinUtilisationPlateforme='" +
            dateFinUtilisationPlateforme +
            '\'' +
            ", statutEngagement=" +
            statutEngagement +
            ", statutService=" +
            statutService +
            ", gestionEngagementService=" +
            gestionEngagementService +
            ", statutMoa=" +
            statutMoa +
            ", statutMoaUnique=" +
            statutMoaUnique +
            ", gestionStatutMisePaiement=" +
            gestionStatutMisePaiement +
            '}'
        );
    }

    public String toCsvRow() {
        return Stream
            .of(
                codeLigneAdressage,
                sirenDestinataire,
                raisonSocialeDestinataire,
                typeEntiteDestinataire,
                siretDestinataire,
                libelleAdresse1Destinataire,
                libelleAdresse2Destinataire,
                libelleAdresse3Destinataire,
                codePostalDestinataire,
                libelleCommuneDestinataire,
                libellePaysDestinataire,
                codeRoutageDestinataire,
                libelleCodeRoutageDestinataire,
                typeCodeRoutageDestinataire,
                typeDestinatairePlateforme,
                identifiantDestinatairePlateforme,
                raisonSocialePlateforme,
                dateDebutUtilisationPlateforme,
                dateFinUtilisationPlateforme,
                Boolean.toString(statutEngagement),
                Boolean.toString(statutService),
                Boolean.toString(gestionEngagementService),
                Boolean.toString(statutMoa),
                Boolean.toString(statutMoaUnique),
                Boolean.toString(gestionStatutMisePaiement)
            )
            .map(value -> value != null ? value.replaceAll("\"", "\"\"") : null)
            .map(value -> value != null ? Stream.of("\"", ",").anyMatch(value::contains) ? "\"" + value + "\"" : value : null)
            .collect(Collectors.joining(";"));
    }

    public static String headerCsvRow() {
        return Stream
            .of(
                "codeLigneAdressage",
                "sirenDestinataire",
                "raisonSocialeDestinataire",
                "typeEntiteDestinataire",
                "siretDestinataire",
                "libelleAdresse1Destinataire",
                "libelleAdresse2Destinataire",
                "libelleAdresse3Destinataire",
                "codePostalDestinataire",
                "libelleCommuneDestinataire",
                "libellePaysDestinataire",
                "codeRoutageDestinataire",
                "libelleCodeRoutageDestinataire",
                "typeCodeRoutageDestinataire",
                "typeDestinatairePlateforme",
                "identifiantDestinatairePlateforme",
                "raisonSocialePlateforme",
                "dateDebutUtilisationPlateforme",
                "dateFinUtilisationPlateforme",
                "statutEngagement",
                "statutService",
                "gestionEngagementService",
                "statutMoa",
                "statutMoaUnique",
                "gestionStatutMisePaiement"
            )
            .collect(Collectors.joining(";"));
    }
}
