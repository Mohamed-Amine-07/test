package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Siret.
 */
@Entity
@Table(name = "siret")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Siret implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "siret_num", length = 50, nullable = false)
    private String siretNum;

    @Column(name = "modification_date")
    private Instant modificationDate;

    @OneToMany(mappedBy = "fkRoutingCodeSiret")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "fkRoutingCodeAddressLine", "fkRoutingCodeSiret" }, allowSetters = true)
    private Set<RoutingCode> pkRoutingCodes = new HashSet<>();

    @OneToMany(mappedBy = "fkAddressLineSiret")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pkRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret" }, allowSetters = true)
    private Set<AddressLine> pkAddressLines = new HashSet<>();

    @ManyToOne
    @JsonIgnoreProperties(value = { "pkSirets", "pkAddressLines" }, allowSetters = true)
    private Siren fkSiretSiren;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Siret id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiretNum() {
        return this.siretNum;
    }

    public Siret siretNum(String siretNum) {
        this.setSiretNum(siretNum);
        return this;
    }

    public void setSiretNum(String siretNum) {
        this.siretNum = siretNum;
    }

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public Siret modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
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
        return id != null && id.equals(((Siret) o).id);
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
            "id=" + getId() +
            ", siretNum='" + getSiretNum() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
