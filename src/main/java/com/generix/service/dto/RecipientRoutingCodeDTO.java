package com.generix.service.dto;

import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.domain.RecipientRoutingCode} entity.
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

    private RecipientSiretDTO recipientSiret;

    private ReferenceDetailsDTO referenceDetails;

    public ReferenceDetailsDTO getReferenceDetails() {
        return referenceDetails;
    }

    public void setReferenceDetails(ReferenceDetailsDTO referenceDetails) {
        this.referenceDetails = referenceDetails;
    }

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
            ", recipientSiret=" + getRecipientSiret() +
            "}";
    }
}
