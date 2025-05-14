package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.Siren} entity. This class is used
 * in {@link com.generix.legalreferential.web.rest.SirenResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /sirens?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
public class SirenCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TypeEntiteDestinataire
     */
    public static class TypeEntiteDestinataireFilter extends Filter<TypeEntiteDestinataire> {

        private static final long serialVersionUID = -3735253698015117010L;

        public TypeEntiteDestinataireFilter() {}

        public TypeEntiteDestinataireFilter(TypeEntiteDestinataireFilter filter) {
            super(filter);
        }

        @Override
        public TypeEntiteDestinataireFilter copy() {
            return new TypeEntiteDestinataireFilter(this);
        }
    }

    /**
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        private static final long serialVersionUID = -7093003180517157250L;

        public StatutFilter() {}

        public StatutFilter(StatutFilter filter) {
            super(filter);
        }

        @Override
        public StatutFilter copy() {
            return new StatutFilter(this);
        }
    }

    private static final long serialVersionUID = -6814579247237296508L;

    private LongFilter instanceID;

    private StringFilter siren;

    private StringFilter companyName;

    private TypeEntiteDestinataireFilter entityType;

    private StatutFilter status;

    private LongFilter pkSiretId;

    private LongFilter pkAddressLineId;

    private Boolean distinct;

    public SirenCriteria() {}

    public SirenCriteria(SirenCriteria other) {
        this.instanceID = other.instanceID == null ? null : other.instanceID.copy();
        this.siren = other.siren == null ? null : other.siren.copy();
        this.companyName = other.companyName == null ? null : other.companyName.copy();
        this.entityType = other.entityType == null ? null : other.entityType.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.pkSiretId = other.pkSiretId == null ? null : other.pkSiretId.copy();
        this.pkAddressLineId = other.pkAddressLineId == null ? null : other.pkAddressLineId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SirenCriteria copy() {
        return new SirenCriteria(this);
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

    public StringFilter getSiren() {
        return this.siren;
    }

    public StringFilter siren() {
        if (this.siren == null) {
            this.siren = new StringFilter();
        }
        return this.siren;
    }

    public void setSiren(StringFilter siren) {
        this.siren = siren;
    }

    public StringFilter getCompanyName() {
        return this.companyName;
    }

    public StringFilter companyName() {
        if (this.companyName == null) {
            this.companyName = new StringFilter();
        }
        return this.companyName;
    }

    public void setCompanyName(StringFilter companyName) {
        this.companyName = companyName;
    }

    public TypeEntiteDestinataireFilter getEntityType() {
        return this.entityType;
    }

    public TypeEntiteDestinataireFilter entityType() {
        if (this.entityType == null) {
            this.entityType = new TypeEntiteDestinataireFilter();
        }
        return this.entityType;
    }

    public void setEntityType(TypeEntiteDestinataireFilter entityType) {
        this.entityType = entityType;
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

    public LongFilter getPkSiretId() {
        return this.pkSiretId;
    }

    public LongFilter pkSiretId() {
        if (this.pkSiretId == null) {
            this.pkSiretId = new LongFilter();
        }
        return this.pkSiretId;
    }

    public void setPkSiretId(LongFilter pkSiretId) {
        this.pkSiretId = pkSiretId;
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
        final SirenCriteria that = (SirenCriteria) o;
        return (
            Objects.equals(this.instanceID, that.instanceID) &&
            Objects.equals(this.siren, that.siren) &&
            Objects.equals(this.companyName, that.companyName) &&
            Objects.equals(this.entityType, that.entityType) &&
            Objects.equals(this.status, that.status) &&
            Objects.equals(this.pkSiretId, that.pkSiretId) &&
            Objects.equals(this.pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(this.distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.instanceID,
            this.siren,
            this.companyName,
            this.entityType,
            this.status,
            this.pkSiretId,
            this.pkAddressLineId,
            this.distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SirenCriteria{" +
            (this.instanceID != null ? "id=" + this.instanceID + ", " : "") +
            (this.siren != null ? "siren=" + this.siren + ", " : "") +
            (this.companyName != null ? "companyName=" + this.companyName + ", " : "") +
            (this.entityType != null ? "entityType=" + this.entityType + ", " : "") +
            (this.status != null ? "status=" + this.status + ", " : "") +
            (this.pkSiretId != null ? "pkSiretId=" + this.pkSiretId + ", " : "") +
            (this.pkAddressLineId != null ? "pkAddressLineId=" + this.pkAddressLineId + ", " : "") +
            (this.distinct != null ? "distinct=" + this.distinct + ", " : "") +
            "}";
    }
}
