package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.TypeEntity;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SiretDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 14)
    private String siretNum;

    @NotNull
    private TypeEntity principalEstablishment;

    @NotNull
    @Size(max = 100)
    private String label;

    @NotNull
    @Size(max = 109)
    private String addressLigne1;

    @NotNull
    @Size(max = 38)
    private String addressLigne2;

    @NotNull
    @Size(max = 26)
    private String addressLigne3;

    @NotNull
    @Size(max = 100)
    private String town;

    @NotNull
    private Integer postalCode;

    @NotNull
    @Size(max = 100)
    private String country;

    @NotNull
    private Instant modificationDate;

    private SirenDTO fkSiretSiren;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiretNum() {
        return siretNum;
    }

    public void setSiretNum(String siretNum) {
        this.siretNum = siretNum;
    }

    public TypeEntity getPrincipalEstablishment() {
        return principalEstablishment;
    }

    public void setPrincipalEstablishment(TypeEntity principalEstablishment) {
        this.principalEstablishment = principalEstablishment;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getAddressLigne1() {
        return addressLigne1;
    }

    public void setAddressLigne1(String addressLigne1) {
        this.addressLigne1 = addressLigne1;
    }

    public String getAddressLigne2() {
        return addressLigne2;
    }

    public void setAddressLigne2(String addressLigne2) {
        this.addressLigne2 = addressLigne2;
    }

    public String getAddressLigne3() {
        return addressLigne3;
    }

    public void setAddressLigne3(String addressLigne3) {
        this.addressLigne3 = addressLigne3;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public Integer getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(Integer postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public SirenDTO getFkSiretSiren() {
        return fkSiretSiren;
    }

    public void setFkSiretSiren(SirenDTO fkSiretSiren) {
        this.fkSiretSiren = fkSiretSiren;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SiretDTO)) {
            return false;
        }

        SiretDTO siretDTO = (SiretDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, siretDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SiretDTO{" +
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
            ", fkSiretSiren=" + getFkSiretSiren() +
            "}";
    }
}
