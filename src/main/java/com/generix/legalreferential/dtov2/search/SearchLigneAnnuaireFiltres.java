package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchLigneAnnuaireFiltres
 */

@JsonTypeName("searchLigneAnnuaire_filtres")
public class SearchLigneAnnuaireFiltres {

    @JsonProperty("identifiantAdressage")
    private SearchLigneAnnuaireFiltresIdentifiantAdressage identifiantAdressage;

    @JsonProperty("matriculePlateforme")
    private SearchLigneAnnuaireFiltresMatriculePlateforme matriculePlateforme;

    @JsonProperty("siren")
    private SearchSirenFiltresSiren siren;

    @JsonProperty("siret")
    private SearchSiretFiltresSiret siret;

    @JsonProperty("identifiantRoutage")
    private SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage;

    @JsonProperty("suffixeAdressage")
    private SearchLigneAnnuaireFiltresSuffixeAdressage suffixeAdressage;

    @JsonProperty("historisation")
    private SearchSirenFiltresHistorisation historisation;

    public SearchLigneAnnuaireFiltres identifiantAdressage(SearchLigneAnnuaireFiltresIdentifiantAdressage identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
        return this;
    }

    /**
     * Get identifiantAdressage
     * @return identifiantAdressage
     */
    @Valid
    @Schema(name = "identifiantAdressage", required = false)
    public SearchLigneAnnuaireFiltresIdentifiantAdressage getIdentifiantAdressage() {
        return identifiantAdressage;
    }

    public void setIdentifiantAdressage(SearchLigneAnnuaireFiltresIdentifiantAdressage identifiantAdressage) {
        this.identifiantAdressage = identifiantAdressage;
    }

    public SearchLigneAnnuaireFiltres matriculePlateforme(SearchLigneAnnuaireFiltresMatriculePlateforme matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
        return this;
    }

    /**
     * Get matriculePlateforme
     * @return matriculePlateforme
     */
    @Valid
    @Schema(name = "matriculePlateforme", required = false)
    public SearchLigneAnnuaireFiltresMatriculePlateforme getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(SearchLigneAnnuaireFiltresMatriculePlateforme matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public SearchLigneAnnuaireFiltres siren(SearchSirenFiltresSiren siren) {
        this.siren = siren;
        return this;
    }

    /**
     * Get siren
     * @return siren
     */
    @Valid
    @Schema(name = "siren", required = false)
    public SearchSirenFiltresSiren getSiren() {
        return siren;
    }

    public void setSiren(SearchSirenFiltresSiren siren) {
        this.siren = siren;
    }

    public SearchLigneAnnuaireFiltres siret(SearchSiretFiltresSiret siret) {
        this.siret = siret;
        return this;
    }

    /**
     * Get siret
     * @return siret
     */
    @Valid
    @Schema(name = "siret", required = false)
    public SearchSiretFiltresSiret getSiret() {
        return siret;
    }

    public void setSiret(SearchSiretFiltresSiret siret) {
        this.siret = siret;
    }

    public SearchLigneAnnuaireFiltres identifiantRoutage(SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
        return this;
    }

    /**
     * Get identifiantRoutage
     * @return identifiantRoutage
     */
    @Valid
    @Schema(name = "identifiantRoutage", required = false)
    public SearchCodeRoutageFiltresIdentifiantRoutage getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public SearchLigneAnnuaireFiltres suffixeAdressage(SearchLigneAnnuaireFiltresSuffixeAdressage suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
        return this;
    }

    /**
     * Get suffixeAdressage
     * @return suffixeAdressage
     */
    @Valid
    @Schema(name = "suffixeAdressage", required = false)
    public SearchLigneAnnuaireFiltresSuffixeAdressage getSuffixeAdressage() {
        return suffixeAdressage;
    }

    public void setSuffixeAdressage(SearchLigneAnnuaireFiltresSuffixeAdressage suffixeAdressage) {
        this.suffixeAdressage = suffixeAdressage;
    }

    /**
     * Get historisation
     * @return historisation
     */
    @Valid
    @Schema(name = "historisation", required = false)
    public SearchSirenFiltresHistorisation getHistorisation() {
        return historisation;
    }

    public void setHistorisation(SearchSirenFiltresHistorisation historisation) {
        this.historisation = historisation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SearchLigneAnnuaireFiltres searchLigneAnnuaireFiltres = (SearchLigneAnnuaireFiltres) o;
        return (
            Objects.equals(this.identifiantAdressage, searchLigneAnnuaireFiltres.identifiantAdressage) &&
            Objects.equals(this.matriculePlateforme, searchLigneAnnuaireFiltres.matriculePlateforme) &&
            Objects.equals(this.siren, searchLigneAnnuaireFiltres.siren) &&
            Objects.equals(this.siret, searchLigneAnnuaireFiltres.siret) &&
            Objects.equals(this.identifiantRoutage, searchLigneAnnuaireFiltres.identifiantRoutage) &&
            Objects.equals(this.suffixeAdressage, searchLigneAnnuaireFiltres.suffixeAdressage)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(identifiantAdressage, matriculePlateforme, siren, siret, identifiantRoutage, suffixeAdressage);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchLigneAnnuaireFiltres {\n");
        sb.append("    identifiantAdressage: ").append(toIndentedString(identifiantAdressage)).append("\n");
        sb.append("    matriculePlateforme: ").append(toIndentedString(matriculePlateforme)).append("\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
        sb.append("    suffixeAdressage: ").append(toIndentedString(suffixeAdressage)).append("\n");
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
