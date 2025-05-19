package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireDonneesB2gDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
    @Size(min = 14, max = 14) // Ensure exactly 9 characters
    @Pattern(regexp = "\\d{14}", message = "Siren must contain exactly 14 digits")
    private String siret;

    @NotNull
    private EstablishmentType typeEtablissement;

    @NotNull
    @Size(max = 100)
    private String denomination;

    @Valid
    private AnnuaireAdresseDTO adresse;

    private AnnuaireDonneesB2gDTO donneesB2gComplementaires;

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

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public AnnuaireDonneesB2gDTO getDonneesB2gComplementaires() {
        return donneesB2gComplementaires;
    }

    public void setDonneesB2gComplementaires(AnnuaireDonneesB2gDTO donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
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
            Objects.equals(donneesB2gComplementaires, that.donneesB2gComplementaires)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, motif, statut, siret, typeEtablissement, denomination, adresse, donneesB2gComplementaires);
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
            '}'
        );
    }
}
