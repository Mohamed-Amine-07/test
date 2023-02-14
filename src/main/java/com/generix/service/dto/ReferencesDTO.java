package com.generix.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.domain.References} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReferencesDTO implements Serializable {

    private Long id;

    @Size(max = 73)
    private String codeLigneAdressage;

    @Min(value = 0L)
    @Max(value = 999999999L)
    private Long numSIREN;

    @Size(max = 100)
    private String raisonSociale;

    @Size(max = 20)
    private String typeEntit;

    @Min(value = 0L)
    @Max(value = 999999999L)
    private Long numSIRET;

    @Size(max = 50)
    private String codeRoutage;

    @Size(max = 100)
    private String libelleCodeRoutage;

    @Size(max = 10)
    private String typeCodeRoutage;

    @Size(max = 7)
    private String statutLigneDeFacturation;

    @Size(max = 3)
    private String flagPlateformeReception;

    @Min(value = 0L)
    @Max(value = 999999999L)
    private Long matriculePlateformeReception;

    @Size(max = 100)
    private String libellePlateformeReception;

    @Size(max = 100)
    private String donneeContactPlateformeReception;

    private Instant dateDebutValidite;

    private Instant dateFinValidite;

    @Size(max = 7)
    private String statutPlateformeReception;

    private Boolean gestionEngagementJuridique;

    private Boolean gestionService;

    private Boolean gestionEngagementJuridiqueOuService;

    private Boolean mOA;

    private Boolean mOAUniquement;

    private Boolean gestionStatutMiseEnPaiement;

    @Size(max = 30)
    private String numTVA;

    @Size(max = 100)
    private String codeGCN;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeLigneAdressage() {
        return codeLigneAdressage;
    }

    public void setCodeLigneAdressage(String codeLigneAdressage) {
        this.codeLigneAdressage = codeLigneAdressage;
    }

    public Long getNumSIREN() {
        return numSIREN;
    }

    public void setNumSIREN(Long numSIREN) {
        this.numSIREN = numSIREN;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getTypeEntit() {
        return typeEntit;
    }

    public void setTypeEntit(String typeEntit) {
        this.typeEntit = typeEntit;
    }

    public Long getNumSIRET() {
        return numSIRET;
    }

    public void setNumSIRET(Long numSIRET) {
        this.numSIRET = numSIRET;
    }

    public String getCodeRoutage() {
        return codeRoutage;
    }

    public void setCodeRoutage(String codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public String getTypeCodeRoutage() {
        return typeCodeRoutage;
    }

    public void setTypeCodeRoutage(String typeCodeRoutage) {
        this.typeCodeRoutage = typeCodeRoutage;
    }

    public String getStatutLigneDeFacturation() {
        return statutLigneDeFacturation;
    }

    public void setStatutLigneDeFacturation(String statutLigneDeFacturation) {
        this.statutLigneDeFacturation = statutLigneDeFacturation;
    }

    public String getFlagPlateformeReception() {
        return flagPlateformeReception;
    }

    public void setFlagPlateformeReception(String flagPlateformeReception) {
        this.flagPlateformeReception = flagPlateformeReception;
    }

    public Long getMatriculePlateformeReception() {
        return matriculePlateformeReception;
    }

    public void setMatriculePlateformeReception(Long matriculePlateformeReception) {
        this.matriculePlateformeReception = matriculePlateformeReception;
    }

    public String getLibellePlateformeReception() {
        return libellePlateformeReception;
    }

    public void setLibellePlateformeReception(String libellePlateformeReception) {
        this.libellePlateformeReception = libellePlateformeReception;
    }

    public String getDonneeContactPlateformeReception() {
        return donneeContactPlateformeReception;
    }

    public void setDonneeContactPlateformeReception(String donneeContactPlateformeReception) {
        this.donneeContactPlateformeReception = donneeContactPlateformeReception;
    }

    public Instant getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(Instant dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public Instant getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(Instant dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public String getStatutPlateformeReception() {
        return statutPlateformeReception;
    }

    public void setStatutPlateformeReception(String statutPlateformeReception) {
        this.statutPlateformeReception = statutPlateformeReception;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public Boolean getGestionService() {
        return gestionService;
    }

    public void setGestionService(Boolean gestionService) {
        this.gestionService = gestionService;
    }

    public Boolean getGestionEngagementJuridiqueOuService() {
        return gestionEngagementJuridiqueOuService;
    }

    public void setGestionEngagementJuridiqueOuService(Boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public Boolean getmOA() {
        return mOA;
    }

    public void setmOA(Boolean mOA) {
        this.mOA = mOA;
    }

    public Boolean getmOAUniquement() {
        return mOAUniquement;
    }

    public void setmOAUniquement(Boolean mOAUniquement) {
        this.mOAUniquement = mOAUniquement;
    }

    public Boolean getGestionStatutMiseEnPaiement() {
        return gestionStatutMiseEnPaiement;
    }

    public void setGestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public String getNumTVA() {
        return numTVA;
    }

    public void setNumTVA(String numTVA) {
        this.numTVA = numTVA;
    }

    public String getCodeGCN() {
        return codeGCN;
    }

    public void setCodeGCN(String codeGCN) {
        this.codeGCN = codeGCN;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReferencesDTO)) {
            return false;
        }

        ReferencesDTO referencesDTO = (ReferencesDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, referencesDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReferencesDTO{" +
            "id=" + getId() +
            ", codeLigneAdressage='" + getCodeLigneAdressage() + "'" +
            ", numSIREN=" + getNumSIREN() +
            ", raisonSociale='" + getRaisonSociale() + "'" +
            ", typeEntit='" + getTypeEntit() + "'" +
            ", numSIRET=" + getNumSIRET() +
            ", codeRoutage='" + getCodeRoutage() + "'" +
            ", libelleCodeRoutage='" + getLibelleCodeRoutage() + "'" +
            ", typeCodeRoutage='" + getTypeCodeRoutage() + "'" +
            ", statutLigneDeFacturation='" + getStatutLigneDeFacturation() + "'" +
            ", flagPlateformeReception='" + getFlagPlateformeReception() + "'" +
            ", matriculePlateformeReception=" + getMatriculePlateformeReception() +
            ", libellePlateformeReception='" + getLibellePlateformeReception() + "'" +
            ", donneeContactPlateformeReception='" + getDonneeContactPlateformeReception() + "'" +
            ", dateDebutValidite='" + getDateDebutValidite() + "'" +
            ", dateFinValidite='" + getDateFinValidite() + "'" +
            ", statutPlateformeReception='" + getStatutPlateformeReception() + "'" +
            ", gestionEngagementJuridique='" + getGestionEngagementJuridique() + "'" +
            ", gestionService='" + getGestionService() + "'" +
            ", gestionEngagementJuridiqueOuService='" + getGestionEngagementJuridiqueOuService() + "'" +
            ", mOA='" + getmOA() + "'" +
            ", mOAUniquement='" + getmOAUniquement() + "'" +
            ", gestionStatutMiseEnPaiement='" + getGestionStatutMiseEnPaiement() + "'" +
            ", numTVA='" + getNumTVA() + "'" +
            ", codeGCN='" + getCodeGCN() + "'" +
            "}";
    }
}
