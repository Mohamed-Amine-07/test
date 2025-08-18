package com.generix.legalreferential.service.dto.custom.flux14.v1;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */

@SuppressWarnings("common-java:DuplicatedBlocks")
public class RequestFlux14RoutingCodeDTO implements Serializable {

    private static final long serialVersionUID = 5426300521794774605L;

    private Long idInstance;
    private Motif motif;

    private Statut statut;

    @Pattern(regexp = Patterns.SIRET, message = "siret doit contenir exactement 14 chiffres")
    private String siret;

    private String identifiantRoutage;

    private String libelleCodeRoutage;

    @Valid
    private Flux14AdresseDTO adresse;

    private Boolean gestionEngagementJuridique;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14RoutingCodeDTO that = (RequestFlux14RoutingCodeDTO) o;
        return Objects.equals(idInstance, that.idInstance);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idInstance);
    }

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public Motif getMotif() {
        return motif;
    }

    public void setMotif(Motif motif) {
        this.motif = motif;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public Flux14AdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(Flux14AdresseDTO adresse) {
        this.adresse = adresse;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }
}
