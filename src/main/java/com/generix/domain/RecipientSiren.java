package com.generix.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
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

    @NotNull
    @Size(max = 73)
    @Column(name = "identifiant_ligne_adressage", length = 73, nullable = false)
    private String identifiantLigneAdressage;

    @NotNull
    @Size(max = 9)
    @Column(name = "siren_destinataire", length = 9, nullable = false)
    private String sirenDestinataire;

    @NotNull
    @Size(max = 100)
    @Column(name = "raison_sociale_destinataire", length = 100, nullable = false)
    private String raisonSocialeDestinataire;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type_entite_destinataire", nullable = false)
    private TypeEntiteDestinataire typeEntiteDestinataire;

    @OneToMany(mappedBy = "recipientSiren")
    @JsonIgnoreProperties(value = { "recipientRoutingCodes", "referenceDetails", "recipientSiren" }, allowSetters = true)
    private Set<RecipientSiret> recipientSirets = new HashSet<>();

    @OneToMany(mappedBy = "recipientSirenDetails")
    @JsonIgnoreProperties(value = { "recipientRoutingCode", "recipientSirenDetails", "recipientSiretDetails" }, allowSetters = true)
    private Set<ReferenceDetails> referenceDetails = new HashSet<>();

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

    public Set<ReferenceDetails> getReferenceDetails() {
        return this.referenceDetails;
    }

    public void setReferenceDetails(Set<ReferenceDetails> referenceDetails) {
        if (this.referenceDetails != null) {
            this.referenceDetails.forEach(i -> i.setRecipientSirenDetails(null));
        }
        if (referenceDetails != null) {
            referenceDetails.forEach(i -> i.setRecipientSirenDetails(this));
        }
        this.referenceDetails = referenceDetails;
    }

    public RecipientSiren referenceDetails(Set<ReferenceDetails> referenceDetails) {
        this.setReferenceDetails(referenceDetails);
        return this;
    }

    public RecipientSiren addReferenceDetails(ReferenceDetails referenceDetails) {
        this.referenceDetails.add(referenceDetails);
        referenceDetails.setRecipientSirenDetails(this);
        return this;
    }

    public RecipientSiren removeReferenceDetails(ReferenceDetails referenceDetails) {
        this.referenceDetails.remove(referenceDetails);
        referenceDetails.setRecipientSirenDetails(null);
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
            "}";
    }
}
