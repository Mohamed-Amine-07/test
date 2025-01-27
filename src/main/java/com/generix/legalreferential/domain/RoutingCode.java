package com.generix.legalreferential.domain;

import static com.generix.legalreferential.config.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A RoutingCode.
 */
@Entity
@Table(name = "routing_code")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RoutingCode extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1456157157496654505L;

    @Id
    @Column(name = "instance_id")
    private Long instanceID;

    @NotNull
    @Size(max = 100)
    @Column(name = "routing_code_id", length = 100, nullable = false)
    private String routingCodeID;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Statut status;

    @NotNull
    @Size(max = 100)
    @Column(name = "routing_code_label", length = 100, nullable = false)
    private String routingCodeLabel;

    @NotNull
    @Size(max = 100)
    @Column(name = "routing_code_type", length = 100, nullable = false)
    private String routingCodeType = TYPE_IDENTIFIANT_ROUTAGE_CODE;

    @NotNull
    @Size(max = 100)
    @Column(name = "administrative_status", length = 100, nullable = false)
    private String administrativeStatus;

    @NotNull
    @Column(name = "legal_engagement_management", nullable = false)
    private Boolean legalEngagementManagement;

    @NotNull
    @Size(max = 255)
    @Column(name = "address_line_1", length = 255, nullable = false)
    private String addressLine1;

    @NotNull
    @Size(max = 255)
    @Column(name = "address_line_2", length = 255, nullable = false)
    private String addressLine2;

    @NotNull
    @Size(max = 255)
    @Column(name = "address_line_3", length = 255, nullable = false)
    private String addressLine3;

    @NotNull
    @Size(max = 10)
    @Column(name = "address_postal_code", length = 10, nullable = false)
    private String addressPostalCode;

    @NotNull
    @Size(max = 255)
    @Column(name = "address_city", length = 255, nullable = false)
    private String addressCity;

    @NotNull
    @Size(max = 255)
    @Column(name = "address_country_subdivision", length = 255, nullable = false)
    private String addressCountrySubdivision;

    @NotNull
    @Size(max = 10)
    @Column(name = "address_country_code", length = 10, nullable = false)
    private String addressCountryCode;

    //@NotNull
    //@Size(min = 0, max = 2, message = "The size must be between 0 and 2")
    @Column(name = "address_country_label", length = 2, nullable = false)
    private String addressCountryLabel;

    @OneToMany(mappedBy = "fkAddressLineRoutingCode", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "fkAddressLineRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret", "fkAddressLinePlatform" },
        allowSetters = true
    )
    private Set<AddressLine> pkAddressLines = new HashSet<>();

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkRoutingCodes", "pkAddressLines", "fkSiretSiren" }, allowSetters = true)
    private Siret fkRoutingCodeSiret;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    @Override
    public Long getInstanceID() {
        return this.instanceID;
    }

    public RoutingCode instanceID(Long id) {
        this.setInstanceID(id);
        return this;
    }

    public void setInstanceID(Long id) {
        this.instanceID = id;
    }

    public String getRoutingCodeID() {
        return this.routingCodeID;
    }

    public RoutingCode routingCodeID(String routingCodeID) {
        this.setRoutingCodeID(routingCodeID);
        return this;
    }

    public void setRoutingCodeID(String routingCodeID) {
        this.routingCodeID = routingCodeID;
    }

    public Statut getStatus() {
        return this.status;
    }

    public RoutingCode status(Statut status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    public String getRoutingCodeLabel() {
        return this.routingCodeLabel;
    }

    public RoutingCode routingCodeLabel(String routingCodeLabel) {
        this.setRoutingCodeLabel(routingCodeLabel);
        return this;
    }

    public void setRoutingCodeLabel(String routingCodeLabel) {
        this.routingCodeLabel = routingCodeLabel;
    }

    public String getRoutingCodeType() {
        return this.routingCodeType;
    }

    public RoutingCode routingCodeType(String routingCodeType) {
        this.setRoutingCodeType(routingCodeType);
        return this;
    }

    public void setRoutingCodeType(String routingCodeType) {
        this.routingCodeType = routingCodeType;
    }

    public String getAdministrativeStatus() {
        return this.administrativeStatus;
    }

    public RoutingCode administrativeStatus(String administrativeStatus) {
        this.setAdministrativeStatus(administrativeStatus);
        return this;
    }

    public void setAdministrativeStatus(String administrativeStatus) {
        this.administrativeStatus = administrativeStatus;
    }

    public Boolean getLegalEngagementManagement() {
        return this.legalEngagementManagement;
    }

    public RoutingCode legalEngagementManagement(Boolean legalEngagementManagement) {
        this.setLegalEngagementManagement(legalEngagementManagement);
        return this;
    }

    public void setLegalEngagementManagement(Boolean legalEngagementManagement) {
        this.legalEngagementManagement = legalEngagementManagement;
    }

    public String getAddressLine1() {
        return this.addressLine1;
    }

    public RoutingCode addressLine1(String addressLine1) {
        this.setAddressLine1(addressLine1);
        return this;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return this.addressLine2;
    }

    public RoutingCode addressLine2(String addressLine2) {
        this.setAddressLine2(addressLine2);
        return this;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getAddressLine3() {
        return this.addressLine3;
    }

    public RoutingCode addressLine3(String addressLine3) {
        this.setAddressLine3(addressLine3);
        return this;
    }

    public void setAddressLine3(String addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public String getAddressPostalCode() {
        return this.addressPostalCode;
    }

    public RoutingCode addressPostalCode(String addressPostalCode) {
        this.setAddressPostalCode(addressPostalCode);
        return this;
    }

    public void setAddressPostalCode(String addressPostalCode) {
        this.addressPostalCode = addressPostalCode;
    }

    public String getAddressCity() {
        return this.addressCity;
    }

    public RoutingCode addressCity(String addressCity) {
        this.setAddressCity(addressCity);
        return this;
    }

    public void setAddressCity(String addressCity) {
        this.addressCity = addressCity;
    }

    public String getAddressCountrySubdivision() {
        return this.addressCountrySubdivision;
    }

    public RoutingCode addressCountrySubdivision(String addressCountrySubdivision) {
        this.setAddressCountrySubdivision(addressCountrySubdivision);
        return this;
    }

    public void setAddressCountrySubdivision(String addressCountrySubdivision) {
        this.addressCountrySubdivision = addressCountrySubdivision;
    }

    public String getAddressCountryCode() {
        return this.addressCountryCode;
    }

    public RoutingCode addressCountryCode(String addressCountryCode) {
        this.setAddressCountryCode(addressCountryCode);
        return this;
    }

    public void setAddressCountryCode(String addressCountryCode) {
        this.addressCountryCode = addressCountryCode;
    }

    public String getAddressCountryLabel() {
        return this.addressCountryLabel;
    }

    public RoutingCode addressCountryLabel(String addressCountryLabel) {
        this.setAddressCountryLabel(addressCountryLabel);
        return this;
    }

    public void setAddressCountryLabel(String addressCountryLabel) {
        this.addressCountryLabel = addressCountryLabel;
    }

    public Set<AddressLine> getPkAddressLines() {
        return this.pkAddressLines;
    }

    public void setPkAddressLines(Set<AddressLine> addressLines) {
        if (this.pkAddressLines != null) {
            this.pkAddressLines.forEach(i -> i.setFkAddressLineRoutingCode(null));
        }
        if (addressLines != null) {
            addressLines.forEach(i -> i.setFkAddressLineRoutingCode(this));
        }
        this.pkAddressLines = addressLines;
    }

    public RoutingCode pkAddressLines(Set<AddressLine> addressLines) {
        this.setPkAddressLines(addressLines);
        return this;
    }

    public RoutingCode addPkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.add(addressLine);
        addressLine.setFkAddressLineRoutingCode(this);
        return this;
    }

    public RoutingCode removePkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.remove(addressLine);
        addressLine.setFkAddressLineRoutingCode(null);
        return this;
    }

    public Siret getFkRoutingCodeSiret() {
        return this.fkRoutingCodeSiret;
    }

    public void setFkRoutingCodeSiret(Siret siret) {
        this.fkRoutingCodeSiret = siret;
    }

    public RoutingCode fkRoutingCodeSiret(Siret siret) {
        this.setFkRoutingCodeSiret(siret);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RoutingCode)) {
            return false;
        }
        return this.instanceID != null && this.instanceID.equals(((RoutingCode) o).instanceID);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RoutingCode{" +
            "id=" + getInstanceID() +
            ", routingCodeID='" + getRoutingCodeID() + "'" +
            ", status='" + getStatus() + "'" +
            ", routingCodeLabel='" + getRoutingCodeLabel() + "'" +
            ", routingCodeType='" + getRoutingCodeType() + "'" +
            ", administrativeStatus='" + getAdministrativeStatus() + "'" +
            ", legalEngagementManagement='" + getLegalEngagementManagement() + "'" +
            ", addressLine1='" + getAddressLine1() + "'" +
            ", addressLine2='" + getAddressLine2() + "'" +
            ", addressLine3='" + getAddressLine3() + "'" +
            ", addressPostalCode='" + getAddressPostalCode() + "'" +
            ", addressCity='" + getAddressCity() + "'" +
            ", addressCountrySubdivision='" + getAddressCountrySubdivision() + "'" +
            ", addressCountryCode='" + getAddressCountryCode() + "'" +
            ", addressCountryLabel='" + getAddressCountryLabel() + "'" +
            "}";
    }
}
