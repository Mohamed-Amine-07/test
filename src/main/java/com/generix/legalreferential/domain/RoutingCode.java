package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.Type;
import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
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

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGeneratorRouting")
    @SequenceGenerator(name = "sequenceGeneratorRouting", allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "routing_code", length = 100, nullable = false, unique = true)
    private String routingCode;

    @NotNull
    @Size(max = 100)
    @Column(name = "label", length = 100, nullable = false)
    private String label;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    @JsonIgnoreProperties(value = { "pkRoutingCode", "fkAddressLineSiren", "fkAddressLineSiret" }, allowSetters = true)
    @OneToOne(mappedBy = "pkRoutingCode")
    private AddressLine fkRoutingCodeAddressLine;

    @NotNull
    @ManyToOne
    @JsonIgnoreProperties(value = { "pkRoutingCodes", "pkAddressLines", "fkSiretSiren" }, allowSetters = true)
    private Siret fkRoutingCodeSiret;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    @Override
    public Long getId() {
        return this.id;
    }

    public RoutingCode id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoutingCode() {
        return this.routingCode;
    }

    public RoutingCode routingCode(String routingCode) {
        this.setRoutingCode(routingCode);
        return this;
    }

    public void setRoutingCode(String routingCode) {
        this.routingCode = routingCode;
    }

    public String getLabel() {
        return this.label;
    }

    public RoutingCode label(String label) {
        this.setLabel(label);
        return this;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Type getType() {
        return this.type;
    }

    public RoutingCode type(Type type) {
        this.setType(type);
        return this;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public AddressLine getFkRoutingCodeAddressLine() {
        return this.fkRoutingCodeAddressLine;
    }

    public void setFkRoutingCodeAddressLine(AddressLine addressLine) {
        if (this.fkRoutingCodeAddressLine != null) {
            this.fkRoutingCodeAddressLine.setPkRoutingCode(null);
        }
        if (addressLine != null) {
            addressLine.setPkRoutingCode(this);
        }
        this.fkRoutingCodeAddressLine = addressLine;
    }

    public RoutingCode fkRoutingCodeAddressLine(AddressLine addressLine) {
        this.setFkRoutingCodeAddressLine(addressLine);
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
        return this.id != null && this.id.equals(((RoutingCode) o).id);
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
            "id=" + getId() +
            ", routingCode='" + getRoutingCode() + "'" +
            ", label='" + getLabel() + "'" +
            ", type='" + getType() + "'" +
            "}";
    }
}
