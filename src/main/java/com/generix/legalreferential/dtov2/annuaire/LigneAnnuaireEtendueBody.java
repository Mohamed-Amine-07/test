package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * LigneAnnuaireEtendueBody
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LigneAnnuaireEtendueBody {

    @JsonProperty("periodeEffet")
    private CreateLigneAnnuaireBodyPeriodeEffet periodeEffet;

    @JsonProperty("informationAdressage")
    private CreateLigneAnnuaireBodyInformationAdressage informationAdressage;

    @JsonProperty("operation")
    private OperationEnum operation = OperationEnum.CREATION;

    public LigneAnnuaireEtendueBody periodeEffet(CreateLigneAnnuaireBodyPeriodeEffet periodeEffet) {
        this.periodeEffet = periodeEffet;
        return this;
    }

    /**
     * Get periodeEffet
     *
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

    public LigneAnnuaireEtendueBody informationAdressage(CreateLigneAnnuaireBodyInformationAdressage informationAdressage) {
        this.informationAdressage = informationAdressage;
        return this;
    }

    /**
     * Get informationAdressage
     *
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

    public LigneAnnuaireEtendueBody operation(OperationEnum operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Get operation
     *
     * @return operation
     */

    @Schema(name = "operation", required = false, defaultValue = "Creation")
    public OperationEnum getOperation() {
        return operation;
    }

    public void setOperation(OperationEnum operation) {
        this.operation = operation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LigneAnnuaireEtendueBody ligneAnnuaireEtendueBody = (LigneAnnuaireEtendueBody) o;
        return (
            Objects.equals(this.periodeEffet, ligneAnnuaireEtendueBody.periodeEffet) &&
            Objects.equals(this.informationAdressage, ligneAnnuaireEtendueBody.informationAdressage) &&
            Objects.equals(this.operation, ligneAnnuaireEtendueBody.operation)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(periodeEffet, informationAdressage, operation);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LigneAnnuaireEtendueBody {\n");
        sb.append("    periodeEffet: ").append(toIndentedString(periodeEffet)).append("\n");
        sb.append("    informationAdressage: ").append(toIndentedString(informationAdressage)).append("\n");
        sb.append("    operation: ").append(toIndentedString(operation)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
