package com.generix.legalreferential.dtov2.flux14v2;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import java.util.Objects;

/**
 * DTO for Siren operations in Flux 14 v2
 */
public class SirenFlux14v2DTO {

    private Long idInstance;
    private Motif motif;
    private Statut statut;
    private String siren;
    private String raisonSociale;
    private TypeEntite typeEntite;
    private StatutDiffusion diffusible;

    public SirenFlux14v2DTO() {}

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

    public TypeEntite getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntite typeEntite) {
        this.typeEntite = typeEntite;
    }

    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SirenFlux14v2DTO that = (SirenFlux14v2DTO) o;
        return Objects.equals(idInstance, that.idInstance) &&
               motif == that.motif &&
               statut == that.statut &&
               Objects.equals(siren, that.siren) &&
               Objects.equals(raisonSociale, that.raisonSociale) &&
               typeEntite == that.typeEntite &&
               diffusible == that.diffusible;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, motif, statut, siren, raisonSociale, typeEntite, diffusible);
    }

    @Override
    public String toString() {
        return "SirenFlux14v2DTO{" +
                "idInstance=" + idInstance +
                ", motif=" + motif +
                ", statut=" + statut +
                ", siren='" + siren + '\'' +
                ", raisonSociale='" + raisonSociale + '\'' +
                ", typeEntite=" + typeEntite +
                ", diffusible=" + diffusible +
                '}';
    }
}
