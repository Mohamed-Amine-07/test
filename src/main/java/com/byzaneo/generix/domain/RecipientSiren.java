package com.byzaneo.generix.domain;

import com.byzaneo.generix.domain.enumeration.TypeEntiteDestinataire;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A RecipientSiren.
 */
@Entity
@Table(name = "recipient_siren")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSiren implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Size(max = 73)
    @Column(name = "identifiant_ligne_adressage", length = 73)
    private String identifiantLigneAdressage;

    @Size(max = 9)
    @Column(name = "siren_destinataire", length = 9)
    private String sirenDestinataire;

    @Size(max = 100)
    @Column(name = "raison_sociale_destinataire", length = 100)
    private String raisonSocialeDestinataire;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_entite_destinataire")
    private TypeEntiteDestinataire typeEntiteDestinataire;

    @Column(name = "modification_date")
    private Instant modificationDate;

    @OneToMany(mappedBy = "recipientSiren")
    @JsonIgnoreProperties(value = { "recipientRoutingCodes", "recipientSiren" }, allowSetters = true)
    private Set<RecipientSiret> recipientSirets = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RecipientSiren id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdentifiantLigneAdressage() {
        return this.identifiantLigneAdressage;
    }

    public RecipientSiren identifiantLigneAdressage(String identifiantLigneAdressage) {
        this.setIdentifiantLigneAdressage(identifiantLigneAdressage);
        return this;
    }

    public void setIdentifiantLigneAdressage(String identifiantLigneAdressage) {
        this.identifiantLigneAdressage = identifiantLigneAdressage;
    }

    public String getSirenDestinataire() {
        return this.sirenDestinataire;
    }

    public RecipientSiren sirenDestinataire(String sirenDestinataire) {
        this.setSirenDestinataire(sirenDestinataire);
        return this;
    }

    public void setSirenDestinataire(String sirenDestinataire) {
        this.sirenDestinataire = sirenDestinataire;
    }

    public String getRaisonSocialeDestinataire() {
        return this.raisonSocialeDestinataire;
    }

    public RecipientSiren raisonSocialeDestinataire(String raisonSocialeDestinataire) {
        this.setRaisonSocialeDestinataire(raisonSocialeDestinataire);
        return this;
    }

    public void setRaisonSocialeDestinataire(String raisonSocialeDestinataire) {
        this.raisonSocialeDestinataire = raisonSocialeDestinataire;
    }

    public TypeEntiteDestinataire getTypeEntiteDestinataire() {
        return this.typeEntiteDestinataire;
    }

    public RecipientSiren typeEntiteDestinataire(TypeEntiteDestinataire typeEntiteDestinataire) {
        this.setTypeEntiteDestinataire(typeEntiteDestinataire);
        return this;
    }

    public void setTypeEntiteDestinataire(TypeEntiteDestinataire typeEntiteDestinataire) {
        this.typeEntiteDestinataire = typeEntiteDestinataire;
    }

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public RecipientSiren modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public Set<RecipientSiret> getRecipientSirets() {
        return this.recipientSirets;
    }

    public void setRecipientSirets(Set<RecipientSiret> recipientSirets) {
        if (this.recipientSirets != null) {
            this.recipientSirets.forEach(i -> i.setRecipientSiren(null));
        }
        if (recipientSirets != null) {
            recipientSirets.forEach(i -> i.setRecipientSiren(this));
        }
        this.recipientSirets = recipientSirets;
    }

    public RecipientSiren recipientSirets(Set<RecipientSiret> recipientSirets) {
        this.setRecipientSirets(recipientSirets);
        return this;
    }

    public RecipientSiren addRecipientSiret(RecipientSiret recipientSiret) {
        this.recipientSirets.add(recipientSiret);
        recipientSiret.setRecipientSiren(this);
        return this;
    }

    public RecipientSiren removeRecipientSiret(RecipientSiret recipientSiret) {
        this.recipientSirets.remove(recipientSiret);
        recipientSiret.setRecipientSiren(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecipientSiren)) {
            return false;
        }
        return id != null && id.equals(((RecipientSiren) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSiren{" +
            "id=" + getId() +
            ", identifiantLigneAdressage='" + getIdentifiantLigneAdressage() + "'" +
            ", sirenDestinataire='" + getSirenDestinataire() + "'" +
            ", raisonSocialeDestinataire='" + getRaisonSocialeDestinataire() + "'" +
            ", typeEntiteDestinataire='" + getTypeEntiteDestinataire() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
