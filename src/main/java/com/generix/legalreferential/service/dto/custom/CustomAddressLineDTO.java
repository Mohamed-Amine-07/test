package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.Size;

public class CustomAddressLineDTO implements Serializable {

    private static final long serialVersionUID = -172731405642752288L;

    @Size(max = 50)
    private String addressLineCode;

    @Size(max = 50)
    private String sirenNum;

    @Size(max = 50)
    private String siretNum;

    @Size(max = 50)
    private String companyName;

    public CustomAddressLineDTO() {}

    public String getAddressLineCode() {
        return addressLineCode;
    }

    public void setAddressLineCode(String addressLineCode) {
        this.addressLineCode = addressLineCode;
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
            Objects.equals(addressLineCode, that.addressLineCode) &&
            Objects.equals(sirenNum, that.sirenNum) &&
            Objects.equals(siretNum, that.siretNum) &&
            Objects.equals(companyName, that.companyName)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(addressLineCode, sirenNum, siretNum, companyName);
    }

    @Override
    public String toString() {
        return (
            "CustomAddressLineDTO{" +
            "addressLineCode='" +
            addressLineCode +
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
