package com.byzaneo.generix.service.dto;

import com.byzaneo.generix.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.byzaneo.generix.domain.RecipientSiren} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSirenDTO implements Serializable {

    private Long id;

    @Size(max = 73)
    private String identifiantLigneAdressage;

    @Size(max = 9)
    private String sirenDestinataire;

    @Size(max = 100)
    private String raisonSocialeDestinataire;

    private TypeEntiteDestinataire typeEntiteDestinataire;

    private Instant modificationDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdentifiantLigneAdressage() {
        return identifiantLigneAdressage;
    }

    public void setIdentifiantLigneAdressage(String identifiantLigneAdressage) {
        this.identifiantLigneAdressage = identifiantLigneAdressage;
    }

    public String getSirenDestinataire() {
        return sirenDestinataire;
    }

    public void setSirenDestinataire(String sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    public String getRaisonSocialeDestinataire() {
        return raisonSocialeDestinataire;
    }

    public void setRaisonSocialeDestinataire(String raisonSocialeDestinataire) {
        this.raisonSocialeDestinataire = raisonSocialeDestinataire;
    }

    public TypeEntiteDestinataire getTypeEntiteDestinataire() {
        return typeEntiteDestinataire;
    }

    public void setTypeEntiteDestinataire(TypeEntiteDestinataire typeEntiteDestinataire) {
        this.typeEntiteDestinataire = typeEntiteDestinataire;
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
        if (!(o instanceof RecipientSirenDTO)) {
            return false;
        }

        RecipientSirenDTO recipientSirenDTO = (RecipientSirenDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, recipientSirenDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSirenDTO{" +
            "id=" + getId() +
            ", identifiantLigneAdressage='" + getIdentifiantLigneAdressage() + "'" +
            ", sirenDestinataire='" + getSirenDestinataire() + "'" +
            ", raisonSocialeDestinataire='" + getRaisonSocialeDestinataire() + "'" +
            ", typeEntiteDestinataire='" + getTypeEntiteDestinataire() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
