package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireDonneesB2gDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireSirenWithOutSirenDTO;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */

@SuppressWarnings("common-java:DuplicatedBlocks")
public class RequestFlux14SiretDTO implements Serializable {

    private static final long serialVersionUID = 5426300521795993605L;
    private Long idInstance;
    private String motif;

    @NotNull
    private Statut statut;

    @NotNull
    @Size(max = 14)
    private String siret;

    @NotNull
    @Size(max = 9)
    private String siren;

    @NotNull
    private EstablishmentType typeEtablissement;

    @NotNull
    @Size(max = 100)
    private String denomination;

    private AnnuaireAdresseDTO adresse;

    private AnnuaireDonneesB2gDTO donneesB2gComplementaires;

    private AnnuaireSirenWithOutSirenDTO uniteLegale;

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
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

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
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

    public AnnuaireSirenWithOutSirenDTO getUniteLegale() {
        return uniteLegale;
    }

    public void setUniteLegale(AnnuaireSirenWithOutSirenDTO uniteLegale) {
        this.uniteLegale = uniteLegale;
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
            Objects.equals(siren, that.siren) &&
            typeEtablissement == that.typeEtablissement &&
            Objects.equals(denomination, that.denomination) &&
            Objects.equals(adresse, that.adresse) &&
            Objects.equals(donneesB2gComplementaires, that.donneesB2gComplementaires) &&
            Objects.equals(uniteLegale, that.uniteLegale)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            idInstance,
            motif,
            statut,
            siret,
            siren,
            typeEtablissement,
            denomination,
            adresse,
            donneesB2gComplementaires,
            uniteLegale
        );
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
            ", siren='" +
            siren +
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
            ", uniteLegale=" +
            uniteLegale +
            '}'
        );
    }
}
