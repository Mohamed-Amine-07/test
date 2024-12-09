package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSiretResponse;
import java.io.Serializable;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnuaireAddressLineDTO implements Serializable {

    private static final long serialVersionUID = 6852070254549829529L;

    private AnnuaireCodeRoutageDTO codeRoutage;
    private String creePar;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateCreation;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateDebutEffet;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateDerniereModification;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFinEffet;

    private AnnuaireSiretResponse etablissement;
    private String identifiantAdressage;
    private String modifieePar;
    private AnnuairePlatformDTO plateforme;
    private String siren;
    private String siret;
    private String suffixeAdressage;
    private AnnuaireSirenWithOutSirenDTO uniteLegale;

    public AnnuaireAddressLineDTO() {}

    public AnnuaireAddressLineDTO(
        AnnuaireCodeRoutageDTO codeRoutage,
        String creePar,
        LocalDate dateCreation,
        LocalDate dateDebutEffet,
        LocalDate dateDerniereModification,
        LocalDate dateFinEffet,
        AnnuaireSiretResponse etablissement,
        String identifiantAdressage,
        String modifieePar,
        AnnuairePlatformDTO plateforme,
        String siren,
        String siret,
        String suffixeAdressage,
        AnnuaireSirenWithOutSirenDTO uniteLegale
    ) {
        this.codeRoutage = codeRoutage;
        this.creePar = creePar;
        this.dateCreation = dateCreation;
        this.dateDebutEffet = dateDebutEffet;
        this.dateDerniereModification = dateDerniereModification;
        this.dateFinEffet = dateFinEffet;
        this.etablissement = etablissement;
        this.identifiantAdressage = identifiantAdressage;
        this.modifieePar = modifieePar;
        this.plateforme = plateforme;
        this.siren = siren;
        this.siret = siret;
        this.suffixeAdressage = suffixeAdressage;
        this.uniteLegale = uniteLegale;
    }

    public AnnuaireCodeRoutageDTO getCodeRoutage() {
        return this.codeRoutage;
    }

    public void setCodeRoutage(AnnuaireCodeRoutageDTO codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public String getCreePar() {
        return this.creePar;
    }

    public void setCreePar(String creePar) {
        this.creePar = creePar;
    }

    public LocalDate getDateCreation() {
        return this.dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDate getDateDebutEffet() {
        return this.dateDebutEffet;
    }

    public void setDateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public LocalDate getDateDerniereModification() {
        return this.dateDerniereModification;
    }

    public void setDateDerniereModification(LocalDate dateDerniereModification) {
        this.dateDerniereModification = dateDerniereModification;
    }

    public LocalDate getDateFinEffet() {
        return this.dateFinEffet;
    }

    public void setDateFinEffet(LocalDate dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public AnnuaireSiretResponse getEtablissement() {
        return this.etablissement;
    }

    public void setEtablissement(AnnuaireSiretResponse etablissement) {
        this.etablissement = etablissement;
    }

    public String getIdentifiantAdressage() {
        return this.identifiantAdressage;
    }

    public void setIdentifiantAdressage(String identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public String getModifieePar() {
        return this.modifieePar;
    }

    public void setModifieePar(String modifieePar) {
        this.modifieePar = modifieePar;
    }

    public AnnuairePlatformDTO getPlateforme() {
        return this.plateforme;
    }

    public void setPlateforme(AnnuairePlatformDTO plateforme) {
        this.plateforme = plateforme;
    }

    public String getSiren() {
        return this.siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getSiret() {
        return this.siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getSuffixeAdressage() {
        return this.suffixeAdressage;
    }

    public void setSuffixeAdressage(String suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    public AnnuaireSirenWithOutSirenDTO getUniteLegale() {
        return this.uniteLegale;
    }

    public void setUniteLegale(AnnuaireSirenWithOutSirenDTO uniteLegale) {
        this.uniteLegale = uniteLegale;
    }
}
