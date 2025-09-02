package com.generix.legalreferential.service.dto.custom.flux14.v1;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.config.Patterns;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO responsible for Flux 14  enable to map for the {@link com.generix.legalreferential.domain.Siren} entity.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RequestFlux14SirenDTO implements Serializable {

    private static final long serialVersionUID = -8894308011177074723L;

    @NotNull
    private Long idInstance;

    @NotNull
    @Pattern(regexp = Patterns.SIREN, message = "siren doit contenir exactement 9 chiffres")
    private String siren;

    @NotNull
    @Size(max = 150)
    private String raisonSociale;

    @NotNull
    private TypeEntiteDestinataireFlux14DTO typeEntite;

    @NotNull
    private Statut statut;

    @NotNull
    private Motif motif;

    private StatutDiffusion diffusible;

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public TypeEntiteDestinataireFlux14DTO getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntiteDestinataireFlux14DTO typeEntite) {
        this.typeEntite = typeEntite;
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

    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14SirenDTO that = (RequestFlux14SirenDTO) o;
        return Objects.equals(idInstance, that.idInstance);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idInstance);
    }

    @Override
    public String toString() {
        return (
            "RequestFlux14SirenDTO{" +
            "idInstance=" +
            idInstance +
            ", siren='" +
            siren +
            '\'' +
            ", raisonSociale='" +
            raisonSociale +
            '\'' +
            ", typeEntite=" +
            typeEntite +
            ", status=" +
            statut +
            ", motif=" +
            motif +
            '}'
        );
    }
}
