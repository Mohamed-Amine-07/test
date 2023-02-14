package com.generix.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A References.
 */
@Entity
@Table(name = "jhi_references")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class References implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Size(max = 73)
    @Column(name = "code_ligne_adressage", length = 73)
    private String codeLigneAdressage;

    @Min(value = 0L)
    @Max(value = 999999999L)
    @Column(name = "num_siren")
    private Long numSIREN;

    @Size(max = 100)
    @Column(name = "raison_sociale", length = 100)
    private String raisonSociale;

    @Size(max = 20)
    @Column(name = "type_entit", length = 20)
    private String typeEntit;

    @Min(value = 0L)
    @Max(value = 999999999L)
    @Column(name = "num_siret")
    private Long numSIRET;

    @Size(max = 50)
    @Column(name = "code_routage", length = 50)
    private String codeRoutage;

    @Size(max = 100)
    @Column(name = "libelle_code_routage", length = 100)
    private String libelleCodeRoutage;

    @Size(max = 10)
    @Column(name = "type_code_routage", length = 10)
    private String typeCodeRoutage;

    @Size(max = 7)
    @Column(name = "statut_ligne_de_facturation", length = 7)
    private String statutLigneDeFacturation;

    @Size(max = 3)
    @Column(name = "flag_plateforme_reception", length = 3)
    private String flagPlateformeReception;

    @Min(value = 0L)
    @Max(value = 999999999L)
    @Column(name = "matricule_plateforme_reception")
    private Long matriculePlateformeReception;

    @Size(max = 100)
    @Column(name = "libelle_plateforme_reception", length = 100)
    private String libellePlateformeReception;

    @Size(max = 100)
    @Column(name = "donnee_contact_plateforme_reception", length = 100)
    private String donneeContactPlateformeReception;

    @Column(name = "date_debut_validite")
    private Instant dateDebutValidite;

    @Column(name = "date_fin_validite")
    private Instant dateFinValidite;

    @Size(max = 7)
    @Column(name = "statut_plateforme_reception", length = 7)
    private String statutPlateformeReception;

    @Column(name = "gestion_engagement_juridique")
    private Boolean gestionEngagementJuridique;

    @Column(name = "gestion_service")
    private Boolean gestionService;

    @Column(name = "gestion_engagement_juridique_ou_service")
    private Boolean gestionEngagementJuridiqueOuService;

    @Column(name = "m_oa")
    private Boolean mOA;

    @Column(name = "m_oa_uniquement")
    private Boolean mOAUniquement;

    @Column(name = "gestion_statut_mise_en_paiement")
    private Boolean gestionStatutMiseEnPaiement;

    @Size(max = 30)
    @Column(name = "num_tva", length = 30)
    private String numTVA;

    @Size(max = 100)
    @Column(name = "code_gcn", length = 100)
    private String codeGCN;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public References id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeLigneAdressage() {
        return this.codeLigneAdressage;
    }

    public References codeLigneAdressage(String codeLigneAdressage) {
        this.setCodeLigneAdressage(codeLigneAdressage);
        return this;
    }

    public void setCodeLigneAdressage(String codeLigneAdressage) {
        this.codeLigneAdressage = codeLigneAdressage;
    }

    public Long getNumSIREN() {
        return this.numSIREN;
    }

    public References numSIREN(Long numSIREN) {
        this.setNumSIREN(numSIREN);
        return this;
    }

    public void setNumSIREN(Long numSIREN) {
        this.numSIREN = numSIREN;
    }

    public String getRaisonSociale() {
        return this.raisonSociale;
    }

    public References raisonSociale(String raisonSociale) {
        this.setRaisonSociale(raisonSociale);
        return this;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getTypeEntit() {
        return this.typeEntit;
    }

    public References typeEntit(String typeEntit) {
        this.setTypeEntit(typeEntit);
        return this;
    }

    public void setTypeEntit(String typeEntit) {
        this.typeEntit = typeEntit;
    }

    public Long getNumSIRET() {
        return this.numSIRET;
    }

    public References numSIRET(Long numSIRET) {
        this.setNumSIRET(numSIRET);
        return this;
    }

    public void setNumSIRET(Long numSIRET) {
        this.numSIRET = numSIRET;
    }

    public String getCodeRoutage() {
        return this.codeRoutage;
    }

    public References codeRoutage(String codeRoutage) {
        this.setCodeRoutage(codeRoutage);
        return this;
    }

    public void setCodeRoutage(String codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public String getLibelleCodeRoutage() {
        return this.libelleCodeRoutage;
    }

    public References libelleCodeRoutage(String libelleCodeRoutage) {
        this.setLibelleCodeRoutage(libelleCodeRoutage);
        return this;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public String getTypeCodeRoutage() {
        return this.typeCodeRoutage;
    }

    public References typeCodeRoutage(String typeCodeRoutage) {
        this.setTypeCodeRoutage(typeCodeRoutage);
        return this;
    }

    public void setTypeCodeRoutage(String typeCodeRoutage) {
        this.typeCodeRoutage = typeCodeRoutage;
    }

    public String getStatutLigneDeFacturation() {
        return this.statutLigneDeFacturation;
    }

    public References statutLigneDeFacturation(String statutLigneDeFacturation) {
        this.setStatutLigneDeFacturation(statutLigneDeFacturation);
        return this;
    }

    public void setStatutLigneDeFacturation(String statutLigneDeFacturation) {
        this.statutLigneDeFacturation = statutLigneDeFacturation;
    }

    public String getFlagPlateformeReception() {
        return this.flagPlateformeReception;
    }

    public References flagPlateformeReception(String flagPlateformeReception) {
        this.setFlagPlateformeReception(flagPlateformeReception);
        return this;
    }

    public void setFlagPlateformeReception(String flagPlateformeReception) {
        this.flagPlateformeReception = flagPlateformeReception;
    }

    public Long getMatriculePlateformeReception() {
        return this.matriculePlateformeReception;
    }

    public References matriculePlateformeReception(Long matriculePlateformeReception) {
        this.setMatriculePlateformeReception(matriculePlateformeReception);
        return this;
    }

    public void setMatriculePlateformeReception(Long matriculePlateformeReception) {
        this.matriculePlateformeReception = matriculePlateformeReception;
    }

    public String getLibellePlateformeReception() {
        return this.libellePlateformeReception;
    }

    public References libellePlateformeReception(String libellePlateformeReception) {
        this.setLibellePlateformeReception(libellePlateformeReception);
        return this;
    }

    public void setLibellePlateformeReception(String libellePlateformeReception) {
        this.libellePlateformeReception = libellePlateformeReception;
    }

    public String getDonneeContactPlateformeReception() {
        return this.donneeContactPlateformeReception;
    }

    public References donneeContactPlateformeReception(String donneeContactPlateformeReception) {
        this.setDonneeContactPlateformeReception(donneeContactPlateformeReception);
        return this;
    }

    public void setDonneeContactPlateformeReception(String donneeContactPlateformeReception) {
        this.donneeContactPlateformeReception = donneeContactPlateformeReception;
    }

    public Instant getDateDebutValidite() {
        return this.dateDebutValidite;
    }

    public References dateDebutValidite(Instant dateDebutValidite) {
        this.setDateDebutValidite(dateDebutValidite);
        return this;
    }

    public void setDateDebutValidite(Instant dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public Instant getDateFinValidite() {
        return this.dateFinValidite;
    }

    public References dateFinValidite(Instant dateFinValidite) {
        this.setDateFinValidite(dateFinValidite);
        return this;
    }

    public void setDateFinValidite(Instant dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public String getStatutPlateformeReception() {
        return this.statutPlateformeReception;
    }

    public References statutPlateformeReception(String statutPlateformeReception) {
        this.setStatutPlateformeReception(statutPlateformeReception);
        return this;
    }

    public void setStatutPlateformeReception(String statutPlateformeReception) {
        this.statutPlateformeReception = statutPlateformeReception;
    }

    public Boolean getGestionEngagementJuridique() {
        return this.gestionEngagementJuridique;
    }

    public References gestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.setGestionEngagementJuridique(gestionEngagementJuridique);
        return this;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public Boolean getGestionService() {
        return this.gestionService;
    }

    public References gestionService(Boolean gestionService) {
        this.setGestionService(gestionService);
        return this;
    }

    public void setGestionService(Boolean gestionService) {
        this.gestionService = gestionService;
    }

    public Boolean getGestionEngagementJuridiqueOuService() {
        return this.gestionEngagementJuridiqueOuService;
    }

    public References gestionEngagementJuridiqueOuService(Boolean gestionEngagementJuridiqueOuService) {
        this.setGestionEngagementJuridiqueOuService(gestionEngagementJuridiqueOuService);
        return this;
    }

    public void setGestionEngagementJuridiqueOuService(Boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public Boolean getmOA() {
        return this.mOA;
    }

    public References mOA(Boolean mOA) {
        this.setmOA(mOA);
        return this;
    }

    public void setmOA(Boolean mOA) {
        this.mOA = mOA;
    }

    public Boolean getmOAUniquement() {
        return this.mOAUniquement;
    }

    public References mOAUniquement(Boolean mOAUniquement) {
        this.setmOAUniquement(mOAUniquement);
        return this;
    }

    public void setmOAUniquement(Boolean mOAUniquement) {
        this.mOAUniquement = mOAUniquement;
    }

    public Boolean getGestionStatutMiseEnPaiement() {
        return this.gestionStatutMiseEnPaiement;
    }

    public References gestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.setGestionStatutMiseEnPaiement(gestionStatutMiseEnPaiement);
        return this;
    }

    public void setGestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public String getNumTVA() {
        return this.numTVA;
    }

    public References numTVA(String numTVA) {
        this.setNumTVA(numTVA);
        return this;
    }

    public void setNumTVA(String numTVA) {
        this.numTVA = numTVA;
    }

    public String getCodeGCN() {
        return this.codeGCN;
    }

    public References codeGCN(String codeGCN) {
        this.setCodeGCN(codeGCN);
        return this;
    }

    public void setCodeGCN(String codeGCN) {
        this.codeGCN = codeGCN;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof References)) {
            return false;
        }
        return id != null && id.equals(((References) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "References{" +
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
