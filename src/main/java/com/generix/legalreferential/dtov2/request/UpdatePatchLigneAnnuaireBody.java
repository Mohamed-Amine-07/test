package com.generix.legalreferential.dtov2.request;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * UpdatePatchLigneAnnuaireBody
 */

@JsonTypeName("updatePatchLigneAnnuaireBody")
public class UpdatePatchLigneAnnuaireBody {

    @JsonProperty("dateFinEffet")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private JsonNullable<LocalDate> dateFinEffet = JsonNullable.undefined();

    @JsonProperty("matriculePlateforme")
    private String matriculePlateforme;

    public UpdatePatchLigneAnnuaireBody dateFinEffet(LocalDate dateFinEffet) {
        this.dateFinEffet = JsonNullable.of(dateFinEffet);
        return this;
    }

    /**
     * Correspond à la date de fin d'effet de la ligne d’annuaire.
     * @return dateFinEffet
     */
    @Valid
    @Schema(
        name = "dateFinEffet",
        example = "2027-07-20",
        description = "Correspond à la date de fin d'effet de la ligne d’annuaire.",
        required = false
    )
    public JsonNullable<LocalDate> getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(JsonNullable<LocalDate> dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public UpdatePatchLigneAnnuaireBody matriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
        return this;
    }

    /**
     * Correspond à l’immatriculation / matricule de la plateforme.
     * @return matriculePlateforme
     */
    @Pattern(regexp = "^\\d{4}$")
    @Size(max = 4)
    @Schema(
        name = "matriculePlateforme",
        example = "0145",
        description = "Correspond à l’immatriculation / matricule de la plateforme.",
        required = false
    )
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
        UpdatePatchLigneAnnuaireBody updatePatchLigneAnnuaireBody = (UpdatePatchLigneAnnuaireBody) o;
        return (
            Objects.equals(this.dateFinEffet, updatePatchLigneAnnuaireBody.dateFinEffet) &&
            Objects.equals(this.matriculePlateforme, updatePatchLigneAnnuaireBody.matriculePlateforme)
        );
    }

    private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
        return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(dateFinEffet, matriculePlateforme);
    }

    private static <T> int hashCodeNullable(JsonNullable<T> a) {
        if (a == null) {
            return 1;
        }
        return a.isPresent() ? Arrays.deepHashCode(new Object[] { a.get() }) : 31;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdatePatchLigneAnnuaireBody {\n");
        sb.append("    dateFinEffet: ").append(toIndentedString(dateFinEffet)).append("\n");
        sb.append("    matriculePlateforme: ").append(toIndentedString(matriculePlateforme)).append("\n");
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
