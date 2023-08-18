package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.TypeEntity;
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

    /**
     * Class for filtering TypeEntity
     */
    public static class TypeEntityFilter extends Filter<TypeEntity> {

        public TypeEntityFilter() {}

        public TypeEntityFilter(TypeEntityFilter filter) {
            super(filter);
        }

        @Override
        public TypeEntityFilter copy() {
            return new TypeEntityFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter siretNum;

    private TypeEntityFilter principalEstablishment;

    private StringFilter label;

    private StringFilter addressLigne1;

    private StringFilter addressLigne2;

    private StringFilter addressLigne3;

    private StringFilter town;

    private IntegerFilter postalCode;

    private StringFilter country;

    private InstantFilter modificationDate;

    private LongFilter pkRoutingCodeId;

    private LongFilter pkAddressLineId;

    private LongFilter fkSiretSirenId;

    private Boolean distinct;

    public SiretCriteria() {}

    public SiretCriteria(SiretCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.siretNum = other.siretNum == null ? null : other.siretNum.copy();
        this.principalEstablishment = other.principalEstablishment == null ? null : other.principalEstablishment.copy();
        this.label = other.label == null ? null : other.label.copy();
        this.addressLigne1 = other.addressLigne1 == null ? null : other.addressLigne1.copy();
        this.addressLigne2 = other.addressLigne2 == null ? null : other.addressLigne2.copy();
        this.addressLigne3 = other.addressLigne3 == null ? null : other.addressLigne3.copy();
        this.town = other.town == null ? null : other.town.copy();
        this.postalCode = other.postalCode == null ? null : other.postalCode.copy();
        this.country = other.country == null ? null : other.country.copy();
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

    public TypeEntityFilter getPrincipalEstablishment() {
        return principalEstablishment;
    }

    public TypeEntityFilter principalEstablishment() {
        if (principalEstablishment == null) {
            principalEstablishment = new TypeEntityFilter();
        }
        return principalEstablishment;
    }

    public void setPrincipalEstablishment(TypeEntityFilter principalEstablishment) {
        this.principalEstablishment = principalEstablishment;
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

    public StringFilter getAddressLigne1() {
        return addressLigne1;
    }

    public StringFilter addressLigne1() {
        if (addressLigne1 == null) {
            addressLigne1 = new StringFilter();
        }
        return addressLigne1;
    }

    public void setAddressLigne1(StringFilter addressLigne1) {
        this.addressLigne1 = addressLigne1;
    }

    public StringFilter getAddressLigne2() {
        return addressLigne2;
    }

    public StringFilter addressLigne2() {
        if (addressLigne2 == null) {
            addressLigne2 = new StringFilter();
        }
        return addressLigne2;
    }

    public void setAddressLigne2(StringFilter addressLigne2) {
        this.addressLigne2 = addressLigne2;
    }

    public StringFilter getAddressLigne3() {
        return addressLigne3;
    }

    public StringFilter addressLigne3() {
        if (addressLigne3 == null) {
            addressLigne3 = new StringFilter();
        }
        return addressLigne3;
    }

    public void setAddressLigne3(StringFilter addressLigne3) {
        this.addressLigne3 = addressLigne3;
    }

    public StringFilter getTown() {
        return town;
    }

    public StringFilter town() {
        if (town == null) {
            town = new StringFilter();
        }
        return town;
    }

    public void setTown(StringFilter town) {
        this.town = town;
    }

    public IntegerFilter getPostalCode() {
        return postalCode;
    }

    public IntegerFilter postalCode() {
        if (postalCode == null) {
            postalCode = new IntegerFilter();
        }
        return postalCode;
    }

    public void setPostalCode(IntegerFilter postalCode) {
        this.postalCode = postalCode;
    }

    public StringFilter getCountry() {
        return country;
    }

    public StringFilter country() {
        if (country == null) {
            country = new StringFilter();
        }
        return country;
    }

    public void setCountry(StringFilter country) {
        this.country = country;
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
            Objects.equals(principalEstablishment, that.principalEstablishment) &&
            Objects.equals(label, that.label) &&
            Objects.equals(addressLigne1, that.addressLigne1) &&
            Objects.equals(addressLigne2, that.addressLigne2) &&
            Objects.equals(addressLigne3, that.addressLigne3) &&
            Objects.equals(town, that.town) &&
            Objects.equals(postalCode, that.postalCode) &&
            Objects.equals(country, that.country) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(pkRoutingCodeId, that.pkRoutingCodeId) &&
            Objects.equals(pkAddressLineId, that.pkAddressLineId) &&
            Objects.equals(fkSiretSirenId, that.fkSiretSirenId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            siretNum,
            principalEstablishment,
            label,
            addressLigne1,
            addressLigne2,
            addressLigne3,
            town,
            postalCode,
            country,
            modificationDate,
            pkRoutingCodeId,
            pkAddressLineId,
            fkSiretSirenId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SiretCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (siretNum != null ? "siretNum=" + siretNum + ", " : "") +
            (principalEstablishment != null ? "principalEstablishment=" + principalEstablishment + ", " : "") +
            (label != null ? "label=" + label + ", " : "") +
            (addressLigne1 != null ? "addressLigne1=" + addressLigne1 + ", " : "") +
            (addressLigne2 != null ? "addressLigne2=" + addressLigne2 + ", " : "") +
            (addressLigne3 != null ? "addressLigne3=" + addressLigne3 + ", " : "") +
            (town != null ? "town=" + town + ", " : "") +
            (postalCode != null ? "postalCode=" + postalCode + ", " : "") +
            (country != null ? "country=" + country + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (pkRoutingCodeId != null ? "pkRoutingCodeId=" + pkRoutingCodeId + ", " : "") +
            (pkAddressLineId != null ? "pkAddressLineId=" + pkAddressLineId + ", " : "") +
            (fkSiretSirenId != null ? "fkSiretSirenId=" + fkSiretSirenId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
