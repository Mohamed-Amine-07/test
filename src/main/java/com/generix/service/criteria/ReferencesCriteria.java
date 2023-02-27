package com.generix.service.criteria;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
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
    private StringFilter codeLigneAdressage;
    private LongFilter numSIREN;
    private StringFilter raisonSociale;
    private StringFilter typeEntit;
    private LongFilter numSIRET;
    private StringFilter codeRoutage;
    private StringFilter typeCodeRoutage;
    private InstantFilter dateDebutValidite;
    private InstantFilter dateFinValidite;

    private Boolean distinct;

    public ReferencesCriteria() {}

    public ReferencesCriteria(ReferencesCriteria other) {
        this.codeLigneAdressage = other.codeLigneAdressage == null ? null : other.codeLigneAdressage.copy();
        this.numSIREN = other.numSIREN == null ? null : other.numSIREN.copy();
        this.raisonSociale = other.raisonSociale == null ? null : other.raisonSociale.copy();
        this.typeEntit = other.typeEntit == null ? null : other.typeEntit.copy();
        this.numSIRET = other.numSIRET == null ? null : other.numSIRET.copy();
        this.codeRoutage = other.codeRoutage == null ? null : other.codeRoutage.copy();
        this.typeCodeRoutage = other.typeCodeRoutage == null ? null : other.typeCodeRoutage.copy();
        this.dateDebutValidite = other.dateDebutValidite == null ? null : other.dateDebutValidite.copy();
        this.dateFinValidite = other.dateFinValidite == null ? null : other.dateFinValidite.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ReferencesCriteria copy() {
        return new ReferencesCriteria(this);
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
            Objects.equals(codeLigneAdressage, that.codeLigneAdressage) &&
            Objects.equals(numSIREN, that.numSIREN) &&
            Objects.equals(raisonSociale, that.raisonSociale) &&
            Objects.equals(typeEntit, that.typeEntit) &&
            Objects.equals(numSIRET, that.numSIRET) &&
            Objects.equals(codeRoutage, that.codeRoutage) &&
            Objects.equals(typeCodeRoutage, that.typeCodeRoutage) &&
            Objects.equals(dateDebutValidite, that.dateDebutValidite) &&
            Objects.equals(dateFinValidite, that.dateFinValidite) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            codeLigneAdressage,
            numSIREN,
            raisonSociale,
            typeEntit,
            numSIRET,
            codeRoutage,
            typeCodeRoutage,
            dateDebutValidite,
            dateFinValidite,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReferencesCriteria{" +
            (codeLigneAdressage != null ? "codeLigneAdressage=" + codeLigneAdressage + ", " : "") +
            (numSIREN != null ? "numSIREN=" + numSIREN + ", " : "") +
            (raisonSociale != null ? "raisonSociale=" + raisonSociale + ", " : "") +
            (typeEntit != null ? "typeEntit=" + typeEntit + ", " : "") +
            (numSIRET != null ? "numSIRET=" + numSIRET + ", " : "") +
            (codeRoutage != null ? "codeRoutage=" + codeRoutage + ", " : "") +
            (typeCodeRoutage != null ? "typeCodeRoutage=" + typeCodeRoutage + ", " : "") +
            (dateDebutValidite != null ? "dateDebutValidite=" + dateDebutValidite + ", " : "") +
            (dateFinValidite != null ? "dateFinValidite=" + dateFinValidite + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
