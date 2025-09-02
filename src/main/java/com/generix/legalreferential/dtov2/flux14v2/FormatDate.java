package com.generix.legalreferential.dtov2.flux14v2;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * FormatDate
 */
@Schema(description = "Date format", example = "2024-01-01")
@JsonDeserialize(using = FormatDateDeserializer.class)
@JsonSerialize(using = FormatDateSerializer.class)
public class FormatDate {

    @NotNull
    @Schema(description = "Date in YYYY-MM-DD format", example = "2024-01-01", format = "date")
    private LocalDate value;

    public FormatDate() {}

    public FormatDate(LocalDate value) {
        this.value = value;
    }

    public LocalDate getValue() {
        return value;
    }

    public void setValue(LocalDate value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FormatDate that = (FormatDate) o;
        return value != null ? value.equals(that.value) : that.value == null;
    }

    @Override
    public int hashCode() {
        return value != null ? value.hashCode() : 0;
    }

    @Override
    public String toString() {
        return value != null ? value.toString() : null;
    }
}
