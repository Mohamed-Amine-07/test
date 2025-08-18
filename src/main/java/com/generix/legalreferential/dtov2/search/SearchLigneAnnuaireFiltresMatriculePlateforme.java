package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.OperateurStrict;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * SearchLigneAnnuaireFiltresMatriculePlateforme
 */

@JsonTypeName("searchLigneAnnuaire_filtres_matriculePlateforme")
public class SearchLigneAnnuaireFiltresMatriculePlateforme implements GenericFilter<String> {

    @JsonProperty("op")
    private OperateurStrict op;

    @JsonProperty("valeur")
    private String valeur;

    public SearchLigneAnnuaireFiltresMatriculePlateforme op(OperateurStrict op) {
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

    public SearchLigneAnnuaireFiltresMatriculePlateforme valeur(String valeur) {
        this.valeur = valeur;
        return this;
    }

    /**
     * Correspond à l’immatriculation / matricule de la plateforme.
     * @return valeur
     */
    @Pattern(regexp = "^(\\d{4})?$")
    @Size(max = 4)
    @Schema(
        name = "valeur",
        example = "0145",
        description = "Correspond à l’immatriculation / matricule de la plateforme.",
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
        SearchLigneAnnuaireFiltresMatriculePlateforme searchLigneAnnuaireFiltresMatriculePlateforme =
            (SearchLigneAnnuaireFiltresMatriculePlateforme) o;
        return (
            Objects.equals(this.op, searchLigneAnnuaireFiltresMatriculePlateforme.op) &&
            Objects.equals(this.valeur, searchLigneAnnuaireFiltresMatriculePlateforme.valeur)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, valeur);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchLigneAnnuaireFiltresMatriculePlateforme {\n");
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
