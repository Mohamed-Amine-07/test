package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.Size;
import java.util.*;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Objet encapsulant une adresse.
 */

@Schema(name = "adresseWrite", description = "Objet encapsulant une adresse.")
@JsonTypeName("adresseWrite")
@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class AdresseWrite {

    @JsonProperty("ligneAdresse1")
    private JsonNullable<String> ligneAdresse1 = JsonNullable.undefined();

    @JsonProperty("ligneAdresse2")
    private JsonNullable<String> ligneAdresse2 = JsonNullable.undefined();

    @JsonProperty("ligneAdresse3")
    private JsonNullable<String> ligneAdresse3 = JsonNullable.undefined();

    @JsonProperty("codePostal")
    private JsonNullable<String> codePostal = JsonNullable.undefined();

    @JsonProperty("subDivisionPays")
    private JsonNullable<String> subDivisionPays = JsonNullable.undefined();

    @JsonProperty("localite")
    private JsonNullable<String> localite = JsonNullable.undefined();

    @JsonProperty("codePays")
    private JsonNullable<String> codePays = JsonNullable.undefined();

    public AdresseWrite ligneAdresse1(String ligneAdresse1) {
        this.ligneAdresse1 = JsonNullable.of(ligneAdresse1);
        return this;
    }

    /**
     * Correspond à l’adresse de la structure destinataire ayant définie la ou les lignes d’annuaire.
     * @return ligneAdresse1
     */
    @Size(max = 255)
    @Schema(
        name = "ligneAdresse1",
        example = "16 BIS RUE HENRI BARBUSSE",
        description = "Correspond à l’adresse de la structure destinataire ayant définie la ou les lignes d’annuaire.",
        required = false
    )
    public JsonNullable<String> getLigneAdresse1() {
        return ligneAdresse1;
    }

    public void setLigneAdresse1(JsonNullable<String> ligneAdresse1) {
        this.ligneAdresse1 = ligneAdresse1;
    }

    public AdresseWrite ligneAdresse2(String ligneAdresse2) {
        this.ligneAdresse2 = JsonNullable.of(ligneAdresse2);
        return this;
    }

    /**
     * Correspond à l’adresse de la structure destinataire ayant définie la ou les lignes d’annuaire.
     * @return ligneAdresse2
     */
    @Size(max = 255)
    @Schema(
        name = "ligneAdresse2",
        example = "CEDEX 1",
        description = "Correspond à l’adresse de la structure destinataire ayant définie la ou les lignes d’annuaire.",
        required = false
    )
    public JsonNullable<String> getLigneAdresse2() {
        return ligneAdresse2;
    }

    public void setLigneAdresse2(JsonNullable<String> ligneAdresse2) {
        this.ligneAdresse2 = ligneAdresse2;
    }

    public AdresseWrite ligneAdresse3(String ligneAdresse3) {
        this.ligneAdresse3 = JsonNullable.of(ligneAdresse3);
        return this;
    }

    /**
     * Correspond à l’adresse de la structure destinataire ayant définie la ou les lignes d’annuaire.
     * @return ligneAdresse3
     */
    @Size(max = 255)
    @Schema(
        name = "ligneAdresse3",
        example = "Bâtiment le Callipso",
        description = "Correspond à l’adresse de la structure destinataire ayant définie la ou les lignes d’annuaire.",
        required = false
    )
    public JsonNullable<String> getLigneAdresse3() {
        return ligneAdresse3;
    }

    public void setLigneAdresse3(JsonNullable<String> ligneAdresse3) {
        this.ligneAdresse3 = ligneAdresse3;
    }

    public AdresseWrite codePostal(String codePostal) {
        this.codePostal = JsonNullable.of(codePostal);
        return this;
    }

    /**
     * Correspond au code postal de la structure destinataire ayant définie la ou les lignes d’annuaire.
     * @return codePostal
     */
    @Size(max = 10)
    @Schema(
        name = "codePostal",
        example = "38100",
        description = "Correspond au code postal de la structure destinataire ayant définie la ou les lignes d’annuaire.",
        required = false
    )
    public JsonNullable<String> getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(JsonNullable<String> codePostal) {
        this.codePostal = codePostal;
    }

    public AdresseWrite subDivisionPays(String subDivisionPays) {
        this.subDivisionPays = JsonNullable.of(subDivisionPays);
        return this;
    }

    /**
     * Correspond à la subdivision du pays
     * @return subDivisionPays
     */
    @Size(max = 255)
    @Schema(name = "subDivisionPays", example = "Bretagne", description = "Correspond à la subdivision du pays", required = false)
    public JsonNullable<String> getSubDivisionPays() {
        return subDivisionPays;
    }

    public void setSubDivisionPays(JsonNullable<String> subDivisionPays) {
        this.subDivisionPays = subDivisionPays;
    }

    public AdresseWrite localite(String localite) {
        this.localite = JsonNullable.of(localite);
        return this;
    }

    /**
     * Correspond à la commune de la structure destinataire ayant définie la ou les lignes d’annuaire.
     * @return localite
     */
    @Size(max = 100)
    @Schema(
        name = "localite",
        example = "Grenoble",
        description = "Correspond à la commune de la structure destinataire ayant définie la ou les lignes d’annuaire.",
        required = false
    )
    public JsonNullable<String> getLocalite() {
        return localite;
    }

    public void setLocalite(JsonNullable<String> localite) {
        this.localite = localite;
    }

    public AdresseWrite codePays(String codePays) {
        this.codePays = JsonNullable.of(codePays);
        return this;
    }

    /**
     * Correspond au code pays de la structure destinataire.
     * @return codePays
     */
    @Size(max = 2)
    @Schema(name = "codePays", example = "FR", description = "Correspond au code pays de la structure destinataire.", required = false)
    public JsonNullable<String> getCodePays() {
        return codePays;
    }

    public void setCodePays(JsonNullable<String> codePays) {
        this.codePays = codePays;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdresseWrite adresseWrite = (AdresseWrite) o;
        return (
            Objects.equals(this.ligneAdresse1, adresseWrite.ligneAdresse1) &&
            Objects.equals(this.ligneAdresse2, adresseWrite.ligneAdresse2) &&
            Objects.equals(this.ligneAdresse3, adresseWrite.ligneAdresse3) &&
            Objects.equals(this.codePostal, adresseWrite.codePostal) &&
            Objects.equals(this.subDivisionPays, adresseWrite.subDivisionPays) &&
            Objects.equals(this.localite, adresseWrite.localite) &&
            Objects.equals(this.codePays, adresseWrite.codePays)
        );
    }

    private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
        return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(ligneAdresse1, ligneAdresse2, ligneAdresse3, codePostal, subDivisionPays, localite, codePays);
    }

    private static <T> int hashCodeNullable(JsonNullable<T> a) {
        if (a == null) {
            return 1;
        }
        return a.isPresent() ? Arrays.deepHashCode(new Object[] { a.get() }) : 31;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AdresseWrite {\n");
        sb.append("    ligneAdresse1: ").append(toIndentedString(ligneAdresse1)).append("\n");
        sb.append("    ligneAdresse2: ").append(toIndentedString(ligneAdresse2)).append("\n");
        sb.append("    ligneAdresse3: ").append(toIndentedString(ligneAdresse3)).append("\n");
        sb.append("    codePostal: ").append(toIndentedString(codePostal)).append("\n");
        sb.append("    subDivisionPays: ").append(toIndentedString(subDivisionPays)).append("\n");
        sb.append("    localite: ").append(toIndentedString(localite)).append("\n");
        sb.append("    codePays: ").append(toIndentedString(codePays)).append("\n");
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
