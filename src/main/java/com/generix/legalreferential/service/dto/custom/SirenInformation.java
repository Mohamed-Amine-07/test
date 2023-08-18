package com.generix.legalreferential.service.dto.custom;

import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;

public class SirenInformation implements Serializable {

    private static final long serialVersionUID = 6055553141808292001L;
    private Long id;

    private String sirenNum;

    private String companyName;

    private TypeEntiteDestinataire entityType;

    public SirenInformation() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSirenNum() {
        return sirenNum;
    }

    public void setSirenNum(String sirenNum) {
        this.sirenNum = sirenNum;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public TypeEntiteDestinataire getEntityType() {
        return entityType;
    }

    public void setEntityType(TypeEntiteDestinataire entityType) {
        this.entityType = entityType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SirenInformation siren = (SirenInformation) o;
        return Objects.equals(id, siren.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return (
            "Siren{" +
            "id=" +
            id +
            ", sirenNum='" +
            sirenNum +
            '\'' +
            ", companyName='" +
            companyName +
            '\'' +
            ", entityType=" +
            entityType +
            '}'
        );
    }
}
