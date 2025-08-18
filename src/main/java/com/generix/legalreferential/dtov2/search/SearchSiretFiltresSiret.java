package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.OperateurContient;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * SearchSiretFiltresSiret
 */

@JsonTypeName("searchSiret_filtres_siret")
public class SearchSiretFiltresSiret implements GenericFilter<String> {

    @JsonProperty("op")
    private OperateurContient op;

    @JsonProperty("valeur")
    private String valeur;

    public SearchSiretFiltresSiret op(OperateurContient op) {
        this.op = op;
        return this;
    }

    /**
     * Get op
     * @return op
     */
    @Valid
    @Schema(name = "op", required = false)
    public OperateurContient getOp() {
        return op;
    }

    public void setOp(OperateurContient op) {
        this.op = op;
    }

    public SearchSiretFiltresSiret valeur(String valeur) {
        this.valeur = valeur;
        return this;
    }

    /**
     * Correspond au numéro SIRET de la rechercher.
     * @return valeur
     */
    @Pattern(regexp = "^\\d*$")
    @Size(max = 14)
    @Schema(name = "valeur", example = "70204275500000", description = "Correspond au numéro SIRET de la rechercher.", required = false)
    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SearchSiretFiltresSiret searchSiretFiltresSiret = (SearchSiretFiltresSiret) o;
        return Objects.equals(this.op, searchSiretFiltresSiret.op) && Objects.equals(this.valeur, searchSiretFiltresSiret.valeur);
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, valeur);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchSiretFiltresSiret {\n");
        sb.append("    op: ").append(toIndentedString(op)).append("\n");
        sb.append("    valeur: ").append(toIndentedString(valeur)).append("\n");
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
