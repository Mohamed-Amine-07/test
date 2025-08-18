package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.OperateurStrict;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * SearchLigneAnnuaireFiltresSuffixeAdressage
 */

@JsonTypeName("searchLigneAnnuaire_filtres_suffixeAdressage")
public class SearchLigneAnnuaireFiltresSuffixeAdressage implements GenericFilter<String> {

    @JsonProperty("op")
    private OperateurStrict op;

    @JsonProperty("valeur")
    private String valeur;

    public SearchLigneAnnuaireFiltresSuffixeAdressage op(OperateurStrict op) {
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

    public SearchLigneAnnuaireFiltresSuffixeAdressage valeur(String valeur) {
        this.valeur = valeur;
        return this;
    }

    /**
     * Correspond au suffixe de la ligne d’annuaire qui définit une maille d'adressage non rattachée à un établissement
     * @return valeur
     */
    @Pattern(regexp = "^(?!\\s+$)[-_.@a-zA-Z0-9]{0,100}$")
    @Size(max = 100)
    @Schema(
        name = "valeur",
        example = "dcsc456sdcsdcs556",
        description = "Correspond au suffixe de la ligne d’annuaire qui définit une maille d'adressage non rattachée à un établissement",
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
        SearchLigneAnnuaireFiltresSuffixeAdressage searchLigneAnnuaireFiltresSuffixeAdressage =
            (SearchLigneAnnuaireFiltresSuffixeAdressage) o;
        return (
            Objects.equals(this.op, searchLigneAnnuaireFiltresSuffixeAdressage.op) &&
            Objects.equals(this.valeur, searchLigneAnnuaireFiltresSuffixeAdressage.valeur)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, valeur);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchLigneAnnuaireFiltresSuffixeAdressage {\n");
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
