package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.OperateurStrict;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchSirenFiltresHistorisationModeAudit
 */

@JsonTypeName("searchSiren_filtres_historisation_modeAudit")
public class SearchSirenFiltresHistorisationModeAudit {

    @JsonProperty("op")
    private OperateurStrict op;

    @JsonProperty("valeur")
    private Boolean valeur;

    public SearchSirenFiltresHistorisationModeAudit op(OperateurStrict op) {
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

    public SearchSirenFiltresHistorisationModeAudit valeur(Boolean valeur) {
        this.valeur = valeur;
        return this;
    }

    /**
     * Mode d'audit.
     * @return valeur
     */

    @Schema(name = "valeur", example = "true", description = "Mode d'audit.", required = false)
    public Boolean getValeur() {
        return valeur;
    }

    public void setValeur(Boolean valeur) {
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
        SearchSirenFiltresHistorisationModeAudit searchSirenFiltresHistorisationModeAudit = (SearchSirenFiltresHistorisationModeAudit) o;
        return (
            Objects.equals(this.op, searchSirenFiltresHistorisationModeAudit.op) &&
            Objects.equals(this.valeur, searchSirenFiltresHistorisationModeAudit.valeur)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, valeur);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchSirenFiltresHistorisationModeAudit {\n");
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
