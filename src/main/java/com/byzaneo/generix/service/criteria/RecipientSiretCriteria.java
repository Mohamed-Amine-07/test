package com.byzaneo.generix.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.byzaneo.generix.domain.RecipientSiret} entity. This class is used
 * in {@link com.byzaneo.generix.web.rest.RecipientSiretResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /recipient-sirets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSiretCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InstantFilter modificationDate;

    private LongFilter recipientRoutingCodeId;

    private LongFilter recipientSirenId;

    private Boolean distinct;

    public RecipientSiretCriteria() {}

    public RecipientSiretCriteria(RecipientSiretCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.recipientRoutingCodeId = other.recipientRoutingCodeId == null ? null : other.recipientRoutingCodeId.copy();
        this.recipientSirenId = other.recipientSirenId == null ? null : other.recipientSirenId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public RecipientSiretCriteria copy() {
        return new RecipientSiretCriteria(this);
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

    public InstantFilter getModificationDate() {
        return modificationDate;
    }

    public InstantFilter modificationDate() {
        if (modificationDate == null) {
            modificationDate = new InstantFilter();
        }
        return modificationDate;
    }

    public void setModificationDate(InstantFilter modificationDate) {
        this.modificationDate = modificationDate;
    }

    public LongFilter getRecipientRoutingCodeId() {
        return recipientRoutingCodeId;
    }

    public LongFilter recipientRoutingCodeId() {
        if (recipientRoutingCodeId == null) {
            recipientRoutingCodeId = new LongFilter();
        }
        return recipientRoutingCodeId;
    }

    public void setRecipientRoutingCodeId(LongFilter recipientRoutingCodeId) {
        this.recipientRoutingCodeId = recipientRoutingCodeId;
    }

    public LongFilter getRecipientSirenId() {
        return recipientSirenId;
    }

    public LongFilter recipientSirenId() {
        if (recipientSirenId == null) {
            recipientSirenId = new LongFilter();
        }
        return recipientSirenId;
    }

    public void setRecipientSirenId(LongFilter recipientSirenId) {
        this.recipientSirenId = recipientSirenId;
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
        final RecipientSiretCriteria that = (RecipientSiretCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(recipientRoutingCodeId, that.recipientRoutingCodeId) &&
            Objects.equals(recipientSirenId, that.recipientSirenId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, modificationDate, recipientRoutingCodeId, recipientSirenId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSiretCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (recipientRoutingCodeId != null ? "recipientRoutingCodeId=" + recipientRoutingCodeId + ", " : "") +
            (recipientSirenId != null ? "recipientSirenId=" + recipientSirenId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
