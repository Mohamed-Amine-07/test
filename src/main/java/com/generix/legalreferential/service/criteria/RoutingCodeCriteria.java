package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.Type;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.RoutingCode} entity. This class is used
 * in {@link com.generix.legalreferential.web.rest.RoutingCodeResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /routing-codes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RoutingCodeCriteria implements Serializable, Criteria {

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

    private StringFilter routingCode;

    private StringFilter label;

    private TypeFilter type;

    private InstantFilter modificationDate;

    private LongFilter fkRoutingCodeAddressLineId;

    private LongFilter fkRoutingCodeSiretId;

    private Boolean distinct;

    public RoutingCodeCriteria() {}

    public RoutingCodeCriteria(RoutingCodeCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.routingCode = other.routingCode == null ? null : other.routingCode.copy();
        this.label = other.label == null ? null : other.label.copy();
        this.type = other.type == null ? null : other.type.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.fkRoutingCodeAddressLineId = other.fkRoutingCodeAddressLineId == null ? null : other.fkRoutingCodeAddressLineId.copy();
        this.fkRoutingCodeSiretId = other.fkRoutingCodeSiretId == null ? null : other.fkRoutingCodeSiretId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public RoutingCodeCriteria copy() {
        return new RoutingCodeCriteria(this);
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

    public StringFilter getRoutingCode() {
        return routingCode;
    }

    public StringFilter routingCode() {
        if (routingCode == null) {
            routingCode = new StringFilter();
        }
        return routingCode;
    }

    public void setRoutingCode(StringFilter routingCode) {
        this.routingCode = routingCode;
    }

    public StringFilter getLabel() {
        return label;
    }

    public StringFilter label() {
        if (label == null) {
            label = new StringFilter();
        }
        return label;
    }

    public void setLabel(StringFilter label) {
        this.label = label;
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

    public LongFilter getFkRoutingCodeAddressLineId() {
        return fkRoutingCodeAddressLineId;
    }

    public LongFilter fkRoutingCodeAddressLineId() {
        if (fkRoutingCodeAddressLineId == null) {
            fkRoutingCodeAddressLineId = new LongFilter();
        }
        return fkRoutingCodeAddressLineId;
    }

    public void setFkRoutingCodeAddressLineId(LongFilter fkRoutingCodeAddressLineId) {
        this.fkRoutingCodeAddressLineId = fkRoutingCodeAddressLineId;
    }

    public LongFilter getFkRoutingCodeSiretId() {
        return fkRoutingCodeSiretId;
    }

    public LongFilter fkRoutingCodeSiretId() {
        if (fkRoutingCodeSiretId == null) {
            fkRoutingCodeSiretId = new LongFilter();
        }
        return fkRoutingCodeSiretId;
    }

    public void setFkRoutingCodeSiretId(LongFilter fkRoutingCodeSiretId) {
        this.fkRoutingCodeSiretId = fkRoutingCodeSiretId;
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
        final RoutingCodeCriteria that = (RoutingCodeCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(routingCode, that.routingCode) &&
            Objects.equals(label, that.label) &&
            Objects.equals(type, that.type) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(fkRoutingCodeAddressLineId, that.fkRoutingCodeAddressLineId) &&
            Objects.equals(fkRoutingCodeSiretId, that.fkRoutingCodeSiretId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, routingCode, label, type, modificationDate, fkRoutingCodeAddressLineId, fkRoutingCodeSiretId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RoutingCodeCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (routingCode != null ? "routingCode=" + routingCode + ", " : "") +
            (label != null ? "label=" + label + ", " : "") +
            (type != null ? "type=" + type + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (fkRoutingCodeAddressLineId != null ? "fkRoutingCodeAddressLineId=" + fkRoutingCodeAddressLineId + ", " : "") +
            (fkRoutingCodeSiretId != null ? "fkRoutingCodeSiretId=" + fkRoutingCodeSiretId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
