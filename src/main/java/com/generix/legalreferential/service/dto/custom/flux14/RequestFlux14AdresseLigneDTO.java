package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO responsible for Flux 14  enable to map for the {@link com.generix.legalreferential.domain.Siren} entity.
 */
@Schema(description = "DTO for the Siren entity")
public class RequestFlux14AdresseLigneDTO implements Serializable {

    private static final long serialVersionUID = -8894308011177074723L;

    @NotNull
    private Long idInstance;
    @NotNull
    private Motif motif;
    @NotNull
    private Nature nature;
    private Flux14PeriodeEffetDTO periodeEffet;
    private Flux14InformationAnnuaireDTO informationsAdressage;

    private String matriculePlateforme;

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

    public Nature getNature() {
        return nature;
    }

    public void setNature(Nature nature) {
        this.nature = nature;
    }

    public Flux14PeriodeEffetDTO getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(Flux14PeriodeEffetDTO periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public Flux14InformationAnnuaireDTO getInformationsAdressage() {
        return informationsAdressage;
    }

    public void setInformationsAdressage(Flux14InformationAnnuaireDTO informationsAdressage) {
        this.informationsAdressage = informationsAdressage;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    @Override
    public String toString() {
        return "RequestFlux14AdresseLigneDTO{" +
            "idInstance=" + idInstance +
            ", motif=" + motif +
            ", nature=" + nature +
            ", periodeEffet=" + periodeEffet +
            ", informationsAdressage=" + informationsAdressage +
            ", matriculePlateforme='" + matriculePlateforme + '\'' +
            '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14AdresseLigneDTO that = (RequestFlux14AdresseLigneDTO) o;
        return Objects.equals(idInstance, that.idInstance);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idInstance);
    }


}
