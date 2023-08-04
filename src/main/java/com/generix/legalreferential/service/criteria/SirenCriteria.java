package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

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
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SirenCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TypeEntiteDestinataire
     */
    public static class TypeEntiteDestinataireFilter extends Filter<TypeEntiteDestinataire> {

        public TypeEntiteDestinataireFilter() {}

        public TypeEntiteDestinataireFilter(TypeEntiteDestinataireFilter filter) {
            super(filter);
        }

        @Override
        public TypeEntiteDestinataireFilter copy() {
            return new TypeEntiteDestinataireFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter sirenNum;

    private StringFilter companyName;

    private TypeEntiteDestinataireFilter entityType;

    private InstantFilter modificationDate;

    private LongFilter pkSiretId;

    private LongFilter pkAddressLineId;

    private Boolean distinct;

    public SirenCriteria() {}

    public SirenCriteria(SirenCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.sirenNum = other.sirenNum == null ? null : other.sirenNum.copy();
        this.companyName = other.companyName == null ? null : other.companyName.copy();
        this.entityType = other.entityType == null ? null : other.entityType.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.pkSiretId = other.pkSiretId == null ? null : other.pkSiretId.copy();
        this.pkAddressLineId = other.pkAddressLineId == null ? null : other.pkAddressLineId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SirenCriteria copy() {
        return new SirenCriteria(this);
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

    public StringFilter getSirenNum() {
        return sirenNum;
    }

    public StringFilter sirenNum() {
        if (sirenNum == null) {
            sirenNum = new StringFilter();
        }
        return sirenNum;
    }

    public void setSirenNum(StringFilter sirenNum) {
        this.sirenNum = sirenNum;
    }

    public StringFilter getCompanyName() {
        return companyName;
    }

    public StringFilter companyName() {
        if (companyName == null) {
            companyName = new StringFilter();
        }
        return companyName;
    }

    public void setCompanyName(StringFilter companyName) {
        this.companyName = companyName;
    }

    public TypeEntiteDestinataireFilter getEntityType() {
        return entityType;
    }

    public TypeEntiteDestinataireFilter entityType() {
        if (entityType == null) {
            entityType = new TypeEntiteDestinataireFilter();
        }
        return entityType;
    }

    public void setEntityType(TypeEntiteDestinataireFilter entityType) {
        this.entityType = entityType;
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

    public LongFilter getPkSiretId() {
        return pkSiretId;
    }

    public LongFilter pkSiretId() {
        if (pkSiretId == null) {
            pkSiretId = new LongFilter();
        }
        return pkSiretId;
    }

    public void setPkSiretId(LongFilter pkSiretId) {
        this.pkSiretId = pkSiretId;
    }

    public LongFilter getPkAddressLineId() {
        return pkAddressLineId;
    }

    public LongFilter pkAddressLineId() {
        if (pkAddressLineId == null) {
            pkAddressLineId = new LongFilter();
        }
        return pkAddressLineId;
    }

    public void setPkAddressLineId(LongFilter pkAddressLineId) {
        this.pkAddressLineId = pkAddressLineId;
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
        final SirenCriteria that = (SirenCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(sirenNum, that.sirenNum) &&
            Objects.equals(companyName, that.companyName) &&
            Objects.equals(entityType, that.entityType) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(pkSiretId, that.pkSiretId) &&
            Objects.equals(pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sirenNum, companyName, entityType, modificationDate, pkSiretId, pkAddressLineId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SirenCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (sirenNum != null ? "sirenNum=" + sirenNum + ", " : "") +
            (companyName != null ? "companyName=" + companyName + ", " : "") +
            (entityType != null ? "entityType=" + entityType + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (pkSiretId != null ? "pkSiretId=" + pkSiretId + ", " : "") +
            (pkAddressLineId != null ? "pkAddressLineId=" + pkAddressLineId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
