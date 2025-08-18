package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.OperateurContient;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import java.util.Objects;

/**
 * SearchLigneAnnuaireFiltresIdentifiantAdressage
 */

@JsonTypeName("searchLigneAnnuaire_filtres_identifiantAdressage")
public class SearchLigneAnnuaireFiltresIdentifiantAdressage implements GenericFilter<String> {

    @JsonProperty("op")
    private OperateurContient op;

    @JsonProperty("valeur")
    private String valeur;

    public SearchLigneAnnuaireFiltresIdentifiantAdressage op(OperateurContient op) {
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

    public SearchLigneAnnuaireFiltresIdentifiantAdressage valeur(String valeur) {
        this.valeur = valeur;
        return this;
    }

    /**
     * Correspond à l'identifiant adressage de la ligne d'annuaire.
     * @return valeur
     */
    @Size(max = 125)
    @Schema(
        name = "valeur",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant adressage de la ligne d'annuaire.",
        required = false
    )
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
        SearchLigneAnnuaireFiltresIdentifiantAdressage searchLigneAnnuaireFiltresIdentifiantAdressage =
            (SearchLigneAnnuaireFiltresIdentifiantAdressage) o;
        return (
            Objects.equals(this.op, searchLigneAnnuaireFiltresIdentifiantAdressage.op) &&
            Objects.equals(this.valeur, searchLigneAnnuaireFiltresIdentifiantAdressage.valeur)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, valeur);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchLigneAnnuaireFiltresIdentifiantAdressage {\n");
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
