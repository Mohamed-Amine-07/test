package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.domain.enumeration.Nature;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;

/**
 * A DTO responsible for Flux 14  enable to map for the {@link com.generix.legalreferential.domain.AddressLine} entity.
 */
@Schema(description = "DTO for the ligne adresse entity")
public class RequestAdresseLigneFlux14DTO implements Serializable {

    private static final long serialVersionUID = -8894308011177074723L;

    @NotNull
    private Long idInstance;

    @NotNull
    private MotifEtendu motif;

    @NotNull
    private Nature nature;

    private PeriodeEffetFlux14DTO periodeEffet;
    private InformationAdressageFlux14DTO informationsAdressage;

    private String matriculePlateforme;

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public MotifEtendu getMotif() {
        return motif;
    }

    public void setMotif(MotifEtendu motif) {
        this.motif = motif;
    }

    public Nature getNature() {
        return nature;
    }

    public void setNature(Nature nature) {
        this.nature = nature;
    }

    public PeriodeEffetFlux14DTO getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(PeriodeEffetFlux14DTO periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public InformationAdressageFlux14DTO getInformationsAdressage() {
        return informationsAdressage;
    }

    public void setInformationsAdressage(InformationAdressageFlux14DTO informationsAdressage) {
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
        return (
            "RequestFlux14AdresseLigneDTO{" +
            "idInstance=" +
            idInstance +
            ", motif=" +
            motif +
            ", nature=" +
            nature +
            ", periodeEffet=" +
            periodeEffet +
            ", informationsAdressage=" +
            informationsAdressage +
            ", matriculePlateforme='" +
            matriculePlateforme +
            '\'' +
            '}'
        );
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestAdresseLigneFlux14DTO that = (RequestAdresseLigneFlux14DTO) o;
        return Objects.equals(idInstance, that.idInstance);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idInstance);
    }
}
