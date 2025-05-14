package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Platform.
 */
@Entity
@Table(name = "platform")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Platform extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "instance_id")
    private Long instanceID;

    @Size(max = 100)
    @Column(name = "platform_id", length = 100, nullable = false)
    private String platformID;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "platform_type", nullable = false)
    private PlatformType platformType;

    @NotNull
    @Column(name = "platform_status", length = 100, nullable = false)
    @Enumerated(EnumType.STRING)
    private Statut platformStatus;

    @NotNull
    @Size(max = 100)
    @Column(name = "platform_matricule", length = 100, nullable = false)
    private String platformMatricule;

    @NotNull
    @Size(max = 100)
    @Column(name = "platform_siren", length = 100, nullable = false)
    private String platformSiren;

    @NotNull
    @Size(max = 100)
    @Column(name = "platform_company_name", length = 100, nullable = false)
    private String platformCompanyName;

    @NotNull
    @Size(max = 100)
    @Column(name = "platform_commercial_name", length = 100, nullable = false)
    private String platformCommercialName;

    @NotNull
    @Size(max = 255)
    @Column(name = "platform_contact_or_url", length = 255, nullable = false)
    private String platformContactOrUrl;

    @NotNull
    @Column(name = "registration_begin_date", nullable = false)
    private LocalDate registrationBeginDate;

    @NotNull
    @Column(name = "registration_end_date", nullable = false)
    private LocalDate registrationEndDate;

    @OneToMany(mappedBy = "fkAddressLinePlatform", cascade = CascadeType.ALL, orphanRemoval = true)
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "fkAddressLineRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret", "fkAddressLinePlatform" },
        allowSetters = true
    )
    private Set<AddressLine> pkAddressLines = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    @Override
    public Long getInstanceID() {
        return this.instanceID;
    }

    public Platform instanceID(Long id) {
        this.setInstanceID(id);
        return this;
    }

    public void setInstanceID(Long id) {
        this.instanceID = id;
    }

    public String getPlatformID() {
        return this.platformID;
    }

    public Platform platformID(String platformID) {
        this.setPlatformID(platformID);
        return this;
    }

    public void setPlatformID(String platformID) {
        this.platformID = platformID;
    }

    public PlatformType getPlatformType() {
        return this.platformType;
    }

    public Platform platformType(PlatformType platformType) {
        this.setPlatformType(platformType);
        return this;
    }

    public void setPlatformType(PlatformType platformType) {
        this.platformType = platformType;
    }

    public Platform platformStatus(Statut platformStatus) {
        this.setPlatformStatus(platformStatus);
        return this;
    }

    public Statut getPlatformStatus() {
        return platformStatus;
    }

    public void setPlatformStatus(Statut platformStatus) {
        this.platformStatus = platformStatus;
    }

    public String getPlatformSiren() {
        return this.platformSiren;
    }

    public Platform platformSiren(String platformSiren) {
        this.setPlatformSiren(platformSiren);
        return this;
    }

    public void setPlatformSiren(String platformSiren) {
        this.platformSiren = platformSiren;
    }

    public String getPlatformCompanyName() {
        return this.platformCompanyName;
    }

    public Platform platformCompanyName(String platformCompanyName) {
        this.setPlatformCompanyName(platformCompanyName);
        return this;
    }

    public void setPlatformCompanyName(String platformCompanyName) {
        this.platformCompanyName = platformCompanyName;
    }

    public String getPlatformCommercialName() {
        return this.platformCommercialName;
    }

    public Platform platformCommercialName(String platformCommercialName) {
        this.setPlatformCommercialName(platformCommercialName);
        return this;
    }

    public void setPlatformCommercialName(String platformCommercialName) {
        this.platformCommercialName = platformCommercialName;
    }

    public String getPlatformContactOrUrl() {
        return this.platformContactOrUrl;
    }

    public Platform platformContactOrUrl(String platformContactOrUrl) {
        this.setPlatformContactOrUrl(platformContactOrUrl);
        return this;
    }

    public void setPlatformContactOrUrl(String platformContactOrUrl) {
        this.platformContactOrUrl = platformContactOrUrl;
    }

    public LocalDate getRegistrationBeginDate() {
        return this.registrationBeginDate;
    }

    public Platform registrationBeginDate(LocalDate registrationBeginDate) {
        this.setRegistrationBeginDate(registrationBeginDate);
        return this;
    }

    public void setRegistrationBeginDate(LocalDate registrationBeginDate) {
        this.registrationBeginDate = registrationBeginDate;
    }

    public LocalDate getRegistrationEndDate() {
        return this.registrationEndDate;
    }

    public Platform registrationEndDate(LocalDate registrationEndDate) {
        this.setRegistrationEndDate(registrationEndDate);
        return this;
    }

    public void setRegistrationEndDate(LocalDate registrationEndDate) {
        this.registrationEndDate = registrationEndDate;
    }

    public Set<AddressLine> getPkAddressLines() {
        return this.pkAddressLines;
    }

    public void setPkAddressLines(Set<AddressLine> addressLines) {
        if (this.pkAddressLines != null) {
            this.pkAddressLines.forEach(i -> i.setFkAddressLinePlatform(null));
        }
        if (addressLines != null) {
            addressLines.forEach(i -> i.setFkAddressLinePlatform(this));
        }
        this.pkAddressLines = addressLines;
    }

    public Platform pkAddressLines(Set<AddressLine> addressLines) {
        this.setPkAddressLines(addressLines);
        return this;
    }

    public Platform addPkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.add(addressLine);
        addressLine.setFkAddressLinePlatform(this);
        return this;
    }

    public String getPlatformMatricule() {
        return platformMatricule;
    }

    public void setPlatformMatricule(String platformMatricule) {
        this.platformMatricule = platformMatricule;
    }

    public Platform removePkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.remove(addressLine);
        addressLine.setFkAddressLinePlatform(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Platform)) {
            return false;
        }
        return this.instanceID != null && this.instanceID.equals(((Platform) o).instanceID);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Platform{" +
            "id=" + getInstanceID() +
            ", platformID='" + getPlatformID() + "'" +
            ", platformType='" + getPlatformType() + "'" +
            ", platformStatus='" + getPlatformStatus() + "'" +
            ", platformMatricule='" + getPlatformMatricule() + "'" +
            ", platformSiren='" + getPlatformSiren() + "'" +
            ", platformCompanyName='" + getPlatformCompanyName() + "'" +
            ", platformCommercialName='" + getPlatformCommercialName() + "'" +
            ", platformContactOrUrl='" + getPlatformContactOrUrl() + "'" +
            ", registrationBeginDate='" + getRegistrationBeginDate() + "'" +
            ", registrationEndDate='" + getRegistrationEndDate() + "'" +
            "}";
    }
}
