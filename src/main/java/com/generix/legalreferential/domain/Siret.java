package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Siret.
 */
@Entity
@Table(name = "siret")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Siret extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 6150961694400078460L;

    @Id
    @Column(name = "instance_id")
    private Long instanceID;

    @NotNull
    @Size(max = 14)
    @Column(name = "siret", length = 14, nullable = false)
    private String siret;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Statut status;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "establishment_type", nullable = false)
    private EstablishmentType establishmentType;

    @NotNull
    @Size(max = 100)
    @Column(name = "denomination", length = 100, nullable = false)
    private String denomination;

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

    @NotNull
    @Size(max = 2)
    @Column(name = "address_country_label", length = 2, nullable = false)
    private String addressCountryLabel;

    @Column(name = "b_2_g_moa")
    private Boolean b2gMoa;

    @Column(name = "b_2_g_moa_only")
    private Boolean b2gMoaOnly;

    @Column(name = "b_2_g_payment_status_management")
    private Boolean b2gPaymentStatusManagement;

    @Column(name = "b_2_g_legal_engagement_management")
    private Boolean b2gLegalEngagementManagement;

    @Column(name = "b_2_g_legal_or_service_engagement_management")
    private Boolean b2gLegalOrServiceEngagementManagement;

    @Column(name = "b_2_g_service_code_management")
    private Boolean b2gServiceCodeManagement;

    //@NotNull
    @Column(name = "diffusible")
    private Boolean diffusible;

    @NotNull
    @Size(min = 2, max = 10)
    @Column(name = "address_postal_code", length = 10, nullable = false)
    private String addressPostalCode;

    @OneToMany(mappedBy = "fkRoutingCodeSiret", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pkAddressLines", "fkRoutingCodeSiret" }, allowSetters = true)
    private Set<RoutingCode> pkRoutingCodes = new HashSet<>();

    @OneToMany(mappedBy = "fkAddressLineSiret", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "fkAddressLineRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret", "fkAddressLinePlatform" },
        allowSetters = true
    )
    private Set<AddressLine> pkAddressLines = new HashSet<>();

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkSirets", "pkAddressLines" }, allowSetters = true)
    private Siren fkSiretSiren;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    @Override
    public Long getInstanceID() {
        return this.instanceID;
    }

    public Siret instanceID(Long id) {
        this.setInstanceID(id);
        return this;
    }

    public void setInstanceID(Long id) {
        this.instanceID = id;
    }

    public String getSiret() {
        return this.siret;
    }

    public Siret siret(String siret) {
        this.setSiret(siret);
        return this;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public Statut getStatus() {
        return this.status;
    }

    public Siret status(Statut status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    public EstablishmentType getEstablishmentType() {
        return this.establishmentType;
    }

    public Siret establishmentType(EstablishmentType establishmentType) {
        this.setEstablishmentType(establishmentType);
        return this;
    }

    public void setEstablishmentType(EstablishmentType establishmentType) {
        this.establishmentType = establishmentType;
    }

    public String getDenomination() {
        return this.denomination;
    }

    public Siret denomination(String denomination) {
        this.setDenomination(denomination);
        return this;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public String getAddressLine1() {
        return this.addressLine1;
    }

    public Siret addressLine1(String addressLine1) {
        this.setAddressLine1(addressLine1);
        return this;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return this.addressLine2;
    }

    public Siret addressLine2(String addressLine2) {
        this.setAddressLine2(addressLine2);
        return this;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getAddressLine3() {
        return this.addressLine3;
    }

    public Siret addressLine3(String addressLine3) {
        this.setAddressLine3(addressLine3);
        return this;
    }

    public void setAddressLine3(String addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public String getAddressCity() {
        return this.addressCity;
    }

    public Siret addressCity(String addressCity) {
        this.setAddressCity(addressCity);
        return this;
    }

    public void setAddressCity(String addressCity) {
        this.addressCity = addressCity;
    }

    public String getAddressCountrySubdivision() {
        return this.addressCountrySubdivision;
    }

    public Siret addressCountrySubdivision(String addressCountrySubdivision) {
        this.setAddressCountrySubdivision(addressCountrySubdivision);
        return this;
    }

    public void setAddressCountrySubdivision(String addressCountrySubdivision) {
        this.addressCountrySubdivision = addressCountrySubdivision;
    }

    public String getAddressCountryCode() {
        return this.addressCountryCode;
    }

    public Siret addressCountryCode(String addressCountryCode) {
        this.setAddressCountryCode(addressCountryCode);
        return this;
    }

    public void setAddressCountryCode(String addressCountryCode) {
        this.addressCountryCode = addressCountryCode;
    }

    public String getAddressCountryLabel() {
        return this.addressCountryLabel;
    }

    public Siret addressCountryLabel(String addressCountryLabel) {
        this.setAddressCountryLabel(addressCountryLabel);
        return this;
    }

    public void setAddressCountryLabel(String addressCountryLabel) {
        this.addressCountryLabel = addressCountryLabel;
    }

    public Boolean getB2gMoa() {
        return this.b2gMoa;
    }

    public Siret b2gMoa(Boolean b2gMoa) {
        this.setB2gMoa(b2gMoa);
        return this;
    }

    public void setB2gMoa(Boolean b2gMoa) {
        this.b2gMoa = b2gMoa;
    }

    public Boolean getB2gMoaOnly() {
        return this.b2gMoaOnly;
    }

    public Siret b2gMoaOnly(Boolean b2gMoaOnly) {
        this.setB2gMoaOnly(b2gMoaOnly);
        return this;
    }

    public void setB2gMoaOnly(Boolean b2gMoaOnly) {
        this.b2gMoaOnly = b2gMoaOnly;
    }

    public Boolean getB2gPaymentStatusManagement() {
        return this.b2gPaymentStatusManagement;
    }

    public Siret b2gPaymentStatusManagement(Boolean b2gPaymentStatusManagement) {
        this.setB2gPaymentStatusManagement(b2gPaymentStatusManagement);
        return this;
    }

    public void setB2gPaymentStatusManagement(Boolean b2gPaymentStatusManagement) {
        this.b2gPaymentStatusManagement = b2gPaymentStatusManagement;
    }

    public Boolean getB2gLegalEngagementManagement() {
        return this.b2gLegalEngagementManagement;
    }

    public Siret b2gLegalEngagementManagement(Boolean b2gLegalEngagementManagement) {
        this.setB2gLegalEngagementManagement(b2gLegalEngagementManagement);
        return this;
    }

    public void setB2gLegalEngagementManagement(Boolean b2gLegalEngagementManagement) {
        this.b2gLegalEngagementManagement = b2gLegalEngagementManagement;
    }

    public Boolean getB2gLegalOrServiceEngagementManagement() {
        return this.b2gLegalOrServiceEngagementManagement;
    }

    public Siret b2gLegalOrServiceEngagementManagement(Boolean b2gLegalOrServiceEngagementManagement) {
        this.setB2gLegalOrServiceEngagementManagement(b2gLegalOrServiceEngagementManagement);
        return this;
    }

    public void setB2gLegalOrServiceEngagementManagement(Boolean b2gLegalOrServiceEngagementManagement) {
        this.b2gLegalOrServiceEngagementManagement = b2gLegalOrServiceEngagementManagement;
    }

    public Boolean getB2gServiceCodeManagement() {
        return this.b2gServiceCodeManagement;
    }

    public Siret b2gServiceCodeManagement(Boolean b2gServiceCodeManagement) {
        this.setB2gServiceCodeManagement(b2gServiceCodeManagement);
        return this;
    }

    public void setB2gServiceCodeManagement(Boolean b2gServiceCodeManagement) {
        this.b2gServiceCodeManagement = b2gServiceCodeManagement;
    }

    public Boolean getDiffusible() {
        return this.diffusible;
    }

    public Siret diffusible(Boolean diffusible) {
        this.setDiffusible(diffusible);
        return this;
    }

    public void setDiffusible(Boolean diffusible) {
        this.diffusible = diffusible;
    }

    public String getAddressPostalCode() {
        return this.addressPostalCode;
    }

    public Siret addressPostalCode(String addressPostalCode) {
        this.setAddressPostalCode(addressPostalCode);
        return this;
    }

    public void setAddressPostalCode(String addressPostalCode) {
        this.addressPostalCode = addressPostalCode;
    }

    public Set<RoutingCode> getPkRoutingCodes() {
        return this.pkRoutingCodes;
    }

    public void setPkRoutingCodes(Set<RoutingCode> routingCodes) {
        if (this.pkRoutingCodes != null) {
            this.pkRoutingCodes.forEach(i -> i.setFkRoutingCodeSiret(null));
        }
        if (routingCodes != null) {
            routingCodes.forEach(i -> i.setFkRoutingCodeSiret(this));
        }
        this.pkRoutingCodes = routingCodes;
    }

    public Siret pkRoutingCodes(Set<RoutingCode> routingCodes) {
        this.setPkRoutingCodes(routingCodes);
        return this;
    }

    public Siret addPkRoutingCode(RoutingCode routingCode) {
        this.pkRoutingCodes.add(routingCode);
        routingCode.setFkRoutingCodeSiret(this);
        return this;
    }

    public Siret removePkRoutingCode(RoutingCode routingCode) {
        this.pkRoutingCodes.remove(routingCode);
        routingCode.setFkRoutingCodeSiret(null);
        return this;
    }

    public Set<AddressLine> getPkAddressLines() {
        return this.pkAddressLines;
    }

    public void setPkAddressLines(Set<AddressLine> addressLines) {
        if (this.pkAddressLines != null) {
            this.pkAddressLines.forEach(i -> i.setFkAddressLineSiret(null));
        }
        if (addressLines != null) {
            addressLines.forEach(i -> i.setFkAddressLineSiret(this));
        }
        this.pkAddressLines = addressLines;
    }

    public Siret pkAddressLines(Set<AddressLine> addressLines) {
        this.setPkAddressLines(addressLines);
        return this;
    }

    public Siret addPkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.add(addressLine);
        addressLine.setFkAddressLineSiret(this);
        return this;
    }

    public Siret removePkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.remove(addressLine);
        addressLine.setFkAddressLineSiret(null);
        return this;
    }

    public Siren getFkSiretSiren() {
        return this.fkSiretSiren;
    }

    public void setFkSiretSiren(Siren siren) {
        this.fkSiretSiren = siren;
    }

    public Siret fkSiretSiren(Siren siren) {
        this.setFkSiretSiren(siren);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Siret)) {
            return false;
        }
        return this.instanceID != null && this.instanceID.equals(((Siret) o).instanceID);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Siret{" +
            "id=" + getInstanceID() +
            ", siret='" + getSiret() + "'" +
            ", status='" + getStatus() + "'" +
            ", establishmentType='" + getEstablishmentType() + "'" +
            ", denomination='" + getDenomination() + "'" +
            ", addressLine1='" + getAddressLine1() + "'" +
            ", addressLine2='" + getAddressLine2() + "'" +
            ", addressLine3='" + getAddressLine3() + "'" +
            ", addressCity='" + getAddressCity() + "'" +
            ", addressCountrySubdivision='" + getAddressCountrySubdivision() + "'" +
            ", addressCountryCode='" + getAddressCountryCode() + "'" +
            ", addressCountryLabel='" + getAddressCountryLabel() + "'" +
            ", b2gMoa='" + getB2gMoa() + "'" +
            ", b2gMoaOnly='" + getB2gMoaOnly() + "'" +
            ", b2gPaymentStatusManagement='" + getB2gPaymentStatusManagement() + "'" +
            ", b2gLegalEngagementManagement='" + getB2gLegalEngagementManagement() + "'" +
            ", b2gLegalOrServiceEngagementManagement='" + getB2gLegalOrServiceEngagementManagement()
            + "'" +
            ", b2gServiceCodeManagement='" + getB2gServiceCodeManagement() + "'" +
            ", diffusible='" + getDiffusible() + "'" +
            ", addressPostalCode='" + getAddressPostalCode() + "'" +
            "}";
    }
}
