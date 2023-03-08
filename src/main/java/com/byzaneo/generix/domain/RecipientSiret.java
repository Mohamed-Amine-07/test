package com.byzaneo.generix.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;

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

    @Column(name = "modification_date")
    private Instant modificationDate;

    @OneToMany(mappedBy = "recipientSiret")
    @JsonIgnoreProperties(value = { "recipientSiret" }, allowSetters = true)
    private Set<RecipientRoutingCode> recipientRoutingCodes = new HashSet<>();

    @ManyToOne
    @JsonIgnoreProperties(value = { "recipientSirets" }, allowSetters = true)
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

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public RecipientSiret modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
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
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
