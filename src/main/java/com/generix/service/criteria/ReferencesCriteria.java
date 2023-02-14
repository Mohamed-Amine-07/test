package com.generix.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.domain.References} entity. This class is used
 * in {@link com.generix.web.rest.ReferencesResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /references?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReferencesCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codeLigneAdressage;

    private LongFilter numSIREN;

    private StringFilter raisonSociale;

    private StringFilter typeEntit;

    private LongFilter numSIRET;

    private StringFilter codeRoutage;

    private StringFilter libelleCodeRoutage;

    private StringFilter typeCodeRoutage;

    private StringFilter statutLigneDeFacturation;

    private StringFilter flagPlateformeReception;

    private LongFilter matriculePlateformeReception;

    private StringFilter libellePlateformeReception;

    private StringFilter donneeContactPlateformeReception;

    private InstantFilter dateDebutValidite;

    private InstantFilter dateFinValidite;

    private StringFilter statutPlateformeReception;

    private BooleanFilter gestionEngagementJuridique;

    private BooleanFilter gestionService;

    private BooleanFilter gestionEngagementJuridiqueOuService;

    private BooleanFilter mOA;

    private BooleanFilter mOAUniquement;

    private BooleanFilter gestionStatutMiseEnPaiement;

    private StringFilter numTVA;

    private StringFilter codeGCN;

    private Boolean distinct;

    public ReferencesCriteria() {}

    public ReferencesCriteria(ReferencesCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.codeLigneAdressage = other.codeLigneAdressage == null ? null : other.codeLigneAdressage.copy();
        this.numSIREN = other.numSIREN == null ? null : other.numSIREN.copy();
        this.raisonSociale = other.raisonSociale == null ? null : other.raisonSociale.copy();
        this.typeEntit = other.typeEntit == null ? null : other.typeEntit.copy();
        this.numSIRET = other.numSIRET == null ? null : other.numSIRET.copy();
        this.codeRoutage = other.codeRoutage == null ? null : other.codeRoutage.copy();
        this.libelleCodeRoutage = other.libelleCodeRoutage == null ? null : other.libelleCodeRoutage.copy();
        this.typeCodeRoutage = other.typeCodeRoutage == null ? null : other.typeCodeRoutage.copy();
        this.statutLigneDeFacturation = other.statutLigneDeFacturation == null ? null : other.statutLigneDeFacturation.copy();
        this.flagPlateformeReception = other.flagPlateformeReception == null ? null : other.flagPlateformeReception.copy();
        this.matriculePlateformeReception = other.matriculePlateformeReception == null ? null : other.matriculePlateformeReception.copy();
        this.libellePlateformeReception = other.libellePlateformeReception == null ? null : other.libellePlateformeReception.copy();
        this.donneeContactPlateformeReception =
            other.donneeContactPlateformeReception == null ? null : other.donneeContactPlateformeReception.copy();
        this.dateDebutValidite = other.dateDebutValidite == null ? null : other.dateDebutValidite.copy();
        this.dateFinValidite = other.dateFinValidite == null ? null : other.dateFinValidite.copy();
        this.statutPlateformeReception = other.statutPlateformeReception == null ? null : other.statutPlateformeReception.copy();
        this.gestionEngagementJuridique = other.gestionEngagementJuridique == null ? null : other.gestionEngagementJuridique.copy();
        this.gestionService = other.gestionService == null ? null : other.gestionService.copy();
        this.gestionEngagementJuridiqueOuService =
            other.gestionEngagementJuridiqueOuService == null ? null : other.gestionEngagementJuridiqueOuService.copy();
        this.mOA = other.mOA == null ? null : other.mOA.copy();
        this.mOAUniquement = other.mOAUniquement == null ? null : other.mOAUniquement.copy();
        this.gestionStatutMiseEnPaiement = other.gestionStatutMiseEnPaiement == null ? null : other.gestionStatutMiseEnPaiement.copy();
        this.numTVA = other.numTVA == null ? null : other.numTVA.copy();
        this.codeGCN = other.codeGCN == null ? null : other.codeGCN.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ReferencesCriteria copy() {
        return new ReferencesCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getCodeLigneAdressage() {
        return codeLigneAdressage;
    }

    public StringFilter codeLigneAdressage() {
        if (codeLigneAdressage == null) {
            codeLigneAdressage = new StringFilter();
        }
        return codeLigneAdressage;
    }

    public void setCodeLigneAdressage(StringFilter codeLigneAdressage) {
        this.codeLigneAdressage = codeLigneAdressage;
    }

    public LongFilter getNumSIREN() {
        return numSIREN;
    }

    public LongFilter numSIREN() {
        if (numSIREN == null) {
            numSIREN = new LongFilter();
        }
        return numSIREN;
    }

    public void setNumSIREN(LongFilter numSIREN) {
        this.numSIREN = numSIREN;
    }

    public StringFilter getRaisonSociale() {
        return raisonSociale;
    }

    public StringFilter raisonSociale() {
        if (raisonSociale == null) {
            raisonSociale = new StringFilter();
        }
        return raisonSociale;
    }

    public void setRaisonSociale(StringFilter raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public StringFilter getTypeEntit() {
        return typeEntit;
    }

    public StringFilter typeEntit() {
        if (typeEntit == null) {
            typeEntit = new StringFilter();
        }
        return typeEntit;
    }

    public void setTypeEntit(StringFilter typeEntit) {
        this.typeEntit = typeEntit;
    }

    public LongFilter getNumSIRET() {
        return numSIRET;
    }

    public LongFilter numSIRET() {
        if (numSIRET == null) {
            numSIRET = new LongFilter();
        }
        return numSIRET;
    }

    public void setNumSIRET(LongFilter numSIRET) {
        this.numSIRET = numSIRET;
    }

    public StringFilter getCodeRoutage() {
        return codeRoutage;
    }

    public StringFilter codeRoutage() {
        if (codeRoutage == null) {
            codeRoutage = new StringFilter();
        }
        return codeRoutage;
    }

    public void setCodeRoutage(StringFilter codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public StringFilter getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public StringFilter libelleCodeRoutage() {
        if (libelleCodeRoutage == null) {
            libelleCodeRoutage = new StringFilter();
        }
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(StringFilter libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public StringFilter getTypeCodeRoutage() {
        return typeCodeRoutage;
    }

    public StringFilter typeCodeRoutage() {
        if (typeCodeRoutage == null) {
            typeCodeRoutage = new StringFilter();
        }
        return typeCodeRoutage;
    }

    public void setTypeCodeRoutage(StringFilter typeCodeRoutage) {
        this.typeCodeRoutage = typeCodeRoutage;
    }

    public StringFilter getStatutLigneDeFacturation() {
        return statutLigneDeFacturation;
    }

    public StringFilter statutLigneDeFacturation() {
        if (statutLigneDeFacturation == null) {
            statutLigneDeFacturation = new StringFilter();
        }
        return statutLigneDeFacturation;
    }

    public void setStatutLigneDeFacturation(StringFilter statutLigneDeFacturation) {
        this.statutLigneDeFacturation = statutLigneDeFacturation;
    }

    public StringFilter getFlagPlateformeReception() {
        return flagPlateformeReception;
    }

    public StringFilter flagPlateformeReception() {
        if (flagPlateformeReception == null) {
            flagPlateformeReception = new StringFilter();
        }
        return flagPlateformeReception;
    }

    public void setFlagPlateformeReception(StringFilter flagPlateformeReception) {
        this.flagPlateformeReception = flagPlateformeReception;
    }

    public LongFilter getMatriculePlateformeReception() {
        return matriculePlateformeReception;
    }

    public LongFilter matriculePlateformeReception() {
        if (matriculePlateformeReception == null) {
            matriculePlateformeReception = new LongFilter();
        }
        return matriculePlateformeReception;
    }

    public void setMatriculePlateformeReception(LongFilter matriculePlateformeReception) {
        this.matriculePlateformeReception = matriculePlateformeReception;
    }

    public StringFilter getLibellePlateformeReception() {
        return libellePlateformeReception;
    }

    public StringFilter libellePlateformeReception() {
        if (libellePlateformeReception == null) {
            libellePlateformeReception = new StringFilter();
        }
        return libellePlateformeReception;
    }

    public void setLibellePlateformeReception(StringFilter libellePlateformeReception) {
        this.libellePlateformeReception = libellePlateformeReception;
    }

    public StringFilter getDonneeContactPlateformeReception() {
        return donneeContactPlateformeReception;
    }

    public StringFilter donneeContactPlateformeReception() {
        if (donneeContactPlateformeReception == null) {
            donneeContactPlateformeReception = new StringFilter();
        }
        return donneeContactPlateformeReception;
    }

    public void setDonneeContactPlateformeReception(StringFilter donneeContactPlateformeReception) {
        this.donneeContactPlateformeReception = donneeContactPlateformeReception;
    }

    public InstantFilter getDateDebutValidite() {
        return dateDebutValidite;
    }

    public InstantFilter dateDebutValidite() {
        if (dateDebutValidite == null) {
            dateDebutValidite = new InstantFilter();
        }
        return dateDebutValidite;
    }

    public void setDateDebutValidite(InstantFilter dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public InstantFilter getDateFinValidite() {
        return dateFinValidite;
    }

    public InstantFilter dateFinValidite() {
        if (dateFinValidite == null) {
            dateFinValidite = new InstantFilter();
        }
        return dateFinValidite;
    }

    public void setDateFinValidite(InstantFilter dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public StringFilter getStatutPlateformeReception() {
        return statutPlateformeReception;
    }

    public StringFilter statutPlateformeReception() {
        if (statutPlateformeReception == null) {
            statutPlateformeReception = new StringFilter();
        }
        return statutPlateformeReception;
    }

    public void setStatutPlateformeReception(StringFilter statutPlateformeReception) {
        this.statutPlateformeReception = statutPlateformeReception;
    }

    public BooleanFilter getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public BooleanFilter gestionEngagementJuridique() {
        if (gestionEngagementJuridique == null) {
            gestionEngagementJuridique = new BooleanFilter();
        }
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(BooleanFilter gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public BooleanFilter getGestionService() {
        return gestionService;
    }

    public BooleanFilter gestionService() {
        if (gestionService == null) {
            gestionService = new BooleanFilter();
        }
        return gestionService;
    }

    public void setGestionService(BooleanFilter gestionService) {
        this.gestionService = gestionService;
    }

    public BooleanFilter getGestionEngagementJuridiqueOuService() {
        return gestionEngagementJuridiqueOuService;
    }

    public BooleanFilter gestionEngagementJuridiqueOuService() {
        if (gestionEngagementJuridiqueOuService == null) {
            gestionEngagementJuridiqueOuService = new BooleanFilter();
        }
        return gestionEngagementJuridiqueOuService;
    }

    public void setGestionEngagementJuridiqueOuService(BooleanFilter gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public BooleanFilter getmOA() {
        return mOA;
    }

    public BooleanFilter mOA() {
        if (mOA == null) {
            mOA = new BooleanFilter();
        }
        return mOA;
    }

    public void setmOA(BooleanFilter mOA) {
        this.mOA = mOA;
    }

    public BooleanFilter getmOAUniquement() {
        return mOAUniquement;
    }

    public BooleanFilter mOAUniquement() {
        if (mOAUniquement == null) {
            mOAUniquement = new BooleanFilter();
        }
        return mOAUniquement;
    }

    public void setmOAUniquement(BooleanFilter mOAUniquement) {
        this.mOAUniquement = mOAUniquement;
    }

    public BooleanFilter getGestionStatutMiseEnPaiement() {
        return gestionStatutMiseEnPaiement;
    }

    public BooleanFilter gestionStatutMiseEnPaiement() {
        if (gestionStatutMiseEnPaiement == null) {
            gestionStatutMiseEnPaiement = new BooleanFilter();
        }
        return gestionStatutMiseEnPaiement;
    }

    public void setGestionStatutMiseEnPaiement(BooleanFilter gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public StringFilter getNumTVA() {
        return numTVA;
    }

    public StringFilter numTVA() {
        if (numTVA == null) {
            numTVA = new StringFilter();
        }
        return numTVA;
    }

    public void setNumTVA(StringFilter numTVA) {
        this.numTVA = numTVA;
    }

    public StringFilter getCodeGCN() {
        return codeGCN;
    }

    public StringFilter codeGCN() {
        if (codeGCN == null) {
            codeGCN = new StringFilter();
        }
        return codeGCN;
    }

    public void setCodeGCN(StringFilter codeGCN) {
        this.codeGCN = codeGCN;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ReferencesCriteria that = (ReferencesCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codeLigneAdressage, that.codeLigneAdressage) &&
            Objects.equals(numSIREN, that.numSIREN) &&
            Objects.equals(raisonSociale, that.raisonSociale) &&
            Objects.equals(typeEntit, that.typeEntit) &&
            Objects.equals(numSIRET, that.numSIRET) &&
            Objects.equals(codeRoutage, that.codeRoutage) &&
            Objects.equals(libelleCodeRoutage, that.libelleCodeRoutage) &&
            Objects.equals(typeCodeRoutage, that.typeCodeRoutage) &&
            Objects.equals(statutLigneDeFacturation, that.statutLigneDeFacturation) &&
            Objects.equals(flagPlateformeReception, that.flagPlateformeReception) &&
            Objects.equals(matriculePlateformeReception, that.matriculePlateformeReception) &&
            Objects.equals(libellePlateformeReception, that.libellePlateformeReception) &&
            Objects.equals(donneeContactPlateformeReception, that.donneeContactPlateformeReception) &&
            Objects.equals(dateDebutValidite, that.dateDebutValidite) &&
            Objects.equals(dateFinValidite, that.dateFinValidite) &&
            Objects.equals(statutPlateformeReception, that.statutPlateformeReception) &&
            Objects.equals(gestionEngagementJuridique, that.gestionEngagementJuridique) &&
            Objects.equals(gestionService, that.gestionService) &&
            Objects.equals(gestionEngagementJuridiqueOuService, that.gestionEngagementJuridiqueOuService) &&
            Objects.equals(mOA, that.mOA) &&
            Objects.equals(mOAUniquement, that.mOAUniquement) &&
            Objects.equals(gestionStatutMiseEnPaiement, that.gestionStatutMiseEnPaiement) &&
            Objects.equals(numTVA, that.numTVA) &&
            Objects.equals(codeGCN, that.codeGCN) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codeLigneAdressage,
            numSIREN,
            raisonSociale,
            typeEntit,
            numSIRET,
            codeRoutage,
            libelleCodeRoutage,
            typeCodeRoutage,
            statutLigneDeFacturation,
            flagPlateformeReception,
            matriculePlateformeReception,
            libellePlateformeReception,
            donneeContactPlateformeReception,
            dateDebutValidite,
            dateFinValidite,
            statutPlateformeReception,
            gestionEngagementJuridique,
            gestionService,
            gestionEngagementJuridiqueOuService,
            mOA,
            mOAUniquement,
            gestionStatutMiseEnPaiement,
            numTVA,
            codeGCN,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReferencesCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (codeLigneAdressage != null ? "codeLigneAdressage=" + codeLigneAdressage + ", " : "") +
            (numSIREN != null ? "numSIREN=" + numSIREN + ", " : "") +
            (raisonSociale != null ? "raisonSociale=" + raisonSociale + ", " : "") +
            (typeEntit != null ? "typeEntit=" + typeEntit + ", " : "") +
            (numSIRET != null ? "numSIRET=" + numSIRET + ", " : "") +
            (codeRoutage != null ? "codeRoutage=" + codeRoutage + ", " : "") +
            (libelleCodeRoutage != null ? "libelleCodeRoutage=" + libelleCodeRoutage + ", " : "") +
            (typeCodeRoutage != null ? "typeCodeRoutage=" + typeCodeRoutage + ", " : "") +
            (statutLigneDeFacturation != null ? "statutLigneDeFacturation=" + statutLigneDeFacturation + ", " : "") +
            (flagPlateformeReception != null ? "flagPlateformeReception=" + flagPlateformeReception + ", " : "") +
            (matriculePlateformeReception != null ? "matriculePlateformeReception=" + matriculePlateformeReception + ", " : "") +
            (libellePlateformeReception != null ? "libellePlateformeReception=" + libellePlateformeReception + ", " : "") +
            (donneeContactPlateformeReception != null ? "donneeContactPlateformeReception=" + donneeContactPlateformeReception + ", " : "") +
            (dateDebutValidite != null ? "dateDebutValidite=" + dateDebutValidite + ", " : "") +
            (dateFinValidite != null ? "dateFinValidite=" + dateFinValidite + ", " : "") +
            (statutPlateformeReception != null ? "statutPlateformeReception=" + statutPlateformeReception + ", " : "") +
            (gestionEngagementJuridique != null ? "gestionEngagementJuridique=" + gestionEngagementJuridique + ", " : "") +
            (gestionService != null ? "gestionService=" + gestionService + ", " : "") +
            (gestionEngagementJuridiqueOuService != null ? "gestionEngagementJuridiqueOuService=" + gestionEngagementJuridiqueOuService + ", " : "") +
            (mOA != null ? "mOA=" + mOA + ", " : "") +
            (mOAUniquement != null ? "mOAUniquement=" + mOAUniquement + ", " : "") +
            (gestionStatutMiseEnPaiement != null ? "gestionStatutMiseEnPaiement=" + gestionStatutMiseEnPaiement + ", " : "") +
            (numTVA != null ? "numTVA=" + numTVA + ", " : "") +
            (codeGCN != null ? "codeGCN=" + codeGCN + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
