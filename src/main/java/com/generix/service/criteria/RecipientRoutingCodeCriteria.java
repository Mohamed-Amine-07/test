package com.generix.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.domain.RecipientRoutingCode} entity. This class is used
 * in {@link com.generix.web.rest.RecipientRoutingCodeResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /recipient-routing-codes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientRoutingCodeCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codeRoutageDestinataire;

    private StringFilter libelleCodeRoutageDestinataire;

    private StringFilter typeCodeRoutageDestinataire;

    private LongFilter referenceDetailsId;

    private LongFilter recipientSiretId;

    private Boolean distinct;

    public RecipientRoutingCodeCriteria() {}

    public RecipientRoutingCodeCriteria(RecipientRoutingCodeCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.codeRoutageDestinataire = other.codeRoutageDestinataire == null ? null : other.codeRoutageDestinataire.copy();
        this.libelleCodeRoutageDestinataire =
            other.libelleCodeRoutageDestinataire == null ? null : other.libelleCodeRoutageDestinataire.copy();
        this.typeCodeRoutageDestinataire = other.typeCodeRoutageDestinataire == null ? null : other.typeCodeRoutageDestinataire.copy();
        this.referenceDetailsId = other.referenceDetailsId == null ? null : other.referenceDetailsId.copy();
        this.recipientSiretId = other.recipientSiretId == null ? null : other.recipientSiretId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public RecipientRoutingCodeCriteria copy() {
        return new RecipientRoutingCodeCriteria(this);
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

    public StringFilter getCodeRoutageDestinataire() {
        return codeRoutageDestinataire;
    }

    public StringFilter codeRoutageDestinataire() {
        if (codeRoutageDestinataire == null) {
            codeRoutageDestinataire = new StringFilter();
        }
        return codeRoutageDestinataire;
    }

    public void setCodeRoutageDestinataire(StringFilter codeRoutageDestinataire) {
        this.codeRoutageDestinataire = codeRoutageDestinataire;
    }

    public StringFilter getLibelleCodeRoutageDestinataire() {
        return libelleCodeRoutageDestinataire;
    }

    public StringFilter libelleCodeRoutageDestinataire() {
        if (libelleCodeRoutageDestinataire == null) {
            libelleCodeRoutageDestinataire = new StringFilter();
        }
        return libelleCodeRoutageDestinataire;
    }

    public void setLibelleCodeRoutageDestinataire(StringFilter libelleCodeRoutageDestinataire) {
        this.libelleCodeRoutageDestinataire = libelleCodeRoutageDestinataire;
    }

    public StringFilter getTypeCodeRoutageDestinataire() {
        return typeCodeRoutageDestinataire;
    }

    public StringFilter typeCodeRoutageDestinataire() {
        if (typeCodeRoutageDestinataire == null) {
            typeCodeRoutageDestinataire = new StringFilter();
        }
        return typeCodeRoutageDestinataire;
    }

    public void setTypeCodeRoutageDestinataire(StringFilter typeCodeRoutageDestinataire) {
        this.typeCodeRoutageDestinataire = typeCodeRoutageDestinataire;
    }

    public LongFilter getReferenceDetailsId() {
        return referenceDetailsId;
    }

    public LongFilter referenceDetailsId() {
        if (referenceDetailsId == null) {
            referenceDetailsId = new LongFilter();
        }
        return referenceDetailsId;
    }

    public void setReferenceDetailsId(LongFilter referenceDetailsId) {
        this.referenceDetailsId = referenceDetailsId;
    }

    public LongFilter getRecipientSiretId() {
        return recipientSiretId;
    }

    public LongFilter recipientSiretId() {
        if (recipientSiretId == null) {
            recipientSiretId = new LongFilter();
        }
        return recipientSiretId;
    }

    public void setRecipientSiretId(LongFilter recipientSiretId) {
        this.recipientSiretId = recipientSiretId;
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
        final RecipientRoutingCodeCriteria that = (RecipientRoutingCodeCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codeRoutageDestinataire, that.codeRoutageDestinataire) &&
            Objects.equals(libelleCodeRoutageDestinataire, that.libelleCodeRoutageDestinataire) &&
            Objects.equals(typeCodeRoutageDestinataire, that.typeCodeRoutageDestinataire) &&
            Objects.equals(referenceDetailsId, that.referenceDetailsId) &&
            Objects.equals(recipientSiretId, that.recipientSiretId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codeRoutageDestinataire,
            libelleCodeRoutageDestinataire,
            typeCodeRoutageDestinataire,
            referenceDetailsId,
            recipientSiretId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientRoutingCodeCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (codeRoutageDestinataire != null ? "codeRoutageDestinataire=" + codeRoutageDestinataire + ", " : "") +
            (libelleCodeRoutageDestinataire != null ? "libelleCodeRoutageDestinataire=" + libelleCodeRoutageDestinataire + ", " : "") +
            (typeCodeRoutageDestinataire != null ? "typeCodeRoutageDestinataire=" + typeCodeRoutageDestinataire + ", " : "") +
            (referenceDetailsId != null ? "referenceDetailsId=" + referenceDetailsId + ", " : "") +
            (recipientSiretId != null ? "recipientSiretId=" + recipientSiretId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
