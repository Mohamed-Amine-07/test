package com.generix.legalreferential.service.dto.custom;

import com.generix.legalreferential.domain.enumeration.TypeEntity;
import java.io.Serializable;
import java.util.Objects;

public class SiretInformation implements Serializable {

    private static final long serialVersionUID = 528194664111462482L;
    private Long id;

    private String siretNum;
    private TypeEntity principalEstablishment;

    private String label;

    public SiretInformation() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiretNum() {
        return siretNum;
    }

    public void setSiretNum(String siretNum) {
        this.siretNum = siretNum;
    }

    public TypeEntity getPrincipalEstablishment() {
        return principalEstablishment;
    }

    public void setPrincipalEstablishment(TypeEntity principalEstablishment) {
        this.principalEstablishment = principalEstablishment;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SiretInformation siret = (SiretInformation) o;
        return Objects.equals(id, siret.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return (
            "Siret{" +
            "id=" +
            id +
            ", siretNum='" +
            siretNum +
            '\'' +
            ", principalEstablishment=" +
            principalEstablishment +
            ", label='" +
            label +
            '\'' +
            '}'
        );
    }
}
