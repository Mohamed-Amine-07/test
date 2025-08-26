package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Objects;

/**
 * AddressLinePutRequest
 */
@Schema(name = "AddressLinePutRequest", description = "Requête de mise à jour d'une ligne d'adressage")
public class AddressLinePutRequest {

    @NotNull
    @Schema(description = "Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire", example = "120", required = true)
    private Integer idInstance;

    @NotNull
    @Schema(implementation = MotifEtendu.class, required = true)
    private MotifEtendu motif;

    @NotNull
    @Schema(implementation = NatureLigneAnnuaire.class, required = true)
    private NatureLigneAnnuaire nature;

    @NotNull
    @Valid
    @Schema(implementation = DatesEffet.class, required = true)
    private DatesEffet periodeEffet;

    @NotNull
    @Valid
    @Schema(implementation = InformationsAdressage.class, required = true)
    private InformationsAdressage informationsAdressage;

    @NotNull
    @Size(max = 4)
    @Pattern(regexp = "[0-9]*")
    @Schema(description = "Correspond à l'immatriculation / matricule de la plateforme.", example = "0145", required = true)
    private String matriculePlateforme;



    public AddressLinePutRequest() {}

    public AddressLinePutRequest idInstance(Integer idInstance) {
        this.idInstance = idInstance;
        return this;
    }

    public Integer getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Integer idInstance) {
        this.idInstance = idInstance;
    }

    public AddressLinePutRequest motif(MotifEtendu motif) {
        this.motif = motif;
        return this;
    }

    public MotifEtendu getMotif() {
        return motif;
    }

    public void setMotif(MotifEtendu motif) {
        this.motif = motif;
    }

    public AddressLinePutRequest nature(NatureLigneAnnuaire nature) {
        this.nature = nature;
        return this;
    }

    public NatureLigneAnnuaire getNature() {
        return nature;
    }

    public void setNature(NatureLigneAnnuaire nature) {
        this.nature = nature;
    }

    public AddressLinePutRequest periodeEffet(DatesEffet periodeEffet) {
        this.periodeEffet = periodeEffet;
        return this;
    }

    public DatesEffet getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(DatesEffet periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public AddressLinePutRequest informationsAdressage(InformationsAdressage informationsAdressage) {
        this.informationsAdressage = informationsAdressage;
        return this;
    }

    public InformationsAdressage getInformationsAdressage() {
        return informationsAdressage;
    }

    public void setInformationsAdressage(InformationsAdressage informationsAdressage) {
        this.informationsAdressage = informationsAdressage;
    }

    public AddressLinePutRequest matriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
        return this;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AddressLinePutRequest addressLinePutRequest = (AddressLinePutRequest) o;
        return Objects.equals(this.idInstance, addressLinePutRequest.idInstance) &&
            Objects.equals(this.motif, addressLinePutRequest.motif) &&
            Objects.equals(this.nature, addressLinePutRequest.nature) &&
            Objects.equals(this.periodeEffet, addressLinePutRequest.periodeEffet) &&
            Objects.equals(this.informationsAdressage, addressLinePutRequest.informationsAdressage) &&
            Objects.equals(this.matriculePlateforme, addressLinePutRequest.matriculePlateforme);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, motif, nature, periodeEffet, informationsAdressage, matriculePlateforme);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AddressLinePutRequest {\n");
        sb.append("    idInstance: ").append(toIndentedString(idInstance)).append("\n");
        sb.append("    motif: ").append(toIndentedString(motif)).append("\n");
        sb.append("    nature: ").append(toIndentedString(nature)).append("\n");
        sb.append("    periodeEffet: ").append(toIndentedString(periodeEffet)).append("\n");
        sb.append("    informationsAdressage: ").append(toIndentedString(informationsAdressage)).append("\n");
        sb.append("    matriculePlateforme: ").append(toIndentedString(matriculePlateforme)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
