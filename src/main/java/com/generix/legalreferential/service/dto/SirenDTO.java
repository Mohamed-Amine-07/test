package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siren} entity.
 */
public class SirenDTO implements Serializable {

    private static final long serialVersionUID = -8894308011177074723L;
    private Long instanceID;

    @NotNull
    @Size(max = 9)
    private String siren;

    @NotNull
    @Size(max = 100)
    private String companyName;

    @NotNull
    private TypeEntiteDestinataire entityType;

    @NotNull
    private Statut status;

    public Long getInstanceID() {
        return this.instanceID;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getSiren() {
        return this.siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public TypeEntiteDestinataire getEntityType() {
        return this.entityType;
    }

    public void setEntityType(TypeEntiteDestinataire entityType) {
        this.entityType = entityType;
    }

    public Statut getStatus() {
        return this.status;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SirenDTO)) {
            return false;
        }

        SirenDTO sirenDTO = (SirenDTO) o;
        if (this.instanceID == null) {
            return false;
        }
        return Objects.equals(this.instanceID, sirenDTO.instanceID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.instanceID);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SirenDTO{" +
            "id=" + getInstanceID() +
            ", siren='" + getSiren() + "'" +
            ", companyName='" + getCompanyName() + "'" +
            ", entityType='" + getEntityType() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
