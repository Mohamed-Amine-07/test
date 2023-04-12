package com.generix.service.criteria;

import com.generix.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.domain.RecipientSiret} entity. This class is used
 * in {@link com.generix.web.rest.RecipientSiretResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /recipient-sirets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FullReferenceDetailsCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private StringFilter codeLigneAdressage;

    private StringFilter Siren;

    private StringFilter DenominationEntreprise;

    private TypeEntiteDestinataire typeEntite;

    private StringFilter siret;

    private StringFilter codeRoutage;

    private StringFilter typeCodeRoutage;

    private InstantFilter dateDebutValidite;

    private InstantFilter dateFinValidite;

    public FullReferenceDetailsCriteria() {}

    public FullReferenceDetailsCriteria(FullReferenceDetailsCriteria other) {
        this.Siren = other.Siren == null ? null : other.Siren.copy();
        this.siret = other.siret == null ? null : other.siret.copy();
        this.typeEntite = other.typeEntite;
        this.typeCodeRoutage = other.typeCodeRoutage == null ? null : other.typeCodeRoutage.copy();
        this.DenominationEntreprise = other.DenominationEntreprise == null ? null : other.DenominationEntreprise.copy();
        this.codeLigneAdressage = other.codeLigneAdressage == null ? null : other.codeLigneAdressage.copy();
        this.codeRoutage = other.codeRoutage == null ? null : other.codeRoutage.copy();
        this.dateDebutValidite = other.dateDebutValidite == null ? null : other.dateDebutValidite.copy();
        this.dateFinValidite = other.dateFinValidite == null ? null : other.dateFinValidite.copy();
    }

    public TypeEntiteDestinataire getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntiteDestinataire typeEntite) {
        this.typeEntite = typeEntite;
    }

    public StringFilter getTypeCodeRoutage() {
        return typeCodeRoutage;
    }

    public void setTypeCodeRoutage(StringFilter typeCodeRoutage) {
        this.typeCodeRoutage = typeCodeRoutage;
    }

    public StringFilter getDenominationEntreprise() {
        return DenominationEntreprise;
    }

    public void setDenominationEntreprise(StringFilter denominationEntreprise) {
        this.DenominationEntreprise = denominationEntreprise;
    }

    public InstantFilter getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(InstantFilter dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public InstantFilter getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(InstantFilter dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public StringFilter getCodeRoutage() {
        return codeRoutage;
    }

    public void setCodeRoutage(StringFilter codeRoutage) {
        this.codeRoutage = codeRoutage;
    }

    public StringFilter getSiren() {
        return Siren;
    }

    public void setSiren(StringFilter siren) {
        this.Siren = siren;
    }

    @Override
    public FullReferenceDetailsCriteria copy() {
        return new FullReferenceDetailsCriteria(this);
    }

    public StringFilter getSiret() {
        return siret;
    }

    public StringFilter sirenDestinataire() {
        if (Siren == null) {
            Siren = new StringFilter();
        }
        return Siren;
    }

    public StringFilter siretDestinataire() {
        if (siret == null) {
            siret = new StringFilter();
        }
        return siret;
    }

    public StringFilter identifiantLigneAdressage() {
        if (codeLigneAdressage == null) {
            codeLigneAdressage = new StringFilter();
        }
        return codeLigneAdressage;
    }

    public StringFilter typeCodeRoutageDestinataire() {
        if (typeCodeRoutage == null) {
            typeCodeRoutage = new StringFilter();
        }
        return typeCodeRoutage;
    }

    public StringFilter codeRoutageDestinataire() {
        if (codeRoutage == null) {
            codeRoutage = new StringFilter();
        }
        return codeRoutage;
    }

    public StringFilter raisonSocialeDestinataire() {
        if (DenominationEntreprise == null) {
            DenominationEntreprise = new StringFilter();
        }
        return DenominationEntreprise;
    }

    public TypeEntiteDestinataire typeEntiteDestinataire() {
        if (typeEntite == null) {
            typeEntite = TypeEntiteDestinataire.ALL;
        }
        return typeEntite;
    }

    public InstantFilter dateDebutUtilisation() {
        if (dateDebutValidite == null) {
            dateDebutValidite = new InstantFilter();
        }
        return dateDebutValidite;
    }

    public InstantFilter dateFinUtilisation() {
        if (dateFinValidite == null) {
            dateFinValidite = new InstantFilter();
        }
        return dateFinValidite;
    }

    public void setSiret(StringFilter siret) {
        this.siret = siret;
    }

    public StringFilter getCodeLigneAdressage() {
        return codeLigneAdressage;
    }

    public void setCodeLigneAdressage(StringFilter codeLigneAdressage) {
        this.codeLigneAdressage = codeLigneAdressage;
    }
}
