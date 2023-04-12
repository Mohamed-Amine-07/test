package com.generix.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.domain.enumeration.Type;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A RecipientSiret.
 */
@Entity
@Table(name = "recipient_siret")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientSiret implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 14)
    @Column(name = "siret_destinataire", length = 14, nullable = false)
    private String siretDestinataire;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private Type type;

    @OneToMany(mappedBy = "recipientSiret")
    @JsonIgnoreProperties(value = { "referenceDetails", "recipientSiret" }, allowSetters = true)
    private Set<RecipientRoutingCode> recipientRoutingCodes = new HashSet<>();

    @OneToMany(mappedBy = "recipientSiretDetails")
    @JsonIgnoreProperties(value = { "recipientRoutingCode", "recipientSirenDetails", "recipientSiretDetails" }, allowSetters = true)
    private Set<ReferenceDetails> referenceDetails = new HashSet<>();

    @ManyToOne
    @JsonIgnoreProperties(value = { "recipientSirets", "referenceDetails" }, allowSetters = true)
    private RecipientSiren recipientSiren;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RecipientSiret id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiretDestinataire() {
        return this.siretDestinataire;
    }

    public RecipientSiret siretDestinataire(String siretDestinataire) {
        this.setSiretDestinataire(siretDestinataire);
        return this;
    }

    public void setSiretDestinataire(String siretDestinataire) {
        this.siretDestinataire = siretDestinataire;
    }

    public Type getType() {
        return this.type;
    }

    public RecipientSiret type(Type type) {
        this.setType(type);
        return this;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Set<RecipientRoutingCode> getRecipientRoutingCodes() {
        return this.recipientRoutingCodes;
    }

    public void setRecipientRoutingCodes(Set<RecipientRoutingCode> recipientRoutingCodes) {
        if (this.recipientRoutingCodes != null) {
            this.recipientRoutingCodes.forEach(i -> i.setRecipientSiret(null));
        }
        if (recipientRoutingCodes != null) {
            recipientRoutingCodes.forEach(i -> i.setRecipientSiret(this));
        }
        this.recipientRoutingCodes = recipientRoutingCodes;
    }

    public RecipientSiret recipientRoutingCodes(Set<RecipientRoutingCode> recipientRoutingCodes) {
        this.setRecipientRoutingCodes(recipientRoutingCodes);
        return this;
    }

    public RecipientSiret addRecipientRoutingCode(RecipientRoutingCode recipientRoutingCode) {
        this.recipientRoutingCodes.add(recipientRoutingCode);
        recipientRoutingCode.setRecipientSiret(this);
        return this;
    }

    public RecipientSiret removeRecipientRoutingCode(RecipientRoutingCode recipientRoutingCode) {
        this.recipientRoutingCodes.remove(recipientRoutingCode);
        recipientRoutingCode.setRecipientSiret(null);
        return this;
    }

    public Set<ReferenceDetails> getReferenceDetails() {
        return this.referenceDetails;
    }

    public void setReferenceDetails(Set<ReferenceDetails> referenceDetails) {
        if (this.referenceDetails != null) {
            this.referenceDetails.forEach(i -> i.setRecipientSiretDetails(null));
        }
        if (referenceDetails != null) {
            referenceDetails.forEach(i -> i.setRecipientSiretDetails(this));
        }
        this.referenceDetails = referenceDetails;
    }

    public RecipientSiret referenceDetails(Set<ReferenceDetails> referenceDetails) {
        this.setReferenceDetails(referenceDetails);
        return this;
    }

    public RecipientSiret addReferenceDetails(ReferenceDetails referenceDetails) {
        this.referenceDetails.add(referenceDetails);
        referenceDetails.setRecipientSiretDetails(this);
        return this;
    }

    public RecipientSiret removeReferenceDetails(ReferenceDetails referenceDetails) {
        this.referenceDetails.remove(referenceDetails);
        referenceDetails.setRecipientSiretDetails(null);
        return this;
    }

    public RecipientSiren getRecipientSiren() {
        return this.recipientSiren;
    }

    public void setRecipientSiren(RecipientSiren recipientSiren) {
        this.recipientSiren = recipientSiren;
    }

    public RecipientSiret recipientSiren(RecipientSiren recipientSiren) {
        this.setRecipientSiren(recipientSiren);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecipientSiret)) {
            return false;
        }
        return id != null && id.equals(((RecipientSiret) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientSiret{" +
            "id=" + getId() +
            ", siretDestinataire='" + getSiretDestinataire() + "'" +
            ", type='" + getType() + "'" +
            "}";
    }
}
