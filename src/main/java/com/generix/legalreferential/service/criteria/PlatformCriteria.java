package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.LocalDateFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.Platform} entity. This class is
 * used in {@link com.generix.legalreferential.web.rest.PlatformResource} to receive all the
 * possible filtering options from the Http GET request parameters. For example the following could
 * be a valid request:
 * {@code /platforms?id.greaterThan=5&attr1.contains=something&attr2.specified=false} As Spring is
 * unable to properly convert the types, unless specific {@link Filter} class are used, we need to
 * use fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PlatformCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PlatformType
     */
    public static class PlatformTypeFilter extends Filter<PlatformType> {

        private static final long serialVersionUID = 6353750652191955202L;

        public PlatformTypeFilter() {}

        public PlatformTypeFilter(PlatformTypeFilter filter) {
            super(filter);
        }

        @Override
        public PlatformTypeFilter copy() {
            return new PlatformTypeFilter(this);
        }
    }

    public static class PlatformStatusFilter extends Filter<Statut> {

        private static final long serialVersionUID = 6353750652191955202L;

        public PlatformStatusFilter() {}

        public PlatformStatusFilter(PlatformStatusFilter filter) {
            super(filter);
        }

        @Override
        public PlatformStatusFilter copy() {
            return new PlatformStatusFilter(this);
        }
    }

    private static final long serialVersionUID = -264804075932648174L;

    private LongFilter instanceID;

    private StringFilter platformID;

    private PlatformTypeFilter platformType;

    private PlatformStatusFilter platformStatus;

    private StringFilter platformSiren;

    private StringFilter platformCompanyName;

    private StringFilter platformCommercialName;

    private StringFilter platformContactOrUrl;

    private LocalDateFilter registrationBeginDate;

    private LocalDateFilter registrationEndDate;

    private LongFilter pkAddressLineId;

    private Boolean distinct;

    public PlatformCriteria() {}

    public PlatformCriteria(PlatformCriteria other) {
        this.instanceID = other.instanceID == null ? null : other.instanceID.copy();
        this.platformID = other.platformID == null ? null : other.platformID.copy();
        this.platformType = other.platformType == null ? null : other.platformType.copy();
        this.platformStatus = other.platformStatus == null ? null : other.platformStatus.copy();
        this.platformSiren = other.platformSiren == null ? null : other.platformSiren.copy();
        this.platformCompanyName = other.platformCompanyName == null ? null : other.platformCompanyName.copy();
        this.platformCommercialName = other.platformCommercialName == null ? null : other.platformCommercialName.copy();
        this.platformContactOrUrl = other.platformContactOrUrl == null ? null : other.platformContactOrUrl.copy();
        this.registrationBeginDate = other.registrationBeginDate == null ? null : other.registrationBeginDate.copy();
        this.registrationEndDate = other.registrationEndDate == null ? null : other.registrationEndDate.copy();
        this.pkAddressLineId = other.pkAddressLineId == null ? null : other.pkAddressLineId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public PlatformCriteria copy() {
        return new PlatformCriteria(this);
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

    public StringFilter getPlatformID() {
        return this.platformID;
    }

    public StringFilter platformID() {
        if (this.platformID == null) {
            this.platformID = new StringFilter();
        }
        return this.platformID;
    }

    public void setPlatformID(StringFilter platformID) {
        this.platformID = platformID;
    }

    public PlatformTypeFilter getPlatformType() {
        return this.platformType;
    }

    public PlatformTypeFilter platformType() {
        if (this.platformType == null) {
            this.platformType = new PlatformTypeFilter();
        }
        return this.platformType;
    }

    public void setPlatformType(PlatformTypeFilter platformType) {
        this.platformType = platformType;
    }

    public PlatformStatusFilter getPlatformStatus() {
        return platformStatus;
    }

    public PlatformStatusFilter platformStatus() {
        if (this.platformStatus == null) {
            this.platformStatus = new PlatformStatusFilter();
        }
        return this.platformStatus;
    }

    public void setPlatformStatus(PlatformStatusFilter platformStatus) {
        this.platformStatus = platformStatus;
    }

    public StringFilter getPlatformSiren() {
        return this.platformSiren;
    }

    public StringFilter platformSiren() {
        if (this.platformSiren == null) {
            this.platformSiren = new StringFilter();
        }
        return this.platformSiren;
    }

    public void setPlatformSiren(StringFilter platformSiren) {
        this.platformSiren = platformSiren;
    }

    public StringFilter getPlatformCompanyName() {
        return this.platformCompanyName;
    }

    public StringFilter platformCompanyName() {
        if (this.platformCompanyName == null) {
            this.platformCompanyName = new StringFilter();
        }
        return this.platformCompanyName;
    }

    public void setPlatformCompanyName(StringFilter platformCompanyName) {
        this.platformCompanyName = platformCompanyName;
    }

    public StringFilter getPlatformCommercialName() {
        return this.platformCommercialName;
    }

    public StringFilter platformCommercialName() {
        if (this.platformCommercialName == null) {
            this.platformCommercialName = new StringFilter();
        }
        return this.platformCommercialName;
    }

    public void setPlatformCommercialName(StringFilter platformCommercialName) {
        this.platformCommercialName = platformCommercialName;
    }

    public StringFilter getPlatformContactOrUrl() {
        return this.platformContactOrUrl;
    }

    public StringFilter platformContactOrUrl() {
        if (this.platformContactOrUrl == null) {
            this.platformContactOrUrl = new StringFilter();
        }
        return this.platformContactOrUrl;
    }

    public void setPlatformContactOrUrl(StringFilter platformContactOrUrl) {
        this.platformContactOrUrl = platformContactOrUrl;
    }

    public LocalDateFilter getRegistrationBeginDate() {
        return this.registrationBeginDate;
    }

    public LocalDateFilter registrationBeginDate() {
        if (this.registrationBeginDate == null) {
            this.registrationBeginDate = new LocalDateFilter();
        }
        return this.registrationBeginDate;
    }

    public void setRegistrationBeginDate(LocalDateFilter registrationBeginDate) {
        this.registrationBeginDate = registrationBeginDate;
    }

    public LocalDateFilter getRegistrationEndDate() {
        return this.registrationEndDate;
    }

    public LocalDateFilter registrationEndDate() {
        if (this.registrationEndDate == null) {
            this.registrationEndDate = new LocalDateFilter();
        }
        return this.registrationEndDate;
    }

    public void setRegistrationEndDate(LocalDateFilter registrationEndDate) {
        this.registrationEndDate = registrationEndDate;
    }

    public LongFilter getPkAddressLineId() {
        return this.pkAddressLineId;
    }

    public LongFilter pkAddressLineId() {
        if (this.pkAddressLineId == null) {
            this.pkAddressLineId = new LongFilter();
        }
        return this.pkAddressLineId;
    }

    public void setPkAddressLineId(LongFilter pkAddressLineId) {
        this.pkAddressLineId = pkAddressLineId;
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
        final PlatformCriteria that = (PlatformCriteria) o;
        return (
            Objects.equals(this.instanceID, that.instanceID) &&
            Objects.equals(this.platformID, that.platformID) &&
            Objects.equals(this.platformType, that.platformType) &&
            Objects.equals(this.platformStatus, that.platformStatus) &&
            Objects.equals(this.platformSiren, that.platformSiren) &&
            Objects.equals(this.platformCompanyName, that.platformCompanyName) &&
            Objects.equals(this.platformCommercialName, that.platformCommercialName) &&
            Objects.equals(this.platformContactOrUrl, that.platformContactOrUrl) &&
            Objects.equals(this.registrationBeginDate, that.registrationBeginDate) &&
            Objects.equals(this.registrationEndDate, that.registrationEndDate) &&
            Objects.equals(this.pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(this.distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.instanceID,
            this.platformID,
            this.platformType,
            this.platformStatus,
            this.platformSiren,
            this.platformCompanyName,
            this.platformCommercialName,
            this.platformContactOrUrl,
            this.registrationBeginDate,
            this.registrationEndDate,
            this.pkAddressLineId,
            this.distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PlatformCriteria{" +
            (this.instanceID != null ? "id=" + this.instanceID + ", " : "") +
            (this.platformID != null ? "platformID=" + this.platformID + ", " : "") +
            (this.platformType != null ? "platformType=" + this.platformType + ", " : "") +
            (this.platformStatus != null ? "platformStatus=" + this.platformStatus + ", " : "") +
            (this.platformSiren != null ? "platformSiren=" + this.platformSiren + ", " : "") +
            (this.platformCompanyName != null ? "platformCompanyName=" + this.platformCompanyName
                + ", " : "")
            +
            (this.platformCommercialName
                != null ? "platformCommercialName=" + this.platformCommercialName
                + ", " : "") +
            (this.platformContactOrUrl != null ? "platformContactOrUrl=" + this.platformContactOrUrl
                + ", "
                : "") +
            (this.registrationBeginDate
                != null ? "registrationBeginDate=" + this.registrationBeginDate + ", "
                : "") +
            (this.registrationEndDate != null ? "registrationEndDate=" + this.registrationEndDate + ", " : "")
            +
            (this.pkAddressLineId != null ? "pkAddressLineId=" + this.pkAddressLineId + ", " : "") +
            (this.distinct != null ? "distinct=" + this.distinct + ", " : "") +
            "}";
    }
}
