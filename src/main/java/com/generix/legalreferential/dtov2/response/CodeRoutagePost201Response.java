package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * CodeRoutagePost201Response
 */

@Schema(name = "_code_routage_post_201_response")
@JsonTypeName("_code_routage_post_201_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class CodeRoutagePost201Response {

    @JsonProperty("idInstance")
    private Integer idInstance;

    @JsonProperty("siret")
    private String siret;

    @JsonProperty("identifiantRoutage")
    private String identifiantRoutage;

    public CodeRoutagePost201Response idInstance(Integer idInstance) {
        this.idInstance = idInstance;
        return this;
    }

    /**
     * Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire
     * @return idInstance
     */

    @Schema(
        name = "idInstance",
        example = "120",
        description = "Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire",
        required = false
    )
    public Integer getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Integer idInstance) {
        this.idInstance = idInstance;
    }

    public CodeRoutagePost201Response siret(String siret) {
        this.siret = siret;
        return this;
    }

    /**
     * Correspond au numéro SIRET.
     * @return siret
     */
    @Pattern(regexp = "^\\d{14}$")
    @Size(max = 14)
    @Schema(name = "siret", example = "70204275500240", description = "Correspond au numéro SIRET.", required = false)
    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public CodeRoutagePost201Response identifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
        return this;
    }

    /**
     * Correspond à l'identifiant routage d'un code-routage.
     * @return identifiantRoutage
     */
    @Pattern(regexp = "^(?!\\s+$)[-_/@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "identifiantRoutage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant routage d'un code-routage.",
        required = false
    )
    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeRoutagePost201Response codeRoutagePost201Response = (CodeRoutagePost201Response) o;
        return (
            Objects.equals(this.idInstance, codeRoutagePost201Response.idInstance) &&
            Objects.equals(this.siret, codeRoutagePost201Response.siret) &&
            Objects.equals(this.identifiantRoutage, codeRoutagePost201Response.identifiantRoutage)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(idInstance, siret, identifiantRoutage);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CodeRoutagePost201Response {\n");
        sb.append("    idInstance: ").append(toIndentedString(idInstance)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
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
