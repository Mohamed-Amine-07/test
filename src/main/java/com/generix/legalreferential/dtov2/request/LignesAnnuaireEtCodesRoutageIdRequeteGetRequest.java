package com.generix.legalreferential.dtov2.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * LignesAnnuaireEtCodesRoutageIdRequeteGetRequest
 */

@JsonTypeName("_lignes_annuaire_et_codes_routage__id_requete__get_request")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LignesAnnuaireEtCodesRoutageIdRequeteGetRequest {

    @JsonProperty("statut")
    private StatutFlux13 statut;

    @JsonProperty("raison")
    private String raison;

    public LignesAnnuaireEtCodesRoutageIdRequeteGetRequest statut(StatutFlux13 statut) {
        this.statut = statut;
        return this;
    }

    /**
     * Get statut
     *
     * @return statut
     */
    @Valid
    @Schema(name = "statut", required = false)
    public StatutFlux13 getStatut() {
        return statut;
    }

    public void setStatut(StatutFlux13 statut) {
        this.statut = statut;
    }

    public LignesAnnuaireEtCodesRoutageIdRequeteGetRequest raison(String raison) {
        this.raison = raison;
        return this;
    }

    /**
     * Get raison
     *
     * @return raison
     */

    @Schema(name = "raison", required = false)
    public String getRaison() {
        return raison;
    }

    public void setRaison(String raison) {
        this.raison = raison;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest lignesAnnuaireEtCodesRoutageIdRequeteGetRequest =
            (LignesAnnuaireEtCodesRoutageIdRequeteGetRequest) o;
        return (
            Objects.equals(this.statut, lignesAnnuaireEtCodesRoutageIdRequeteGetRequest.statut) &&
            Objects.equals(this.raison, lignesAnnuaireEtCodesRoutageIdRequeteGetRequest.raison)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(statut, raison);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LignesAnnuaireEtCodesRoutageIdRequeteGetRequest {\n");
        sb.append("    statut: ").append(toIndentedString(statut)).append("\n");
        sb.append("    raison: ").append(toIndentedString(raison)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
