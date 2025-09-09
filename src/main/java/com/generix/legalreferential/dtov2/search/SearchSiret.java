package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.ChampSiret;
import com.generix.legalreferential.shared.Constants;
import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.*;

/**
 * SearchSiret
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("searchSiret")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchSiret {

    @JsonProperty("filtres")
    private SearchSiretFiltres filtres;

    @JsonProperty("tris")
    @Valid
    private List<SearchSiretTrisInner> tris = null;

    @JsonProperty("champs")
    @Valid
    private List<ChampSiret> champs = null;

    /**
     * Gets or Sets inclure
     */
    public enum InclureEnum {
        SIREN("siren");

        private String value;

        InclureEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static InclureEnum fromValue(String value) {
            for (InclureEnum b : InclureEnum.values()) {
                if (b.value.equals(value)) {
                    return b;
                }
            }
            throw InvalidEnumValueException.forEnum("InclureEnum", value, "SIREN");
        }
    }

    @JsonProperty("inclure")
    @Valid
    private List<InclureEnum> inclure = null;

    @JsonProperty("limite")
    private Integer limite = Constants.DEFAULT_LIMITE;

    @JsonProperty("ignorer")
    private Integer ignorer = Constants.DEFAULT_IGNORER;

    public SearchSiret filtres(SearchSiretFiltres filtres) {
        this.filtres = filtres;
        return this;
    }

    /**
     * Get filtres
     * @return filtres
     */
    @Valid
    @Schema(name = "filtres", required = false)
    public SearchSiretFiltres getFiltres() {
        return filtres;
    }

    public void setFiltres(SearchSiretFiltres filtres) {
        this.filtres = filtres;
    }

    public SearchSiret tris(List<SearchSiretTrisInner> tris) {
        this.tris = tris;
        return this;
    }

    public SearchSiret addTrisItem(SearchSiretTrisInner trisItem) {
        if (this.tris == null) {
            this.tris = new ArrayList<>();
        }
        this.tris.add(trisItem);
        return this;
    }

    /**
     * Critères de tri sur un champ et un ordre (ascendant ou descendant).
     * @return tris
     */
    @Valid
    @Schema(
        name = "tris",
        example = "[{\"champ\":\"siret\",\"ordre\":\"ascendant\"},{\"champ\":\"denomination\",\"ordre\":\"descendant\"}]",
        description = "Critères de tri sur un champ et un ordre (ascendant ou descendant).",
        required = false
    )
    public List<SearchSiretTrisInner> getTris() {
        return tris;
    }

    public void setTris(List<SearchSiretTrisInner> tris) {
        this.tris = tris;
    }

    public SearchSiret champs(List<ChampSiret> champs) {
        this.champs = champs;
        return this;
    }

    public SearchSiret addChampsItem(ChampSiret champsItem) {
        if (this.champs == null) {
            this.champs = new ArrayList<>();
        }
        this.champs.add(champsItem);
        return this;
    }

    /**
     * Permet de filtrer les champs voulus dans la réponse.
     * @return champs
     */
    @Valid
    @Schema(
        name = "champs",
        example = "[\"siret\",\"siren\",\"denomination\",\"typeEtablissement\",\"adresse\",\"diffusible\",\"etatAdministratif\",\"moa\",\"moaUniquement\",\"gestionStatutMiseEnPaiement\",\"gestionEngagementJuridique\",\"gestionEngagementJuridiqueOuService\",\"gestionCodeService\",\"creePar\",\"masque\",\"idInstance\"]",
        description = "Permet de filtrer les champs voulus dans la réponse.",
        required = false
    )
    public List<ChampSiret> getChamps() {
        return champs;
    }

    public void setChamps(List<ChampSiret> champs) {
        this.champs = champs;
    }

    public SearchSiret inclure(List<InclureEnum> inclure) {
        this.inclure = inclure;
        return this;
    }

    public SearchSiret addInclureItem(InclureEnum inclureItem) {
        if (this.inclure == null) {
            this.inclure = new ArrayList<>();
        }
        this.inclure.add(inclureItem);
        return this;
    }

    /**
     * # Implémentation future
     * @return inclure
     */

    @Schema(name = "inclure", example = "[\"siren\"]", description = "# Implémentation future ", required = false)
    public List<InclureEnum> getInclure() {
        return inclure;
    }

    public void setInclure(List<InclureEnum> inclure) {
        this.inclure = inclure;
    }

    public SearchSiret limite(Integer limite) {
        this.limite = limite;
        return this;
    }

    /**
     * Limite le nombre de résultats
     * @return limite
     */

    @Schema(name = "limite", example = "50", description = "Limite le nombre de résultats", required = false)
    public Integer getLimite() {
        return limite;
    }

    public void setLimite(Integer limite) {
        this.limite = limite;
    }

    public SearchSiret ignorer(Integer ignorer) {
        this.ignorer = ignorer;
        return this;
    }

    /**
     * Nombre de résultat à ignorer
     * @return ignorer
     */

    @Schema(name = "ignorer", example = "20", description = "Nombre de résultat à ignorer", required = false)
    public Integer getIgnorer() {
        return ignorer;
    }

    public void setIgnorer(Integer ignorer) {
        this.ignorer = ignorer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SearchSiret searchSiret = (SearchSiret) o;
        return (
            Objects.equals(this.filtres, searchSiret.filtres) &&
            Objects.equals(this.tris, searchSiret.tris) &&
            Objects.equals(this.champs, searchSiret.champs) &&
            Objects.equals(this.inclure, searchSiret.inclure) &&
            Objects.equals(this.limite, searchSiret.limite) &&
            Objects.equals(this.ignorer, searchSiret.ignorer)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(filtres, tris, champs, inclure, limite, ignorer);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchSiret {\n");
        sb.append("    filtres: ").append(toIndentedString(filtres)).append("\n");
        sb.append("    tris: ").append(toIndentedString(tris)).append("\n");
        sb.append("    champs: ").append(toIndentedString(champs)).append("\n");
        sb.append("    inclure: ").append(toIndentedString(inclure)).append("\n");
        sb.append("    limite: ").append(toIndentedString(limite)).append("\n");
        sb.append("    ignorer: ").append(toIndentedString(ignorer)).append("\n");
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
