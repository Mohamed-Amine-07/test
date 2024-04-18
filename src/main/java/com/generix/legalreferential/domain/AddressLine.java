package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.domain.enumeration.TypeModificationCode;
import com.generix.legalreferential.domain.validation.AddressLineConstraint;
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
@AddressLineConstraint
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressLine extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGeneratorAddress")
    @SequenceGenerator(name = "sequenceGeneratorAddress", allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 125)
    @Column(name = "address_line_code", length = 125, nullable = false, unique = true)
    private String addressLineCode;

    @Column(name = "application_date")
    private Instant applicationDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "code_type_modification", nullable = false)
    private TypeModificationCode codeTypeModification;

    @NotNull
    @Size(max = 50)
    @Column(name = "modification_id", length = 50, nullable = false)
    private String modificationId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "entity_type", nullable = false)
    private TypeEntiteDestinataire entityType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "invoicing_line_status", nullable = false)
    private Statut invoicingLineStatus;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "platform_type", nullable = false)
    private PlatformType platformType;

    @NotNull
    @Column(name = "platform_reception_reg_number", nullable = false)
    private Integer platformReceptionRegNumber;

    @NotNull
    @Size(max = 100)
    @Column(name = "pdp_social_raison", length = 100, nullable = false)
    private String pdpSocialRaison;

    @Size(max = 100)
    @Column(name = "pdp_commercial_name", length = 100)
    private String pdpCommercialName;

    @Size(max = 100)
    @Column(name = "platform_reception_data_contact", length = 100)
    private String platformReceptionDataContact;

    @Column(name = "platform_period_start", nullable = false)
    private Instant platformPeriodStart;

    @Column(name = "platform_period_end")
    private Instant platformPeriodEnd;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "platform_reception_state", nullable = false)
    private Statut platformReceptionState;

    @Column(name = "management_legal_engagement")
    private Boolean managementLegalEngagement;

    @Column(name = "management_service")
    private Boolean managementService;

    @Column(name = "management_service_or_legal")
    private Boolean managementServiceOrLegal;

    @Column(name = "moa")
    private Boolean moa;

    @Column(name = "moa_only")
    private Boolean moaOnly;

    @Column(name = "management_state_payment")
    private Boolean managementStatePayment;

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

    @Override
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

    public String getAddressLineCode() {
        return this.addressLineCode;
    }

    public AddressLine addressLineCode(String addressLineCode) {
        this.setAddressLineCode(addressLineCode);
        return this;
    }

    public void setAddressLineCode(String addressLineCode) {
        this.addressLineCode = addressLineCode;
    }

    public Instant getApplicationDate() {
        return this.applicationDate;
    }

    public AddressLine applicationDate(Instant applicationDate) {
        this.setApplicationDate(applicationDate);
        return this;
    }

    public void setApplicationDate(Instant applicationDate) {
        this.applicationDate = applicationDate;
    }

    public TypeModificationCode getCodeTypeModification() {
        return this.codeTypeModification;
    }

    public AddressLine codeTypeModification(TypeModificationCode codeTypeModification) {
        this.setCodeTypeModification(codeTypeModification);
        return this;
    }

    public void setCodeTypeModification(TypeModificationCode codeTypeModification) {
        this.codeTypeModification = codeTypeModification;
    }

    public String getModificationId() {
        return this.modificationId;
    }

    public AddressLine modificationId(String modificationId) {
        this.setModificationId(modificationId);
        return this;
    }

    public void setModificationId(String modificationId) {
        this.modificationId = modificationId;
    }

    public TypeEntiteDestinataire getEntityType() {
        return this.entityType;
    }

    public AddressLine entityType(TypeEntiteDestinataire entityType) {
        this.setEntityType(entityType);
        return this;
    }

    public void setEntityType(TypeEntiteDestinataire entityType) {
        this.entityType = entityType;
    }

    public Statut getInvoicingLineStatus() {
        return this.invoicingLineStatus;
    }

    public AddressLine invoicingLineStatus(Statut invoicingLineStatus) {
        this.setInvoicingLineStatus(invoicingLineStatus);
        return this;
    }

    public void setInvoicingLineStatus(Statut invoicingLineStatus) {
        this.invoicingLineStatus = invoicingLineStatus;
    }

    public PlatformType getPlatformType() {
        return this.platformType;
    }

    public AddressLine platformType(PlatformType platformType) {
        this.setPlatformType(platformType);
        return this;
    }

    public void setPlatformType(PlatformType platformType) {
        this.platformType = platformType;
    }

    public Integer getPlatformReceptionRegNumber() {
        return this.platformReceptionRegNumber;
    }

    public AddressLine platformReceptionRegNumber(Integer platformReceptionRegNumber) {
        this.setPlatformReceptionRegNumber(platformReceptionRegNumber);
        return this;
    }

    public void setPlatformReceptionRegNumber(Integer platformReceptionRegNumber) {
        this.platformReceptionRegNumber = platformReceptionRegNumber;
    }

    public String getPdpSocialRaison() {
        return this.pdpSocialRaison;
    }

    public AddressLine pdpSocialRaison(String pdpSocialRaison) {
        this.setPdpSocialRaison(pdpSocialRaison);
        return this;
    }

    public void setPdpSocialRaison(String pdpSocialRaison) {
        this.pdpSocialRaison = pdpSocialRaison;
    }

    public String getPdpCommercialName() {
        return this.pdpCommercialName;
    }

    public AddressLine pdpCommercialName(String pdpCommercialName) {
        this.setPdpCommercialName(pdpCommercialName);
        return this;
    }

    public void setPdpCommercialName(String pdpCommercialName) {
        this.pdpCommercialName = pdpCommercialName;
    }

    public String getPlatformReceptionDataContact() {
        return this.platformReceptionDataContact;
    }

    public AddressLine platformReceptionDataContact(String platformReceptionDataContact) {
        this.setPlatformReceptionDataContact(platformReceptionDataContact);
        return this;
    }

    public void setPlatformReceptionDataContact(String platformReceptionDataContact) {
        this.platformReceptionDataContact = platformReceptionDataContact;
    }

    public Instant getPlatformPeriodStart() {
        return this.platformPeriodStart;
    }

    public AddressLine platformPeriodStart(Instant platformPeriodStart) {
        this.setPlatformPeriodStart(platformPeriodStart);
        return this;
    }

    public void setPlatformPeriodStart(Instant platformPeriodStart) {
        this.platformPeriodStart = platformPeriodStart;
    }

    public Instant getPlatformPeriodEnd() {
        return this.platformPeriodEnd;
    }

    public AddressLine platformPeriodEnd(Instant platformPeriodEnd) {
        this.setPlatformPeriodEnd(platformPeriodEnd);
        return this;
    }

    public void setPlatformPeriodEnd(Instant platformPeriodEnd) {
        this.platformPeriodEnd = platformPeriodEnd;
    }

    public Statut getPlatformReceptionState() {
        return this.platformReceptionState;
    }

    public AddressLine platformReceptionState(Statut platformReceptionState) {
        this.setPlatformReceptionState(platformReceptionState);
        return this;
    }

    public void setPlatformReceptionState(Statut platformReceptionState) {
        this.platformReceptionState = platformReceptionState;
    }

    public Boolean getManagementLegalEngagement() {
        return this.managementLegalEngagement;
    }

    public AddressLine managementLegalEngagement(Boolean managementLegalEngagement) {
        this.setManagementLegalEngagement(managementLegalEngagement);
        return this;
    }

    public void setManagementLegalEngagement(Boolean managementLegalEngagement) {
        this.managementLegalEngagement = managementLegalEngagement;
    }

    public Boolean getManagementService() {
        return this.managementService;
    }

    public AddressLine managementService(Boolean managementService) {
        this.setManagementService(managementService);
        return this;
    }

    public void setManagementService(Boolean managementService) {
        this.managementService = managementService;
    }

    public Boolean getManagementServiceOrLegal() {
        return this.managementServiceOrLegal;
    }

    public AddressLine managementServiceOrLegal(Boolean managementServiceOrLegal) {
        this.setManagementServiceOrLegal(managementServiceOrLegal);
        return this;
    }

    public void setManagementServiceOrLegal(Boolean managementServiceOrLegal) {
        this.managementServiceOrLegal = managementServiceOrLegal;
    }

    public Boolean getMoa() {
        return this.moa;
    }

    public AddressLine moa(Boolean moa) {
        this.setMoa(moa);
        return this;
    }

    public void setMoa(Boolean moa) {
        this.moa = moa;
    }

    public Boolean getMoaOnly() {
        return this.moaOnly;
    }

    public AddressLine moaOnly(Boolean moaOnly) {
        this.setMoaOnly(moaOnly);
        return this;
    }

    public void setMoaOnly(Boolean moaOnly) {
        this.moaOnly = moaOnly;
    }

    public Boolean getManagementStatePayment() {
        return this.managementStatePayment;
    }

    public AddressLine managementStatePayment(Boolean managementStatePayment) {
        this.setManagementStatePayment(managementStatePayment);
        return this;
    }

    public void setManagementStatePayment(Boolean managementStatePayment) {
        this.managementStatePayment = managementStatePayment;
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
        return this.id != null && this.id.equals(((AddressLine) o).id);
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
            ", addressLineCode='" + getAddressLineCode() + "'" +
            ", applicationDate='" + getApplicationDate() + "'" +
            ", codeTypeModification='" + getCodeTypeModification() + "'" +
            ", modificationId='" + getModificationId() + "'" +
            ", entityType='" + getEntityType() + "'" +
            ", invoicingLineStatus='" + getInvoicingLineStatus() + "'" +
            ", platformType='" + getPlatformType() + "'" +
            ", platformReceptionRegNumber=" + getPlatformReceptionRegNumber() +
            ", pdpSocialRaison='" + getPdpSocialRaison() + "'" +
            ", pdpCommercialName='" + getPdpCommercialName() + "'" +
            ", platformReceptionDataContact='" + getPlatformReceptionDataContact() + "'" +
            ", platformPeriodStart='" + getPlatformPeriodStart() + "'" +
            ", platformPeriodEnd='" + getPlatformPeriodEnd() + "'" +
            ", platformReceptionState='" + getPlatformReceptionState() + "'" +
            ", managementLegalEngagement='" + getManagementLegalEngagement() + "'" +
            ", managementService='" + getManagementService() + "'" +
            ", managementServiceOrLegal='" + getManagementServiceOrLegal() + "'" +
            ", moa='" + getMoa() + "'" +
            ", moaOnly='" + getMoaOnly() + "'" +
            ", managementStatePayment='" + getManagementStatePayment() + "'" +
            "}";
    }
}
