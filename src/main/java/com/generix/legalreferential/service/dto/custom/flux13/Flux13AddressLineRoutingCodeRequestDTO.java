package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class Flux13AddressLineRoutingCodeRequestDTO implements Serializable {

    private String sirenDemandeur;

    private List<AnnuaireCodeRoutageRequest> codesRoutage;
    private List<AnnuaireAdressLineRequestBody> lignesAdressage;

    public String getSirenDemandeur() {
        return sirenDemandeur;
    }

    public void setSirenDemandeur(String sirenDemandeur) {
        this.sirenDemandeur = sirenDemandeur;
    }

    public List<AnnuaireCodeRoutageRequest> getCodesRoutage() {
        return codesRoutage;
    }

    public void setCodesRoutage(List<AnnuaireCodeRoutageRequest> codesRoutage) {
        this.codesRoutage = codesRoutage;
    }

    public List<AnnuaireAdressLineRequestBody> getLignesAdressage() {
        return lignesAdressage;
    }

    public void setLignesAdressage(List<AnnuaireAdressLineRequestBody> lignesAdressage) {
        this.lignesAdressage = lignesAdressage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flux13AddressLineRoutingCodeRequestDTO that = (Flux13AddressLineRoutingCodeRequestDTO) o;
        return (
            Objects.equals(sirenDemandeur, that.sirenDemandeur) &&
            Objects.equals(codesRoutage, that.codesRoutage) &&
            Objects.equals(lignesAdressage, that.lignesAdressage)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(sirenDemandeur, codesRoutage, lignesAdressage);
    }

    @Override
    public String toString() {
        return (
            "Flux13AddressLineRoutingCodeRequestDTO{" +
            "sirenDemandeur='" +
            sirenDemandeur +
            '\'' +
            ", codesRoutage=" +
            codesRoutage +
            ", lignesAdressage=" +
            lignesAdressage +
            '}'
        );
    }
}
