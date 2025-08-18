package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import java.util.*;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Objet encapsulant une adresse.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "adresseRead", description = "Objet encapsulant une adresse.")
@JsonTypeName("adresseRead")
public class AdresseRead {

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

    @JsonProperty("libellePays")
    private String libellePays;

    public AdresseRead ligneAdresse1(String ligneAdresse1) {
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

    public AdresseRead ligneAdresse2(String ligneAdresse2) {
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

    public AdresseRead ligneAdresse3(String ligneAdresse3) {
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

    public AdresseRead codePostal(String codePostal) {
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

    public AdresseRead subDivisionPays(String subDivisionPays) {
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

    public AdresseRead localite(String localite) {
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

    public AdresseRead codePays(String codePays) {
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

    public AdresseRead libellePays(String libellePays) {
        this.libellePays = libellePays;
        return this;
    }

    /**
     * Correspond au pays de la structure destinataire ayant définie la ou les lignes d’annuaire.
     * @return libellePays
     */
    @Size(max = 100)
    @Schema(
        name = "libellePays",
        example = "France",
        description = "Correspond au pays de la structure destinataire ayant définie la ou les lignes d’annuaire.",
        required = false
    )
    public String getLibellePays() {
        return libellePays;
    }

    public void setLibellePays(String libellePays) {
        this.libellePays = libellePays;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdresseRead adresseRead = (AdresseRead) o;
        return (
            Objects.equals(this.ligneAdresse1, adresseRead.ligneAdresse1) &&
            Objects.equals(this.ligneAdresse2, adresseRead.ligneAdresse2) &&
            Objects.equals(this.ligneAdresse3, adresseRead.ligneAdresse3) &&
            Objects.equals(this.codePostal, adresseRead.codePostal) &&
            Objects.equals(this.subDivisionPays, adresseRead.subDivisionPays) &&
            Objects.equals(this.localite, adresseRead.localite) &&
            Objects.equals(this.codePays, adresseRead.codePays) &&
            Objects.equals(this.libellePays, adresseRead.libellePays)
        );
    }

    private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
        return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(ligneAdresse1, ligneAdresse2, ligneAdresse3, codePostal, subDivisionPays, localite, codePays, libellePays);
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
        sb.append("class AdresseRead {\n");
        sb.append("    ligneAdresse1: ").append(toIndentedString(ligneAdresse1)).append("\n");
        sb.append("    ligneAdresse2: ").append(toIndentedString(ligneAdresse2)).append("\n");
        sb.append("    ligneAdresse3: ").append(toIndentedString(ligneAdresse3)).append("\n");
        sb.append("    codePostal: ").append(toIndentedString(codePostal)).append("\n");
        sb.append("    subDivisionPays: ").append(toIndentedString(subDivisionPays)).append("\n");
        sb.append("    localite: ").append(toIndentedString(localite)).append("\n");
        sb.append("    codePays: ").append(toIndentedString(codePays)).append("\n");
        sb.append("    libellePays: ").append(toIndentedString(libellePays)).append("\n");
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
