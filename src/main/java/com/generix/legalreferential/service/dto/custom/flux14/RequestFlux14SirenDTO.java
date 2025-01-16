package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * A DTO responsible for Flux 14  enable to map for the {@link com.generix.legalreferential.domain.Siren} entity.
 */
@Schema(description = "DTO for the Siren entity")
public class RequestFlux14SirenDTO implements Serializable {

    private static final long serialVersionUID = -8894308011177074723L;

    @NotNull
    private Long idInstance;

    @NotNull
    @Size(max = 9)
    private String siren;

    @NotNull
    @Size(max = 100)
    private String raisonSociale;

    @NotNull
    private TypeEntiteDestinataire typeEntite;

    @NotNull
    private Statut status;

    @NotNull
    private Motif motif;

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

    public TypeEntiteDestinataire getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(TypeEntiteDestinataire typeEntite) {
        this.typeEntite = typeEntite;
    }

    public Statut getStatus() {
        return status;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    public Motif getMotif() {
        return motif;
    }

    public void setMotif(Motif motif) {
        this.motif = motif;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14SirenDTO that = (RequestFlux14SirenDTO) o;
        return (
            Objects.equals(idInstance, that.idInstance) &&
            Objects.equals(siren, that.siren) &&
            Objects.equals(raisonSociale, that.raisonSociale) &&
            typeEntite == that.typeEntite &&
            status == that.status &&
            motif == that.motif
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, siren, raisonSociale, typeEntite, status, motif);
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
            status +
            ", motif=" +
            motif +
            '}'
        );
    }
}
