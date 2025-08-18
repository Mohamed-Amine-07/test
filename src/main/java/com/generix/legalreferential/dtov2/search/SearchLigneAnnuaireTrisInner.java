package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * Un critère de tri composé d’un champ et d’un ordre (ascendant ou descendant).
 */

@Schema(
    name = "searchLigneAnnuaire_tris_inner",
    description = "Un critère de tri composé d’un champ et d’un ordre (ascendant ou descendant)."
)
@JsonTypeName("searchLigneAnnuaire_tris_inner")
public class SearchLigneAnnuaireTrisInner {

    @JsonProperty("champ")
    private ChampLigneAnnuaire champ;

    @JsonProperty("ordre")
    private Ordre ordre;

    public SearchLigneAnnuaireTrisInner champ(ChampLigneAnnuaire champ) {
        this.champ = champ;
        return this;
    }

    /**
     * Get champ
     * @return champ
     */
    @Valid
    @Schema(name = "champ", required = false)
    public ChampLigneAnnuaire getChamp() {
        return champ;
    }

    public void setChamp(ChampLigneAnnuaire champ) {
        this.champ = champ;
    }

    public SearchLigneAnnuaireTrisInner ordre(Ordre ordre) {
        this.ordre = ordre;
        return this;
    }

    /**
     * Get ordre
     * @return ordre
     */
    @Valid
    @Schema(name = "ordre", required = false)
    public Ordre getOrdre() {
        return ordre;
    }

    public void setOrdre(Ordre ordre) {
        this.ordre = ordre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SearchLigneAnnuaireTrisInner searchLigneAnnuaireTrisInner = (SearchLigneAnnuaireTrisInner) o;
        return (
            Objects.equals(this.champ, searchLigneAnnuaireTrisInner.champ) && Objects.equals(this.ordre, searchLigneAnnuaireTrisInner.ordre)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(champ, ordre);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchLigneAnnuaireTrisInner {\n");
        sb.append("    champ: ").append(toIndentedString(champ)).append("\n");
        sb.append("    ordre: ").append(toIndentedString(ordre)).append("\n");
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
