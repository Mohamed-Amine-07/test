package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * CreateLigneAnnuaireBody
 */

@JsonTypeName("createLigneAnnuaireBody")
public class CreateLigneAnnuaireBody {

    @JsonProperty("periodeEffet")
    private CreateLigneAnnuaireBodyPeriodeEffet periodeEffet;

    @JsonProperty("informationAdressage")
    private CreateLigneAnnuaireBodyInformationAdressage informationAdressage;

    public CreateLigneAnnuaireBody periodeEffet(CreateLigneAnnuaireBodyPeriodeEffet periodeEffet) {
        this.periodeEffet = periodeEffet;
        return this;
    }

    /**
     * Get periodeEffet
     * @return periodeEffet
     */
    @Valid
    @Schema(name = "periodeEffet", required = false)
    public CreateLigneAnnuaireBodyPeriodeEffet getPeriodeEffet() {
        return periodeEffet;
    }

    public void setPeriodeEffet(CreateLigneAnnuaireBodyPeriodeEffet periodeEffet) {
        this.periodeEffet = periodeEffet;
    }

    public CreateLigneAnnuaireBody informationAdressage(CreateLigneAnnuaireBodyInformationAdressage informationAdressage) {
        this.informationAdressage = informationAdressage;
        return this;
    }

    /**
     * Get informationAdressage
     * @return informationAdressage
     */
    @Valid
    @Schema(name = "informationAdressage", required = false)
    public CreateLigneAnnuaireBodyInformationAdressage getInformationAdressage() {
        return informationAdressage;
    }

    public void setInformationAdressage(CreateLigneAnnuaireBodyInformationAdressage informationAdressage) {
        this.informationAdressage = informationAdressage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateLigneAnnuaireBody createLigneAnnuaireBody = (CreateLigneAnnuaireBody) o;
        return (
            Objects.equals(this.periodeEffet, createLigneAnnuaireBody.periodeEffet) &&
            Objects.equals(this.informationAdressage, createLigneAnnuaireBody.informationAdressage)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(periodeEffet, informationAdressage);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateLigneAnnuaireBody {\n");
        sb.append("    periodeEffet: ").append(toIndentedString(periodeEffet)).append("\n");
        sb.append("    informationAdressage: ").append(toIndentedString(informationAdressage)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
