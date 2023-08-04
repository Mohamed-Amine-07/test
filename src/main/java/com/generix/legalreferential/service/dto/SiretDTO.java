package com.generix.legalreferential.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SiretDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String siretNum;

    private Instant modificationDate;

    private SirenDTO fkSiretSiren;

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

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public SirenDTO getFkSiretSiren() {
        return fkSiretSiren;
    }

    public void setFkSiretSiren(SirenDTO fkSiretSiren) {
        this.fkSiretSiren = fkSiretSiren;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SiretDTO)) {
            return false;
        }

        SiretDTO siretDTO = (SiretDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, siretDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SiretDTO{" +
            "id=" + getId() +
            ", siretNum='" + getSiretNum() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            ", fkSiretSiren=" + getFkSiretSiren() +
            "}";
    }
}
