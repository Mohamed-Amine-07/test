package com.generix.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A RecipientRoutingCode.
 */
@Entity
@Table(name = "recipient_routing_code")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecipientRoutingCode implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Size(max = 50)
    @Column(name = "code_routage_destinataire", length = 50)
    private String codeRoutageDestinataire;

    @Size(max = 100)
    @Column(name = "libelle_code_routage_destinataire", length = 100)
    private String libelleCodeRoutageDestinataire;

    @Size(max = 10)
    @Column(name = "type_code_routage_destinataire", length = 10)
    private String typeCodeRoutageDestinataire;

    @JsonIgnoreProperties(value = { "recipientRoutingCode", "recipientSirenDetails", "recipientSiretDetails" }, allowSetters = true)
    @OneToOne(mappedBy = "recipientRoutingCode")
    private ReferenceDetails referenceDetails;

    @ManyToOne
    @JsonIgnoreProperties(value = { "recipientRoutingCodes", "referenceDetails", "recipientSiren" }, allowSetters = true)
    private RecipientSiret recipientSiret;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RecipientRoutingCode id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeRoutageDestinataire() {
        return this.codeRoutageDestinataire;
    }

    public RecipientRoutingCode codeRoutageDestinataire(String codeRoutageDestinataire) {
        this.setCodeRoutageDestinataire(codeRoutageDestinataire);
        return this;
    }

    public void setCodeRoutageDestinataire(String codeRoutageDestinataire) {
        this.codeRoutageDestinataire = codeRoutageDestinataire;
    }

    public String getLibelleCodeRoutageDestinataire() {
        return this.libelleCodeRoutageDestinataire;
    }

    public RecipientRoutingCode libelleCodeRoutageDestinataire(String libelleCodeRoutageDestinataire) {
        this.setLibelleCodeRoutageDestinataire(libelleCodeRoutageDestinataire);
        return this;
    }

    public void setLibelleCodeRoutageDestinataire(String libelleCodeRoutageDestinataire) {
        this.libelleCodeRoutageDestinataire = libelleCodeRoutageDestinataire;
    }

    public String getTypeCodeRoutageDestinataire() {
        return this.typeCodeRoutageDestinataire;
    }

    public RecipientRoutingCode typeCodeRoutageDestinataire(String typeCodeRoutageDestinataire) {
        this.setTypeCodeRoutageDestinataire(typeCodeRoutageDestinataire);
        return this;
    }

    public void setTypeCodeRoutageDestinataire(String typeCodeRoutageDestinataire) {
        this.typeCodeRoutageDestinataire = typeCodeRoutageDestinataire;
    }

    public ReferenceDetails getReferenceDetails() {
        return this.referenceDetails;
    }

    public void setReferenceDetails(ReferenceDetails referenceDetails) {
        if (this.referenceDetails != null) {
            this.referenceDetails.setRecipientRoutingCode(null);
        }
        if (referenceDetails != null) {
            referenceDetails.setRecipientRoutingCode(this);
        }
        this.referenceDetails = referenceDetails;
    }

    public RecipientRoutingCode referenceDetails(ReferenceDetails referenceDetails) {
        this.setReferenceDetails(referenceDetails);
        return this;
    }

    public RecipientSiret getRecipientSiret() {
        return this.recipientSiret;
    }

    public void setRecipientSiret(RecipientSiret recipientSiret) {
        this.recipientSiret = recipientSiret;
    }

    public RecipientRoutingCode recipientSiret(RecipientSiret recipientSiret) {
        this.setRecipientSiret(recipientSiret);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecipientRoutingCode)) {
            return false;
        }
        return id != null && id.equals(((RecipientRoutingCode) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecipientRoutingCode{" +
            "id=" + getId() +
            ", codeRoutageDestinataire='" + getCodeRoutageDestinataire() + "'" +
            ", libelleCodeRoutageDestinataire='" + getLibelleCodeRoutageDestinataire() + "'" +
            ", typeCodeRoutageDestinataire='" + getTypeCodeRoutageDestinataire() + "'" +
            "}";
    }
}
