package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.AddressLine} entity. This class is used
 * in {@link com.generix.legalreferential.web.rest.AddressLineResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /address-lines?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressLineCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        public StatutFilter() {}

        public StatutFilter(StatutFilter filter) {
            super(filter);
        }

        @Override
        public StatutFilter copy() {
            return new StatutFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter addressLineId;

    private StringFilter invoicingLineStatus;

    private BooleanFilter pdpDestinationFlag;

    private StringFilter pdpDestinationIdentifier;

    private StringFilter pdpLabelDesignation;

    private StringFilter pdpRecipientContact;

    private InstantFilter dateOfUseStart;

    private InstantFilter dateOfUseEnd;

    private StringFilter pdpStatus;

    private BooleanFilter engagementStatus;

    private BooleanFilter serviceStatus;

    private BooleanFilter engagementServiceManagement;

    private StatutFilter moaStatus;

    private BooleanFilter uniqueMoaStatus;

    private BooleanFilter paymentStatusManagement;

    private InstantFilter modificationDate;

    private LongFilter pkRoutingCodeId;

    private LongFilter fkAddressLineSirenId;

    private LongFilter fkAddressLineSiretId;

    private Boolean distinct;

    public AddressLineCriteria() {}

    public AddressLineCriteria(AddressLineCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.addressLineId = other.addressLineId == null ? null : other.addressLineId.copy();
        this.invoicingLineStatus = other.invoicingLineStatus == null ? null : other.invoicingLineStatus.copy();
        this.pdpDestinationFlag = other.pdpDestinationFlag == null ? null : other.pdpDestinationFlag.copy();
        this.pdpDestinationIdentifier = other.pdpDestinationIdentifier == null ? null : other.pdpDestinationIdentifier.copy();
        this.pdpLabelDesignation = other.pdpLabelDesignation == null ? null : other.pdpLabelDesignation.copy();
        this.pdpRecipientContact = other.pdpRecipientContact == null ? null : other.pdpRecipientContact.copy();
        this.dateOfUseStart = other.dateOfUseStart == null ? null : other.dateOfUseStart.copy();
        this.dateOfUseEnd = other.dateOfUseEnd == null ? null : other.dateOfUseEnd.copy();
        this.pdpStatus = other.pdpStatus == null ? null : other.pdpStatus.copy();
        this.engagementStatus = other.engagementStatus == null ? null : other.engagementStatus.copy();
        this.serviceStatus = other.serviceStatus == null ? null : other.serviceStatus.copy();
        this.engagementServiceManagement = other.engagementServiceManagement == null ? null : other.engagementServiceManagement.copy();
        this.moaStatus = other.moaStatus == null ? null : other.moaStatus.copy();
        this.uniqueMoaStatus = other.uniqueMoaStatus == null ? null : other.uniqueMoaStatus.copy();
        this.paymentStatusManagement = other.paymentStatusManagement == null ? null : other.paymentStatusManagement.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.pkRoutingCodeId = other.pkRoutingCodeId == null ? null : other.pkRoutingCodeId.copy();
        this.fkAddressLineSirenId = other.fkAddressLineSirenId == null ? null : other.fkAddressLineSirenId.copy();
        this.fkAddressLineSiretId = other.fkAddressLineSiretId == null ? null : other.fkAddressLineSiretId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AddressLineCriteria copy() {
        return new AddressLineCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getAddressLineId() {
        return addressLineId;
    }

    public StringFilter addressLineId() {
        if (addressLineId == null) {
            addressLineId = new StringFilter();
        }
        return addressLineId;
    }

    public void setAddressLineId(StringFilter addressLineId) {
        this.addressLineId = addressLineId;
    }

    public StringFilter getInvoicingLineStatus() {
        return invoicingLineStatus;
    }

    public StringFilter invoicingLineStatus() {
        if (invoicingLineStatus == null) {
            invoicingLineStatus = new StringFilter();
        }
        return invoicingLineStatus;
    }

    public void setInvoicingLineStatus(StringFilter invoicingLineStatus) {
        this.invoicingLineStatus = invoicingLineStatus;
    }

    public BooleanFilter getPdpDestinationFlag() {
        return pdpDestinationFlag;
    }

    public BooleanFilter pdpDestinationFlag() {
        if (pdpDestinationFlag == null) {
            pdpDestinationFlag = new BooleanFilter();
        }
        return pdpDestinationFlag;
    }

    public void setPdpDestinationFlag(BooleanFilter pdpDestinationFlag) {
        this.pdpDestinationFlag = pdpDestinationFlag;
    }

    public StringFilter getPdpDestinationIdentifier() {
        return pdpDestinationIdentifier;
    }

    public StringFilter pdpDestinationIdentifier() {
        if (pdpDestinationIdentifier == null) {
            pdpDestinationIdentifier = new StringFilter();
        }
        return pdpDestinationIdentifier;
    }

    public void setPdpDestinationIdentifier(StringFilter pdpDestinationIdentifier) {
        this.pdpDestinationIdentifier = pdpDestinationIdentifier;
    }

    public StringFilter getPdpLabelDesignation() {
        return pdpLabelDesignation;
    }

    public StringFilter pdpLabelDesignation() {
        if (pdpLabelDesignation == null) {
            pdpLabelDesignation = new StringFilter();
        }
        return pdpLabelDesignation;
    }

    public void setPdpLabelDesignation(StringFilter pdpLabelDesignation) {
        this.pdpLabelDesignation = pdpLabelDesignation;
    }

    public StringFilter getPdpRecipientContact() {
        return pdpRecipientContact;
    }

    public StringFilter pdpRecipientContact() {
        if (pdpRecipientContact == null) {
            pdpRecipientContact = new StringFilter();
        }
        return pdpRecipientContact;
    }

    public void setPdpRecipientContact(StringFilter pdpRecipientContact) {
        this.pdpRecipientContact = pdpRecipientContact;
    }

    public InstantFilter getDateOfUseStart() {
        return dateOfUseStart;
    }

    public InstantFilter dateOfUseStart() {
        if (dateOfUseStart == null) {
            dateOfUseStart = new InstantFilter();
        }
        return dateOfUseStart;
    }

    public void setDateOfUseStart(InstantFilter dateOfUseStart) {
        this.dateOfUseStart = dateOfUseStart;
    }

    public InstantFilter getDateOfUseEnd() {
        return dateOfUseEnd;
    }

    public InstantFilter dateOfUseEnd() {
        if (dateOfUseEnd == null) {
            dateOfUseEnd = new InstantFilter();
        }
        return dateOfUseEnd;
    }

    public void setDateOfUseEnd(InstantFilter dateOfUseEnd) {
        this.dateOfUseEnd = dateOfUseEnd;
    }

    public StringFilter getPdpStatus() {
        return pdpStatus;
    }

    public StringFilter pdpStatus() {
        if (pdpStatus == null) {
            pdpStatus = new StringFilter();
        }
        return pdpStatus;
    }

    public void setPdpStatus(StringFilter pdpStatus) {
        this.pdpStatus = pdpStatus;
    }

    public BooleanFilter getEngagementStatus() {
        return engagementStatus;
    }

    public BooleanFilter engagementStatus() {
        if (engagementStatus == null) {
            engagementStatus = new BooleanFilter();
        }
        return engagementStatus;
    }

    public void setEngagementStatus(BooleanFilter engagementStatus) {
        this.engagementStatus = engagementStatus;
    }

    public BooleanFilter getServiceStatus() {
        return serviceStatus;
    }

    public BooleanFilter serviceStatus() {
        if (serviceStatus == null) {
            serviceStatus = new BooleanFilter();
        }
        return serviceStatus;
    }

    public void setServiceStatus(BooleanFilter serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    public BooleanFilter getEngagementServiceManagement() {
        return engagementServiceManagement;
    }

    public BooleanFilter engagementServiceManagement() {
        if (engagementServiceManagement == null) {
            engagementServiceManagement = new BooleanFilter();
        }
        return engagementServiceManagement;
    }

    public void setEngagementServiceManagement(BooleanFilter engagementServiceManagement) {
        this.engagementServiceManagement = engagementServiceManagement;
    }

    public StatutFilter getMoaStatus() {
        return moaStatus;
    }

    public StatutFilter moaStatus() {
        if (moaStatus == null) {
            moaStatus = new StatutFilter();
        }
        return moaStatus;
    }

    public void setMoaStatus(StatutFilter moaStatus) {
        this.moaStatus = moaStatus;
    }

    public BooleanFilter getUniqueMoaStatus() {
        return uniqueMoaStatus;
    }

    public BooleanFilter uniqueMoaStatus() {
        if (uniqueMoaStatus == null) {
            uniqueMoaStatus = new BooleanFilter();
        }
        return uniqueMoaStatus;
    }

    public void setUniqueMoaStatus(BooleanFilter uniqueMoaStatus) {
        this.uniqueMoaStatus = uniqueMoaStatus;
    }

    public BooleanFilter getPaymentStatusManagement() {
        return paymentStatusManagement;
    }

    public BooleanFilter paymentStatusManagement() {
        if (paymentStatusManagement == null) {
            paymentStatusManagement = new BooleanFilter();
        }
        return paymentStatusManagement;
    }

    public void setPaymentStatusManagement(BooleanFilter paymentStatusManagement) {
        this.paymentStatusManagement = paymentStatusManagement;
    }

    public InstantFilter getModificationDate() {
        return modificationDate;
    }

    public InstantFilter modificationDate() {
        if (modificationDate == null) {
            modificationDate = new InstantFilter();
        }
        return modificationDate;
    }

    public void setModificationDate(InstantFilter modificationDate) {
        this.modificationDate = modificationDate;
    }

    public LongFilter getPkRoutingCodeId() {
        return pkRoutingCodeId;
    }

    public LongFilter pkRoutingCodeId() {
        if (pkRoutingCodeId == null) {
            pkRoutingCodeId = new LongFilter();
        }
        return pkRoutingCodeId;
    }

    public void setPkRoutingCodeId(LongFilter pkRoutingCodeId) {
        this.pkRoutingCodeId = pkRoutingCodeId;
    }

    public LongFilter getFkAddressLineSirenId() {
        return fkAddressLineSirenId;
    }

    public LongFilter fkAddressLineSirenId() {
        if (fkAddressLineSirenId == null) {
            fkAddressLineSirenId = new LongFilter();
        }
        return fkAddressLineSirenId;
    }

    public void setFkAddressLineSirenId(LongFilter fkAddressLineSirenId) {
        this.fkAddressLineSirenId = fkAddressLineSirenId;
    }

    public LongFilter getFkAddressLineSiretId() {
        return fkAddressLineSiretId;
    }

    public LongFilter fkAddressLineSiretId() {
        if (fkAddressLineSiretId == null) {
            fkAddressLineSiretId = new LongFilter();
        }
        return fkAddressLineSiretId;
    }

    public void setFkAddressLineSiretId(LongFilter fkAddressLineSiretId) {
        this.fkAddressLineSiretId = fkAddressLineSiretId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final AddressLineCriteria that = (AddressLineCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(addressLineId, that.addressLineId) &&
            Objects.equals(invoicingLineStatus, that.invoicingLineStatus) &&
            Objects.equals(pdpDestinationFlag, that.pdpDestinationFlag) &&
            Objects.equals(pdpDestinationIdentifier, that.pdpDestinationIdentifier) &&
            Objects.equals(pdpLabelDesignation, that.pdpLabelDesignation) &&
            Objects.equals(pdpRecipientContact, that.pdpRecipientContact) &&
            Objects.equals(dateOfUseStart, that.dateOfUseStart) &&
            Objects.equals(dateOfUseEnd, that.dateOfUseEnd) &&
            Objects.equals(pdpStatus, that.pdpStatus) &&
            Objects.equals(engagementStatus, that.engagementStatus) &&
            Objects.equals(serviceStatus, that.serviceStatus) &&
            Objects.equals(engagementServiceManagement, that.engagementServiceManagement) &&
            Objects.equals(moaStatus, that.moaStatus) &&
            Objects.equals(uniqueMoaStatus, that.uniqueMoaStatus) &&
            Objects.equals(paymentStatusManagement, that.paymentStatusManagement) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(pkRoutingCodeId, that.pkRoutingCodeId) &&
            Objects.equals(fkAddressLineSirenId, that.fkAddressLineSirenId) &&
            Objects.equals(fkAddressLineSiretId, that.fkAddressLineSiretId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            addressLineId,
            invoicingLineStatus,
            pdpDestinationFlag,
            pdpDestinationIdentifier,
            pdpLabelDesignation,
            pdpRecipientContact,
            dateOfUseStart,
            dateOfUseEnd,
            pdpStatus,
            engagementStatus,
            serviceStatus,
            engagementServiceManagement,
            moaStatus,
            uniqueMoaStatus,
            paymentStatusManagement,
            modificationDate,
            pkRoutingCodeId,
            fkAddressLineSirenId,
            fkAddressLineSiretId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressLineCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (addressLineId != null ? "addressLineId=" + addressLineId + ", " : "") +
            (invoicingLineStatus != null ? "invoicingLineStatus=" + invoicingLineStatus + ", " : "") +
            (pdpDestinationFlag != null ? "pdpDestinationFlag=" + pdpDestinationFlag + ", " : "") +
            (pdpDestinationIdentifier != null ? "pdpDestinationIdentifier=" + pdpDestinationIdentifier + ", " : "") +
            (pdpLabelDesignation != null ? "pdpLabelDesignation=" + pdpLabelDesignation + ", " : "") +
            (pdpRecipientContact != null ? "pdpRecipientContact=" + pdpRecipientContact + ", " : "") +
            (dateOfUseStart != null ? "dateOfUseStart=" + dateOfUseStart + ", " : "") +
            (dateOfUseEnd != null ? "dateOfUseEnd=" + dateOfUseEnd + ", " : "") +
            (pdpStatus != null ? "pdpStatus=" + pdpStatus + ", " : "") +
            (engagementStatus != null ? "engagementStatus=" + engagementStatus + ", " : "") +
            (serviceStatus != null ? "serviceStatus=" + serviceStatus + ", " : "") +
            (engagementServiceManagement != null ? "engagementServiceManagement=" + engagementServiceManagement + ", " : "") +
            (moaStatus != null ? "moaStatus=" + moaStatus + ", " : "") +
            (uniqueMoaStatus != null ? "uniqueMoaStatus=" + uniqueMoaStatus + ", " : "") +
            (paymentStatusManagement != null ? "paymentStatusManagement=" + paymentStatusManagement + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (pkRoutingCodeId != null ? "pkRoutingCodeId=" + pkRoutingCodeId + ", " : "") +
            (fkAddressLineSirenId != null ? "fkAddressLineSirenId=" + fkAddressLineSirenId + ", " : "") +
            (fkAddressLineSiretId != null ? "fkAddressLineSiretId=" + fkAddressLineSiretId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
