package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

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
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        private static final long serialVersionUID = -5164128139124031827L;

        public StatutFilter() {}

        public StatutFilter(StatutFilter filter) {
            super(filter);
        }

        @Override
        public StatutFilter copy() {
            return new StatutFilter(this);
        }
    }

    private static final long serialVersionUID = -6895081338714749609L;

    private LongFilter instanceID;

    private StringFilter routingCodeID;

    private StatutFilter status;

    private StringFilter routingCodeLabel;

    private StringFilter routingCodeType;

    private StringFilter administrativeStatus;

    private BooleanFilter legalEngagementManagement;

    private StringFilter addressLine1;

    private StringFilter addressLine2;

    private StringFilter addressLine3;

    private StringFilter addressPostalCode;

    private StringFilter addressCity;

    private StringFilter addressCountrySubdivision;

    private StringFilter addressCountryCode;

    private StringFilter addressCountryLabel;

    private LongFilter pkAddressLineId;

    private LongFilter fkRoutingCodeSiretId;

    private Boolean distinct;

    public RoutingCodeCriteria() {}

    public RoutingCodeCriteria(RoutingCodeCriteria other) {
        this.instanceID = other.instanceID == null ? null : other.instanceID.copy();
        this.routingCodeID = other.routingCodeID == null ? null : other.routingCodeID.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.routingCodeLabel = other.routingCodeLabel == null ? null : other.routingCodeLabel.copy();
        this.routingCodeType = other.routingCodeType == null ? null : other.routingCodeType.copy();
        this.administrativeStatus = other.administrativeStatus == null ? null : other.administrativeStatus.copy();
        this.legalEngagementManagement = other.legalEngagementManagement == null ? null : other.legalEngagementManagement.copy();
        this.addressLine1 = other.addressLine1 == null ? null : other.addressLine1.copy();
        this.addressLine2 = other.addressLine2 == null ? null : other.addressLine2.copy();
        this.addressLine3 = other.addressLine3 == null ? null : other.addressLine3.copy();
        this.addressPostalCode = other.addressPostalCode == null ? null : other.addressPostalCode.copy();
        this.addressCity = other.addressCity == null ? null : other.addressCity.copy();
        this.addressCountrySubdivision = other.addressCountrySubdivision == null ? null : other.addressCountrySubdivision.copy();
        this.addressCountryCode = other.addressCountryCode == null ? null : other.addressCountryCode.copy();
        this.addressCountryLabel = other.addressCountryLabel == null ? null : other.addressCountryLabel.copy();
        this.pkAddressLineId = other.pkAddressLineId == null ? null : other.pkAddressLineId.copy();
        this.fkRoutingCodeSiretId = other.fkRoutingCodeSiretId == null ? null : other.fkRoutingCodeSiretId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public RoutingCodeCriteria copy() {
        return new RoutingCodeCriteria(this);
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

    public StringFilter getRoutingCodeID() {
        return this.routingCodeID;
    }

    public StringFilter routingCodeID() {
        if (this.routingCodeID == null) {
            this.routingCodeID = new StringFilter();
        }
        return this.routingCodeID;
    }

    public void setRoutingCodeID(StringFilter routingCodeID) {
        this.routingCodeID = routingCodeID;
    }

    public StatutFilter getStatus() {
        return this.status;
    }

    public StatutFilter status() {
        if (this.status == null) {
            this.status = new StatutFilter();
        }
        return this.status;
    }

    public void setStatus(StatutFilter status) {
        this.status = status;
    }

    public StringFilter getRoutingCodeLabel() {
        return this.routingCodeLabel;
    }

    public StringFilter routingCodeLabel() {
        if (this.routingCodeLabel == null) {
            this.routingCodeLabel = new StringFilter();
        }
        return this.routingCodeLabel;
    }

    public void setRoutingCodeLabel(StringFilter routingCodeLabel) {
        this.routingCodeLabel = routingCodeLabel;
    }

    public StringFilter getRoutingCodeType() {
        return this.routingCodeType;
    }

    public StringFilter routingCodeType() {
        if (this.routingCodeType == null) {
            this.routingCodeType = new StringFilter();
        }
        return this.routingCodeType;
    }

    public void setRoutingCodeType(StringFilter routingCodeType) {
        this.routingCodeType = routingCodeType;
    }

    public StringFilter getAdministrativeStatus() {
        return this.administrativeStatus;
    }

    public StringFilter administrativeStatus() {
        if (this.administrativeStatus == null) {
            this.administrativeStatus = new StringFilter();
        }
        return this.administrativeStatus;
    }

    public void setAdministrativeStatus(StringFilter administrativeStatus) {
        this.administrativeStatus = administrativeStatus;
    }

    public BooleanFilter getLegalEngagementManagement() {
        return this.legalEngagementManagement;
    }

    public BooleanFilter legalEngagementManagement() {
        if (this.legalEngagementManagement == null) {
            this.legalEngagementManagement = new BooleanFilter();
        }
        return this.legalEngagementManagement;
    }

    public void setLegalEngagementManagement(BooleanFilter legalEngagementManagement) {
        this.legalEngagementManagement = legalEngagementManagement;
    }

    public StringFilter getAddressLine1() {
        return this.addressLine1;
    }

    public StringFilter addressLine1() {
        if (this.addressLine1 == null) {
            this.addressLine1 = new StringFilter();
        }
        return this.addressLine1;
    }

    public void setAddressLine1(StringFilter addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public StringFilter getAddressLine2() {
        return this.addressLine2;
    }

    public StringFilter addressLine2() {
        if (this.addressLine2 == null) {
            this.addressLine2 = new StringFilter();
        }
        return this.addressLine2;
    }

    public void setAddressLine2(StringFilter addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public StringFilter getAddressLine3() {
        return this.addressLine3;
    }

    public StringFilter addressLine3() {
        if (this.addressLine3 == null) {
            this.addressLine3 = new StringFilter();
        }
        return this.addressLine3;
    }

    public void setAddressLine3(StringFilter addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public StringFilter getAddressPostalCode() {
        return this.addressPostalCode;
    }

    public StringFilter addressPostalCode() {
        if (this.addressPostalCode == null) {
            this.addressPostalCode = new StringFilter();
        }
        return this.addressPostalCode;
    }

    public void setAddressPostalCode(StringFilter addressPostalCode) {
        this.addressPostalCode = addressPostalCode;
    }

    public StringFilter getAddressCity() {
        return this.addressCity;
    }

    public StringFilter addressCity() {
        if (this.addressCity == null) {
            this.addressCity = new StringFilter();
        }
        return this.addressCity;
    }

    public void setAddressCity(StringFilter addressCity) {
        this.addressCity = addressCity;
    }

    public StringFilter getAddressCountrySubdivision() {
        return this.addressCountrySubdivision;
    }

    public StringFilter addressCountrySubdivision() {
        if (this.addressCountrySubdivision == null) {
            this.addressCountrySubdivision = new StringFilter();
        }
        return this.addressCountrySubdivision;
    }

    public void setAddressCountrySubdivision(StringFilter addressCountrySubdivision) {
        this.addressCountrySubdivision = addressCountrySubdivision;
    }

    public StringFilter getAddressCountryCode() {
        return this.addressCountryCode;
    }

    public StringFilter addressCountryCode() {
        if (this.addressCountryCode == null) {
            this.addressCountryCode = new StringFilter();
        }
        return this.addressCountryCode;
    }

    public void setAddressCountryCode(StringFilter addressCountryCode) {
        this.addressCountryCode = addressCountryCode;
    }

    public StringFilter getAddressCountryLabel() {
        return this.addressCountryLabel;
    }

    public StringFilter addressCountryLabel() {
        if (this.addressCountryLabel == null) {
            this.addressCountryLabel = new StringFilter();
        }
        return this.addressCountryLabel;
    }

    public void setAddressCountryLabel(StringFilter addressCountryLabel) {
        this.addressCountryLabel = addressCountryLabel;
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

    public LongFilter getFkRoutingCodeSiretId() {
        return this.fkRoutingCodeSiretId;
    }

    public LongFilter fkRoutingCodeSiretId() {
        if (this.fkRoutingCodeSiretId == null) {
            this.fkRoutingCodeSiretId = new LongFilter();
        }
        return this.fkRoutingCodeSiretId;
    }

    public void setFkRoutingCodeSiretId(LongFilter fkRoutingCodeSiretId) {
        this.fkRoutingCodeSiretId = fkRoutingCodeSiretId;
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
        final RoutingCodeCriteria that = (RoutingCodeCriteria) o;
        return (
            Objects.equals(this.instanceID, that.instanceID) &&
            Objects.equals(this.routingCodeID, that.routingCodeID) &&
            Objects.equals(this.status, that.status) &&
            Objects.equals(this.routingCodeLabel, that.routingCodeLabel) &&
            Objects.equals(this.routingCodeType, that.routingCodeType) &&
            Objects.equals(this.administrativeStatus, that.administrativeStatus) &&
            Objects.equals(this.legalEngagementManagement, that.legalEngagementManagement) &&
            Objects.equals(this.addressLine1, that.addressLine1) &&
            Objects.equals(this.addressLine2, that.addressLine2) &&
            Objects.equals(this.addressLine3, that.addressLine3) &&
            Objects.equals(this.addressPostalCode, that.addressPostalCode) &&
            Objects.equals(this.addressCity, that.addressCity) &&
            Objects.equals(this.addressCountrySubdivision, that.addressCountrySubdivision) &&
            Objects.equals(this.addressCountryCode, that.addressCountryCode) &&
            Objects.equals(this.addressCountryLabel, that.addressCountryLabel) &&
            Objects.equals(this.pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(this.fkRoutingCodeSiretId, that.fkRoutingCodeSiretId) &&
            Objects.equals(this.distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.instanceID,
            this.routingCodeID,
            this.status,
            this.routingCodeLabel,
            this.routingCodeType,
            this.administrativeStatus,
            this.legalEngagementManagement,
            this.addressLine1,
            this.addressLine2,
            this.addressLine3,
            this.addressPostalCode,
            this.addressCity,
            this.addressCountrySubdivision,
            this.addressCountryCode,
            this.addressCountryLabel,
            this.pkAddressLineId,
            this.fkRoutingCodeSiretId,
            this.distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RoutingCodeCriteria{" +
            (this.instanceID != null ? "id=" + this.instanceID + ", " : "") +
            (this.routingCodeID != null ? "routingCodeID=" + this.routingCodeID + ", " : "") +
            (this.status != null ? "status=" + this.status + ", " : "") +
            (this.routingCodeLabel != null ? "routingCodeLabel=" + this.routingCodeLabel + ", "
                : "") +
            (this.routingCodeType != null ? "routingCodeType=" + this.routingCodeType + ", " : "") +
            (this.administrativeStatus != null ? "administrativeStatus=" + this.administrativeStatus
                + ", "
                : "") +
            (this.legalEngagementManagement != null ? "legalEngagementManagement="
                + this.legalEngagementManagement + ", " : "") +
            (this.addressLine1 != null ? "addressLine1=" + this.addressLine1 + ", " : "") +
            (this.addressLine2 != null ? "addressLine2=" + this.addressLine2 + ", " : "") +
            (this.addressLine3 != null ? "addressLine3=" + this.addressLine3 + ", " : "") +
            (this.addressPostalCode != null ? "addressPostalCode=" + this.addressPostalCode + ", " : "") +
            (this.addressCity != null ? "addressCity=" + this.addressCity + ", " : "") +
            (this.addressCountrySubdivision != null ? "addressCountrySubdivision="
                + this.addressCountrySubdivision + ", " : "") +
            (this.addressCountryCode != null ? "addressCountryCode=" + this.addressCountryCode + ", " : "") +
            (this.addressCountryLabel != null ? "addressCountryLabel=" + this.addressCountryLabel + ", " : "")
            +
            (this.pkAddressLineId != null ? "pkAddressLineId=" + this.pkAddressLineId + ", " : "") +
            (this.fkRoutingCodeSiretId != null ? "fkRoutingCodeSiretId=" + this.fkRoutingCodeSiretId
                + ", "
                : "") +
            (this.distinct != null ? "distinct=" + this.distinct + ", " : "") +
            "}";
    }
}
