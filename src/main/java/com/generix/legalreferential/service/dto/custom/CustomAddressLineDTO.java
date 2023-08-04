package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.Size;

public class CustomAddressLineDTO implements Serializable {

    private static final long serialVersionUID = -172731405642752288L;

    @Size(max = 50)
    private String addressLineId;

    @Size(max = 50)
    private String sirenNum;

    @Size(max = 50)
    private String siretNum;

    @Size(max = 50)
    private String companyName;

    public CustomAddressLineDTO() {}

    public String getAddressLineId() {
        return addressLineId;
    }

    public void setAddressLineId(String addressLineId) {
        this.addressLineId = addressLineId;
    }

    public String getSirenNum() {
        return sirenNum;
    }

    public void setSirenNum(String sirenNum) {
        this.sirenNum = sirenNum;
    }

    public String getSiretNum() {
        return siretNum;
    }

    public void setSiretNum(String siretNum) {
        this.siretNum = siretNum;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomAddressLineDTO that = (CustomAddressLineDTO) o;
        return (
            Objects.equals(addressLineId, that.addressLineId) &&
            Objects.equals(sirenNum, that.sirenNum) &&
            Objects.equals(siretNum, that.siretNum) &&
            Objects.equals(companyName, that.companyName)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(addressLineId, sirenNum, siretNum, companyName);
    }

    @Override
    public String toString() {
        return (
            "CustomAddressLineDTO{" +
            "addressLineId='" +
            addressLineId +
            '\'' +
            ", sirenNum='" +
            sirenNum +
            '\'' +
            ", siretNum='" +
            siretNum +
            '\'' +
            ", companyName='" +
            companyName +
            '\'' +
            '}'
        );
    }
}
