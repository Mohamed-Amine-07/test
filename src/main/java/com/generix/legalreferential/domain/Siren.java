package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.*;

/**
 * A Siren.
 */
@Entity
@Table(name = "siren")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Siren extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = -4660340405785404361L;

    @Id
    @Column(name = "instance_id")
    private Long instanceID;

    @NotNull
    @Size(max = 9)
    @Column(name = "siren", length = 9, nullable = false)
    private String siren;

    @NotNull
    @Size(max = 150)
    @Column(name = "company_name", length = 150, nullable = false)
    private String companyName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "entity_type", nullable = false)
    private TypeEntiteDestinataire entityType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Statut status;

    @Enumerated(EnumType.STRING)
    @Column(name = "diffusible", length = 1, nullable = false)
    @NotNull
    private StatutDiffusion diffusible = StatutDiffusion.O; // Default value for backward compatibility

    @OneToMany(mappedBy = "fkSiretSiren", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pkRoutingCodes", "pkAddressLines", "fkSiretSiren" }, allowSetters = true)
    private Set<Siret> pkSirets = new HashSet<>();

    @OneToMany(mappedBy = "fkAddressLineSiren", cascade = CascadeType.REMOVE, orphanRemoval = true)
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

    public Siren instanceID(Long id) {
        this.setInstanceID(id);
        return this;
    }

    public void setInstanceID(Long id) {
        this.instanceID = id;
    }

    public String getSiren() {
        return this.siren;
    }

    public Siren siren(String siren) {
        this.setSiren(siren);
        return this;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public Siren companyName(String companyName) {
        this.setCompanyName(companyName);
        return this;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public TypeEntiteDestinataire getEntityType() {
        return this.entityType;
    }

    public Siren entityType(TypeEntiteDestinataire entityType) {
        this.setEntityType(entityType);
        return this;
    }

    public void setEntityType(TypeEntiteDestinataire entityType) {
        this.entityType = entityType;
    }

    public Statut getStatus() {
        return this.status;
    }

    public Siren status(Statut status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    public Siren diffusible(StatutDiffusion diffusible) {
        this.setDiffusible(diffusible);
        return this;
    }

    public Set<Siret> getPkSirets() {
        return this.pkSirets;
    }

    public void setPkSirets(Set<Siret> sirets) {
        if (this.pkSirets != null) {
            this.pkSirets.forEach(i -> i.setFkSiretSiren(null));
        }
        if (sirets != null) {
            sirets.forEach(i -> i.setFkSiretSiren(this));
        }
        this.pkSirets = sirets;
    }

    public Siren pkSirets(Set<Siret> sirets) {
        this.setPkSirets(sirets);
        return this;
    }

    public Siren addPkSiret(Siret siret) {
        this.pkSirets.add(siret);
        siret.setFkSiretSiren(this);
        return this;
    }

    public Siren removePkSiret(Siret siret) {
        this.pkSirets.remove(siret);
        siret.setFkSiretSiren(null);
        return this;
    }

    public Set<AddressLine> getPkAddressLines() {
        return this.pkAddressLines;
    }

    public void setPkAddressLines(Set<AddressLine> addressLines) {
        if (this.pkAddressLines != null) {
            this.pkAddressLines.forEach(i -> i.setFkAddressLineSiren(null));
        }
        if (addressLines != null) {
            addressLines.forEach(i -> i.setFkAddressLineSiren(this));
        }
        this.pkAddressLines = addressLines;
    }

    public Siren pkAddressLines(Set<AddressLine> addressLines) {
        this.setPkAddressLines(addressLines);
        return this;
    }

    public Siren addPkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.add(addressLine);
        addressLine.setFkAddressLineSiren(this);
        return this;
    }

    public Siren removePkAddressLine(AddressLine addressLine) {
        this.pkAddressLines.remove(addressLine);
        addressLine.setFkAddressLineSiren(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Siren)) {
            return false;
        }
        return this.instanceID != null && this.instanceID.equals(((Siren) o).instanceID);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Siren{" +
            "instanceID=" + getInstanceID() +
            ", siren='" + getSiren() + '\'' +
            ", companyName='" + getCompanyName() + '\'' +
            ", entityType=" + getEntityType() +
            ", status=" + getStatus() +
            ", diffusible=" + getDiffusible() +
            '}';
    }
}
