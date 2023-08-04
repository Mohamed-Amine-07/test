package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.AddressLine} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressLineDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String addressLineId;

    @Size(max = 50)
    private String invoicingLineStatus;

    private Boolean pdpDestinationFlag;

    @Size(max = 50)
    private String pdpDestinationIdentifier;

    @Size(max = 50)
    private String pdpLabelDesignation;

    @Size(max = 50)
    private String pdpRecipientContact;

    private Instant dateOfUseStart;

    private Instant dateOfUseEnd;

    @Size(max = 50)
    private String pdpStatus;

    private Boolean engagementStatus;

    private Boolean serviceStatus;

    private Boolean engagementServiceManagement;

    private Statut moaStatus;

    private Boolean uniqueMoaStatus;

    private Boolean paymentStatusManagement;

    private Instant modificationDate;

    private RoutingCodeDTO pkRoutingCode;

    private SirenDTO fkAddressLineSiren;

    private SiretDTO fkAddressLineSiret;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddressLineId() {
        return addressLineId;
    }

    public void setAddressLineId(String addressLineId) {
        this.addressLineId = addressLineId;
    }

    public String getInvoicingLineStatus() {
        return invoicingLineStatus;
    }

    public void setInvoicingLineStatus(String invoicingLineStatus) {
        this.invoicingLineStatus = invoicingLineStatus;
    }

    public Boolean getPdpDestinationFlag() {
        return pdpDestinationFlag;
    }

    public void setPdpDestinationFlag(Boolean pdpDestinationFlag) {
        this.pdpDestinationFlag = pdpDestinationFlag;
    }

    public String getPdpDestinationIdentifier() {
        return pdpDestinationIdentifier;
    }

    public void setPdpDestinationIdentifier(String pdpDestinationIdentifier) {
        this.pdpDestinationIdentifier = pdpDestinationIdentifier;
    }

    public String getPdpLabelDesignation() {
        return pdpLabelDesignation;
    }

    public void setPdpLabelDesignation(String pdpLabelDesignation) {
        this.pdpLabelDesignation = pdpLabelDesignation;
    }

    public String getPdpRecipientContact() {
        return pdpRecipientContact;
    }

    public void setPdpRecipientContact(String pdpRecipientContact) {
        this.pdpRecipientContact = pdpRecipientContact;
    }

    public Instant getDateOfUseStart() {
        return dateOfUseStart;
    }

    public void setDateOfUseStart(Instant dateOfUseStart) {
        this.dateOfUseStart = dateOfUseStart;
    }

    public Instant getDateOfUseEnd() {
        return dateOfUseEnd;
    }

    public void setDateOfUseEnd(Instant dateOfUseEnd) {
        this.dateOfUseEnd = dateOfUseEnd;
    }

    public String getPdpStatus() {
        return pdpStatus;
    }

    public void setPdpStatus(String pdpStatus) {
        this.pdpStatus = pdpStatus;
    }

    public Boolean getEngagementStatus() {
        return engagementStatus;
    }

    public void setEngagementStatus(Boolean engagementStatus) {
        this.engagementStatus = engagementStatus;
    }

    public Boolean getServiceStatus() {
        return serviceStatus;
    }

    public void setServiceStatus(Boolean serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    public Boolean getEngagementServiceManagement() {
        return engagementServiceManagement;
    }

    public void setEngagementServiceManagement(Boolean engagementServiceManagement) {
        this.engagementServiceManagement = engagementServiceManagement;
    }

    public Statut getMoaStatus() {
        return moaStatus;
    }

    public void setMoaStatus(Statut moaStatus) {
        this.moaStatus = moaStatus;
    }

    public Boolean getUniqueMoaStatus() {
        return uniqueMoaStatus;
    }

    public void setUniqueMoaStatus(Boolean uniqueMoaStatus) {
        this.uniqueMoaStatus = uniqueMoaStatus;
    }

    public Boolean getPaymentStatusManagement() {
        return paymentStatusManagement;
    }

    public void setPaymentStatusManagement(Boolean paymentStatusManagement) {
        this.paymentStatusManagement = paymentStatusManagement;
    }

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public RoutingCodeDTO getPkRoutingCode() {
        return pkRoutingCode;
    }

    public void setPkRoutingCode(RoutingCodeDTO pkRoutingCode) {
        this.pkRoutingCode = pkRoutingCode;
    }

    public SirenDTO getFkAddressLineSiren() {
        return fkAddressLineSiren;
    }

    public void setFkAddressLineSiren(SirenDTO fkAddressLineSiren) {
        this.fkAddressLineSiren = fkAddressLineSiren;
    }

    public SiretDTO getFkAddressLineSiret() {
        return fkAddressLineSiret;
    }

    public void setFkAddressLineSiret(SiretDTO fkAddressLineSiret) {
        this.fkAddressLineSiret = fkAddressLineSiret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AddressLineDTO)) {
            return false;
        }

        AddressLineDTO addressLineDTO = (AddressLineDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, addressLineDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressLineDTO{" +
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
            ", pkRoutingCode=" + getPkRoutingCode() +
            ", fkAddressLineSiren=" + getFkAddressLineSiren() +
            ", fkAddressLineSiret=" + getFkAddressLineSiret() +
            "}";
    }
}
