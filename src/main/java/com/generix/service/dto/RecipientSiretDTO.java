package com.generix.service.dto;

import com.generix.domain.enumeration.Type;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.domain.RecipientSiret} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSiretDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 14)
    private String siretDestinataire;

    private Type type;

    private RecipientSirenDTO recipientSiren;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiretDestinataire() {
        return siretDestinataire;
    }

    public void setSiretDestinataire(String siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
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
            ", siretDestinataire='" + getSiretDestinataire() + "'" +
            ", type='" + getType() + "'" +
            ", recipientSiren=" + getRecipientSiren() +
            "}";
    }
}
