package com.byzaneo.generix.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.byzaneo.generix.domain.RecipientSiret} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSiretDTO implements Serializable {

    private Long id;

    private Instant modificationDate;

    private RecipientSirenDTO recipientSiren;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public RecipientSirenDTO getRecipientSiren() {
        return recipientSiren;
    }

    public void setRecipientSiren(RecipientSirenDTO recipientSiren) {
        this.recipientSiren = recipientSiren;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecipientSiretDTO)) {
            return false;
        }

        RecipientSiretDTO recipientSiretDTO = (RecipientSiretDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, recipientSiretDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSiretDTO{" +
            "id=" + getId() +
            ", modificationDate='" + getModificationDate() + "'" +
            ", recipientSiren=" + getRecipientSiren() +
            "}";
    }
}
