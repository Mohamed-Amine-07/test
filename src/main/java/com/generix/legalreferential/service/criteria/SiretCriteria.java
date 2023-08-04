package com.generix.legalreferential.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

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
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SiretCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter siretNum;

    private InstantFilter modificationDate;

    private LongFilter pkRoutingCodeId;

    private LongFilter pkAddressLineId;

    private LongFilter fkSiretSirenId;

    private Boolean distinct;

    public SiretCriteria() {}

    public SiretCriteria(SiretCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.siretNum = other.siretNum == null ? null : other.siretNum.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.pkRoutingCodeId = other.pkRoutingCodeId == null ? null : other.pkRoutingCodeId.copy();
        this.pkAddressLineId = other.pkAddressLineId == null ? null : other.pkAddressLineId.copy();
        this.fkSiretSirenId = other.fkSiretSirenId == null ? null : other.fkSiretSirenId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SiretCriteria copy() {
        return new SiretCriteria(this);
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

    public StringFilter getSiretNum() {
        return siretNum;
    }

    public StringFilter siretNum() {
        if (siretNum == null) {
            siretNum = new StringFilter();
        }
        return siretNum;
    }

    public void setSiretNum(StringFilter siretNum) {
        this.siretNum = siretNum;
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

    public LongFilter getPkRoutingCodeId() {
        return pkRoutingCodeId;
    }

    public LongFilter pkRoutingCodeId() {
        if (pkRoutingCodeId == null) {
            pkRoutingCodeId = new LongFilter();
        }
        return pkRoutingCodeId;
    }

    public void setPkRoutingCodeId(LongFilter pkRoutingCodeId) {
        this.pkRoutingCodeId = pkRoutingCodeId;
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

    public LongFilter getFkSiretSirenId() {
        return fkSiretSirenId;
    }

    public LongFilter fkSiretSirenId() {
        if (fkSiretSirenId == null) {
            fkSiretSirenId = new LongFilter();
        }
        return fkSiretSirenId;
    }

    public void setFkSiretSirenId(LongFilter fkSiretSirenId) {
        this.fkSiretSirenId = fkSiretSirenId;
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
        final SiretCriteria that = (SiretCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(siretNum, that.siretNum) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(pkRoutingCodeId, that.pkRoutingCodeId) &&
            Objects.equals(pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(fkSiretSirenId, that.fkSiretSirenId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, siretNum, modificationDate, pkRoutingCodeId, pkAddressLineId, fkSiretSirenId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SiretCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (siretNum != null ? "siretNum=" + siretNum + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (pkRoutingCodeId != null ? "pkRoutingCodeId=" + pkRoutingCodeId + ", " : "") +
            (pkAddressLineId != null ? "pkAddressLineId=" + pkAddressLineId + ", " : "") +
            (fkSiretSirenId != null ? "fkSiretSirenId=" + fkSiretSirenId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
