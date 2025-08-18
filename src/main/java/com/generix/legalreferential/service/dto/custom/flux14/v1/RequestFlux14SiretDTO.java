package com.generix.legalreferential.service.dto.custom.flux14.v1;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */

@SuppressWarnings("common-java:DuplicatedBlocks")
public class RequestFlux14SiretDTO implements Serializable {

    private static final long serialVersionUID = 5426300521795993605L;
    private Long idInstance;
    private Motif motif;

    @NotNull
    private Statut statut;

    @NotNull
    @Pattern(regexp = Patterns.SIRET, message = "siret doit contenir exactement 14 chiffres")
    private String siret;

    @NotNull
    private EstablishmentType typeEtablissement;

    @NotNull
    @Size(max = 100)
    private String denomination;

    @Valid
    private Flux14AdresseDTO adresse;

    private Flux14DonneesB2gDTO donneesB2gComplementaires;

    private com.generix.legalreferential.dtov2.enumeration.StatutDiffusion diffusible;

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

    public EstablishmentType getTypeEtablissement() {
        return typeEtablissement;
    }

    public void setTypeEtablissement(EstablishmentType typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public Flux14AdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(Flux14AdresseDTO adresse) {
        this.adresse = adresse;
    }

    public Flux14DonneesB2gDTO getDonneesB2gComplementaires() {
        return donneesB2gComplementaires;
    }

    public void setDonneesB2gComplementaires(Flux14DonneesB2gDTO donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }

    public com.generix.legalreferential.dtov2.enumeration.StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(com.generix.legalreferential.dtov2.enumeration.StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14SiretDTO that = (RequestFlux14SiretDTO) o;
        return (
            Objects.equals(idInstance, that.idInstance) &&
            Objects.equals(motif, that.motif) &&
            statut == that.statut &&
            Objects.equals(siret, that.siret) &&
            typeEtablissement == that.typeEtablissement &&
            Objects.equals(denomination, that.denomination) &&
            Objects.equals(adresse, that.adresse) &&
            Objects.equals(donneesB2gComplementaires, that.donneesB2gComplementaires) &&
            diffusible == that.diffusible
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, motif, statut, siret, typeEtablissement, denomination, adresse, donneesB2gComplementaires, diffusible);
    }

    @Override
    public String toString() {
        return (
            "RequestFlux14SiretDTO{" +
            "idInstance=" +
            idInstance +
            ", motif='" +
            motif +
            '\'' +
            ", statut=" +
            statut +
            ", siret='" +
            siret +
            '\'' +
            ", typeEtablissement=" +
            typeEtablissement +
            ", denomination='" +
            denomination +
            '\'' +
            ", adresse=" +
            adresse +
            ", donneesB2gComplementaires=" +
            donneesB2gComplementaires +
            ", diffusible=" +
            diffusible +
            '}'
        );
    }
}
