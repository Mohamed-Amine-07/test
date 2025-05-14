package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.domain.validation.AddressLineConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * A AddressLine.
 */
@Entity
@Table(name = "address_line")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@AddressLineConstraint
public class AddressLine extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 3043059815354073646L;

    @Id
    @Column(name = "instance_id")
    private Long instanceID;

    @NotNull
    @Size(max = 125)
    @Column(name = "address_line_id", length = 125, nullable = false)
    private String addressLineID;

    @Size(max = 100)
    @Column(name = "address_suffix", length = 100)
    private String addressSuffix;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "effect_begin_date", nullable = false, columnDefinition = "DATE")
    private LocalDate effectBeginDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "effect_end_date", columnDefinition = "DATE")
    private LocalDate effectEndDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "effective_end_date", columnDefinition = "DATE")
    private LocalDate effectiveEndDate;

    @NotNull
    @Column(name = "nature", length = 1, nullable = false)
    @Enumerated(EnumType.STRING)
    private Nature nature;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "creation_date", nullable = false, columnDefinition = "DATE")
    private LocalDate creationDate;

    @NotNull
    @Size(max = 50)
    @Column(name = "creation_by", length = 50, nullable = false)
    private String creationBy;

    @NotNull
    @Column(name = "last_modification_date", nullable = false)
    private Instant lastModificationDate;

    @NotNull
    @Size(max = 50)
    @Column(name = "modified_by", length = 50, nullable = false)
    private String modifiedBy;

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkAddressLines", "fkRoutingCodeSiret" }, allowSetters = true)
    private RoutingCode fkAddressLineRoutingCode;

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkSirets", "pkAddressLines" }, allowSetters = true)
    private Siren fkAddressLineSiren;

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkRoutingCodes", "pkAddressLines", "fkSiretSiren" }, allowSetters = true)
    private Siret fkAddressLineSiret;

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkAddressLines" }, allowSetters = true)
    private Platform fkAddressLinePlatform;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    @Override
    public Long getInstanceID() {
        return this.instanceID;
    }

    public AddressLine instanceID(Long id) {
        this.setInstanceID(id);
        return this;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getAddressLineID() {
        return this.addressLineID;
    }

    public AddressLine addressLineID(String addressLineID) {
        this.setAddressLineID(addressLineID);
        return this;
    }

    public void setAddressLineID(String addressLineID) {
        this.addressLineID = addressLineID;
    }

    public String getAddressSuffix() {
        return this.addressSuffix;
    }

    public AddressLine addressSuffix(String addressSuffix) {
        this.setAddressSuffix(addressSuffix);
        return this;
    }

    public void setAddressSuffix(String addressSuffix) {
        this.addressSuffix = addressSuffix;
    }

    public LocalDate getEffectBeginDate() {
        return this.effectBeginDate;
    }

    public AddressLine effectBeginDate(LocalDate effectBeginDate) {
        this.setEffectBeginDate(effectBeginDate);
        return this;
    }

    public void setEffectBeginDate(LocalDate effectBeginDate) {
        this.effectBeginDate = effectBeginDate;
    }

    public LocalDate getEffectEndDate() {
        return this.effectEndDate;
    }

    public AddressLine effectEndDate(LocalDate effectEndDate) {
        this.setEffectEndDate(effectEndDate);
        return this;
    }

    public void setEffectEndDate(LocalDate effectEndDate) {
        this.effectEndDate = effectEndDate;
    }

    public LocalDate getCreationDate() {
        return this.creationDate;
    }

    public AddressLine creationDate(LocalDate creationDate) {
        this.setCreationDate(creationDate);
        return this;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getCreationBy() {
        return this.creationBy;
    }

    public AddressLine creationBy(String creationBy) {
        this.setCreationBy(creationBy);
        return this;
    }

    public void setCreationBy(String creationBy) {
        this.creationBy = creationBy;
    }

    public Instant getLastModificationDate() {
        return this.lastModificationDate;
    }

    public AddressLine lastModificationDate(Instant lastModificationDate) {
        this.setLastModificationDate(lastModificationDate);
        return this;
    }

    public void setLastModificationDate(Instant lastModificationDate) {
        this.lastModificationDate = lastModificationDate;
    }

    public String getModifiedBy() {
        return this.modifiedBy;
    }

    public AddressLine modifiedBy(String modifiedBy) {
        this.setModifiedBy(modifiedBy);
        return this;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public RoutingCode getFkAddressLineRoutingCode() {
        return this.fkAddressLineRoutingCode;
    }

    public void setFkAddressLineRoutingCode(RoutingCode routingCode) {
        this.fkAddressLineRoutingCode = routingCode;
    }

    public AddressLine fkAddressLineRoutingCode(RoutingCode routingCode) {
        this.setFkAddressLineRoutingCode(routingCode);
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

    public LocalDate getEffectiveEndDate() {
        return effectiveEndDate;
    }

    public void setEffectiveEndDate(LocalDate effectiveEndDate) {
        this.effectiveEndDate = effectiveEndDate;
    }

    public Nature getNature() {
        return nature;
    }

    public void setNature(Nature nature) {
        this.nature = nature;
    }

    public Platform getFkAddressLinePlatform() {
        return this.fkAddressLinePlatform;
    }

    public void setFkAddressLinePlatform(Platform platform) {
        this.fkAddressLinePlatform = platform;
    }

    public AddressLine fkAddressLinePlatform(Platform platform) {
        this.setFkAddressLinePlatform(platform);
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
        return this.instanceID != null && this.instanceID.equals(((AddressLine) o).instanceID);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return (
            "AddressLine{" +
            "instanceID=" +
            instanceID +
            ", addressLineID='" +
            addressLineID +
            '\'' +
            ", addressSuffix='" +
            addressSuffix +
            '\'' +
            ", effectBeginDate=" +
            effectBeginDate +
            ", effectEndDate=" +
            effectEndDate +
            ", effectiveEndDate=" +
            effectiveEndDate +
            ", nature=" +
            nature +
            ", creationDate=" +
            creationDate +
            ", creationBy='" +
            creationBy +
            '\'' +
            ", lastModificationDate=" +
            lastModificationDate +
            ", modifiedBy='" +
            modifiedBy +
            '\'' +
            ", fkAddressLineRoutingCode=" +
            fkAddressLineRoutingCode +
            ", fkAddressLineSiren=" +
            fkAddressLineSiren +
            ", fkAddressLineSiret=" +
            fkAddressLineSiret +
            ", fkAddressLinePlatform=" +
            fkAddressLinePlatform +
            '}'
        );
    }
}
