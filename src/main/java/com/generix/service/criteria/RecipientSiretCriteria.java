package com.generix.service.criteria;

import com.generix.domain.enumeration.Type;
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
public class RecipientSiretCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Type
     */
    public static class TypeFilter extends Filter<Type> {

        public TypeFilter() {}

        public TypeFilter(TypeFilter filter) {
            super(filter);
        }

        @Override
        public TypeFilter copy() {
            return new TypeFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter siretDestinataire;

    private TypeFilter type;

    private LongFilter recipientRoutingCodeId;

    private LongFilter referenceDetailsId;

    private LongFilter recipientSirenId;

    private Boolean distinct;

    public RecipientSiretCriteria() {}

    public RecipientSiretCriteria(RecipientSiretCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.siretDestinataire = other.siretDestinataire == null ? null : other.siretDestinataire.copy();
        this.type = other.type == null ? null : other.type.copy();
        this.recipientRoutingCodeId = other.recipientRoutingCodeId == null ? null : other.recipientRoutingCodeId.copy();
        this.referenceDetailsId = other.referenceDetailsId == null ? null : other.referenceDetailsId.copy();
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

    public StringFilter getSiretDestinataire() {
        return siretDestinataire;
    }

    public StringFilter siretDestinataire() {
        if (siretDestinataire == null) {
            siretDestinataire = new StringFilter();
        }
        return siretDestinataire;
    }

    public void setSiretDestinataire(StringFilter siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public TypeFilter getType() {
        return type;
    }

    public TypeFilter type() {
        if (type == null) {
            type = new TypeFilter();
        }
        return type;
    }

    public void setType(TypeFilter type) {
        this.type = type;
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
            Objects.equals(siretDestinataire, that.siretDestinataire) &&
            Objects.equals(type, that.type) &&
            Objects.equals(recipientRoutingCodeId, that.recipientRoutingCodeId) &&
            Objects.equals(referenceDetailsId, that.referenceDetailsId) &&
            Objects.equals(recipientSirenId, that.recipientSirenId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, siretDestinataire, type, recipientRoutingCodeId, referenceDetailsId, recipientSirenId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSiretCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (siretDestinataire != null ? "siretDestinataire=" + siretDestinataire + ", " : "") +
            (type != null ? "type=" + type + ", " : "") +
            (recipientRoutingCodeId != null ? "recipientRoutingCodeId=" + recipientRoutingCodeId + ", " : "") +
            (referenceDetailsId != null ? "referenceDetailsId=" + referenceDetailsId + ", " : "") +
            (recipientSirenId != null ? "recipientSirenId=" + recipientSirenId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
