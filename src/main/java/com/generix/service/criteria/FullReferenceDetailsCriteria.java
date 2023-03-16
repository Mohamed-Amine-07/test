package com.generix.service.criteria;

import java.io.Serializable;
import java.util.Objects;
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

    private StringFilter siretDestinataire;

    private StringFilter sirenDestinataire;

    private StringFilter raisonSocialeDestinataire;

    private StringFilter identifiantLigneAdressage;

    private StringFilter codeRoutageDestinataire;

    private InstantFilter dateDebutUtilisation;

    private InstantFilter dateFinUtilisation;

    private StringFilter typeCodeRoutageDestinataire;

    private StringFilter typeEntiteDestinataire;

    public FullReferenceDetailsCriteria() {}

    public FullReferenceDetailsCriteria(FullReferenceDetailsCriteria other) {
        this.sirenDestinataire = other.sirenDestinataire == null ? null : other.sirenDestinataire.copy();
        this.siretDestinataire = other.siretDestinataire == null ? null : other.siretDestinataire.copy();
        this.typeEntiteDestinataire = other.typeEntiteDestinataire == null ? null : other.typeEntiteDestinataire.copy();
        this.typeCodeRoutageDestinataire = other.typeCodeRoutageDestinataire == null ? null : other.typeCodeRoutageDestinataire.copy();
        this.raisonSocialeDestinataire = other.raisonSocialeDestinataire == null ? null : other.raisonSocialeDestinataire.copy();
        this.identifiantLigneAdressage = other.identifiantLigneAdressage == null ? null : other.identifiantLigneAdressage.copy();
        this.codeRoutageDestinataire = other.codeRoutageDestinataire == null ? null : other.codeRoutageDestinataire.copy();
        this.dateDebutUtilisation = other.dateDebutUtilisation == null ? null : other.dateDebutUtilisation.copy();
        this.dateFinUtilisation = other.dateFinUtilisation == null ? null : other.dateFinUtilisation.copy();
    }

    public StringFilter getTypeEntiteDestinataire() {
        return typeEntiteDestinataire;
    }

    public void setTypeEntiteDestinataire(StringFilter typeEntiteDestinataire) {
        this.typeEntiteDestinataire = typeEntiteDestinataire;
    }

    public StringFilter getTypeCodeRoutageDestinataire() {
        return typeCodeRoutageDestinataire;
    }

    public void setTypeCodeRoutageDestinataire(StringFilter typeCodeRoutageDestinataire) {
        this.typeCodeRoutageDestinataire = typeCodeRoutageDestinataire;
    }

    public StringFilter getRaisonSocialeDestinataire() {
        return raisonSocialeDestinataire;
    }

    public void setRaisonSocialeDestinataire(StringFilter raisonSocialeDestinataire) {
        this.raisonSocialeDestinataire = raisonSocialeDestinataire;
    }

    public InstantFilter getDateFinUtilisation() {
        return dateFinUtilisation;
    }

    public void setDateFinUtilisation(InstantFilter dateFinUtilisation) {
        this.dateFinUtilisation = dateFinUtilisation;
    }

    public InstantFilter getDateDebutUtilisation() {
        return dateDebutUtilisation;
    }

    public void setDateDebutUtilisation(InstantFilter dateDebutUtilisation) {
        this.dateDebutUtilisation = dateDebutUtilisation;
    }

    public StringFilter getCodeRoutageDestinataire() {
        return codeRoutageDestinataire;
    }

    public void setCodeRoutageDestinataire(StringFilter codeRoutageDestinataire) {
        this.codeRoutageDestinataire = codeRoutageDestinataire;
    }

    public StringFilter getSirenDestinataire() {
        return sirenDestinataire;
    }

    public void setSirenDestinataire(StringFilter sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    @Override
    public FullReferenceDetailsCriteria copy() {
        return new FullReferenceDetailsCriteria(this);
    }

    public StringFilter getSiretDestinataire() {
        return siretDestinataire;
    }

    public StringFilter sirenDestinataire() {
        if (sirenDestinataire == null) {
            sirenDestinataire = new StringFilter();
        }
        return sirenDestinataire;
    }

    public StringFilter siretDestinataire() {
        if (siretDestinataire == null) {
            siretDestinataire = new StringFilter();
        }
        return siretDestinataire;
    }

    public StringFilter identifiantLigneAdressage() {
        if (identifiantLigneAdressage == null) {
            identifiantLigneAdressage = new StringFilter();
        }
        return identifiantLigneAdressage;
    }

    public StringFilter typeCodeRoutageDestinataire() {
        if (typeCodeRoutageDestinataire == null) {
            typeCodeRoutageDestinataire = new StringFilter();
        }
        return typeCodeRoutageDestinataire;
    }

    public StringFilter codeRoutageDestinataire() {
        if (codeRoutageDestinataire == null) {
            codeRoutageDestinataire = new StringFilter();
        }
        return codeRoutageDestinataire;
    }

    public StringFilter raisonSocialeDestinataire() {
        if (raisonSocialeDestinataire == null) {
            raisonSocialeDestinataire = new StringFilter();
        }
        return raisonSocialeDestinataire;
    }

    public StringFilter typeEntiteDestinataire() {
        if (typeEntiteDestinataire == null) {
            typeEntiteDestinataire = new StringFilter();
        }
        return typeEntiteDestinataire;
    }

    public InstantFilter dateDebutUtilisation() {
        if (dateDebutUtilisation == null) {
            dateDebutUtilisation = new InstantFilter();
        }
        return dateDebutUtilisation;
    }

    public InstantFilter dateFinUtilisation() {
        if (dateFinUtilisation == null) {
            dateFinUtilisation = new InstantFilter();
        }
        return dateFinUtilisation;
    }

    public void setSiretDestinataire(StringFilter siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public StringFilter getIdentifiantLigneAdressage() {
        return identifiantLigneAdressage;
    }

    public void setIdentifiantLigneAdressage(StringFilter identifiantLigneAdressage) {
        this.identifiantLigneAdressage = identifiantLigneAdressage;
    }
}
