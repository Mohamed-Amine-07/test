package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.OperateurStrict;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.Objects;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * SearchSirenFiltresHistorisationDateFinRecherche
 */

@JsonTypeName("searchSiren_filtres_historisation_dateFinRecherche")
public class SearchSirenFiltresHistorisationDateFinRecherche {

    @JsonProperty("op")
    private OperateurStrict op;

    @JsonProperty("valeur")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate valeur;

    public SearchSirenFiltresHistorisationDateFinRecherche op(OperateurStrict op) {
        this.op = op;
        return this;
    }

    /**
     * Get op
     * @return op
     */
    @Valid
    @Schema(name = "op", required = false)
    public OperateurStrict getOp() {
        return op;
    }

    public void setOp(OperateurStrict op) {
        this.op = op;
    }

    public SearchSirenFiltresHistorisationDateFinRecherche valeur(LocalDate valeur) {
        this.valeur = valeur;
        return this;
    }

    /**
     * Date de fin recherche.
     * @return valeur
     */
    @Valid
    @Schema(name = "valeur", example = "Thu Feb 01 01:00:00 CET 2024", description = "Date de fin recherche.", required = false)
    public LocalDate getValeur() {
        return valeur;
    }

    public void setValeur(LocalDate valeur) {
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
        SearchSirenFiltresHistorisationDateFinRecherche searchSirenFiltresHistorisationDateFinRecherche =
            (SearchSirenFiltresHistorisationDateFinRecherche) o;
        return (
            Objects.equals(this.op, searchSirenFiltresHistorisationDateFinRecherche.op) &&
            Objects.equals(this.valeur, searchSirenFiltresHistorisationDateFinRecherche.valeur)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, valeur);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchSirenFiltresHistorisationDateFinRecherche {\n");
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
