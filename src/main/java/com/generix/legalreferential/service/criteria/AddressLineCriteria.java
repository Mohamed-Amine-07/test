package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.web.rest.annuairepublic.AddressLineResource;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LocalDateFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.AddressLine} entity. This class is used
 * in {@link AddressLineResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /address-lines?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
public class AddressLineCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = -8321265278399755732L;

    private LongFilter instanceID;

    private StringFilter addressLineID;

    private StringFilter addressSuffix;

    private LocalDateFilter effectBeginDate;

    private LocalDateFilter effectEndDate;

    private LocalDateFilter creationDate;

    private StringFilter creationBy;

    private InstantFilter lastModificationDate;

    private StringFilter modifiedBy;

    private LongFilter fkAddressLineRoutingCodeId;

    private LongFilter fkAddressLineSirenId;

    private LongFilter fkAddressLineSiretId;

    private LongFilter fkAddressLinePlatformId;

    private Boolean distinct;

    public AddressLineCriteria() {}

    public AddressLineCriteria(AddressLineCriteria other) {
        this.instanceID = other.instanceID == null ? null : other.instanceID.copy();
        this.addressLineID = other.addressLineID == null ? null : other.addressLineID.copy();
        this.addressSuffix = other.addressSuffix == null ? null : other.addressSuffix.copy();
        this.effectBeginDate = other.effectBeginDate == null ? null : other.effectBeginDate.copy();
        this.effectEndDate = other.effectEndDate == null ? null : other.effectEndDate.copy();
        this.creationDate = other.creationDate == null ? null : other.creationDate.copy();
        this.creationBy = other.creationBy == null ? null : other.creationBy.copy();
        this.lastModificationDate = other.lastModificationDate == null ? null : other.lastModificationDate.copy();
        this.modifiedBy = other.modifiedBy == null ? null : other.modifiedBy.copy();
        this.fkAddressLineRoutingCodeId = other.fkAddressLineRoutingCodeId == null ? null : other.fkAddressLineRoutingCodeId.copy();
        this.fkAddressLineSirenId = other.fkAddressLineSirenId == null ? null : other.fkAddressLineSirenId.copy();
        this.fkAddressLineSiretId = other.fkAddressLineSiretId == null ? null : other.fkAddressLineSiretId.copy();
        this.fkAddressLinePlatformId = other.fkAddressLinePlatformId == null ? null : other.fkAddressLinePlatformId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AddressLineCriteria copy() {
        return new AddressLineCriteria(this);
    }

    public LongFilter getInstanceID() {
        return this.instanceID;
    }

    public LongFilter instanceID() {
        if (this.instanceID == null) {
            this.instanceID = new LongFilter();
        }
        return this.instanceID;
    }

    public void setInstanceID(LongFilter instanceID) {
        this.instanceID = instanceID;
    }

    public StringFilter getAddressLineID() {
        return this.addressLineID;
    }

    public StringFilter addressLineID() {
        if (this.addressLineID == null) {
            this.addressLineID = new StringFilter();
        }
        return this.addressLineID;
    }

    public void setAddressLineID(StringFilter addressLineID) {
        this.addressLineID = addressLineID;
    }

    public StringFilter getAddressSuffix() {
        return this.addressSuffix;
    }

    public StringFilter addressSuffix() {
        if (this.addressSuffix == null) {
            this.addressSuffix = new StringFilter();
        }
        return this.addressSuffix;
    }

    public void setAddressSuffix(StringFilter addressSuffix) {
        this.addressSuffix = addressSuffix;
    }

    public LocalDateFilter getEffectBeginDate() {
        return this.effectBeginDate;
    }

    public LocalDateFilter effectBeginDate() {
        if (this.effectBeginDate == null) {
            this.effectBeginDate = new LocalDateFilter();
        }
        return this.effectBeginDate;
    }

    public void setEffectBeginDate(LocalDateFilter effectBeginDate) {
        this.effectBeginDate = effectBeginDate;
    }

    public LocalDateFilter getEffectEndDate() {
        return this.effectEndDate;
    }

    public LocalDateFilter effectEndDate() {
        if (this.effectEndDate == null) {
            this.effectEndDate = new LocalDateFilter();
        }
        return this.effectEndDate;
    }

    public void setEffectEndDate(LocalDateFilter effectEndDate) {
        this.effectEndDate = effectEndDate;
    }

    public LocalDateFilter getCreationDate() {
        return this.creationDate;
    }

    public LocalDateFilter creationDate() {
        if (this.creationDate == null) {
            this.creationDate = new LocalDateFilter();
        }
        return this.creationDate;
    }

    public void setCreationDate(LocalDateFilter creationDate) {
        this.creationDate = creationDate;
    }

    public StringFilter getCreationBy() {
        return this.creationBy;
    }

    public StringFilter creationBy() {
        if (this.creationBy == null) {
            this.creationBy = new StringFilter();
        }
        return this.creationBy;
    }

    public void setCreationBy(StringFilter creationBy) {
        this.creationBy = creationBy;
    }

    public InstantFilter getLastModificationDate() {
        return this.lastModificationDate;
    }

    public InstantFilter lastModificationDate() {
        if (this.lastModificationDate == null) {
            this.lastModificationDate = new InstantFilter();
        }
        return this.lastModificationDate;
    }

    public void setLastModificationDate(InstantFilter lastModificationDate) {
        this.lastModificationDate = lastModificationDate;
    }

    public StringFilter getModifiedBy() {
        return this.modifiedBy;
    }

    public StringFilter modifiedBy() {
        if (this.modifiedBy == null) {
            this.modifiedBy = new StringFilter();
        }
        return this.modifiedBy;
    }

    public void setModifiedBy(StringFilter modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public LongFilter getFkAddressLineRoutingCodeId() {
        return this.fkAddressLineRoutingCodeId;
    }

    public LongFilter fkAddressLineRoutingCodeId() {
        if (this.fkAddressLineRoutingCodeId == null) {
            this.fkAddressLineRoutingCodeId = new LongFilter();
        }
        return this.fkAddressLineRoutingCodeId;
    }

    public void setFkAddressLineRoutingCodeId(LongFilter fkAddressLineRoutingCodeId) {
        this.fkAddressLineRoutingCodeId = fkAddressLineRoutingCodeId;
    }

    public LongFilter getFkAddressLineSirenId() {
        return this.fkAddressLineSirenId;
    }

    public LongFilter fkAddressLineSirenId() {
        if (this.fkAddressLineSirenId == null) {
            this.fkAddressLineSirenId = new LongFilter();
        }
        return this.fkAddressLineSirenId;
    }

    public void setFkAddressLineSirenId(LongFilter fkAddressLineSirenId) {
        this.fkAddressLineSirenId = fkAddressLineSirenId;
    }

    public LongFilter getFkAddressLineSiretId() {
        return this.fkAddressLineSiretId;
    }

    public LongFilter fkAddressLineSiretId() {
        if (this.fkAddressLineSiretId == null) {
            this.fkAddressLineSiretId = new LongFilter();
        }
        return this.fkAddressLineSiretId;
    }

    public void setFkAddressLineSiretId(LongFilter fkAddressLineSiretId) {
        this.fkAddressLineSiretId = fkAddressLineSiretId;
    }

    public LongFilter getFkAddressLinePlatformId() {
        return this.fkAddressLinePlatformId;
    }

    public LongFilter fkAddressLinePlatformId() {
        if (this.fkAddressLinePlatformId == null) {
            this.fkAddressLinePlatformId = new LongFilter();
        }
        return this.fkAddressLinePlatformId;
    }

    public void setFkAddressLinePlatformId(LongFilter fkAddressLinePlatformId) {
        this.fkAddressLinePlatformId = fkAddressLinePlatformId;
    }

    public Boolean getDistinct() {
        return this.distinct;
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
        final AddressLineCriteria that = (AddressLineCriteria) o;
        return (
            Objects.equals(this.instanceID, that.instanceID) &&
            Objects.equals(this.addressLineID, that.addressLineID) &&
            Objects.equals(this.addressSuffix, that.addressSuffix) &&
            Objects.equals(this.effectBeginDate, that.effectBeginDate) &&
            Objects.equals(this.effectEndDate, that.effectEndDate) &&
            Objects.equals(this.creationDate, that.creationDate) &&
            Objects.equals(this.creationBy, that.creationBy) &&
            Objects.equals(this.lastModificationDate, that.lastModificationDate) &&
            Objects.equals(this.modifiedBy, that.modifiedBy) &&
            Objects.equals(this.fkAddressLineRoutingCodeId, that.fkAddressLineRoutingCodeId) &&
            Objects.equals(this.fkAddressLineSirenId, that.fkAddressLineSirenId) &&
            Objects.equals(this.fkAddressLineSiretId, that.fkAddressLineSiretId) &&
            Objects.equals(this.fkAddressLinePlatformId, that.fkAddressLinePlatformId) &&
            Objects.equals(this.distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.instanceID,
            this.addressLineID,
            this.addressSuffix,
            this.effectBeginDate,
            this.effectEndDate,
            this.creationDate,
            this.creationBy,
            this.lastModificationDate,
            this.modifiedBy,
            this.fkAddressLineRoutingCodeId,
            this.fkAddressLineSirenId,
            this.fkAddressLineSiretId,
            this.fkAddressLinePlatformId,
            this.distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressLineCriteria{" +
            (this.instanceID != null ? "id=" + this.instanceID + ", " : "") +
            (this.addressLineID != null ? "addressLineID=" + this.addressLineID + ", " : "") +
            (this.addressSuffix != null ? "addressSuffix=" + this.addressSuffix + ", " : "") +
            (this.effectBeginDate != null ? "effectBeginDate=" + this.effectBeginDate + ", " : "") +
            (this.effectEndDate != null ? "effectEndDate=" + this.effectEndDate + ", " : "") +
            (this.creationDate != null ? "creationDate=" + this.creationDate + ", " : "") +
            (this.creationBy != null ? "creationBy=" + this.creationBy + ", " : "") +
            (this.lastModificationDate != null ? "lastModificationDate=" + this.lastModificationDate
                + ", "
                : "") +
            (this.modifiedBy != null ? "modifiedBy=" + this.modifiedBy + ", " : "") +
            (this.fkAddressLineRoutingCodeId != null ? "fkAddressLineRoutingCodeId="
                + this.fkAddressLineRoutingCodeId + ", " : "") +
            (this.fkAddressLineSirenId != null ? "fkAddressLineSirenId=" + this.fkAddressLineSirenId
                + ", "
                : "") +
            (this.fkAddressLineSiretId != null ? "fkAddressLineSiretId=" + this.fkAddressLineSiretId
                + ", " : "") +
            (this.fkAddressLinePlatformId
                != null ? "fkAddressLinePlatformId=" + this.fkAddressLinePlatformId + ", " : "") +
            (this.distinct != null ? "distinct=" + this.distinct + ", " : "") +
            "}";
    }
}
