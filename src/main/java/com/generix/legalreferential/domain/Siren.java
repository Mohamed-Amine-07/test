package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Siren.
 */
@Entity
@Table(name = "siren")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Siren implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 9)
    @Column(name = "siren_num", length = 9, nullable = false)
    private String sirenNum;

    @NotNull
    @Size(max = 100)
    @Column(name = "company_name", length = 100, nullable = false)
    private String companyName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "entity_type", nullable = false)
    private TypeEntiteDestinataire entityType;

    @NotNull
    @Column(name = "modification_date", nullable = false)
    private Instant modificationDate;

    @OneToMany(mappedBy = "fkSiretSiren")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pkRoutingCodes", "pkAddressLines", "fkSiretSiren" }, allowSetters = true)
    private Set<Siret> pkSirets = new HashSet<>();

    @OneToMany(mappedBy = "fkAddressLineSiren")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pkRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret" }, allowSetters = true)
    private Set<AddressLine> pkAddressLines = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Siren id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSirenNum() {
        return this.sirenNum;
    }

    public Siren sirenNum(String sirenNum) {
        this.setSirenNum(sirenNum);
        return this;
    }

    public void setSirenNum(String sirenNum) {
        this.sirenNum = sirenNum;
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

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public Siren modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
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
        return id != null && id.equals(((Siren) o).id);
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
            "id=" + getId() +
            ", sirenNum='" + getSirenNum() + "'" +
            ", companyName='" + getCompanyName() + "'" +
            ", entityType='" + getEntityType() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
