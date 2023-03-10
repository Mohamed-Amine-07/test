package com.generix.service.dto;

import com.generix.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.domain.RecipientSiren} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSirenDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 73)
    private String identifiantLigneAdressage;

    @NotNull
    @Size(max = 9)
    private String sirenDestinataire;

    @NotNull
    @Size(max = 100)
    private String raisonSocialeDestinataire;

    @NotNull
    private TypeEntiteDestinataire typeEntiteDestinataire;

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
            "}";
    }
}
