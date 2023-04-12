package com.generix.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.domain.enumeration.FlagDestinationPdp;
import com.generix.domain.enumeration.Statut;
import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A ReferenceDetails.
 */
@Entity
@Table(name = "reference_details")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReferenceDetails implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 7)
    @Column(name = "statut_ligne_facturation", length = 7, nullable = false)
    private String statutLigneFacturation;

    @Enumerated(EnumType.STRING)
    @Column(name = "flag_destination_pdp")
    private FlagDestinationPdp flagDestinationPdp;

    @Size(max = 30)
    @Column(name = "identifiant_destinataire_pdp", length = 30)
    private String identifiantDestinatairePdp;

    @Size(max = 100)
    @Column(name = "designation_libelle_pdp", length = 100)
    private String designationLibellePdp;

    @Size(max = 100)
    @Column(name = "contact_destinataire_pdp", length = 100)
    private String contactDestinatairePdp;

    @Column(name = "date_debut_utilisation")
    private Instant dateDebutUtilisation;

    @Column(name = "date_fin_utilisation")
    private Instant dateFinUtilisation;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_pdp")
    private Statut statutPdp;

    @Column(name = "statut_engagement")
    private Boolean statutEngagement;

    @Column(name = "statut_service")
    private Boolean statutService;

    @Column(name = "gestion_engagement_service")
    private Boolean gestionEngagementService;

    @Column(name = "statut_moa")
    private Boolean statutMoa;

    @Column(name = "statut_moa_unique")
    private Boolean statutMoaUnique;

    @Column(name = "getsion_statut_mise_paiement")
    private Boolean getsionStatutMisePaiement;

    @Column(name = "modification_date")
    private Instant modificationDate;

    @JsonIgnoreProperties(value = { "referenceDetails", "recipientSiret" }, allowSetters = true)
    @OneToOne
    @JoinColumn(unique = true)
    private RecipientRoutingCode recipientRoutingCode;

    @ManyToOne
    @JsonIgnoreProperties(value = { "recipientSirets", "referenceDetails" }, allowSetters = true)
    private RecipientSiren recipientSirenDetails;

    @ManyToOne
    @JsonIgnoreProperties(value = { "recipientRoutingCodes", "referenceDetails", "recipientSiren" }, allowSetters = true)
    private RecipientSiret recipientSiretDetails;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ReferenceDetails id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatutLigneFacturation() {
        return this.statutLigneFacturation;
    }

    public ReferenceDetails statutLigneFacturation(String statutLigneFacturation) {
        this.setStatutLigneFacturation(statutLigneFacturation);
        return this;
    }

    public void setStatutLigneFacturation(String statutLigneFacturation) {
        this.statutLigneFacturation = statutLigneFacturation;
    }

    public FlagDestinationPdp getFlagDestinationPdp() {
        return this.flagDestinationPdp;
    }

    public ReferenceDetails flagDestinationPdp(FlagDestinationPdp flagDestinationPdp) {
        this.setFlagDestinationPdp(flagDestinationPdp);
        return this;
    }

    public void setFlagDestinationPdp(FlagDestinationPdp flagDestinationPdp) {
        this.flagDestinationPdp = flagDestinationPdp;
    }

    public String getIdentifiantDestinatairePdp() {
        return this.identifiantDestinatairePdp;
    }

    public ReferenceDetails identifiantDestinatairePdp(String identifiantDestinatairePdp) {
        this.setIdentifiantDestinatairePdp(identifiantDestinatairePdp);
        return this;
    }

    public void setIdentifiantDestinatairePdp(String identifiantDestinatairePdp) {
        this.identifiantDestinatairePdp = identifiantDestinatairePdp;
    }

    public String getDesignationLibellePdp() {
        return this.designationLibellePdp;
    }

    public ReferenceDetails designationLibellePdp(String designationLibellePdp) {
        this.setDesignationLibellePdp(designationLibellePdp);
        return this;
    }

    public void setDesignationLibellePdp(String designationLibellePdp) {
        this.designationLibellePdp = designationLibellePdp;
    }

    public String getContactDestinatairePdp() {
        return this.contactDestinatairePdp;
    }

    public ReferenceDetails contactDestinatairePdp(String contactDestinatairePdp) {
        this.setContactDestinatairePdp(contactDestinatairePdp);
        return this;
    }

    public void setContactDestinatairePdp(String contactDestinatairePdp) {
        this.contactDestinatairePdp = contactDestinatairePdp;
    }

    public Instant getDateDebutUtilisation() {
        return this.dateDebutUtilisation;
    }

    public ReferenceDetails dateDebutUtilisation(Instant dateDebutUtilisation) {
        this.setDateDebutUtilisation(dateDebutUtilisation);
        return this;
    }

    public void setDateDebutUtilisation(Instant dateDebutUtilisation) {
        this.dateDebutUtilisation = dateDebutUtilisation;
    }

    public Instant getDateFinUtilisation() {
        return this.dateFinUtilisation;
    }

    public ReferenceDetails dateFinUtilisation(Instant dateFinUtilisation) {
        this.setDateFinUtilisation(dateFinUtilisation);
        return this;
    }

    public void setDateFinUtilisation(Instant dateFinUtilisation) {
        this.dateFinUtilisation = dateFinUtilisation;
    }

    public Statut getStatutPdp() {
        return this.statutPdp;
    }

    public ReferenceDetails statutPdp(Statut statutPdp) {
        this.setStatutPdp(statutPdp);
        return this;
    }

    public void setStatutPdp(Statut statutPdp) {
        this.statutPdp = statutPdp;
    }

    public Boolean getStatutEngagement() {
        return this.statutEngagement;
    }

    public ReferenceDetails statutEngagement(Boolean statutEngagement) {
        this.setStatutEngagement(statutEngagement);
        return this;
    }

    public void setStatutEngagement(Boolean statutEngagement) {
        this.statutEngagement = statutEngagement;
    }

    public Boolean getStatutService() {
        return this.statutService;
    }

    public ReferenceDetails statutService(Boolean statutService) {
        this.setStatutService(statutService);
        return this;
    }

    public void setStatutService(Boolean statutService) {
        this.statutService = statutService;
    }

    public Boolean getGestionEngagementService() {
        return this.gestionEngagementService;
    }

    public ReferenceDetails gestionEngagementService(Boolean gestionEngagementService) {
        this.setGestionEngagementService(gestionEngagementService);
        return this;
    }

    public void setGestionEngagementService(Boolean gestionEngagementService) {
        this.gestionEngagementService = gestionEngagementService;
    }

    public Boolean getStatutMoa() {
        return this.statutMoa;
    }

    public ReferenceDetails statutMoa(Boolean statutMoa) {
        this.setStatutMoa(statutMoa);
        return this;
    }

    public void setStatutMoa(Boolean statutMoa) {
        this.statutMoa = statutMoa;
    }

    public Boolean getStatutMoaUnique() {
        return this.statutMoaUnique;
    }

    public ReferenceDetails statutMoaUnique(Boolean statutMoaUnique) {
        this.setStatutMoaUnique(statutMoaUnique);
        return this;
    }

    public void setStatutMoaUnique(Boolean statutMoaUnique) {
        this.statutMoaUnique = statutMoaUnique;
    }

    public Boolean getGetsionStatutMisePaiement() {
        return this.getsionStatutMisePaiement;
    }

    public ReferenceDetails getsionStatutMisePaiement(Boolean getsionStatutMisePaiement) {
        this.setGetsionStatutMisePaiement(getsionStatutMisePaiement);
        return this;
    }

    public void setGetsionStatutMisePaiement(Boolean getsionStatutMisePaiement) {
        this.getsionStatutMisePaiement = getsionStatutMisePaiement;
    }

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public ReferenceDetails modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public RecipientRoutingCode getRecipientRoutingCode() {
        return this.recipientRoutingCode;
    }

    public void setRecipientRoutingCode(RecipientRoutingCode recipientRoutingCode) {
        this.recipientRoutingCode = recipientRoutingCode;
    }

    public ReferenceDetails recipientRoutingCode(RecipientRoutingCode recipientRoutingCode) {
        this.setRecipientRoutingCode(recipientRoutingCode);
        return this;
    }

    public RecipientSiren getRecipientSirenDetails() {
        return this.recipientSirenDetails;
    }

    public void setRecipientSirenDetails(RecipientSiren recipientSiren) {
        this.recipientSirenDetails = recipientSiren;
    }

    public ReferenceDetails recipientSirenDetails(RecipientSiren recipientSiren) {
        this.setRecipientSirenDetails(recipientSiren);
        return this;
    }

    public RecipientSiret getRecipientSiretDetails() {
        return this.recipientSiretDetails;
    }

    public void setRecipientSiretDetails(RecipientSiret recipientSiret) {
        this.recipientSiretDetails = recipientSiret;
    }

    public ReferenceDetails recipientSiretDetails(RecipientSiret recipientSiret) {
        this.setRecipientSiretDetails(recipientSiret);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReferenceDetails)) {
            return false;
        }
        return id != null && id.equals(((ReferenceDetails) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReferenceDetails{" +
            "id=" + getId() +
            ", statutLigneFacturation='" + getStatutLigneFacturation() + "'" +
            ", flagDestinationPdp='" + getFlagDestinationPdp() + "'" +
            ", identifiantDestinatairePdp='" + getIdentifiantDestinatairePdp() + "'" +
            ", designationLibellePdp='" + getDesignationLibellePdp() + "'" +
            ", contactDestinatairePdp='" + getContactDestinatairePdp() + "'" +
            ", dateDebutUtilisation='" + getDateDebutUtilisation() + "'" +
            ", dateFinUtilisation='" + getDateFinUtilisation() + "'" +
            ", statutPdp='" + getStatutPdp() + "'" +
            ", statutEngagement='" + getStatutEngagement() + "'" +
            ", statutService='" + getStatutService() + "'" +
            ", gestionEngagementService='" + getGestionEngagementService() + "'" +
            ", statutMoa='" + getStatutMoa() + "'" +
            ", statutMoaUnique='" + getStatutMoaUnique() + "'" +
            ", getsionStatutMisePaiement='" + getGetsionStatutMisePaiement() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
