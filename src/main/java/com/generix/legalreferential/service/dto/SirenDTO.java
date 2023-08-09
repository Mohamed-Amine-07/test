package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siren} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SirenDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 9)
    private String sirenNum;

    @NotNull
    @Size(max = 100)
    private String companyName;

    @NotNull
    private TypeEntiteDestinataire entityType;

    @NotNull
    private Instant modificationDate;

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

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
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
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, sirenDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SirenDTO{" +
            "id=" + getId() +
            ", sirenNum='" + getSirenNum() + "'" +
            ", companyName='" + getCompanyName() + "'" +
            ", entityType='" + getEntityType() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
