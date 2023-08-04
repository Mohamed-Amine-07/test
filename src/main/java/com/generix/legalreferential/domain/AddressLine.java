package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.time.Instant;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AddressLine.
 */
@Entity
@Table(name = "address_line")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressLine implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "address_line_id", length = 50, nullable = false)
    private String addressLineId;

    @Size(max = 50)
    @Column(name = "invoicing_line_status", length = 50)
    private String invoicingLineStatus;

    @Column(name = "pdp_destination_flag")
    private Boolean pdpDestinationFlag;

    @Size(max = 50)
    @Column(name = "pdp_destination_identifier", length = 50)
    private String pdpDestinationIdentifier;

    @Size(max = 50)
    @Column(name = "pdp_label_designation", length = 50)
    private String pdpLabelDesignation;

    @Size(max = 50)
    @Column(name = "pdp_recipient_contact", length = 50)
    private String pdpRecipientContact;

    @Column(name = "date_of_use_start")
    private Instant dateOfUseStart;

    @Column(name = "date_of_use_end")
    private Instant dateOfUseEnd;

    @Size(max = 50)
    @Column(name = "pdp_status", length = 50)
    private String pdpStatus;

    @Column(name = "engagement_status")
    private Boolean engagementStatus;

    @Column(name = "service_status")
    private Boolean serviceStatus;

    @Column(name = "engagement_service_management")
    private Boolean engagementServiceManagement;

    @Enumerated(EnumType.STRING)
    @Column(name = "moa_status")
    private Statut moaStatus;

    @Column(name = "unique_moa_status")
    private Boolean uniqueMoaStatus;

    @Column(name = "payment_status_management")
    private Boolean paymentStatusManagement;

    @Column(name = "modification_date")
    private Instant modificationDate;

    @JsonIgnoreProperties(value = { "fkRoutingCodeAddressLine", "fkRoutingCodeSiret" }, allowSetters = true)
    @OneToOne
    @JoinColumn(unique = true)
    private RoutingCode pkRoutingCode;

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkSirets", "pkAddressLines" }, allowSetters = true)
    private Siren fkAddressLineSiren;

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkRoutingCodes", "pkAddressLines", "fkSiretSiren" }, allowSetters = true)
    private Siret fkAddressLineSiret;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AddressLine id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddressLineId() {
        return this.addressLineId;
    }

    public AddressLine addressLineId(String addressLineId) {
        this.setAddressLineId(addressLineId);
        return this;
    }

    public void setAddressLineId(String addressLineId) {
        this.addressLineId = addressLineId;
    }

    public String getInvoicingLineStatus() {
        return this.invoicingLineStatus;
    }

    public AddressLine invoicingLineStatus(String invoicingLineStatus) {
        this.setInvoicingLineStatus(invoicingLineStatus);
        return this;
    }

    public void setInvoicingLineStatus(String invoicingLineStatus) {
        this.invoicingLineStatus = invoicingLineStatus;
    }

    public Boolean getPdpDestinationFlag() {
        return this.pdpDestinationFlag;
    }

    public AddressLine pdpDestinationFlag(Boolean pdpDestinationFlag) {
        this.setPdpDestinationFlag(pdpDestinationFlag);
        return this;
    }

    public void setPdpDestinationFlag(Boolean pdpDestinationFlag) {
        this.pdpDestinationFlag = pdpDestinationFlag;
    }

    public String getPdpDestinationIdentifier() {
        return this.pdpDestinationIdentifier;
    }

    public AddressLine pdpDestinationIdentifier(String pdpDestinationIdentifier) {
        this.setPdpDestinationIdentifier(pdpDestinationIdentifier);
        return this;
    }

    public void setPdpDestinationIdentifier(String pdpDestinationIdentifier) {
        this.pdpDestinationIdentifier = pdpDestinationIdentifier;
    }

    public String getPdpLabelDesignation() {
        return this.pdpLabelDesignation;
    }

    public AddressLine pdpLabelDesignation(String pdpLabelDesignation) {
        this.setPdpLabelDesignation(pdpLabelDesignation);
        return this;
    }

    public void setPdpLabelDesignation(String pdpLabelDesignation) {
        this.pdpLabelDesignation = pdpLabelDesignation;
    }

    public String getPdpRecipientContact() {
        return this.pdpRecipientContact;
    }

    public AddressLine pdpRecipientContact(String pdpRecipientContact) {
        this.setPdpRecipientContact(pdpRecipientContact);
        return this;
    }

    public void setPdpRecipientContact(String pdpRecipientContact) {
        this.pdpRecipientContact = pdpRecipientContact;
    }

    public Instant getDateOfUseStart() {
        return this.dateOfUseStart;
    }

    public AddressLine dateOfUseStart(Instant dateOfUseStart) {
        this.setDateOfUseStart(dateOfUseStart);
        return this;
    }

    public void setDateOfUseStart(Instant dateOfUseStart) {
        this.dateOfUseStart = dateOfUseStart;
    }

    public Instant getDateOfUseEnd() {
        return this.dateOfUseEnd;
    }

    public AddressLine dateOfUseEnd(Instant dateOfUseEnd) {
        this.setDateOfUseEnd(dateOfUseEnd);
        return this;
    }

    public void setDateOfUseEnd(Instant dateOfUseEnd) {
        this.dateOfUseEnd = dateOfUseEnd;
    }

    public String getPdpStatus() {
        return this.pdpStatus;
    }

    public AddressLine pdpStatus(String pdpStatus) {
        this.setPdpStatus(pdpStatus);
        return this;
    }

    public void setPdpStatus(String pdpStatus) {
        this.pdpStatus = pdpStatus;
    }

    public Boolean getEngagementStatus() {
        return this.engagementStatus;
    }

    public AddressLine engagementStatus(Boolean engagementStatus) {
        this.setEngagementStatus(engagementStatus);
        return this;
    }

    public void setEngagementStatus(Boolean engagementStatus) {
        this.engagementStatus = engagementStatus;
    }

    public Boolean getServiceStatus() {
        return this.serviceStatus;
    }

    public AddressLine serviceStatus(Boolean serviceStatus) {
        this.setServiceStatus(serviceStatus);
        return this;
    }

    public void setServiceStatus(Boolean serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    public Boolean getEngagementServiceManagement() {
        return this.engagementServiceManagement;
    }

    public AddressLine engagementServiceManagement(Boolean engagementServiceManagement) {
        this.setEngagementServiceManagement(engagementServiceManagement);
        return this;
    }

    public void setEngagementServiceManagement(Boolean engagementServiceManagement) {
        this.engagementServiceManagement = engagementServiceManagement;
    }

    public Statut getMoaStatus() {
        return this.moaStatus;
    }

    public AddressLine moaStatus(Statut moaStatus) {
        this.setMoaStatus(moaStatus);
        return this;
    }

    public void setMoaStatus(Statut moaStatus) {
        this.moaStatus = moaStatus;
    }

    public Boolean getUniqueMoaStatus() {
        return this.uniqueMoaStatus;
    }

    public AddressLine uniqueMoaStatus(Boolean uniqueMoaStatus) {
        this.setUniqueMoaStatus(uniqueMoaStatus);
        return this;
    }

    public void setUniqueMoaStatus(Boolean uniqueMoaStatus) {
        this.uniqueMoaStatus = uniqueMoaStatus;
    }

    public Boolean getPaymentStatusManagement() {
        return this.paymentStatusManagement;
    }

    public AddressLine paymentStatusManagement(Boolean paymentStatusManagement) {
        this.setPaymentStatusManagement(paymentStatusManagement);
        return this;
    }

    public void setPaymentStatusManagement(Boolean paymentStatusManagement) {
        this.paymentStatusManagement = paymentStatusManagement;
    }

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public AddressLine modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public RoutingCode getPkRoutingCode() {
        return this.pkRoutingCode;
    }

    public void setPkRoutingCode(RoutingCode routingCode) {
        this.pkRoutingCode = routingCode;
    }

    public AddressLine pkRoutingCode(RoutingCode routingCode) {
        this.setPkRoutingCode(routingCode);
        return this;
    }

    public Siren getFkAddressLineSiren() {
        return this.fkAddressLineSiren;
    }

    public void setFkAddressLineSiren(Siren siren) {
        this.fkAddressLineSiren = siren;
    }

    public AddressLine fkAddressLineSiren(Siren siren) {
        this.setFkAddressLineSiren(siren);
        return this;
    }

    public Siret getFkAddressLineSiret() {
        return this.fkAddressLineSiret;
    }

    public void setFkAddressLineSiret(Siret siret) {
        this.fkAddressLineSiret = siret;
    }

    public AddressLine fkAddressLineSiret(Siret siret) {
        this.setFkAddressLineSiret(siret);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AddressLine)) {
            return false;
        }
        return id != null && id.equals(((AddressLine) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
  @Override
  public String toString() {
    return "AddressLine{" +
        "id=" + getId() +
        ", addressLineId='" + getAddressLineId() + "'" +
        ", invoicingLineStatus='" + getInvoicingLineStatus() + "'" +
        ", pdpDestinationFlag='" + getPdpDestinationFlag() + "'" +
        ", pdpDestinationIdentifier='" + getPdpDestinationIdentifier() + "'" +
        ", pdpLabelDesignation='" + getPdpLabelDesignation() + "'" +
        ", pdpRecipientContact='" + getPdpRecipientContact() + "'" +
        ", dateOfUseStart='" + getDateOfUseStart() + "'" +
        ", dateOfUseEnd='" + getDateOfUseEnd() + "'" +
        ", pdpStatus='" + getPdpStatus() + "'" +
        ", engagementStatus='" + getEngagementStatus() + "'" +
        ", serviceStatus='" + getServiceStatus() + "'" +
        ", engagementServiceManagement='" + getEngagementServiceManagement() + "'" +
        ", moaStatus='" + getMoaStatus() + "'" +
        ", uniqueMoaStatus='" + getUniqueMoaStatus() + "'" +
        ", paymentStatusManagement='" + getPaymentStatusManagement() + "'" +
        ", modificationDate='" + getModificationDate() + "'" +
        "}";
  }
}
