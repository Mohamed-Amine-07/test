package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.Objects;

/**
 * ErreurEtendue
 */

@JsonTypeName("erreur")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "type", "titre", "statut", "detail", "instance", "erreurs" })
public class ErreurEtendue extends Erreur {

    @JsonProperty("erreurs")
    private List<FieldErrorV2> fieldErrors;

    public ErreurEtendue(String type, String titre, Integer statut, String detail, String instance, List<FieldErrorV2> fieldErrors) {
        super(type, titre, statut, detail, instance);
        this.fieldErrors = fieldErrors;
    }

    public ErreurEtendue fieldErrors(List<FieldErrorV2> fieldErrors) {
        this.fieldErrors = fieldErrors;
        return this;
    }

    @Schema(name = "erreurs", example = "Liste des erreurs", required = false)
    public List<FieldErrorV2> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(List<FieldErrorV2> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ErreurEtendue that = (ErreurEtendue) o;
        return Objects.equals(fieldErrors, that.fieldErrors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fieldErrors);
    }

    @Override
    public String toString() {
        return "ErreurEtendue{" + "fieldErrors=" + fieldErrors + "} " + super.toString();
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
