package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.StringFilter;

@ParameterObject
public class CustomAddressLineCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        public StatutFilter() {}

        public StatutFilter(CustomAddressLineCriteria.StatutFilter filter) {
            super(filter);
        }

        @Override
        public CustomAddressLineCriteria.StatutFilter copy() {
            return new CustomAddressLineCriteria.StatutFilter(this);
        }
    }

    private static final long serialVersionUID = 6793751235918668726L;

    private StringFilter addressLineCode;

    private StringFilter sirenNum;

    private StringFilter siretNum;

    private StringFilter companyName;

    private StringFilter routingCode;

    private Boolean distinct;

    public CustomAddressLineCriteria(CustomAddressLineCriteria other) {
        if (other != null) {
            this.addressLineCode = other.addressLineCode == null ? null : other.addressLineCode.copy();
            this.sirenNum = other.sirenNum == null ? null : other.sirenNum.copy();
            this.siretNum = other.siretNum == null ? null : other.siretNum.copy();
            this.companyName = other.companyName == null ? null : other.companyName.copy();
            this.distinct = other.distinct;
        }
    }

    @Override
    public CustomAddressLineCriteria copy() {
        return new CustomAddressLineCriteria(this);
    }

    public StringFilter getAddressLineCode() {
        return addressLineCode;
    }

    public StringFilter addressLineCode() {
        if (addressLineCode == null) {
            addressLineCode = new StringFilter();
        }
        return addressLineCode;
    }

    public void setAddressLineCode(StringFilter addressLineCode) {
        this.addressLineCode = addressLineCode;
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

    public StringFilter getRoutingCode() {
        return routingCode;
    }

    public void setRoutingCode(StringFilter routingCode) {
        this.routingCode = routingCode;
    }

    public StringFilter routingCode() {
        if (routingCode == null) {
            routingCode = new StringFilter();
        }
        return routingCode;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isEmpty() {
        if (
            this.addressLineCode == null &&
            this.companyName == null &&
            this.sirenNum == null &&
            this.siretNum == null &&
            this.routingCode == null
        ) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CustomAddressLineCriteria that = (CustomAddressLineCriteria) o;
        return (
            Objects.equals(addressLineCode, that.addressLineCode) &&
            Objects.equals(sirenNum, that.sirenNum) &&
            Objects.equals(siretNum, that.siretNum) &&
            Objects.equals(companyName, that.companyName) &&
            Objects.equals(routingCode, that.routingCode) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(addressLineCode, sirenNum, siretNum, companyName, routingCode, distinct);
    }
}
