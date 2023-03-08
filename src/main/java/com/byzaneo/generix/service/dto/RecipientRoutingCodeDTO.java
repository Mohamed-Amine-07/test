package com.byzaneo.generix.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.byzaneo.generix.domain.RecipientRoutingCode} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientRoutingCodeDTO implements Serializable {

    private Long id;

    @Size(max = 50)
    private String codeRoutageDestinataire;

    @Size(max = 100)
    private String libelleCodeRoutageDestinataire;

    @Size(max = 10)
    private String typeCodeRoutageDestinataire;

    private Instant modificationDate;

    private RecipientSiretDTO recipientSiret;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeRoutageDestinataire() {
        return codeRoutageDestinataire;
    }

    public void setCodeRoutageDestinataire(String codeRoutageDestinataire) {
        this.codeRoutageDestinataire = codeRoutageDestinataire;
    }

    public String getLibelleCodeRoutageDestinataire() {
        return libelleCodeRoutageDestinataire;
    }

    public void setLibelleCodeRoutageDestinataire(String libelleCodeRoutageDestinataire) {
        this.libelleCodeRoutageDestinataire = libelleCodeRoutageDestinataire;
    }

    public String getTypeCodeRoutageDestinataire() {
        return typeCodeRoutageDestinataire;
    }

    public void setTypeCodeRoutageDestinataire(String typeCodeRoutageDestinataire) {
        this.typeCodeRoutageDestinataire = typeCodeRoutageDestinataire;
    }

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public RecipientSiretDTO getRecipientSiret() {
        return recipientSiret;
    }

    public void setRecipientSiret(RecipientSiretDTO recipientSiret) {
        this.recipientSiret = recipientSiret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecipientRoutingCodeDTO)) {
            return false;
        }

        RecipientRoutingCodeDTO recipientRoutingCodeDTO = (RecipientRoutingCodeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, recipientRoutingCodeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientRoutingCodeDTO{" +
            "id=" + getId() +
            ", codeRoutageDestinataire='" + getCodeRoutageDestinataire() + "'" +
            ", libelleCodeRoutageDestinataire='" + getLibelleCodeRoutageDestinataire() + "'" +
            ", typeCodeRoutageDestinataire='" + getTypeCodeRoutageDestinataire() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            ", recipientSiret=" + getRecipientSiret() +
            "}";
    }
}
