package com.generix.legalreferential.service.dto.custom.annuaire.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.service.dto.custom.annuaire.common.AnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.response.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnuaireAddressLineDTO implements AnnuaireDTO, Serializable {

    private static final long serialVersionUID = 6852070254549829529L;
    private String identifiantAdressage;
    private String siren;
    private String siret;
    private String suffixeAdressage;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateCreation;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateDebutEffet;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFinEffet;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFinEffective;

    private String creePar;
    private HistorisationResponse historisation;
    private AnnuaireCodeRoutageDTO codeRoutage;
    private AnnuairePlatformDTO plateforme;
    private AnnuaireSirenWithOutSirenDTO uniteLegale;

    private AnnuaireSiretResponse etablissement;

    public AnnuaireAddressLineDTO() {}

    public AnnuaireAddressLineDTO(
        String identifiantAdressage,
        String siren,
        String siret,
        String suffixeAdressage,
        LocalDate dateCreation,
        LocalDate dateDebutEffet,
        LocalDate dateFinEffet,
        LocalDate dateFinEffective,
        String creePar,
        HistorisationResponse historisation,
        AnnuaireCodeRoutageDTO codeRoutage,
        AnnuairePlatformDTO plateforme,
        AnnuaireSirenWithOutSirenDTO uniteLegale,
        AnnuaireSiretResponse etablissement
    ) {
        this.identifiantAdressage = identifiantAdressage;
        this.siren = siren;
        this.siret = siret;
        this.suffixeAdressage = suffixeAdressage;
        this.dateCreation = dateCreation;
        this.dateDebutEffet = dateDebutEffet;
        this.dateFinEffet = dateFinEffet;
        this.dateFinEffective = dateFinEffective;
        this.creePar = creePar;
        this.historisation = historisation;
        this.codeRoutage = codeRoutage;
        this.plateforme = plateforme;
        this.uniteLegale = uniteLegale;
        this.etablissement = etablissement;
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

    public LocalDate getDateFinEffective() {
        return dateFinEffective;
    }

    public void setDateFinEffective(LocalDate dateFinEffective) {
        this.dateFinEffective = dateFinEffective;
    }

    public HistorisationResponse getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationResponse historisation) {
        this.historisation = historisation;
    }
}
