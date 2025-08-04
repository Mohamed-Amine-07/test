package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.StatutDiffusion;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.Siret} entity. This class is used
 * in {@link com.generix.legalreferential.web.rest.SiretResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /sirets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
public class SiretCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        @Serial
        private static final long serialVersionUID = 2718190215318347954L;

        public StatutFilter() {}

        public StatutFilter(StatutFilter filter) {
            super(filter);
        }

        @Override
        public StatutFilter copy() {
            return new StatutFilter(this);
        }
    }

    /**
     * Class for filtering EstablishmentType
     */
    public static class EstablishmentTypeFilter extends Filter<EstablishmentType> {

        @Serial
        private static final long serialVersionUID = 1479308521440440058L;

        public EstablishmentTypeFilter() {}

        public EstablishmentTypeFilter(EstablishmentTypeFilter filter) {
            super(filter);
        }

        @Override
        public EstablishmentTypeFilter copy() {
            return new EstablishmentTypeFilter(this);
        }
    }

    /**
     * Class for filtering StatutDiffusion
     */
    public static class StatutDiffusionFilter extends Filter<StatutDiffusion> {

        @Serial
        private static final long serialVersionUID = 5048571428719778721L;

        public StatutDiffusionFilter() {}

        public StatutDiffusionFilter(StatutDiffusionFilter filter) {
            super(filter);
        }

        @Override
        public StatutDiffusionFilter copy() {
            return new StatutDiffusionFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 6162135599268699923L;

    private LongFilter instanceID;

    private StringFilter siret;

    private StatutFilter status;

    private EstablishmentTypeFilter establishmentType;

    private StringFilter denomination;

    private StringFilter addressLine1;

    private StringFilter addressLine2;

    private StringFilter addressLine3;

    private StringFilter addressCity;

    private StringFilter addressCountrySubdivision;

    private StringFilter addressCountryCode;

    private StringFilter addressCountryLabel;

    private BooleanFilter b2gMoa;

    private BooleanFilter b2gMoaOnly;

    private BooleanFilter b2gPaymentStatusManagement;

    private BooleanFilter b2gLegalEngagementManagement;

    private BooleanFilter b2gLegalOrServiceEngagementManagement;

    private BooleanFilter b2gServiceCodeManagement;

    private StatutDiffusionFilter diffusible;

    private StringFilter addressPostalCode;

    private LongFilter pkRoutingCodeId;

    private LongFilter pkAddressLineId;

    private LongFilter fkSiretSirenId;

    private Boolean distinct;

    public SiretCriteria() {}

    public SiretCriteria(SiretCriteria other) {
        this.instanceID = other.instanceID == null ? null : other.instanceID.copy();
        this.siret = other.siret == null ? null : other.siret.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.establishmentType = other.establishmentType == null ? null : other.establishmentType.copy();
        this.denomination = other.denomination == null ? null : other.denomination.copy();
        this.addressLine1 = other.addressLine1 == null ? null : other.addressLine1.copy();
        this.addressLine2 = other.addressLine2 == null ? null : other.addressLine2.copy();
        this.addressLine3 = other.addressLine3 == null ? null : other.addressLine3.copy();
        this.addressCity = other.addressCity == null ? null : other.addressCity.copy();
        this.addressCountrySubdivision = other.addressCountrySubdivision == null ? null : other.addressCountrySubdivision.copy();
        this.addressCountryCode = other.addressCountryCode == null ? null : other.addressCountryCode.copy();
        this.addressCountryLabel = other.addressCountryLabel == null ? null : other.addressCountryLabel.copy();
        this.b2gMoa = other.b2gMoa == null ? null : other.b2gMoa.copy();
        this.b2gMoaOnly = other.b2gMoaOnly == null ? null : other.b2gMoaOnly.copy();
        this.b2gPaymentStatusManagement = other.b2gPaymentStatusManagement == null ? null : other.b2gPaymentStatusManagement.copy();
        this.b2gLegalEngagementManagement = other.b2gLegalEngagementManagement == null ? null : other.b2gLegalEngagementManagement.copy();
        this.b2gLegalOrServiceEngagementManagement = other.b2gLegalOrServiceEngagementManagement == null
            ? null
            : other.b2gLegalOrServiceEngagementManagement.copy();
        this.b2gServiceCodeManagement = other.b2gServiceCodeManagement == null ? null : other.b2gServiceCodeManagement.copy();
        this.diffusible = other.diffusible == null ? null : other.diffusible.copy();
        this.addressPostalCode = other.addressPostalCode == null ? null : other.addressPostalCode.copy();
        this.pkRoutingCodeId = other.pkRoutingCodeId == null ? null : other.pkRoutingCodeId.copy();
        this.pkAddressLineId = other.pkAddressLineId == null ? null : other.pkAddressLineId.copy();
        this.fkSiretSirenId = other.fkSiretSirenId == null ? null : other.fkSiretSirenId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SiretCriteria copy() {
        return new SiretCriteria(this);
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

    public StringFilter getSiret() {
        return this.siret;
    }

    public StringFilter siret() {
        if (this.siret == null) {
            this.siret = new StringFilter();
        }
        return this.siret;
    }

    public void setSiret(StringFilter siret) {
        this.siret = siret;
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

    public EstablishmentTypeFilter getEstablishmentType() {
        return this.establishmentType;
    }

    public EstablishmentTypeFilter establishmentType() {
        if (this.establishmentType == null) {
            this.establishmentType = new EstablishmentTypeFilter();
        }
        return this.establishmentType;
    }

    public void setEstablishmentType(EstablishmentTypeFilter establishmentType) {
        this.establishmentType = establishmentType;
    }

    public StringFilter getDenomination() {
        return this.denomination;
    }

    public StringFilter denomination() {
        if (this.denomination == null) {
            this.denomination = new StringFilter();
        }
        return this.denomination;
    }

    public void setDenomination(StringFilter denomination) {
        this.denomination = denomination;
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

    public BooleanFilter getb2gMoa() {
        return this.b2gMoa;
    }

    public BooleanFilter b2gMoa() {
        if (this.b2gMoa == null) {
            this.b2gMoa = new BooleanFilter();
        }
        return this.b2gMoa;
    }

    public void setb2gMoa(BooleanFilter b2gMoa) {
        this.b2gMoa = b2gMoa;
    }

    public BooleanFilter getb2gMoaOnly() {
        return this.b2gMoaOnly;
    }

    public BooleanFilter b2gMoaOnly() {
        if (this.b2gMoaOnly == null) {
            this.b2gMoaOnly = new BooleanFilter();
        }
        return this.b2gMoaOnly;
    }

    public void setb2gMoaOnly(BooleanFilter b2gMoaOnly) {
        this.b2gMoaOnly = b2gMoaOnly;
    }

    public BooleanFilter getb2gPaymentStatusManagement() {
        return this.b2gPaymentStatusManagement;
    }

    public BooleanFilter b2gPaymentStatusManagement() {
        if (this.b2gPaymentStatusManagement == null) {
            this.b2gPaymentStatusManagement = new BooleanFilter();
        }
        return this.b2gPaymentStatusManagement;
    }

    public void setb2gPaymentStatusManagement(BooleanFilter b2gPaymentStatusManagement) {
        this.b2gPaymentStatusManagement = b2gPaymentStatusManagement;
    }

    public BooleanFilter getb2gLegalEngagementManagement() {
        return this.b2gLegalEngagementManagement;
    }

    public BooleanFilter b2gLegalEngagementManagement() {
        if (this.b2gLegalEngagementManagement == null) {
            this.b2gLegalEngagementManagement = new BooleanFilter();
        }
        return this.b2gLegalEngagementManagement;
    }

    public void setb2gLegalEngagementManagement(BooleanFilter b2gLegalEngagementManagement) {
        this.b2gLegalEngagementManagement = b2gLegalEngagementManagement;
    }

    public BooleanFilter getb2gLegalOrServiceEngagementManagement() {
        return this.b2gLegalOrServiceEngagementManagement;
    }

    public BooleanFilter b2gLegalOrServiceEngagementManagement() {
        if (this.b2gLegalOrServiceEngagementManagement == null) {
            this.b2gLegalOrServiceEngagementManagement = new BooleanFilter();
        }
        return this.b2gLegalOrServiceEngagementManagement;
    }

    public void setb2gLegalOrServiceEngagementManagement(BooleanFilter b2gLegalOrServiceEngagementManagement) {
        this.b2gLegalOrServiceEngagementManagement = b2gLegalOrServiceEngagementManagement;
    }

    public BooleanFilter getb2gServiceCodeManagement() {
        return this.b2gServiceCodeManagement;
    }

    public BooleanFilter b2gServiceCodeManagement() {
        if (this.b2gServiceCodeManagement == null) {
            this.b2gServiceCodeManagement = new BooleanFilter();
        }
        return this.b2gServiceCodeManagement;
    }

    public void setb2gServiceCodeManagement(BooleanFilter b2gServiceCodeManagement) {
        this.b2gServiceCodeManagement = b2gServiceCodeManagement;
    }

    public StatutDiffusionFilter getDiffusible() {
        return this.diffusible;
    }

    public StatutDiffusionFilter diffusible() {
        if (this.diffusible == null) {
            this.diffusible = new StatutDiffusionFilter();
        }
        return this.diffusible;
    }

    public void setDiffusible(StatutDiffusionFilter diffusible) {
        this.diffusible = diffusible;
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

    public LongFilter getPkRoutingCodeId() {
        return this.pkRoutingCodeId;
    }

    public LongFilter pkRoutingCodeId() {
        if (this.pkRoutingCodeId == null) {
            this.pkRoutingCodeId = new LongFilter();
        }
        return this.pkRoutingCodeId;
    }

    public void setPkRoutingCodeId(LongFilter pkRoutingCodeId) {
        this.pkRoutingCodeId = pkRoutingCodeId;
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

    public LongFilter getFkSiretSirenId() {
        return this.fkSiretSirenId;
    }

    public LongFilter fkSiretSirenId() {
        if (this.fkSiretSirenId == null) {
            this.fkSiretSirenId = new LongFilter();
        }
        return this.fkSiretSirenId;
    }

    public void setFkSiretSirenId(LongFilter fkSiretSirenId) {
        this.fkSiretSirenId = fkSiretSirenId;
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
        final SiretCriteria that = (SiretCriteria) o;
        return (
            Objects.equals(this.instanceID, that.instanceID) &&
            Objects.equals(this.siret, that.siret) &&
            Objects.equals(this.status, that.status) &&
            Objects.equals(this.establishmentType, that.establishmentType) &&
            Objects.equals(this.denomination, that.denomination) &&
            Objects.equals(this.addressLine1, that.addressLine1) &&
            Objects.equals(this.addressLine2, that.addressLine2) &&
            Objects.equals(this.addressLine3, that.addressLine3) &&
            Objects.equals(this.addressCity, that.addressCity) &&
            Objects.equals(this.addressCountrySubdivision, that.addressCountrySubdivision) &&
            Objects.equals(this.addressCountryCode, that.addressCountryCode) &&
            Objects.equals(this.addressCountryLabel, that.addressCountryLabel) &&
            Objects.equals(this.b2gMoa, that.b2gMoa) &&
            Objects.equals(this.b2gMoaOnly, that.b2gMoaOnly) &&
            Objects.equals(this.b2gPaymentStatusManagement, that.b2gPaymentStatusManagement) &&
            Objects.equals(this.b2gLegalEngagementManagement, that.b2gLegalEngagementManagement) &&
            Objects.equals(this.b2gLegalOrServiceEngagementManagement, that.b2gLegalOrServiceEngagementManagement) &&
            Objects.equals(this.b2gServiceCodeManagement, that.b2gServiceCodeManagement) &&
            Objects.equals(this.diffusible, that.diffusible) &&
            Objects.equals(this.addressPostalCode, that.addressPostalCode) &&
            Objects.equals(this.pkRoutingCodeId, that.pkRoutingCodeId) &&
            Objects.equals(this.pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(this.fkSiretSirenId, that.fkSiretSirenId) &&
            Objects.equals(this.distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.instanceID,
            this.siret,
            this.status,
            this.establishmentType,
            this.denomination,
            this.addressLine1,
            this.addressLine2,
            this.addressLine3,
            this.addressCity,
            this.addressCountrySubdivision,
            this.addressCountryCode,
            this.addressCountryLabel,
            this.b2gMoa,
            this.b2gMoaOnly,
            this.b2gPaymentStatusManagement,
            this.b2gLegalEngagementManagement,
            this.b2gLegalOrServiceEngagementManagement,
            this.b2gServiceCodeManagement,
            this.diffusible,
            this.addressPostalCode,
            this.pkRoutingCodeId,
            this.pkAddressLineId,
            this.fkSiretSirenId,
            this.distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SiretCriteria{" +
            (this.instanceID != null ? "id=" + this.instanceID + ", " : "") +
            (this.siret != null ? "siret=" + this.siret + ", " : "") +
            (this.status != null ? "status=" + this.status + ", " : "") +
            (this.establishmentType != null ? "establishmentType=" + this.establishmentType + ", "
                : "") +
            (this.denomination != null ? "denomination=" + this.denomination + ", " : "") +
            (this.addressLine1 != null ? "addressLine1=" + this.addressLine1 + ", " : "") +
            (this.addressLine2 != null ? "addressLine2=" + this.addressLine2 + ", " : "") +
            (this.addressLine3 != null ? "addressLine3=" + this.addressLine3 + ", " : "") +
            (this.addressCity != null ? "addressCity=" + this.addressCity + ", " : "") +
            (this.addressCountrySubdivision != null ? "addressCountrySubdivision="
                + this.addressCountrySubdivision + ", " : "") +
            (this.addressCountryCode != null ? "addressCountryCode=" + this.addressCountryCode
                + ", " : "") +
            (this.addressCountryLabel != null ? "addressCountryLabel=" + this.addressCountryLabel
                + ", " : "")
            +
            (this.b2gMoa != null ? "b2gMoa=" + this.b2gMoa + ", " : "") +
            (this.b2gMoaOnly != null ? "b2gMoaOnly=" + this.b2gMoaOnly + ", " : "") +
            (this.b2gPaymentStatusManagement != null ? "b2gPaymentStatusManagement="
                + this.b2gPaymentStatusManagement + ", " : "") +
            (this.b2gLegalEngagementManagement != null ? "b2gLegalEngagementManagement="
                + this.b2gLegalEngagementManagement + ", " : "") +
            (this.b2gLegalOrServiceEngagementManagement != null ?
                "b2gLegalOrServiceEngagementManagement=" + this.b2gLegalOrServiceEngagementManagement
                    + ", " : "") +
            (this.b2gServiceCodeManagement != null ? "b2gServiceCodeManagement="
                + this.b2gServiceCodeManagement + ", " : "") +
            (this.diffusible != null ? "diffusible=" + this.diffusible + ", " : "") +
            (this.addressPostalCode != null ? "addressPostalCode=" + this.addressPostalCode + ", " : "") +
            (this.pkRoutingCodeId != null ? "pkRoutingCodeId=" + this.pkRoutingCodeId + ", " : "") +
            (this.pkAddressLineId != null ? "pkAddressLineId=" + this.pkAddressLineId + ", " : "") +
            (this.fkSiretSirenId != null ? "fkSiretSirenId=" + this.fkSiretSirenId + ", " : "") +
            (this.distinct != null ? "distinct=" + this.distinct + ", " : "") +
            "}";
    }
}
