package com.generix.service.dto.custom;

import com.generix.domain.enumeration.FlagDestinationPdp;
import com.generix.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.Objects;

public class PlateformeReception implements Serializable {

    private static final long serialVersionUID = 6L;

    private FlagDestinationPdp flagPlateformeReception;

    private String matriculePlateformeReception;

    private String libellePlateformeReception;

    private String donneeContactPlateformeReception;

    private Periode periode;

    private Statut statutPlateformeReception;

    public PlateformeReception() {}

    public FlagDestinationPdp isFlagPlateformeReception() {
        return flagPlateformeReception;
    }

    public void setFlagPlateformeReception(FlagDestinationPdp flagPlateformeReception) {
        this.flagPlateformeReception = flagPlateformeReception;
    }

    public String getMatriculePlateformeReception() {
        return matriculePlateformeReception;
    }

    public void setMatriculePlateformeReception(String matriculePlateformeReception) {
        this.matriculePlateformeReception = matriculePlateformeReception;
    }

    public String getLibellePlateformeReception() {
        return libellePlateformeReception;
    }

    public void setLibellePlateformeReception(String libellePlateformeReception) {
        this.libellePlateformeReception = libellePlateformeReception;
    }

    public String getDonneeContactPlateformeReception() {
        return donneeContactPlateformeReception;
    }

    public void setDonneeContactPlateformeReception(String donneeContactPlateformeReception) {
        this.donneeContactPlateformeReception = donneeContactPlateformeReception;
    }

    public Periode getPeriode() {
        return periode;
    }

    public void setPeriode(Periode periode) {
        this.periode = periode;
    }

    public Statut getStatutPlateformeReception() {
        return statutPlateformeReception;
    }

    public void setStatutPlateformeReception(Statut statutPlateformeReception) {
        this.statutPlateformeReception = statutPlateformeReception;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlateformeReception that = (PlateformeReception) o;
        return (
            flagPlateformeReception == that.flagPlateformeReception &&
            Objects.equals(matriculePlateformeReception, that.matriculePlateformeReception) &&
            Objects.equals(libellePlateformeReception, that.libellePlateformeReception) &&
            Objects.equals(donneeContactPlateformeReception, that.donneeContactPlateformeReception) &&
            Objects.equals(periode, that.periode) &&
            Objects.equals(statutPlateformeReception, that.statutPlateformeReception)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            flagPlateformeReception,
            matriculePlateformeReception,
            libellePlateformeReception,
            donneeContactPlateformeReception,
            periode,
            statutPlateformeReception
        );
    }

    public PlateformeReception(
        FlagDestinationPdp flagPlateformeReception,
        String matriculePlateformeReception,
        String libellePlateformeReception,
        String donneeContactPlateformeReception,
        Periode periode,
        Statut statutPlateformeReception
    ) {
        this.flagPlateformeReception = flagPlateformeReception;
        this.matriculePlateformeReception = matriculePlateformeReception;
        this.libellePlateformeReception = libellePlateformeReception;
        this.donneeContactPlateformeReception = donneeContactPlateformeReception;
        this.periode = periode;
        this.statutPlateformeReception = statutPlateformeReception;
    }
}
