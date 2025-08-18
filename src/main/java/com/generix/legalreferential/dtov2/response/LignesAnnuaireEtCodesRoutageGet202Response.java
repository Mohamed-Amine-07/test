package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;
import java.util.UUID;

/**
 * LignesAnnuaireEtCodesRoutageGet202Response
 */

@JsonTypeName("_lignes_annuaire_et_codes_routage_get_202_response")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LignesAnnuaireEtCodesRoutageGet202Response {

    @JsonProperty("idRequete")
    private UUID idRequete;

    public LignesAnnuaireEtCodesRoutageGet202Response() {}

    public LignesAnnuaireEtCodesRoutageGet202Response(UUID idRequete) {
        this.idRequete = idRequete;
    }

    public LignesAnnuaireEtCodesRoutageGet202Response idRequete(UUID idRequete) {
        this.idRequete = idRequete;
        return this;
    }

    /**
     * Get idRequete
     *
     * @return idRequete
     */
    @Valid
    @Schema(name = "idRequete", required = false)
    public UUID getIdRequete() {
        return idRequete;
    }

    public void setIdRequete(UUID idRequete) {
        this.idRequete = idRequete;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LignesAnnuaireEtCodesRoutageGet202Response lignesAnnuaireEtCodesRoutageGet202Response =
            (LignesAnnuaireEtCodesRoutageGet202Response) o;
        return Objects.equals(this.idRequete, lignesAnnuaireEtCodesRoutageGet202Response.idRequete);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRequete);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LignesAnnuaireEtCodesRoutageGet202Response {\n");
        sb.append("    idRequete: ").append(toIndentedString(idRequete)).append("\n");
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
