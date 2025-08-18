package com.generix.legalreferential.service.dto.custom.filter.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.validation.v1.ValidEnum;
import jakarta.validation.Valid;
import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)

public class FilterRoutingCodeRequestDTO implements Serializable {
    private static final long serialVersionUID = 4406980138269842897L;

    private FilterRequestDTO identifiantRoutage;
    private FilterRequestDTO siret;
    private FilterRequestDTO libelleCodeRoutage;
    @Valid
    @ValidEnum(enumClass = Statut.class)
    private FilterRequestDTO etatAdministratif ;
    private FilterRequestDTO lignesAdresse;
    private FilterRequestDTO codePostal;
    private FilterRequestDTO localite;


    public FilterRequestDTO getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(FilterRequestDTO identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public FilterRequestDTO getSiret() {
        return siret;
    }

    public void setSiret(FilterRequestDTO siret) {
        this.siret = siret;
    }

    public FilterRequestDTO getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(FilterRequestDTO libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public FilterRequestDTO getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(FilterRequestDTO etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public FilterRequestDTO getLignesAdresse() {
        return lignesAdresse;
    }

    public void setLignesAdresse(FilterRequestDTO lignesAdresse) {
        this.lignesAdresse = lignesAdresse;
    }

    public FilterRequestDTO getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(FilterRequestDTO codePostal) {
        this.codePostal = codePostal;
    }

    public FilterRequestDTO getLocalite() {
        return localite;
    }

    public void setLocalite(FilterRequestDTO localite) {
        this.localite = localite;
    }
}
