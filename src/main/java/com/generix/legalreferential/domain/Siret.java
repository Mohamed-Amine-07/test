package com.generix.legalreferential.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.domain.enumeration.TypeEntity;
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
    @Size(max = 14)
    @Column(name = "siret_num", length = 14, nullable = false)
    private String siretNum;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "principal_establishment", nullable = false)
    private TypeEntity principalEstablishment;

    @NotNull
    @Size(max = 100)
    @Column(name = "label", length = 100, nullable = false)
    private String label;

    @NotNull
    @Size(max = 109)
    @Column(name = "address_ligne_1", length = 109, nullable = false)
    private String addressLigne1;

    @NotNull
    @Size(max = 38)
    @Column(name = "address_ligne_2", length = 38, nullable = false)
    private String addressLigne2;

    @NotNull
    @Size(max = 26)
    @Column(name = "address_ligne_3", length = 26, nullable = false)
    private String addressLigne3;

    @NotNull
    @Size(max = 100)
    @Column(name = "town", length = 100, nullable = false)
    private String town;

    @NotNull
    @Column(name = "postal_code", nullable = false)
    private Integer postalCode;

    @NotNull
    @Size(max = 100)
    @Column(name = "country", length = 100, nullable = false)
    private String country;

    @NotNull
    @Column(name = "modification_date", nullable = false)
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

    public TypeEntity getPrincipalEstablishment() {
        return this.principalEstablishment;
    }

    public Siret principalEstablishment(TypeEntity principalEstablishment) {
        this.setPrincipalEstablishment(principalEstablishment);
        return this;
    }

    public void setPrincipalEstablishment(TypeEntity principalEstablishment) {
        this.principalEstablishment = principalEstablishment;
    }

    public String getLabel() {
        return this.label;
    }

    public Siret label(String label) {
        this.setLabel(label);
        return this;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getAddressLigne1() {
        return this.addressLigne1;
    }

    public Siret addressLigne1(String addressLigne1) {
        this.setAddressLigne1(addressLigne1);
        return this;
    }

    public void setAddressLigne1(String addressLigne1) {
        this.addressLigne1 = addressLigne1;
    }

    public String getAddressLigne2() {
        return this.addressLigne2;
    }

    public Siret addressLigne2(String addressLigne2) {
        this.setAddressLigne2(addressLigne2);
        return this;
    }

    public void setAddressLigne2(String addressLigne2) {
        this.addressLigne2 = addressLigne2;
    }

    public String getAddressLigne3() {
        return this.addressLigne3;
    }

    public Siret addressLigne3(String addressLigne3) {
        this.setAddressLigne3(addressLigne3);
        return this;
    }

    public void setAddressLigne3(String addressLigne3) {
        this.addressLigne3 = addressLigne3;
    }

    public String getTown() {
        return this.town;
    }

    public Siret town(String town) {
        this.setTown(town);
        return this;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public Integer getPostalCode() {
        return this.postalCode;
    }

    public Siret postalCode(Integer postalCode) {
        this.setPostalCode(postalCode);
        return this;
    }

    public void setPostalCode(Integer postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return this.country;
    }

    public Siret country(String country) {
        this.setCountry(country);
        return this;
    }

    public void setCountry(String country) {
        this.country = country;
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
            ", principalEstablishment='" + getPrincipalEstablishment() + "'" +
            ", label='" + getLabel() + "'" +
            ", addressLigne1='" + getAddressLigne1() + "'" +
            ", addressLigne2='" + getAddressLigne2() + "'" +
            ", addressLigne3='" + getAddressLigne3() + "'" +
            ", town='" + getTown() + "'" +
            ", postalCode=" + getPostalCode() +
            ", country='" + getCountry() + "'" +
            ", modificationDate='" + getModificationDate() + "'" +
            "}";
    }
}
