package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire
 */
@Schema(name = "IdInstance", type = "integer", description = "Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire", example = "120")
public class IdInstance {

    @NotNull
    private Integer value;

    public IdInstance() {}
    @JsonCreator
    public IdInstance(Integer value) {
        this.value = value;
    }
    @JsonValue
    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IdInstance that = (IdInstance) o;
        return value != null ? value.equals(that.value) : that.value == null;
    }

    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "IdInstance{" +
                "value=" + value +
                '}';
    }
}
